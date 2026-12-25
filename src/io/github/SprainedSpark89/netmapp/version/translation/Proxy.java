package io.github.SprainedSpark89.netmapp.version.translation;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

import io.github.SprainedSpark89.netmapp.version.base.DefinedPacket;
import io.github.SprainedSpark89.netmapp.version.base.ItemStackData;
import io.github.SprainedSpark89.netmapp.version.base.Nbt;
import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketCodec;
import io.github.SprainedSpark89.netmapp.version.base.PacketLayout;
import io.github.SprainedSpark89.netmapp.version.base.PacketSession;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.ParsedPacket;
import io.github.SprainedSpark89.netmapp.version.base.ProtocolFeatures;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

/**
 * A value-copied packet proxy/remapper: values are copied from the source packet to the target
 * packet by canonical field name (see {@code PacketFieldNames}), plus structural wire conversions.
 * In direct mode ({@link #isDirectTranslation()} true) it performs no content registry remapping
 * (block/item/entity ids are left untouched except for crash-avoidance drops); legacy DataWatcher
 * slot/id/type normalization for the 1.8 SyncedData schema still applies as a wire-format step. In full-translation
 * mode ({@code directTranslation = false}) it additionally applies content compatibility remaps
 * such as {@link BlockRemapper} for older targets.
 *
 * <p>Fields present in the target but missing in the source get type defaults; extra source fields
 * are dropped. A few structural conversions are applied automatically:
 * <ul>
 * <li>packed block positions ({@code pos}) &lt;-&gt; {@code x}/{@code y}/{@code z}</li>
 * <li>{@code blockUpdate}'s legacy {@code blockId}+{@code metadata} &lt;-&gt; modern {@code blockState}</li>
 * <li>handshake/login protocol numbers are rewritten to the target version's protocol</li>
 * </ul>
 * Unknown blocks/items fall back to safe placeholders only in full mode; direct mode keeps their ids
 * as-is (apart from filtering item ids the target client cannot even resolve).
 */
public class Proxy {

	/** Username seen during the login exchange of this proxy connection (for the legacy login reply). */
	private volatile String loginUsername;
	private final ProtocolFeatures features;
	private final boolean directTranslation;
	/** Sky-light flag for chunks sent to a modern client, from the legacy server's current dimension. */
	private volatile boolean targetHasSkyLight = true;
	/** Legacy entity id -> beta entity type (or -1 for a player), recorded while translating spawns. */
	private final Map<Integer, Integer> legacyEntityKinds = new ConcurrentHashMap<Integer, Integer>();

	public Proxy() {
		this(ProtocolFeatures.defaults(), true);
	}

	public Proxy(ProtocolFeatures features) {
		this(features, true);
	}

	public Proxy(ProtocolFeatures features, boolean directTranslation) {
		this.features = features == null ? ProtocolFeatures.defaults() : features;
		this.directTranslation = directTranslation;
	}

	/** True when this proxy only reshapes wire formats and leaves block/item ids untouched. */
	public boolean isDirectTranslation() {
		return directTranslation;
	}

	/** True when the target client can resolve this item id in its own Item.itemsList. */
	private boolean legacyItemSupported(Versions targetVer, int itemId) {
		if (directTranslation || itemId < 0) return true;
		if (targetVer != null && features.has(targetVer, ProtocolFeatures.BETA_1_8_ITEM_IDS)) {
			return (itemId <= 109) || (itemId >= 256 && itemId <= 368) || itemId == 2256 || itemId == 2257;
		}
		return true;
	}

	/** True when the target Beta 1.8 client's EntityList has a mapping for this mob type id. */
	private boolean legacyBetaMobSupported(Versions targetVer, int type) {
		if (directTranslation || targetVer == null || !features.has(targetVer, ProtocolFeatures.BETA_1_8_ENTITY_IDS)) return true;
		switch (type) {
		case 1: case 2: case 9: case 10: case 11: case 20: case 21:
		case 40: case 41: case 48: case 49: case 50: case 51: case 52: case 53:
		case 54: case 55: case 56: case 57: case 58: case 59: case 60:
		case 90: case 91: case 92: case 93: case 94: case 95:
			return true;
		default:
			return false;
		}
	}

	/**
	 * Bridges a pre-1.7 serverbound login packet to a 1.7+ server: a modern server expects a
	 * handshake frame followed by a Login Start instead of the legacy login packet. Returns the
	 * packets to send in order, or {@code null} if the target has no modern handshake/login start.
	 */
	public List<ParsedPacket> bridgeLegacyLoginToModern(ParsedPacket source, Versions targetVer, String address, int port) {
		if (source == null || source.packet == null || targetVer == null || !PacketCodec.isModernVersion(targetVer)) return null;
		String username = fieldString(source, "username");
		if (username == null) username = "";
		loginUsername = username;
		Packet handshake = targetVer.getPacket(PacketType.handshake, PacketSession.HANDSHAKE, Packet.SERVERBOUND);
		Packet loginStart = targetVer.getPacket(PacketType.hello, PacketSession.LOGIN, Packet.SERVERBOUND);
		if (handshake == null || loginStart == null) return null;
		List<ParsedPacket> out = new ArrayList<ParsedPacket>();
		ParsedPacket hs = new ParsedPacket();
		hs.packet = handshake;
		hs.values.add(Integer.valueOf(targetVer.protocolNumber));
		hs.values.add(address == null ? "" : address);
		hs.values.add(Short.valueOf((short) port));
		hs.values.add(Integer.valueOf(2)); // next state: LOGIN
		out.add(hs);
		ParsedPacket ls = new ParsedPacket();
		ls.packet = loginStart;
		ls.values.add(username);
		out.add(ls);
		return out;
	}

	/** Records the username from a modern Login Success so the legacy login reply can carry it. */
	public void recordModernLoginSuccess(ParsedPacket source) {
		String username = source == null ? null : fieldString(source, "username", "name");
		if (username != null) loginUsername = username;
	}

	/**
	 * Bridges a modern Login Start to a pre-1.7 target server: the legacy server expects a
	 * handshake (username) followed by its legacy login packet (protocol number + username + fields).
	 */
	public List<ParsedPacket> bridgeModernLoginToLegacy(ParsedPacket source, Versions targetVer) {
		if (source == null || source.packet == null || targetVer == null || PacketCodec.isModernVersion(targetVer)) return null;
		Object rawName = fieldValue(source, "serverId", "username", "name", "profileName");
		String username = rawName == null ? "" : String.valueOf(rawName);
		if (username.isEmpty() && !source.values.isEmpty() && source.values.get(0) instanceof String) {
			username = (String) source.values.get(0);
		}
		return bridgeUsernameToLegacy(username, targetVer);
	}

	/**
	 * True for 1.5.x-1.6.x versions (protocols 60-78) whose legacy login handshake is the unframed
	 * 4-field Handshake packet followed by an RSA/AES key exchange rather than a plain login packet.
	 */
	public static boolean usesEncryptedLegacyLogin(Versions version) {
		if (version == null || PacketCodec.isModernVersion(version)) return false;
		Packet handshake = version.getPacket(PacketType.handshake);
		if (handshake == null || handshake.args == null || handshake.args.size() < 4) return false;
		return version.getPacket(PacketType.hello) != null && version.getPacket(PacketType.key) != null
				&& version.getPacket(PacketType.clientStatus) != null;
	}

	/**
	 * Bridges an already-extracted username to a pre-1.7 target server: emits the target's legacy
	 * handshake (username) followed by its legacy login packet.
	 */
	public List<ParsedPacket> bridgeUsernameToLegacy(String username, Versions targetVer) {
		if (targetVer == null || PacketCodec.isModernVersion(targetVer)) return null;
		if (username == null) username = "";
		loginUsername = username;
		Packet handshake = targetVer.getPacket(PacketType.handshake, Packet.UNKNOWN, Packet.SERVERBOUND);
		Packet login = targetVer.getPacket(PacketType.login, Packet.UNKNOWN, Packet.SERVERBOUND);
		if (login == null) return null;
		List<ParsedPacket> out = new ArrayList<ParsedPacket>();
		if (handshake != null) {
			ParsedPacket hs = new ParsedPacket();
			hs.packet = handshake;
			for (int i = 0; i < handshake.args.size(); i++) {
				String name = i < handshake.argsDesc.size() ? handshake.argsDesc.get(i) : "";
				if ("username".equals(name)) hs.values.add(username);
				else hs.values.add(defaultValue(handshake.args.get(i)));
			}
			out.add(hs);
		}
		ParsedPacket lp = new ParsedPacket();
		lp.packet = login;
		for (int i = 0; i < login.args.size(); i++) {
			Class<?> type = login.args.get(i);
			String name = i < login.argsDesc.size() ? login.argsDesc.get(i) : "";
			Object value = defaultValue(type);
			if ("protocolOrPlayerId".equals(name) || "protocol".equals(name)) {
				value = coerce(Integer.valueOf(targetVer.protocolNumber), type);
			} else if ("username".equals(name)) {
				value = username;
			}
			lp.values.add(value);
		}
		out.add(lp);
		return out;
	}

	/**
	 * Bridges a legacy server's login reply to a 1.5.x/1.6.x client's clientbound Login packet
	 * (gameVersion/entityId, world generator type, game mode, dimension, difficulty, world height,
	 * max players). The 1.5.x Login packet carries a generator-type string instead of the username.
	 */
	public ParsedPacket bridgeLegacyLoginReplyToVersionedLegacy(ParsedPacket source, Versions targetVer) {
		if (source == null || source.packet == null || targetVer == null || PacketCodec.isModernVersion(targetVer)) return null;
		Packet target = targetVer.getPacket(PacketType.login, Packet.UNKNOWN, Packet.CLIENTBOUND);
		if (target == null) return null;
		int entityId = valueInt(source, 0, "Protocol | PlayerID", "id", "entityId", "gameVersion");
		int gameMode = valueInt(source, 3, "Gamemode", "gameMode", "gamemode");
		int dimension = valueInt(source, 4, "Dimension", "dimension");
		int difficulty = valueInt(source, 5, "Difficulty", "difficulty");
		int worldHeight = valueInt(source, 6, "World Height", "worldHeight");
		int maxPlayers = valueInt(source, 7, "Max Player Count", "maxPlayerCount", "maxPlayers");
		ParsedPacket out = new ParsedPacket();
		out.packet = target;
		for (int i = 0; i < target.args.size(); i++) {
			Class<?> type = target.args.get(i);
			Object value;
			if (i == 0) value = Integer.valueOf(entityId);
			else if (i == 1) value = "default"; // world generator type string
			else if (i == 2) value = Integer.valueOf(gameMode); // game mode / hardcore flags byte
			else if (i == 3) value = Integer.valueOf(dimension);
			else if (i == 4) value = Integer.valueOf(difficulty);
			else if (i == 5) value = Integer.valueOf(worldHeight);
			else if (i == 6) value = Integer.valueOf(maxPlayers);
			else value = defaultValue(type);
			out.values.add(coerce(value, type));
		}
		return out;
	}

	private static int valueInt(ParsedPacket source, int fallbackIndex, String... names) {
		Object v = fieldValue(source, names);
		if (v instanceof Number) return ((Number) v).intValue();
		if (fallbackIndex >= 0 && fallbackIndex < source.values.size()
				&& source.values.get(fallbackIndex) instanceof Number) {
			return ((Number) source.values.get(fallbackIndex)).intValue();
		}
		return 0;
	}

	/**
	 * Rewrites a beta server's old 0xFF server-list response ({@code motd§online§max}, legacy
	 * UTF-16 string) into the 1.4+/1.5.x extended ping form
	 * {@code §1\0<protocol>\0<version>\0<motd>\0<online>\0<max>} (still prefixed by 0xFF) so the
	 * client shows a compatible server version and allows joining from the server list.
	 *
	 * @return the complete reply, or {@code null} when {@code stream} does not yet hold all bytes
	 */
	public static byte[] buildExtendedLegacyPingResponse(ByteBuffer stream) {
		if (stream == null || stream.remaining() < 3) return null;
		int base = stream.position();
		if ((stream.get(base) & 0xFF) != 0xFF) return null;
		int chars = ((stream.get(base + 1) & 0xFF) << 8) | (stream.get(base + 2) & 0xFF);
		int total = 3 + chars * 2;
		if (stream.remaining() < total) return null;
		StringBuilder raw = new StringBuilder(chars);
		for (int i = 0; i < chars; i++) {
			int hi = stream.get(base + 3 + i * 2) & 0xFF;
			int lo = stream.get(base + 4 + i * 2) & 0xFF;
			raw.append((char) ((hi << 8) | lo));
		}
		stream.position(base + total);
		String text = raw.toString();
		String motd = text;
		String online = "0";
		String max = "0";
		int last = text.lastIndexOf('\u00a7');
		int prev = last > 0 ? text.lastIndexOf('\u00a7', last - 1) : -1;
		if (prev >= 0) {
			motd = text.substring(0, prev);
			online = text.substring(prev + 1, last);
			max = text.substring(last + 1);
		}
		// A non-numeric protocol field makes 1.4.x-1.6.x clients' MathHelper.parseInt(field,
		// server.protocol) fall back to their own default protocol, so their ServerListEntry keeps
		// the client's real protocol and the Join Server button stays enabled for every version
		// that uses this legacy extended ping (1.4.7 through 1.6.4), instead of only one version.
		String combined = "\u00a71\u0000" + "multi" + "\u0000" + "1.5.2" + "\u0000" + motd + "\u0000" + online + "\u0000" + max;
		ByteBuffer out = ByteBuffer.allocate(3 + combined.length() * 2).order(java.nio.ByteOrder.BIG_ENDIAN);
		out.put((byte) 0xFF);
		out.putShort((short) combined.length());
		for (int i = 0; i < combined.length(); i++) out.putChar(combined.charAt(i));
		return out.array();
	}

	/**
	 * Bridges a legacy server's login response to a modern client: emits Login Success in LOGIN
	 * state followed by the PLAY Join Game packet.
	 */
	public List<ParsedPacket> bridgeLegacyLoginReplyToModern(ParsedPacket source, Versions targetVer) {
		if (source == null || source.packet == null || targetVer == null || !PacketCodec.isModernVersion(targetVer)) return null;
		Packet success = targetVer.getPacket(PacketType.loginSuccess, PacketSession.LOGIN, Packet.CLIENTBOUND);
		Packet join = targetVer.getPacket(PacketType.login, PacketSession.PLAY, Packet.CLIENTBOUND);
		if (success == null && join == null) return null;
		String username = fieldString(source, "username", "name");
		if (username == null || username.isEmpty()) username = loginUsername == null ? "" : loginUsername;
		int entityId = fieldInt(source, 0, "protocolOrPlayerId", "id", "entityId");
		legacyEntityKinds.put(Integer.valueOf(entityId), Integer.valueOf(-1));
		int gameMode = fieldInt(source, 0, "gameMode", "gamemode");
		int dimension = fieldInt(source, 0, "dimension");
		targetHasSkyLight = dimension != -1 && dimension != 1;
		int difficulty = fieldInt(source, 0, "difficulty");
		int maxPlayers = fieldInt(source, 20, "maxPlayerCount", "maxPlayers");
		List<ParsedPacket> out = new ArrayList<ParsedPacket>();
		if (success != null) {
			ParsedPacket sp = new ParsedPacket();
			sp.packet = success;
			String uuid = java.util.UUID.nameUUIDFromBytes(("OfflinePlayer:" + username)
					.getBytes(java.nio.charset.StandardCharsets.UTF_8)).toString();
			for (int i = 0; i < success.args.size(); i++) {
				Class<?> type = success.args.get(i);
				String name = i < success.argsDesc.size() ? success.argsDesc.get(i) : "";
				Object value = defaultValue(type);
				if ("uuid".equals(name) || (i == 0 && "string".equals(name))) value = uuid;
				else if ("username".equals(name) || "name".equals(name) || (i == 1 && "string2".equals(name))) value = username;
				sp.values.add(coerce(value, type));
			}
			out.add(sp);
		}
		if (join != null) {
			ParsedPacket jp = new ParsedPacket();
			jp.packet = join;
			for (int i = 0; i < join.args.size(); i++) {
				Class<?> type = join.args.get(i);
				String name = i < join.argsDesc.size() ? join.argsDesc.get(i) : "";
				Object value = defaultValue(type);
				if ("id".equals(name) || "gameVersion".equals(name) || "entityId".equals(name)) value = Integer.valueOf(entityId);
				else if ("gameMode".equals(name)) value = Integer.valueOf(gameMode);
				else if ("dimension".equals(name)) value = Integer.valueOf(dimension);
				else if ("difficulty".equals(name)) value = Integer.valueOf(difficulty);
				else if ("maxPlayerCount".equals(name) || "maxPlayers".equals(name)) value = Integer.valueOf(maxPlayers);
				else if ("levelType".equals(name) || "worldType".equals(name) || "generatorType".equals(name)) value = "default";
				else if ("reducedDebugInfo".equals(name)) value = Integer.valueOf(0);
				jp.values.add(coerce(value, type));
			}
			out.add(jp);
		}
		return out;
	}

	private static Object fieldValue(ParsedPacket source, String... names) {
		if (source == null || source.packet == null || source.packet.argsDesc == null) return null;
		for (String name : names) {
			int idx = source.packet.argsDesc.indexOf(name);
			if (idx >= 0 && idx < source.values.size() && source.values.get(idx) != null) return source.values.get(idx);
		}
		return null;
	}

	private static int fieldInt(ParsedPacket source, int fallback, String... names) {
		Object v = fieldValue(source, names);
		return v instanceof Number ? ((Number) v).intValue() : fallback;
	}

	private static String fieldString(ParsedPacket source, String... names) {
		Object v = fieldValue(source, names);
		return v == null ? null : String.valueOf(v);
	}

	/**
	 * User's original entry point: translates {@code pPacket} from one side of a proxied connection
	 * to the other. The source version is taken from the packet's owner version (falling back to
	 * {@code clientVer}); the target is the other supplied version.
	 */
	public ParsedPacket parsePackets(ParsedPacket pPacket, SocketChannel client, SocketChannel server,
			Versions clientVer, Versions serverVer, int offset) throws IOException {
		if (pPacket == null || pPacket.packet == null) return null;
		Versions sourceVer = pPacket.packet.ownerVersion;
		Versions targetVer;
		if (sourceVer == clientVer) {
			targetVer = serverVer;
		} else if (sourceVer == serverVer) {
			targetVer = clientVer;
		} else {
			sourceVer = clientVer;
			targetVer = serverVer;
		}
		// Packets that travel both ways (e.g. legacy login) do not reveal their direction on their
		// own; when the two versions differ, infer it from which side of the connection owns the packet.
		String flow = pPacket.packet.flow;
		if (flow == null || Packet.BOTH.equals(flow) || Packet.UNKNOWN.equals(flow)) {
			if (clientVer != serverVer && sourceVer == clientVer) flow = Packet.SERVERBOUND;
			else if (clientVer != serverVer && sourceVer == serverVer) flow = Packet.CLIENTBOUND;
			else flow = null;
		}
		return translate(pPacket, sourceVer, targetVer, null, flow);
	}

	/**
	 * Translates a parsed packet from {@code sourceVer} to {@code targetVer}. If {@code targetState}
	 * / {@code targetFlow} are null, the source packet's state/flow are used; for a legacy
	 * {@code BOTH} source packet targeting a modern version, both directions are tried.
	 *
	 * @return the target packet + values, or {@code null} when the target version does not have
	 *         this semantic packet in that state/direction
	 */
	public ParsedPacket translate(ParsedPacket source, Versions sourceVer, Versions targetVer,
			String targetState, String targetFlow) {
		if (source == null || source.packet == null || targetVer == null) return null;
		if (sourceVer == null) sourceVer = source.packet.ownerVersion;
		Packet sourcePacket = source.packet;
		String state = targetState != null ? targetState : sourcePacket.state;
		String flow = targetFlow != null ? targetFlow : sourcePacket.flow;
		Packet targetPacket = findTarget(targetVer, sourcePacket, state, flow);
		if (targetPacket == null) return null;

		// Collect source values by canonical field name. Repeats produce multiple entries per name.
		Map<String, List<Object>> fields = new LinkedHashMap<String, List<Object>>();
		if (sourcePacket.layout != null) {
			collectLayout(sourcePacket.layout, source.values, fields);
		} else {
			collectFlat(sourcePacket, source.values, fields);
		}

		Map<String, Object> overrides = new LinkedHashMap<String, Object>();
		// 12w07a/12w08a-era blockEntityUpdate packets carry three ints (numeric val1..3, e.g.
		// mob-spawner entity id) instead of an NBT blob. Targets expecting an NBT compound (1.3+)
		// have no structural equivalent, and encoding a null byte[] would throw; skip cleanly.
		if (targetPacket.packetType == PacketType.blockEntityUpdate && hasField(targetPacket, "nbt")
				&& !fields.containsKey("nbt")) {
			return null;
		}
		// 12w07a/b AddPlayer packets carry no DataWatcher metadata, but 1.3-1.6 targets read a
		// metadata list from the packet. An immediate 0x7F terminator makes the 1.5.2 client's
		// SyncedData.readEntries() return null, which crashes its AddPlayerPacket.getDataEntries()
		// on the next tick. Supply the two base Entity defaults (flags byte 0, air short 300).
		if (!targetPacket.isModern() && targetPacket.packetType == PacketType.addPlayer
				&& hasField(targetPacket, "data") && firstValue(fields, "data") == null) {
			overrides.put("data", new Object[] {
					new Object[] { Integer.valueOf(0), Integer.valueOf(0), Byte.valueOf((byte) 0) },
					new Object[] { Integer.valueOf(1), Integer.valueOf(1), Short.valueOf((short) 300) } });
		}
		if (targetPacket.packetType == PacketType.addMob) {
			Object type = firstValue(fields, "type");
			if (type instanceof Number && !legacyBetaMobSupported(targetVer, ((Number) type).intValue())) {
				// Dropping the packet avoids Beta's handleMobSpawn NPE on EntityList.createEntity() == null.
				return null;
			}
		}
		// Legacy (beta/alpha) MapChunk -> 1.8 Chunk Data: only full 16x128x16 chunks can be
		// converted structurally; sub-region chunk updates cannot be represented as a 1.8 chunk.
		// 1.3+ legacy servers already send per-section chunks (full + section masks + data), which
		// are converted by section below instead.
		boolean legacySectionChunk = fields.containsKey("sectionsWithData") && fields.containsKey("full");
		if (targetPacket.packetType == PacketType.worldChunk && targetPacket.isModern() && !source.packet.isModern()
				&& is18ChunkTarget(targetPacket) && !legacySectionChunk) {
			Object sx = firstValue(fields, "sizeX");
			Object sy = firstValue(fields, "sizeY");
			Object sz = firstValue(fields, "sizeZ");
			if (!(sx instanceof Number && sy instanceof Number && sz instanceof Number
					&& ((Number) sx).intValue() == 15 && ((Number) sy).intValue() == 127 && ((Number) sz).intValue() == 15)) {
				return null;
			}
		}
		applySpecialConversions(source, sourceVer, targetVer, targetPacket, fields, overrides, flow);

		List<Object> targetValues = new ArrayList<Object>();
		// If we don't need to remap at all, still go through the normal mapping path: same-version
		// packets with special readers may not have a 1:1 args/values layout, so Proxy's field
		// mapping must understand their actual values (see collectFlat/buildFlat).
		Map<String, Integer> used = new HashMap<String, Integer>();
		if (targetPacket.layout != null) {
			buildLayout(targetPacket.layout, fields, overrides, targetValues, used);
		} else {
			buildFlat(targetPacket, fields, overrides, targetValues, used);
		}

		ParsedPacket out = new ParsedPacket();
		out.packet = targetPacket;
		out.values = targetValues;
		out.textDescriptor = source.textDescriptor;
		try {
			// Uncompressed wire form (legacy id+body, or modern uncompressed frame); callers that
			// relay through a PacketSession re-encode with that session's compression settings.
			out.rawData = PacketCodec.frame(targetPacket, targetValues, -1);
		} catch (RuntimeException e) {
			out.rawData = null;
		}
		return out;
	}

	private static void writeVarIntOut(DataOutputStream out, int value) throws IOException {
		while ((value & ~0x7F) != 0) {
			out.writeByte((value & 0x7F) | 0x80);
			value >>>= 7;
		}
		out.writeByte(value);
	}

	/**
	 * Re-encodes legacy DataWatcher entries (types 0-6, legacy string/item forms) into the 1.8
	 * SyncedData metadata blob read by the modern client (VarInt strings, slot NBT tag-end).
	 * In full-translation mode for a 1.8 target, legacy slots whose DataWatcher id/type changed
	 * are adapted to the 1.8 layout:
	 * <ul>
	 * <li>living mobs (12w07a-era): potion color id 8 Int -> 1.8 id 7 Int (1.8 id 8 is Byte)</li>
	 * <li>passive animals: breeding age id 12 Int -> id 12 Byte clamped to -1..1</li>
	 * <li>wolf health id 18 Int -> Float; enderman carried block id 16 Byte -> Short</li>
	 * <li>boat/minecart damage id 19 Int -> Float</li>
	 * <li>player id 17 Byte dropped (1.8 id 17 is Float absorption)</li>
	 * </ul>
	 * This is a wire/schema conversion required whenever legacy DataWatcher entries are
	 * re-encoded into 1.8 SyncedData (the 1.8 client deserializes slots by entity class), so it
	 * applies in direct mode too; direct mode still leaves block/item/entity content ids alone.
	 */
	private byte[] encodeModernMetadata(Object[] entries, int entityKind, Versions targetVer) {
		// DataWatcher slot/id/type layout differs between legacy and 1.8; normalize whenever the
		// target uses the modern 1.8 metadata schema (without this, e.g. a 12w07b chicken's id 12
		// Int or mob id 8 Int is read as a Byte by the 1.8 client and crashes its entity tick).
		boolean adapt18 = targetVer != null && features.has(targetVer, ProtocolFeatures.MODERN_1_8_METADATA);
		boolean livingKind = entityKind == -1 || (entityKind >= 48 && entityKind <= 63)
				|| (entityKind >= 90 && entityKind <= 99) || entityKind == 120;
		boolean passiveKind = entityKind == 90 || entityKind == 91 || entityKind == 92 || entityKind == 93
				|| entityKind == 95 || entityKind == 96 || entityKind == 98 || entityKind == 120;
		// 1.7.x clients read metadata slot items with the legacy short-length gzip NBT field.
		boolean legacyGzipNbt = targetVer != null && PacketCodec.isModernVersion(targetVer)
				&& Nbt.usesLegacyGzipWire(targetVer.protocolNumber);
		ByteArrayOutputStream bytes = new ByteArrayOutputStream();
		try {
			DataOutputStream out = new DataOutputStream(bytes);
			if (entries != null) {
				for (Object o : entries) {
					if (!(o instanceof Object[]) || ((Object[]) o).length < 3) continue;
					Object[] entry = (Object[]) o;
					int type = ((Number) entry[0]).intValue();
					int id = ((Number) entry[1]).intValue();
					Object value = entry[2];
					if (adapt18) {
						if (entityKind == -1 && id == 17 && type == 0) continue; // 1.8 player id17 is Float absorption
						if (livingKind && id == 8 && type == 2 && value instanceof Number) {
							id = 7; // 1.8 potion color is id 7 Int; id 8 is the Byte ambient flag
						} else if (passiveKind && id == 12 && type == 2 && value instanceof Number) {
							type = 0; // 1.8 animal breeding age is id 12 Byte (-1 baby, 0 adult, 1 cooldown)
							int age = ((Number) value).intValue();
							value = Byte.valueOf((byte) Math.max(-1, Math.min(1, age)));
						} else if (entityKind == 95 && id == 18 && type == 2 && value instanceof Number) {
							type = 3; // 1.8 wolf id18 is Float health
							value = Float.valueOf(((Number) value).floatValue());
						} else if (entityKind == 58 && id == 16 && type == 0 && value instanceof Number) {
							type = 1; // 1.8 enderman id16 is Short carried block state
							value = Short.valueOf((short) (((Number) value).byteValue() & 0xFF));
						} else if ((entityKind == 40 || entityKind == 41) && id == 19 && type == 2
								&& value instanceof Number) {
							type = 3; // 1.8 boat/minecart id19 is Float damage
							value = Float.valueOf(((Number) value).floatValue());
						}
					}
					out.writeByte(((type & 7) << 5) | (id & 31));
					switch (type) {
					case 0:
						out.writeByte(((Number) value).byteValue());
						break;
					case 1:
						out.writeShort(((Number) value).shortValue());
						break;
					case 2:
						out.writeInt(((Number) value).intValue());
						break;
					case 3:
						out.writeFloat(((Number) value).floatValue());
						break;
					case 4: {
						byte[] s = String.valueOf(value).getBytes(StandardCharsets.UTF_8);
						writeVarIntOut(out, s.length);
						out.write(s);
						break;
					}
					case 5: {
						Object[] item = (Object[]) value;
						short itemId = ((Number) item[0]).shortValue();
						out.writeShort(itemId);
						if (itemId >= 0) {
							out.writeByte(((Number) item[1]).byteValue());
							out.writeShort(((Number) item[2]).shortValue());
							if (legacyGzipNbt) out.writeShort(-1); // empty NBT: 1.7 short length -1
							else out.writeByte(0); // empty NBT (TAG_End)
						}
						break;
					}
					case 6: {
						int[] vec = (int[]) value;
						out.writeInt(vec[0]);
						out.writeInt(vec[1]);
						out.writeInt(vec[2]);
						break;
					}
					case 7: {
						float[] rot = (float[]) value;
						out.writeFloat(rot[0]);
						out.writeFloat(rot[1]);
						out.writeFloat(rot[2]);
						break;
					}
					default:
						break;
					}
				}
			}
			out.writeByte(0x7F);
			out.flush();
		} catch (IOException e) {
			return new byte[] { 0x7F };
		}
		return bytes.toByteArray();
	}

	/** Escapes a plain string for embedding in a JSON string literal. */
	private static String escapeJson(String s) {
		if (s == null) return "";
		StringBuilder sb = new StringBuilder(s.length() + 8);
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			switch (c) {
			case '"': sb.append("\\\""); break;
			case '\\': sb.append("\\\\"); break;
			case '\b': sb.append("\\b"); break;
			case '\f': sb.append("\\f"); break;
			case '\n': sb.append("\\n"); break;
			case '\r': sb.append("\\r"); break;
			case '\t': sb.append("\\t"); break;
			default:
				if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
				else sb.append(c);
			}
		}
		return sb.toString();
	}

	/** Wraps legacy plain chat text / kick reason into a 1.8 JSON text component. */
	private static String legacyTextToJson(String text) {
		return "{\"text\":\"" + escapeJson(text) + "\"}";
	}

	/**
	 * Converts a beta legacy server-list ping response ({@code motd§online§max} in a disconnect
	 * packet) into a modern STATUS response JSON packet for the client.
	 */
	public ParsedPacket bridgeLegacyStatusToModern(ParsedPacket source, Versions legacyServerVer, Versions clientVer) {
		if (source == null || source.packet == null || clientVer == null || !PacketCodec.isModernVersion(clientVer)) return null;
		Packet response = clientVer.getPacket(PacketType.serverStatus, PacketSession.STATUS, Packet.CLIENTBOUND);
		if (response == null) return null;
		String raw = fieldString(source, "reason", "message");
		if (raw == null) raw = "";
		String motd = raw;
		int online = 0;
		int max = 0;
		int sep1 = raw.indexOf('\u00a7');
		if (sep1 >= 0) {
			motd = raw.substring(0, sep1);
			int sep2 = raw.indexOf('\u00a7', sep1 + 1);
			String a = sep2 >= 0 ? raw.substring(sep1 + 1, sep2) : raw.substring(sep1 + 1);
			String b = sep2 >= 0 ? raw.substring(sep2 + 1) : "";
			try { online = Integer.parseInt(a.trim()); } catch (NumberFormatException ignored) {}
			try { max = Integer.parseInt(b.trim()); } catch (NumberFormatException ignored) {}
		}
		String versionName = legacyServerVer != null && legacyServerVer.version != null ? legacyServerVer.version : "legacy";
		String json = "{\"description\":" + legacyTextToJson(motd)
				+ ",\"players\":{\"max\":" + max + ",\"online\":" + online + "}"
				+ ",\"version\":{\"name\":\"" + escapeJson(versionName) + "\",\"protocol\":" + clientVer.protocolNumber + "}}";
		ParsedPacket out = new ParsedPacket();
		out.packet = response;
		out.values.add(json);
		return out;
	}

	/** True for the 1.8 single-chunk packet shape [chunkX, chunkZ, full, short sections, byte[] data]. */
	private static boolean is18ChunkTarget(Packet packet) {
		if (packet == null || packet.argsDesc == null) return false;
		int si = packet.argsDesc.indexOf("sections");
		int di = packet.argsDesc.indexOf("data");
		if (si < 0 || di < 0 || si >= packet.args.size() || di >= packet.args.size()) return false;
		return packet.args.get(si) == Short.TYPE && packet.args.get(di) == byte[].class;
	}

	private static int nibble(byte[] data, int offset, int index) {
		int b = data[offset + (index >> 1)] & 0xFF;
		return (index & 1) == 0 ? (b & 0xF) : ((b >> 4) & 0xF);
	}

	private static void putNibble(byte[] data, int offset, int index, int value) {
		int p = offset + (index >> 1);
		int cur = data[p] & 0xFF;
		if ((index & 1) == 0) cur = (cur & 0xF0) | (value & 0xF);
		else cur = (cur & 0x0F) | ((value & 0xF) << 4);
		data[p] = (byte) cur;
	}

	/**
	 * Converts a beta/alpha full 16x128x16 MapChunk payload (zlib blocks + metadata/light nibble
	 * arrays, x/z/y ordering) into a 1.8 full chunk payload (per-section little-endian 16-bit block
	 * states + block light + optional sky light, then 256 biome bytes). Block ids/metadata are
	 * copied as-is; no registry remapping.
	 */
	private static byte[] convertLegacyFullChunkToModern(byte[] compressed, boolean includeSkyLight) {
		if (compressed == null || compressed.length == 0) return null;
		final int blockCount = 16 * 128 * 16; // 32768
		final int half = blockCount / 2;
		final int rawLen = blockCount * 5 / 2; // 81920
		byte[] raw = new byte[rawLen];
		Inflater inflater = new Inflater();
		int total = 0;
		try {
			inflater.setInput(compressed);
			while (total < rawLen && !inflater.finished()) {
				int n = inflater.inflate(raw, total, rawLen - total);
				if (n == 0) {
					if (inflater.needsInput() || inflater.needsDictionary()) break;
				}
				total += n;
			}
		} catch (DataFormatException e) {
			return null;
		} finally {
			inflater.end();
		}
		if (total < rawLen) return null;
		final int metaOff = blockCount;
		final int blockLightOff = blockCount + half;
		final int skyLightOff = blockCount + 2 * half;
		final int sections = 8; // beta world height 128 = 8 sections of 16
		final int sectionSize = 8192 + 2048 + (includeSkyLight ? 2048 : 0);
		byte[] out = new byte[sections * sectionSize + 256];
		int outPos = 0;
		// 1.8 Chunk Data orders all block-state arrays first, then all block-light arrays,
		// then all sky-light arrays, then the biome array.
		for (int sy = 0; sy < sections; sy++) {
			int stateBase = outPos;
			for (int yl = 0; yl < 16; yl++) {
				int y = (sy << 4) | yl;
				for (int zl = 0; zl < 16; zl++) {
					int betaRow = (zl << 7) | y;
					int modernRow = (yl << 8) | (zl << 4);
					for (int xl = 0; xl < 16; xl++) {
						int betaIdx = (xl << 11) | betaRow;
						int id = raw[betaIdx] & 0xFF;
						int meta = nibble(raw, metaOff, betaIdx);
						int state = (id << 4) | meta;
						int p = stateBase + ((modernRow | xl) << 1);
						out[p] = (byte) (state & 0xFF);
						out[p + 1] = (byte) ((state >> 8) & 0xFF);
					}
				}
			}
			outPos += 8192;
		}
		for (int sy = 0; sy < sections; sy++) {
			int blockLightBase = outPos;
			for (int yl = 0; yl < 16; yl++) {
				int y = (sy << 4) | yl;
				for (int zl = 0; zl < 16; zl++) {
					int betaRow = (zl << 7) | y;
					int modernRow = (yl << 8) | (zl << 4);
					for (int xl = 0; xl < 16; xl++) {
						int betaIdx = (xl << 11) | betaRow;
						putNibble(out, blockLightBase, modernRow | xl, nibble(raw, blockLightOff, betaIdx));
					}
				}
			}
			outPos += 2048;
		}
		if (includeSkyLight) {
			for (int sy = 0; sy < sections; sy++) {
				int skyLightBase = outPos;
				for (int yl = 0; yl < 16; yl++) {
					int y = (sy << 4) | yl;
					for (int zl = 0; zl < 16; zl++) {
						int betaRow = (zl << 7) | y;
						int modernRow = (yl << 8) | (zl << 4);
						for (int xl = 0; xl < 16; xl++) {
							int betaIdx = (xl << 11) | betaRow;
							putNibble(out, skyLightBase, modernRow | xl, nibble(raw, skyLightOff, betaIdx));
						}
					}
				}
				outPos += 2048;
			}
		}
		for (int i = 0; i < 256; i++) out[outPos + i] = 1; // plains biome fallback (beta has no biome array)
		return out;
	}

	/**
	 * Converts a 1.3+ legacy per-section chunk payload (12w08a-1.6.x layout: section masks + zlib
	 * data with all lower block-ID arrays, then all metadata arrays, then all block-light arrays,
	 * then all sky-light arrays, then upper-ID arrays for high-mask sections, then 256 biome bytes
	 * on full chunks) into 1.8 chunk data: all 16-bit block-state arrays, all block-light arrays,
	 * all sky-light arrays, then biomes (full chunks only). Sections are indexed y,z,x in both.
	 */
	private static byte[] convertLegacySectionChunkToModern(byte[] compressed, int lowMask, int highMask,
			boolean full, boolean includeSkyLight) {
		if (compressed == null || compressed.length == 0) return null;
		int lc = Integer.bitCount(lowMask);
		int hc = Integer.bitCount(highMask & lowMask);
		int noSkyLen = lc * (4096 + 2048 + 2048) + hc * 2048;
		int skyLen = lc * (4096 + 2048 * 3) + hc * 2048;
		int maxLen = 16 * 12288 + 256;
		byte[] raw = new byte[maxLen];
		Inflater inflater = new Inflater();
		int total = 0;
		try {
			inflater.setInput(compressed);
			while (total < maxLen && !inflater.finished()) {
				int n = inflater.inflate(raw, total, maxLen - total);
				if (n == 0) {
					if (inflater.needsInput() || inflater.needsDictionary()) break;
				}
				total += n;
			}
		} catch (DataFormatException e) {
			return null;
		} finally {
			inflater.end();
		}
		if (total < noSkyLen) return null;
		boolean sourceHasSky = total >= skyLen;
		int baseLen = sourceHasSky ? skyLen : noSkyLen;
		int biomeOff = baseLen;
		boolean hasBiomes = full && total >= biomeOff + 256;

		int outLen = lc * (8192 + 2048 + (includeSkyLight ? 2048 : 0)) + (full ? 256 : 0);
		byte[] out = new byte[outLen];
		int idsOff = 0;
		int metaOff = idsOff + lc * 4096;
		int blockLightOff = metaOff + lc * 2048;
		int skyLightOff = blockLightOff + lc * 2048;
		int upperOff = skyLightOff + (sourceHasSky ? lc * 2048 : 0);
		int outPos = 0;

		int sectionIndex = 0;
		int upperIndex = 0;
		for (int section = 0; section < 16; section++) {
			if ((lowMask & (1 << section)) == 0) continue;
			int idsBase = idsOff + sectionIndex * 4096;
			int metaBase = metaOff + sectionIndex * 2048;
			boolean hasUpper = (highMask & (1 << section)) != 0;
			int upperBase = hasUpper ? upperOff + upperIndex * 2048 : -1;
			for (int k = 0; k < 4096; k++) {
				int lower = raw[idsBase + k] & 0xFF;
				int meta = nibble(raw, metaBase, k);
				int upper = hasUpper ? nibble(raw, upperBase, k) : 0;
				int state = (upper << 12) | (lower << 4) | meta;
				out[outPos + (k << 1)] = (byte) (state & 0xFF);
				out[outPos + (k << 1) + 1] = (byte) ((state >> 8) & 0xFF);
			}
			outPos += 8192;
			if (hasUpper) upperIndex++;
			sectionIndex++;
		}
		for (int i = 0; i < lc; i++) {
			System.arraycopy(raw, blockLightOff + i * 2048, out, outPos, 2048);
			outPos += 2048;
		}
		if (includeSkyLight) {
			for (int i = 0; i < lc; i++) {
				if (sourceHasSky) {
					System.arraycopy(raw, skyLightOff + i * 2048, out, outPos, 2048);
				}
				outPos += 2048;
			}
		}
		if (full) {
			if (hasBiomes) System.arraycopy(raw, biomeOff, out, outPos, 256);
			else for (int i = 0; i < 256; i++) out[outPos + i] = 1; // plains fallback
			outPos += 256;
		}
		return outPos == outLen ? out : null;
	}

	/** Resolves the target packet for a semantic type in a state/direction. */
	protected Packet findTarget(Versions targetVer, Packet sourcePacket, String state, String flow) {
		// 1.7+ calls the clientbound position+look packet "playerMove" (it has coordinates),
		// while legacy tables keep playerMove as the onGround-only flying packet and use
		// playerMovePositionAndAngles for position+look.
		if (Packet.CLIENTBOUND.equals(flow) && sourcePacket.packetType == PacketType.playerMove
				&& hasField(sourcePacket, "x") && !PacketCodec.isModernVersion(targetVer)) {
			Packet posLook = targetVer.getPacket(PacketType.playerMovePositionAndAngles, state, flow);
			if (posLook != null) return posLook;
		}
		if (Packet.CLIENTBOUND.equals(flow) && sourcePacket.packetType == PacketType.playerMovePositionAndAngles
				&& PacketCodec.isModernVersion(targetVer)) {
			Packet posLook = targetVer.getPacket(PacketType.playerMove, state, flow);
			if (posLook != null && hasField(posLook, "x")) return posLook;
		}
		Packet target = targetVer.getPacket(sourcePacket.packetType, state, flow);
		if (target == null && (flow == null || Packet.BOTH.equals(flow))) {
			target = targetVer.getPacket(sourcePacket.packetType, state, Packet.SERVERBOUND);
			if (target == null) target = targetVer.getPacket(sourcePacket.packetType, state, Packet.CLIENTBOUND);
		}
		return target;
	}

	// ------------------------------------------------------------------ source value collection

	private static void collectFlat(Packet packet, List<Object> values, Map<String, List<Object>> out) {
		int count = Math.max(packet.args.size(), packet.argsDesc.size());
		for (int i = 0; i < count; i++) {
			String name = i < packet.argsDesc.size() ? packet.argsDesc.get(i) : null;
			if (name == null || name.isEmpty()) name = "arg" + i;
			Object value = i < values.size() ? values.get(i) : null;
			addValue(out, name, value);
		}
	}

	private static void collectLayout(PacketLayout layout, List<Object> values, Map<String, List<Object>> out) {
		int[] cursor = new int[] { 0 };
		Map<String, Object> env = new HashMap<String, Object>();
		collectItems(layout.getItems(), values, cursor, env, out);
	}

	private static void collectItems(List<PacketLayout.Item> items, List<Object> values, int[] cursor,
			Map<String, Object> env, Map<String, List<Object>> out) {
		int synthetic = 0;
		for (PacketLayout.Item item : items) {
			if (item instanceof PacketLayout.Field) {
				PacketLayout.Field f = (PacketLayout.Field) item;
				Object value = cursor[0] < values.size() ? values.get(cursor[0]++) : defaultValue(f.type);
				String name = f.name != null ? f.name : "field" + (synthetic++);
				addValue(out, name, value);
				env.put(name, value);
			} else if (item instanceof PacketLayout.Repeat) {
				PacketLayout.Repeat r = (PacketLayout.Repeat) item;
				long n = PacketLayout.evalLongExpr(r.countExpr, env);
				for (long i = 0; i < n; i++) collectItems(r.body, values, cursor, env, out);
			} else if (item instanceof PacketLayout.Cond) {
				PacketLayout.Cond c = (PacketLayout.Cond) item;
				if (PacketLayout.evalBoolExpr(c.condition, env)) collectItems(c.thenItems, values, cursor, env, out);
				else collectItems(c.elseItems, values, cursor, env, out);
			} else if (item instanceof PacketLayout.Switch) {
				PacketLayout.Switch sw = (PacketLayout.Switch) item;
				PacketLayout.Case c = selectCase(sw, PacketLayout.evalExpr(sw.expr, env));
				if (c != null) collectItems(c.body, values, cursor, env, out);
			}
		}
	}

	private static void addValue(Map<String, List<Object>> map, String name, Object value) {
		List<Object> list = map.get(name);
		if (list == null) {
			list = new ArrayList<Object>();
			map.put(name, list);
		}
		list.add(value);
	}

	// ------------------------------------------------------------------ target value building

	private static void buildFlat(Packet packet, Map<String, List<Object>> fields, Map<String, Object> overrides,
			List<Object> out, Map<String, Integer> used) {
		for (int i = 0; i < packet.args.size(); i++) {
			String name = i < packet.argsDesc.size() ? packet.argsDesc.get(i) : null;
			if (name == null || name.isEmpty()) name = "arg" + i;
			Object raw = lookupValue(name, fields, overrides, used);
			Class<?> type = packet.args.get(i);
			out.add(raw == ABSENT ? defaultValue(type) : coerce(raw, type));
		}
	}

	private static void buildLayout(PacketLayout layout, Map<String, List<Object>> fields, Map<String, Object> overrides,
			List<Object> out, Map<String, Integer> used) {
		Map<String, Object> env = new HashMap<String, Object>();
		buildItems(layout.getItems(), fields, overrides, out, used, env);
	}

	private static void buildItems(List<PacketLayout.Item> items, Map<String, List<Object>> fields,
			Map<String, Object> overrides, List<Object> out, Map<String, Integer> used, Map<String, Object> env) {
		int synthetic = 0;
		for (PacketLayout.Item item : items) {
			if (item instanceof PacketLayout.Field) {
				PacketLayout.Field f = (PacketLayout.Field) item;
				String name = f.name != null ? f.name : "field" + (synthetic++);
				Object raw = lookupValue(name, fields, overrides, used);
				Object value;
				if (raw == ABSENT) {
					value = f.lengthExpr != null ? new byte[0] : defaultValue(f.type);
				} else if (f.lengthExpr != null) {
					int n = (int) PacketLayout.evalLongExpr(f.lengthExpr, env);
					value = toBytes(raw, n);
				} else {
					value = coerce(raw, f.type);
				}
				out.add(value);
				env.put(name, value);
			} else if (item instanceof PacketLayout.Repeat) {
				PacketLayout.Repeat r = (PacketLayout.Repeat) item;
				long n = PacketLayout.evalLongExpr(r.countExpr, env);
				for (long i = 0; i < n; i++) buildItems(r.body, fields, overrides, out, used, env);
			} else if (item instanceof PacketLayout.Cond) {
				PacketLayout.Cond c = (PacketLayout.Cond) item;
				if (PacketLayout.evalBoolExpr(c.condition, env)) buildItems(c.thenItems, fields, overrides, out, used, env);
				else buildItems(c.elseItems, fields, overrides, out, used, env);
			} else if (item instanceof PacketLayout.Switch) {
				PacketLayout.Switch sw = (PacketLayout.Switch) item;
				PacketLayout.Case c = selectCase(sw, PacketLayout.evalExpr(sw.expr, env));
				if (c != null) buildItems(c.body, fields, overrides, out, used, env);
			}
		}
	}

	private static final Object ABSENT = new Object();

	private static Object lookupValue(String name, Map<String, List<Object>> fields, Map<String, Object> overrides,
			Map<String, Integer> used) {
		if (overrides.containsKey(name)) return overrides.get(name);
		List<Object> list = fields.get(name);
		if (list == null) return ABSENT;
		int idx = used.containsKey(name) ? used.get(name) : 0;
		if (idx >= list.size()) return ABSENT;
		used.put(name, idx + 1);
		return list.get(idx);
	}

	private static PacketLayout.Case selectCase(PacketLayout.Switch sw, Object value) {
		PacketLayout.Case def = null;
		for (PacketLayout.Case c : sw.cases) {
			if (c.label == null) {
				def = c;
			} else if (value instanceof Number) {
				try {
					if (Long.parseLong(c.label.trim()) == ((Number) value).longValue()) return c;
				} catch (NumberFormatException ignored) {
				}
			} else if (value != null && c.label.equals(String.valueOf(value))) {
				return c;
			}
		}
		return def;
	}

	// ------------------------------------------------------------------ special conversions

	/**
	 * Hook for pure-wire structural conversions. Adds values to {@code overrides} under canonical
	 * target field names (these win over source values copied by name).
	 */
	protected void applySpecialConversions(ParsedPacket source, Versions sourceVer, Versions targetVer,
			Packet targetPacket, Map<String, List<Object>> fields, Map<String, Object> overrides, String flow) {
		// Modern 1.7+ "login" PLAY packet is Join Game, while the legacy "login" packet is the
		// login response (entity id, username, seed, game mode, dimension, difficulty, world
		// height, max players). Fill the legacy-only fields that Join Game does not carry.
		if (source.packet.packetType == PacketType.login && source.packet.isModern()
				&& targetPacket.packetType == PacketType.login && !targetPacket.isModern()) {
			Object id = firstValue(fields, "id");
			if (id != null && hasField(targetPacket, "protocolOrPlayerId")) overrides.put("protocolOrPlayerId", id);
			if (hasField(targetPacket, "username")) overrides.put("username", loginUsername == null ? "" : loginUsername);
			if (hasField(targetPacket, "seed")) overrides.put("seed", Long.valueOf(0L));
			if (hasField(targetPacket, "worldHeight")) overrides.put("worldHeight", Byte.valueOf((byte) -128));
		}

		// Target server handshake must announce the target protocol version.
		if (targetPacket.packetType == PacketType.handshake && targetPacket.isModern() && targetVer != null
				&& hasField(targetPacket, "version")) {
			overrides.put("version", targetVer.protocolNumber);
		}
		// Client -> server login carries the protocol version (classic byte, alpha/beta int, named
		// "protocol" or "protocolOrPlayerId" after canonicalization). The target server rejects the
		// client as outdated unless the field equals the target's own protocol number, so always
		// rewrite it in that direction - even when the source login has the same field (e.g.
		// a1.0.15 protocol 13 -> a1.0.5_01 protocol 10). Some beta versions reuse the field for the
		// player's entity id in the server -> client login response; never rewrite it there.
		if (targetPacket.packetType == PacketType.login && targetVer != null) {
			boolean serverbound = Packet.SERVERBOUND.equals(flow);
			if (!serverbound && !Packet.CLIENTBOUND.equals(flow)) {
				// Direction unknown (a legacy BOTH-role packet translated without an explicit flow):
				// treat it as serverbound only when the source carries the source protocol number.
				Object existing = firstValue(fields, "protocolOrPlayerId");
				if (existing == null) existing = firstValue(fields, "protocol");
				serverbound = existing == null || isProtocolNumber(existing, sourceVer);
			}
			if (serverbound) {
				if (hasField(targetPacket, "protocolOrPlayerId")) {
					overrides.put("protocolOrPlayerId", targetVer.protocolNumber);
				}
				if (hasField(targetPacket, "protocol")) {
					overrides.put("protocol", targetVer.protocolNumber);
				}
			}
		}

		// Legacy customPayload carries an explicit short data length before the raw bytes.
		// 1.8+ plugin messages omit that field, so a modern client's MC|Brand packet mapped
		// to a legacy target would write dataLength=0 while still emitting the payload bytes;
		// the legacy server then leaves those bytes unread and desyncs on the next packet
		// ("Bad packet id ..." -> disconnect.genericReason). Keep the short in sync with data.
		if (targetPacket.packetType == PacketType.customPayload && hasField(targetPacket, "dataLength")) {
			Object data = firstValue(fields, "data");
			if (data instanceof byte[]) {
				overrides.put("dataLength", Integer.valueOf(((byte[]) data).length));
			}
		}

		// Legacy plain-text chat / disconnect reasons must become 1.8 JSON text components, or
		// the modern client disconnects with a Gson MalformedJsonException.
		if (targetPacket.isModern() && !source.packet.isModern()) {
			if (targetPacket.packetType == PacketType.chatMessage && source.packet.packetType == PacketType.chatMessage
					&& hasField(targetPacket, "message")) {
				Object message = firstValue(fields, "message");
				if (message instanceof String) overrides.put("message", legacyTextToJson((String) message));
			} else if (targetPacket.packetType == PacketType.disconnect && source.packet.packetType == PacketType.disconnect
					&& hasField(targetPacket, "reason")) {
				Object reason = firstValue(fields, "reason");
				if (reason instanceof String) overrides.put("reason", legacyTextToJson((String) reason));
			}
		}

		// Legacy metadata-bearing entity packets -> modern raw SyncedData metadata blob.
		if (targetPacket.isModern() && !source.packet.isModern() && hasField(targetPacket, "metadata")
				&& (targetPacket.packetType == PacketType.addMob || targetPacket.packetType == PacketType.addPlayer
						|| targetPacket.packetType == PacketType.entityData)) {
			Object rawData = firstValue(fields, "data");
			Object rawId = firstValue(fields, "id");
			int entId = rawId instanceof Number ? ((Number) rawId).intValue() : Integer.MIN_VALUE;
			int entityKind = 0;
			if (targetPacket.packetType == PacketType.addMob && firstValue(fields, "type") instanceof Number) {
				entityKind = ((Number) firstValue(fields, "type")).intValue();
				if (entId != Integer.MIN_VALUE) legacyEntityKinds.put(Integer.valueOf(entId), Integer.valueOf(entityKind));
			} else if (targetPacket.packetType == PacketType.addPlayer) {
				entityKind = -1; // player DataWatcher layout
				if (entId != Integer.MIN_VALUE) legacyEntityKinds.put(Integer.valueOf(entId), Integer.valueOf(-1));
			} else if (entId != Integer.MIN_VALUE) {
				Integer known = legacyEntityKinds.get(Integer.valueOf(entId));
				if (known != null) entityKind = known.intValue();
			}
			overrides.put("metadata", rawData instanceof Object[]
					? encodeModernMetadata((Object[]) rawData, entityKind, targetVer)
					: new byte[] { 0x7F });
			if (targetPacket.packetType == PacketType.addPlayer) {
				String name = fieldString(source, "name", "username");
				if (name == null) name = "";
				java.util.UUID uuid = java.util.UUID.nameUUIDFromBytes(
						("OfflinePlayer:" + name).getBytes(StandardCharsets.UTF_8));
				if (hasField(targetPacket, "uuidMost") && hasField(targetPacket, "uuidLeast")) {
					overrides.put("uuidMost", Long.valueOf(uuid.getMostSignificantBits()));
					overrides.put("uuidLeast", Long.valueOf(uuid.getLeastSignificantBits()));
				} else if (hasField(targetPacket, "uuid")) {
					overrides.put("uuid", uuid.toString());
				}
			}
		}

		// Legacy chunk -> 1.8 Chunk Data. Two legacy layouts exist:
		//  - beta/alpha MapChunk: full 16x128x16 raw column (zlib blocks + metadata/light nibbles)
		//  - 1.3+ per-section chunks (12w08a through 1.6.x): full flag + section masks + zlib data
		//    holding per-section block IDs/metadata/light/upper arrays (+ biomes on full chunks).
		// Both are converted to 1.8's 16-bit per-section block states + block/sky light + biomes.
		if (targetPacket.packetType == PacketType.worldChunk && targetPacket.isModern() && !source.packet.isModern()
				&& is18ChunkTarget(targetPacket)) {
			Object raw = firstValue(fields, "data");
			if (raw instanceof byte[] && fields.containsKey("sectionsWithData") && fields.containsKey("full")) {
				Object fullVal = firstValue(fields, "full");
				boolean full = fullVal instanceof Boolean ? ((Boolean) fullVal).booleanValue()
						: fullVal instanceof Number && ((Number) fullVal).intValue() != 0;
				Object lowVal = firstValue(fields, "sectionsWithData");
				Object highVal = firstValue(fields, "sectionsWithBlockIdsUpper");
				int lowMask = lowVal instanceof Number ? ((Number) lowVal).intValue() & 0xFFFF : 0;
				int highMask = highVal instanceof Number ? ((Number) highVal).intValue() & 0xFFFF : 0;
				byte[] converted = convertLegacySectionChunkToModern((byte[]) raw, lowMask, highMask, full,
						targetHasSkyLight);
				if (converted != null) {
					overrides.put("full", Byte.valueOf((byte) (full ? 1 : 0)));
					overrides.put("sections", Short.valueOf((short) lowMask));
					overrides.put("data", converted);
				}
			} else if (raw instanceof byte[]) {
				byte[] converted = convertLegacyFullChunkToModern((byte[]) raw, targetHasSkyLight);
				if (converted != null) {
					overrides.put("full", Byte.valueOf((byte) 1));
					overrides.put("sections", Short.valueOf((short) 0x00FF));
					overrides.put("data", converted);
				}
			}
		}
		if (targetPacket.packetType == PacketType.playerRespawn) {
			Object dim = firstValue(fields, "dimension");
			if (dim instanceof Number) targetHasSkyLight = ((Number) dim).intValue() != -1 && ((Number) dim).intValue() != 1;
		}

		// Block-id compatibility remapping applies only when direct translation is OFF (full
		// translation mode). Direct mode leaves registry ids untouched and only reshapes wire
		// formats.
		if (!directTranslation && Packet.CLIENTBOUND.equals(flow) && targetVer != null) {
			if (targetPacket.packetType == PacketType.worldChunk && hasField(targetPacket, "compressedSize")
					&& hasField(targetPacket, "data")) {
				Object data = firstValue(fields, "data");
				Object sizeX = firstValue(fields, "sizeX");
				Object sizeY = firstValue(fields, "sizeY");
				Object sizeZ = firstValue(fields, "sizeZ");
				if (data instanceof byte[] && sizeX instanceof Number && sizeY instanceof Number && sizeZ instanceof Number) {
					byte[] original = (byte[]) data;
					byte[] remapped = BlockRemapper.remapChunkData(original, ((Number) sizeX).intValue(),
							((Number) sizeY).intValue(), ((Number) sizeZ).intValue(), targetVer);
					if (remapped != original) {
						overrides.put("data", remapped);
						overrides.put("compressedSize", remapped.length);
					}
				}
			}
		}

		// Packed block position <-> x/y/z.
		Object pos = firstValue(fields, "pos");
		Object x = firstValue(fields, "x");
		Object y = firstValue(fields, "y");
		Object z = firstValue(fields, "z");
		boolean targetPos = hasField(targetPacket, "pos");
		boolean targetXYZ = hasField(targetPacket, "x") && hasField(targetPacket, "y") && hasField(targetPacket, "z");
		if (targetPos && pos == null && x != null && y != null && z != null) {
			overrides.put("pos", packPosition(x, y, z));
		}
		if (targetXYZ && pos != null && (x == null || y == null || z == null)) {
			long packed = asLong(pos);
			// 1.8 BlockPos.toLong(): x in the top 26 bits, y in the next 12 bits, z in the low 26.
			overrides.put("x", (int) (packed >> 38));
			overrides.put("y", (int) ((packed >> 26) & 0xFFFL));
			overrides.put("z", (int) ((packed << 38) >> 38));
		}

		// playerUse / place: alpha versions send the held id first as "blockId"
		// ([blockId, x, y, z, face]); beta+ versions send coordinates first and the held id as
		// "itemId" ([x, y, z, face, itemId, count, damage]). Map the held id across the name change
		// so the target server does not receive id 0 (which is not a valid item/block).
		if (targetPacket.packetType == PacketType.playerUse) {
			if (hasField(targetPacket, "blockId")) {
				Object heldId = firstValue(fields, "blockId");
				if (heldId == null) heldId = firstValue(fields, "itemId");
				if (heldId != null) overrides.put("blockId", heldId);
			}
			if (hasField(targetPacket, "itemId")) {
				Object heldId = firstValue(fields, "itemId");
				if (heldId == null) heldId = firstValue(fields, "blockId");
				if (heldId != null) overrides.put("itemId", heldId);
			}
		}

		// 1.7+ clientbound playerMove is Player Position And Look with feet Y, while legacy
		// servers send position+look with the eye/feet pair in a surprising order: the wire
		// "minY" field carries the eye Y (feet + 1.62) and the wire "y" field carries feet Y
		// (legacy clients apply packet.minY as their eye position and derive feet from it).
		// The legacy client/server reply pair is flipped again: normal client movement sends
		// minY = feet, y = eye. Translate teleports with the client-visible eye in minY.
		if (source.packet.packetType == PacketType.playerMove && source.packet.isModern()
				&& Packet.CLIENTBOUND.equals(flow) && targetPacket.packetType == PacketType.playerMovePositionAndAngles) {
			Object sy = firstValue(fields, "y");
			if (sy instanceof Number) {
				double feetY = ((Number) sy).doubleValue();
				if (hasField(targetPacket, "minY")) overrides.put("minY", Double.valueOf(feetY + 1.62D));
				if (hasField(targetPacket, "y")) overrides.put("y", Double.valueOf(feetY));
			}
		} else if (source.packet.packetType == PacketType.playerMovePositionAndAngles && !source.packet.isModern()
				&& Packet.CLIENTBOUND.equals(flow) && targetPacket.packetType == PacketType.playerMove) {
			// Legacy server teleport: wire y (third double) is the feet coordinate; fall back to
			// subtracting the player eye height from wire minY when only that pair is present.
			Object sy = firstValue(fields, "y");
			Object sm = firstValue(fields, "minY");
			double feet = sy instanceof Number ? ((Number) sy).doubleValue()
					: sm instanceof Number ? ((Number) sm).doubleValue() - 1.62D : Double.NaN;
			if (!Double.isNaN(feet) && hasField(targetPacket, "y")) {
				overrides.put("y", Double.valueOf(feet));
			}
		}

		// Modern serverbound position packets carry feet Y as minY; legacy tables also send a
		// separate stance/eye-height "y", and beta servers reject a stance difference outside
		// 0.1..1.65 blocks (Illegal stance). Synthesize stance = feet + 1.62.
		if (source.packet.isModern() && Packet.SERVERBOUND.equals(flow) && !targetPacket.isModern()
				&& (targetPacket.packetType == PacketType.playerMovePosition
						|| targetPacket.packetType == PacketType.playerMovePositionAndAngles)) {
			Object feet = firstValue(fields, "minY");
			if (!(feet instanceof Number)) feet = firstValue(fields, "y");
			if (feet instanceof Number && hasField(targetPacket, "y")) {
				overrides.put("y", Double.valueOf(((Number) feet).doubleValue() + 1.62D));
			}
		}

		// ItemStack <-> legacy split itemId/count/damage fields.
		Object sourceStack = firstValue(fields, "item");
		if (sourceStack == null) sourceStack = firstValue(fields, "itemInHand");
		if (sourceStack instanceof ItemStackData) {
			ItemStackData stack = (ItemStackData) sourceStack;
			if (hasField(targetPacket, "itemId")) {
				boolean keep = !stack.isEmpty() && legacyItemSupported(targetVer, stack.id);
				overrides.put("itemId", Integer.valueOf(keep ? stack.id : -1));
				if (hasField(targetPacket, "count")) {
					overrides.put("count", Integer.valueOf(keep ? stack.amount : 0));
				}
				if (hasField(targetPacket, "damage")) {
					overrides.put("damage", Integer.valueOf(keep ? stack.damage : 0));
				}
			}
		} else if ((hasField(targetPacket, "item") || hasField(targetPacket, "itemInHand"))
				&& !(sourceStack instanceof ItemStackData)) {
			Object legacyId = firstValue(fields, "itemId");
			if (legacyId instanceof Number) {
				int id = ((Number) legacyId).intValue();
				Object countVal = firstValue(fields, "count");
				Object damageVal = firstValue(fields, "damage");
				int amount = countVal instanceof Number ? ((Number) countVal).intValue() : 1;
				int damage = damageVal instanceof Number ? ((Number) damageVal).intValue() : 0;
				ItemStackData stack = id < 0 ? ItemStackData.EMPTY : new ItemStackData(id, amount, damage, null);
				if (hasField(targetPacket, "item")) overrides.put("item", stack);
				if (hasField(targetPacket, "itemInHand")) overrides.put("itemInHand", stack);
			}
		}

		// inventoryMenuContent: modern repeats ItemStack entries; legacy carries parallel arrays.
		if (targetPacket.packetType == PacketType.inventoryMenuContent && hasField(targetPacket, "itemIds")) {
			List<Object> items = fields.get("item");
			if (items == null) items = fields.get("itemInHand"); // not typical, keep empty-slot shape
			if (items != null) {
				int n = items.size();
				short[] itemIds = new short[n];
				byte[] amounts = new byte[n];
				short[] damages = new short[n];
				for (int i = 0; i < n; i++) {
					Object o = items.get(i);
					ItemStackData stack = o instanceof ItemStackData ? (ItemStackData) o : null;
					if (stack == null || stack.isEmpty() || !legacyItemSupported(targetVer, stack.id)) {
						itemIds[i] = -1;
					} else {
						itemIds[i] = (short) stack.id;
						amounts[i] = (byte) stack.amount;
						damages[i] = (short) stack.damage;
					}
				}
				overrides.put("itemIds", itemIds);
				overrides.put("amounts", amounts);
				overrides.put("damages", damages);
			}
		}

		// blocksUpdate for 1.5.x/1.7.x targets: wire form is [int chunkX, int chunkZ,
		// short count, int updatesLength, byte[] updates] where each update entry is two
		// shorts: [packed x/z/y position, (blockId << 4) | metadata]. Modern (1.8+) sources
		// carry repeated [short packedPosition, VarInt blockState] pairs; beta/older sources
		// carry parallel positions/blockIds/metadata arrays.
		if (targetPacket.packetType == PacketType.blocksUpdate && hasField(targetPacket, "updates")
				&& !fields.containsKey("updates")) {
			List<Object> packedPos = fields.get("packedPosition");
			List<Object> packedStates = fields.get("blockState");
			List<Object> positions = fields.get("positions");
			List<Object> blockIds = fields.get("blockIds");
			List<Object> metas = fields.get("metadata");
			ByteBuffer ub = null;
			int n = 0;
			if (packedPos != null && packedStates != null) {
				n = Math.min(packedPos.size(), packedStates.size());
				ub = ByteBuffer.allocate(n * 4).order(java.nio.ByteOrder.BIG_ENDIAN);
				for (int i = 0; i < n; i++) {
					ub.putShort(((Number) packedPos.get(i)).shortValue());
					ub.putShort((short) (((Number) packedStates.get(i)).intValue() & 0xFFFF));
				}
			} else if (positions != null && !positions.isEmpty() && blockIds != null && !blockIds.isEmpty()) {
				Object firstPos = positions.get(0);
				Object firstIds = blockIds.get(0);
				Object firstMeta = metas != null && !metas.isEmpty() ? metas.get(0) : null;
				if (firstPos instanceof short[] && firstIds instanceof byte[]) {
					// pre-1.3 (beta) layout: whole parallel arrays arrive as single values
					short[] ps = (short[]) firstPos;
					byte[] ids = (byte[]) firstIds;
					byte[] ms = firstMeta instanceof byte[] ? (byte[]) firstMeta : new byte[0];
					n = Math.min(ps.length, ids.length);
					ub = ByteBuffer.allocate(n * 4).order(java.nio.ByteOrder.BIG_ENDIAN);
					for (int i = 0; i < n; i++) {
						ub.putShort(ps[i]);
						ub.putShort((short) (((ids[i] & 0xFF) << 4) | (i < ms.length ? ms[i] & 0xF : 0)));
					}
				} else {
					n = Math.min(positions.size(), blockIds.size());
					ub = ByteBuffer.allocate(n * 4).order(java.nio.ByteOrder.BIG_ENDIAN);
					for (int i = 0; i < n; i++) {
						short updatePos = ((Number) positions.get(i)).shortValue();
						int id = ((Number) blockIds.get(i)).intValue() & 0xFF;
						int meta = metas != null && i < metas.size() && metas.get(i) instanceof Number
								? ((Number) metas.get(i)).intValue() & 0xF : 0;
						ub.putShort(updatePos);
						ub.putShort((short) ((id << 4) | meta));
					}
				}
			}
			if (ub != null) {
				byte[] updates = ub.array();
				overrides.put("updates", updates);
				if (hasField(targetPacket, "updatesLength")) overrides.put("updatesLength", Integer.valueOf(updates.length));
				if (hasField(targetPacket, "blockChangeCount")) overrides.put("blockChangeCount", Integer.valueOf(n));
			}
		}
		// blocksUpdate: modern repeats [short packedPosition, VarInt blockState] pairs, while
		// legacy targets carry parallel short[] positions + byte[] blockIds + byte[] metadata.
		if (targetPacket.packetType == PacketType.blocksUpdate && hasField(targetPacket, "positions")
				&& hasField(targetPacket, "blockIds") && hasField(targetPacket, "metadata")) {
			List<Object> positions = fields.get("packedPosition");
			List<Object> states = fields.get("blockState");
			if (positions != null && states != null && !positions.isEmpty()) {
				int n = Math.min(positions.size(), states.size());
				short[] blockPos = new short[n];
				byte[] ids = new byte[n];
				byte[] meta = new byte[n];
				for (int i = 0; i < n; i++) {
					blockPos[i] = ((Number) positions.get(i)).shortValue();
					int state = ((Number) states.get(i)).intValue();
					ids[i] = (byte) ((state >> 4) & 0xFF);
					meta[i] = (byte) (state & 0xF);
				}
				overrides.put("positions", blockPos);
				overrides.put("blockIds", ids);
				overrides.put("metadata", meta);
				if (hasField(targetPacket, "blockChangeCount")) overrides.put("blockChangeCount", Integer.valueOf(n));
			}
		}
		// Full-translation mode: remap the (possibly just-built) legacy blockIds array.
		if (!directTranslation && Packet.CLIENTBOUND.equals(flow) && targetVer != null
				&& targetPacket.packetType == PacketType.blocksUpdate && hasField(targetPacket, "blockIds")) {
			Object rawIds = overrides.containsKey("blockIds") ? overrides.get("blockIds") : firstValue(fields, "blockIds");
			if (rawIds instanceof byte[]) {
				byte[] remapped = BlockRemapper.remapBlockIds((byte[]) rawIds, targetVer);
				if (remapped != rawIds) overrides.put("blockIds", remapped);
			}
		}

		// blockUpdate: legacy blockId + metadata <-> modern blockState.
		if (targetPacket.packetType == PacketType.blockUpdate) {
			Object blockState = firstValue(fields, "blockState");
			Object blockId = firstValue(fields, "blockId");
			Object metadata = firstValue(fields, "metadata");
			if (hasField(targetPacket, "blockState") && blockState == null && blockId != null) {
				int id = blockId instanceof Number ? ((Number) blockId).intValue() : 0;
				int meta = metadata instanceof Number ? ((Number) metadata).intValue() : 0;
				overrides.put("blockState", ((id & 0xFF) << 4) | (meta & 0xF));
			}
			if (hasField(targetPacket, "blockId") && blockId == null && blockState != null) {
				int state = blockState instanceof Number ? ((Number) blockState).intValue() : 0;
				overrides.put("blockId", (state >> 4) & 0xFF);
				if (metadata == null) overrides.put("metadata", state & 0xF);
			}
			// Full-translation mode remaps unsupported block ids for pre-1.2.0 targets; direct mode
			// leaves them untouched so the client sees the server's actual block.
			if (!directTranslation && hasField(targetPacket, "blockId") && targetVer != null) {
				Object rawBlockId = overrides.containsKey("blockId") ? overrides.get("blockId") : blockId;
				if (rawBlockId instanceof Number) {
					int id = ((Number) rawBlockId).intValue() & 0xFF;
					int mapped = BlockRemapper.remapId(id, targetVer);
					if (mapped != id) overrides.put("blockId", mapped);
				}
			}
		}
	}

	private static Object firstValue(Map<String, List<Object>> fields, String name) {
		List<Object> list = fields.get(name);
		return list == null || list.isEmpty() ? null : list.get(0);
	}

	private static boolean isProtocolNumber(Object value, Versions sourceVer) {
		if (!(value instanceof Number) || sourceVer == null) return false;
		int actual = ((Number) value).intValue();
		return actual == sourceVer.protocolNumber || (actual & 0xFF) == (sourceVer.protocolNumber & 0xFF);
	}

	private static long packPosition(Object x, Object y, Object z) {
		long px = asLong(x) & 0x3FFFFFFL;
		long py = asLong(y) & 0xFFFL;
		long pz = asLong(z) & 0x3FFFFFFL;
		return (px << 38) | (py << 26) | pz;
	}

	private static long asLong(Object value) {
		return value instanceof Number ? ((Number) value).longValue() : 0L;
	}

	/** True when the target packet declares a canonical field with this name (flat or structured). */
	protected static boolean hasField(Packet packet, String name) {
		if (packet == null) return false;
		if (packet.argsDesc != null && packet.argsDesc.contains(name)) return true;
		return packet.layout != null && layoutHasField(packet.layout.getItems(), name);
	}

	private static boolean layoutHasField(List<PacketLayout.Item> items, String name) {
		for (PacketLayout.Item item : items) {
			if (item instanceof PacketLayout.Field) {
				if (name.equals(((PacketLayout.Field) item).name)) return true;
			} else if (item instanceof PacketLayout.Repeat) {
				if (layoutHasField(((PacketLayout.Repeat) item).body, name)) return true;
			} else if (item instanceof PacketLayout.Cond) {
				PacketLayout.Cond c = (PacketLayout.Cond) item;
				if (layoutHasField(c.thenItems, name) || layoutHasField(c.elseItems, name)) return true;
			} else if (item instanceof PacketLayout.Switch) {
				for (PacketLayout.Case c : ((PacketLayout.Switch) item).cases) {
					if (layoutHasField(c.body, name)) return true;
				}
			}
		}
		return false;
	}

	// ------------------------------------------------------------------ type coercion / defaults

	private static Object defaultValue(Class<?> type) {
		if (type == Byte.TYPE) return Byte.valueOf((byte) 0);
		if (type == Short.TYPE) return Short.valueOf((short) 0);
		if (type == Integer.TYPE || type == DefinedPacket.VarInt.class) return Integer.valueOf(0);
		if (type == Long.TYPE || type == DefinedPacket.VarLong.class) return Long.valueOf(0L);
		if (type == Float.TYPE) return Float.valueOf(0.0f);
		if (type == Double.TYPE) return Double.valueOf(0.0);
		if (type == Boolean.TYPE) return Boolean.FALSE;
		if (type == Character.TYPE) return Character.valueOf((char) 0);
		if (type == String.class) return "";
		// Missing byte[] fields default to null so optional NBT tails are written as the "no tag"
		// marker (short -1) by the item-stack writers. Generic byte[] writers treat null as empty.
		if (type == byte[].class) return null;
		if (type == DefinedPacket.Bytes.class) return new byte[0];
		if (type == short[].class) return new short[0];
		if (type == int[].class) return new int[0];
		if (type == long[].class) return new long[0];
		if (type == ItemStackData.class || type == DefinedPacket.ItemStack.class) return ItemStackData.EMPTY;
		return null;
	}

	/** Coerces a source value to the wrapper/type the target packet writer expects. */
	private static Object coerce(Object raw, Class<?> type) {
		if (raw == null) {
			// A present-but-null optional field (notably a null NBT byte[] on legacy item stacks)
			// must stay null so writers can emit the "no tag" marker (-1) instead of empty NBT.
			if (type == byte[].class || type == DefinedPacket.Bytes.class
					|| type == Nbt.class || type == DefinedPacket.NBT.class) {
				return null;
			}
			return defaultValue(type);
		}
		if (type == Byte.TYPE) return Byte.valueOf(raw instanceof Number ? ((Number) raw).byteValue() : raw instanceof Boolean ? (byte) (((Boolean) raw).booleanValue() ? 1 : 0) : 0);
		if (type == Short.TYPE) return Short.valueOf(raw instanceof Number ? ((Number) raw).shortValue() : raw instanceof Boolean ? (short) (((Boolean) raw).booleanValue() ? 1 : 0) : 0);
		if (type == Integer.TYPE) return Integer.valueOf(raw instanceof Number ? ((Number) raw).intValue() : raw instanceof Boolean ? (((Boolean) raw).booleanValue() ? 1 : 0) : 0);
		if (type == Long.TYPE) return Long.valueOf(raw instanceof Number ? ((Number) raw).longValue() : raw instanceof Boolean ? (((Boolean) raw).booleanValue() ? 1L : 0L) : 0L);
		if (type == Float.TYPE) return Float.valueOf(raw instanceof Number ? ((Number) raw).floatValue() : 0f);
		if (type == Double.TYPE) return Double.valueOf(raw instanceof Number ? ((Number) raw).doubleValue() : 0.0);
		if (type == Boolean.TYPE) {
			if (raw instanceof Boolean) return raw;
			if (raw instanceof Number) return Boolean.valueOf(((Number) raw).byteValue() != 0);
			return Boolean.FALSE;
		}
		if (type == Character.TYPE) {
			if (raw instanceof Character) return raw;
			if (raw instanceof Number) return Character.valueOf((char) ((Number) raw).intValue());
			return Character.valueOf((char) 0);
		}
		if (type == DefinedPacket.VarInt.class) return Integer.valueOf(raw instanceof Number ? ((Number) raw).intValue() : 0);
		if (type == DefinedPacket.VarLong.class) return Long.valueOf(raw instanceof Number ? ((Number) raw).longValue() : 0L);
		if (type == String.class) return raw instanceof String ? raw : String.valueOf(raw);
		if (type == byte[].class) return raw instanceof byte[] ? raw : new byte[0];
		if (type == short[].class) return raw instanceof short[] ? raw : new short[0];
		if (type == int[].class) return raw instanceof int[] ? raw : new int[0];
		if (type == long[].class) return raw instanceof long[] ? raw : new long[0];
		if (type == Nbt.class || type == DefinedPacket.NBT.class) return raw instanceof Nbt ? raw : null;
		if (type == ItemStackData.class || type == DefinedPacket.ItemStack.class) {
			return raw instanceof ItemStackData ? raw : ItemStackData.EMPTY;
		}
		if (type == DefinedPacket.Bytes.class) return raw instanceof byte[] ? raw : new byte[0];
		return raw;
	}

	private static byte[] toBytes(Object raw, int expectedLength) {
		if (expectedLength < 0) expectedLength = 0;
		byte[] source = raw instanceof byte[] ? (byte[]) raw : new byte[0];
		if (source.length == expectedLength) return source;
		byte[] result = new byte[expectedLength];
		System.arraycopy(source, 0, result, 0, Math.min(source.length, expectedLength));
		return result;
	}
}
