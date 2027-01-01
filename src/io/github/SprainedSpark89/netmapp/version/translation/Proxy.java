package io.github.SprainedSpark89.netmapp.version.translation;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.Inflater;

import io.github.SprainedSpark89.netmapp.version.base.Block;
import io.github.SprainedSpark89.netmapp.version.base.ContentRegistry;
import io.github.SprainedSpark89.netmapp.version.base.DefinedPacket;
import io.github.SprainedSpark89.netmapp.version.base.Item;
import io.github.SprainedSpark89.netmapp.version.base.ItemStackData;
import io.github.SprainedSpark89.netmapp.version.base.Nbt;
import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketCodec;
import io.github.SprainedSpark89.netmapp.version.base.PacketInspector;
import io.github.SprainedSpark89.netmapp.version.base.PacketLayout;
import io.github.SprainedSpark89.netmapp.version.base.PacketQueue;
import io.github.SprainedSpark89.netmapp.version.base.PacketSession;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.ParsedPacket;
import io.github.SprainedSpark89.netmapp.version.base.ProtocolFeatures;
import io.github.SprainedSpark89.netmapp.version.base.Utils;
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
	/** Similarity-based block/item remapper used only in full translation mode. */
	private final ContentRemapper contentRemapper = new ContentRemapper();
	/** Outgoing packets queued through {@link #queueToClient}/{@link #queueToServer}. */
	private final PacketQueue packetQueue = new PacketQueue();
	/** Per-connection world/session state: offsets, limits, last player state and classic level buffer. */
	private final WorldSession worldSession = new WorldSession();
	/** Whether serverbound chat messages starting with {@code \} are handled locally as proxy commands. */
	private volatile boolean commandsEnabled = true;
	/** Synthetic teleport ids handed to modern clients (1.9+ require the client to echo one back). */
	private final AtomicInteger nextClientTeleportId = new AtomicInteger(1);

	// ---- reverse bridge state: infinite legacy server -> finite classic client ----
	/** Decoded source chunks (alpha/beta through modern layouts), keyed by source chunk coordinates. */
	private final Map<Long, LegacySourceChunk> classicSourceChunks = new ConcurrentHashMap<Long, LegacySourceChunk>();
	/** Sorted default state ids per modern source version, used to resolve flattened block states. */
	private final Map<Versions, ModernBlockIndex> modernBlockIndexes = new ConcurrentHashMap<Versions, ModernBlockIndex>();
	/** Source entity id -> classic signed-byte player id translation (0..127; -1 reserved for self). */
	private final Map<Integer, Integer> serverToClassicEntityIds = new ConcurrentHashMap<Integer, Integer>();
	private final Map<Integer, Integer> classicToServerEntityIds = new ConcurrentHashMap<Integer, Integer>();
	private final AtomicInteger nextClassicEntityId = new AtomicInteger(0);
	private final Object classicViewLock = new Object();
	private boolean classicViewBuilt;
	private int classicViewOriginX;
	private int classicViewOriginY;
	private int classicViewOriginZ;
	private int classicViewCenterChunkX;
	private int classicViewCenterChunkZ;
	private int classicViewWidth;
	private int classicViewHeight;
	private int classicViewDepth;
	private Versions classicViewSourceVer;
	private volatile Versions classicViewClientVer;
	private volatile String classicViewClientState;
	private final AtomicBoolean classicResendScheduled = new AtomicBoolean();
	/** R-key (respawn/self-position at spawn) hook: recenter the classic view when the client respawns. */
	private volatile boolean recenterOnRespawn;
	/** Enter/chat hook: recenter the classic view whenever the classic client sends a chat message. */
	private volatile boolean recenterOnChat;
	/** Classic Spawn Player (id -1) coordinates last sent, used to recognize the R-key respawn packet. */
	private boolean classicSpawnKnown;
	private int classicSpawnUnitsX;
	private int classicSpawnUnitsY;
	private int classicSpawnUnitsZ;
	private boolean classicAtSpawn;
	/** Cached decoded classic world for diagnostics/raycasting in the classic -> alpha+ direction. */
	private volatile ClassicWorld lastClassicWorld;
	private volatile Versions lastClassicWorldSourceVer;
	private volatile Versions lastClassicWorldTargetVer;
	private volatile int lastClassicWorldOffsetX;
	private volatile int lastClassicWorldOffsetY;
	private volatile int lastClassicWorldOffsetZ;
	/** Shared daemon scheduler used to debounce classic level resends while source chunks stream in. */
	private static final ScheduledExecutorService CLASSIC_RESEND_EXECUTOR = Executors.newSingleThreadScheduledExecutor(
			new ThreadFactory() {
				@Override
				public Thread newThread(Runnable r) {
					Thread t = new Thread(r, "NetMapp-classic-view");
					t.setDaemon(true);
					return t;
				}
			});
	/** Sky-light flag for chunks sent to a modern client, from the legacy server's current dimension. */
	private volatile boolean targetHasSkyLight = true;

	/** 26.2 configuration-sync payloads (enabled features, registry data, tags) from the bundled resource. */
	private static final Object CONFIG_26_2_LOCK = new Object();
	private static final Object CONFIG_26_4_1_LOCK = new Object();
	private static volatile int[] config262Kinds;
	private static volatile byte[][] config262Bodies;
	private static volatile int[] config2641Kinds;
	private static volatile byte[][] config2641Bodies;
	/** 26.2 block-state/biome ids matching the bundled vanilla registry data. */
	private static final int CONFIG_26_2_PLAINS_BIOME_ID = 40;
	private static final int CONFIG_26_2_OVERWORLD_DIMENSION_TYPE_ID = 0;
	/** minecraft:player entity type registry id in the bundled 26.2 configuration. */
	private static final int CONFIG_26_2_PLAYER_ENTITY_TYPE_ID = 156;
	/** Registry ids in the bundled 26.4.1 configuration (26.4.1 added biomes before plains). */
	private static final int CONFIG_26_4_1_PLAINS_BIOME_ID = 42;
	private static final int CONFIG_26_4_1_PLAYER_ENTITY_TYPE_ID = 161;

	private static int configPlainsBiomeId(Versions targetVer) {
		return targetVer != null && targetVer.protocolNumber >= 779 ? CONFIG_26_4_1_PLAINS_BIOME_ID
				: CONFIG_26_2_PLAINS_BIOME_ID;
	}

	private static int configPlayerEntityTypeId(Versions targetVer) {
		return targetVer != null && targetVer.protocolNumber >= 779 ? CONFIG_26_4_1_PLAYER_ENTITY_TYPE_ID
				: CONFIG_26_2_PLAYER_ENTITY_TYPE_ID;
	}
	/** Pending modern server teleport id awaiting an acceptTeleport from a pre-1.9 target client. */
	private Integer pendingModernTeleportId = null;
	/** Legacy clients use a float eye offset even when the wire coordinate is a double. */
	private static final double LEGACY_EYE_HEIGHT = 1.62F;

	/** Last known client game mode: 0 survival, 1 creative, 2 adventure, 3 spectator. */
	private volatile int localClientGameMode = 0;
	/** Selected hotbar slot tracked from selectSlot packets (0..8). */
	private volatile int clientHotbarSlot = 0;
	/** Hotbar item wire ids/damage tracked from give / creative-menu packets (for classic block placement). */
	private final int[] clientHotbarItemIds = new int[] { -1, -1, -1, -1, -1, -1, -1, -1, -1 };
	private final int[] clientHotbarItemDamage = new int[9];
	/** Classic block ids already warned about as not placeable on the target classic server version. */
	private final Set<Integer> warnedClassicPlacements = Collections.newSetFromMap(
			new ConcurrentHashMap<Integer, Boolean>());
	private final Set<Integer> warnedClassicGiveItems = Collections.newSetFromMap(
			new ConcurrentHashMap<Integer, Boolean>());

	/** Last legacy clientbound teleport target (used to synthesize the legacy ack for 1.9+ acceptTeleport). */
	private volatile double legacyTeleportX;
	private volatile double legacyTeleportFeetY;
	private volatile double legacyTeleportZ;
	private volatile float legacyTeleportYaw;
	private volatile float legacyTeleportPitch;
	/** True once the legacyTeleport* target has been recorded and may be echoed back on acceptTeleport. */
	private volatile boolean legacyTeleportKnown;
	/** Legacy entity id -> beta entity type (or -1 for a player), recorded while translating spawns. */
	private final Map<Integer, Integer> legacyEntityKinds = new ConcurrentHashMap<Integer, Integer>();
	/** Modern entity id -> whether the spawned entity is living (mobs/players; metadata slot shifts differ). */
	private final Map<Integer, Boolean> modernEntityLiving = new ConcurrentHashMap<Integer, Boolean>();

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

	/** Queue used to inject extra packets into the live proxy connection. */
	public PacketQueue getPacketQueue() {
		return packetQueue;
	}

	/** Queues a packet (already shaped for the target client session) to be sent to the client. */
	public void queueToClient(ParsedPacket packet) {
		packetQueue.queueToClient(packet);
	}

	/** Queues a packet (already shaped for the target server session) to be sent to the server. */
	public void queueToServer(ParsedPacket packet) {
		packetQueue.queueToServer(packet);
	}

	/** Drains all queued clientbound packets; called by the server-to-client proxy pump. */
	public List<ParsedPacket> drainQueuedForClient() {
		return packetQueue.drainToClient();
	}

	/** Drains all queued serverbound packets; called by the client-to-server proxy pump. */
	public List<ParsedPacket> drainQueuedForServer() {
		return packetQueue.drainToServer();
	}

	/** Auto-detects block/item remapping as part of full translation mode. */
	public ContentRemapper getContentRemapper() {
		return contentRemapper;
	}

	/** Per-connection world/session state (coordinate offsets, limits, last player state, classic level). */
	public WorldSession getWorldSession() {
		return worldSession;
	}

	/** True when client chat messages starting with {@code \} are handled locally as proxy commands. */
	public boolean isCommandsEnabled() {
		return commandsEnabled;
	}

	/** Last known client-side game mode (0 survival, 1 creative, 2 adventure, 3 spectator). */
	public int getLocalClientGameMode() {
		return localClientGameMode;
	}

	/** Currently selected client hotbar slot (0..8), tracked from selectSlot packets. */
	public int getClientHotbarSlot() {
		return clientHotbarSlot;
	}

	/** Enables or disables the local {@code \} proxy commands (default enabled). */
	public void setCommandsEnabled(boolean commandsEnabled) {
		this.commandsEnabled = commandsEnabled;
	}

	/** True when a classic client respawn (R key position echo) triggers an automatic recenter. */
	public boolean isRecenterOnRespawn() {
		return recenterOnRespawn;
	}

	public void setRecenterOnRespawn(boolean recenterOnRespawn) {
		this.recenterOnRespawn = recenterOnRespawn;
	}

	/** True when a classic client chat message (Enter) triggers an automatic recenter. */
	public boolean isRecenterOnChat() {
		return recenterOnChat;
	}

	public void setRecenterOnChat(boolean recenterOnChat) {
		this.recenterOnChat = recenterOnChat;
	}

	/**
	 * Applies listener/config defaults for limited-client view handling: radius, height, recenter
	 * mode (edge/page/center/off) and the R-key / chat recenter hooks.
	 */
	public void configureClassicView(int radius, int height, String recenterMode, boolean recenterOnRespawn,
			boolean recenterOnChat) {
		worldSession.setClassicViewRadius(radius);
		worldSession.setClassicViewHeight(height);
		WorldSession.ClassicRecenterMode mode = WorldSession.ClassicRecenterMode.parse(recenterMode);
		worldSession.setClassicRecenterMode(mode == null ? WorldSession.ClassicRecenterMode.EDGE : mode);
		this.recenterOnRespawn = recenterOnRespawn;
		this.recenterOnChat = recenterOnChat;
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

	// ------------------------------------------------------------------ automated content remapping

	private boolean hasBlockContent(Versions sourceVer, Versions targetVer) {
		if (directTranslation || sourceVer == null || targetVer == null) return false;
		ContentRemapper.BlockTable table = contentRemapper.blockTable(sourceVer, targetVer);
		return !table.sources.isEmpty() && !table.targets.isEmpty();
	}

	private boolean hasItemContent(Versions sourceVer, Versions targetVer) {
		if (directTranslation || sourceVer == null || targetVer == null) return false;
		ContentRemapper.ItemTable table = contentRemapper.itemTable(sourceVer, targetVer);
		return !table.sources.isEmpty() && !table.targets.isEmpty();
	}

	/** Remaps an embedded ItemStack id/damage in full mode using the per-version item lists. */
	private ItemStackData remapItemStack(ItemStackData stack, Versions sourceVer, Versions targetVer) {
		if (directTranslation || stack == null || stack.isEmpty() || sourceVer == null || targetVer == null) return stack;
		ContentRemapper.ItemTable table = contentRemapper.itemTable(sourceVer, targetVer);
		if (table.sources.isEmpty() || table.targets.isEmpty()) return stack;
		Item sourceItem = table.findSourceByWireId(stack.id, stack.damage);
		if (sourceItem == null) return stack;
		ContentRemapper.Match<Item> match = table.match(sourceItem);
		if (!match.isMapped()) return stack;
		long targetWire = ContentRemapper.itemWireId(match.target, targetVer);
		if (targetWire < 0L || targetWire > Integer.MAX_VALUE) return stack;
		int newId = (int) targetWire;
		int newDamage = newId == stack.id ? stack.damage : match.target.damage;
		if (newId == stack.id && newDamage == stack.damage) return stack;
		return new ItemStackData(newId, stack.amount, newDamage, stack.nbt);
	}

	/** Remaps a legacy split item id in full mode; returns the source id when no content data applies. */
	private int remapItemId(int sourceId, int sourceDamage, Versions sourceVer, Versions targetVer) {
		if (directTranslation || sourceVer == null || targetVer == null) return sourceId;
		ContentRemapper.ItemTable table = contentRemapper.itemTable(sourceVer, targetVer);
		if (table.sources.isEmpty() || table.targets.isEmpty()) return sourceId;
		Item sourceItem = table.findSourceByWireId(sourceId, sourceDamage);
		if (sourceItem == null) return sourceId;
		ContentRemapper.Match<Item> match = table.match(sourceItem);
		if (!match.isMapped()) return sourceId;
		long targetWire = ContentRemapper.itemWireId(match.target, targetVer);
		if (targetWire < 0L || targetWire > Integer.MAX_VALUE) return sourceId;
		return (int) targetWire;
	}

	private void remapItemStacksInFields(Map<String, List<Object>> fields, Versions sourceVer, Versions targetVer) {
		if (!hasItemContent(sourceVer, targetVer)) return;
		for (Map.Entry<String, List<Object>> entry : fields.entrySet()) {
			List<Object> values = entry.getValue();
			if (values == null || values.isEmpty()) continue;
			List<Object> mapped = null;
			for (int i = 0; i < values.size(); i++) {
				Object value = values.get(i);
				if (!(value instanceof ItemStackData)) continue;
				ItemStackData mappedStack = remapItemStack((ItemStackData) value, sourceVer, targetVer);
				if (mappedStack != value) {
					if (mapped == null) mapped = new ArrayList<Object>(values);
					mapped.set(i, mappedStack);
				}
			}
			if (mapped != null) entry.setValue(mapped);
		}
	}

	/** Looks up a source block by flattened state id (or legacy id+metadata) and returns its target block. */
	private Block remapBlockByWireId(long wireId, long damageValue, Versions sourceVer, Versions targetVer) {
		if (directTranslation || sourceVer == null || targetVer == null) return null;
		ContentRemapper.BlockTable table = contentRemapper.blockTable(sourceVer, targetVer);
		if (table.sources.isEmpty() || table.targets.isEmpty()) return null;
		Block source = table.findSourceByWireId(wireId, damageValue);
		if (source == null) return null;
		ContentRemapper.Match<Block> match = table.match(source);
		return match.isMapped() ? match.target : null;
	}

	/** Target wire value for a target block: flattened state id or packed legacy (id << 4) | metadata. */
	private static int targetBlockWireValue(Block target, Versions targetVer) {
		if (target == null) return -1;
		if (targetVer != null && targetVer.protocolNumber >= 346) {
			long wire = ContentRemapper.blockWireId(target, targetVer);
			return wire >= 0L && wire <= Integer.MAX_VALUE ? (int) wire : -1;
		}
		int meta = ContentRemapper.legacyMetadata(target);
		return (((int) target.blockId & 0xFF) << 4) | (meta & 0xF);
	}

	/** Target state/damage byte for a target block; for legacy targets returns the legacy block id. */
	private static int targetLegacyBlockId(Block target) {
		return target == null ? -1 : (int) (target.blockId & 0xFF);
	}

	private int remapSourceBlockState(int sourceState, Versions sourceVer, Versions targetVer) {
		if (directTranslation || sourceVer == null || targetVer == null) return sourceState;
		if (sourceVer.protocolNumber >= 346) {
			Block target = remapBlockByWireId(sourceState, 0L, sourceVer, targetVer);
			if (target == null) return sourceState;
			int mapped = targetBlockWireValue(target, targetVer);
			return mapped >= 0 ? mapped : sourceState;
		}
		// 1.8 block states are packed (blockId << 4) | metadata.
		int sourceId = (sourceState >> 4) & 0xFFF;
		int sourceMeta = sourceState & 0xF;
		Block target = remapBlockByWireId(sourceId, sourceMeta, sourceVer, targetVer);
		if (target == null) return sourceState;
		int mapped = targetBlockWireValue(target, targetVer);
		return mapped >= 0 ? mapped : sourceState;
	}

	/**
	 * Replaces the repeated blockState list of a blocksUpdate packet with directly remapped state
	 * values. Returns true when content data handled this packet (callers then skip legacy fallback
	 * remapping so mappings are never compounded).
	 */
	private boolean remapBlockStatesInFields(Map<String, List<Object>> fields, Versions sourceVer, Versions targetVer) {
		if (!hasBlockContent(sourceVer, targetVer)) return false;
		List<Object> states = fields.get("blockState");
		if (states == null || states.isEmpty()) return false;
		List<Object> mapped = new ArrayList<Object>(states.size());
		for (Object state : states) {
			if (state instanceof Number) {
				mapped.add(Integer.valueOf(remapSourceBlockState(((Number) state).intValue(), sourceVer, targetVer)));
			} else {
				mapped.add(state);
			}
		}
		fields.put("blockState", mapped);
		return true;
	}

	private static void appendDefaultLayoutValues(List<PacketLayout.Item> items, List<Object> out,
			Map<String, Object> env, String username, boolean[] usernameUsed) {
		for (PacketLayout.Item item : items) {
			if (item instanceof PacketLayout.Field) {
				PacketLayout.Field f = (PacketLayout.Field) item;
				Object value;
				if (f.lengthExpr != null) {
					long n = PacketLayout.evalLongExpr(f.lengthExpr, env);
					value = new byte[(int) Math.max(0L, n)];
				} else if (!usernameUsed[0] && f.type == String.class) {
					value = username == null ? "" : username;
					usernameUsed[0] = true;
				} else if (f.type == byte[].class && (f.name == null || !f.name.toLowerCase().contains("nbt"))) {
					value = new byte[0];
				} else {
					value = defaultValue(f.type);
				}
				out.add(value);
				env.put(f.name, value);
			} else if (item instanceof PacketLayout.Repeat) {
				PacketLayout.Repeat r = (PacketLayout.Repeat) item;
				long n = PacketLayout.evalLongExpr(r.countExpr, env);
				for (long i = 0; i < n; i++) {
					appendDefaultLayoutValues(r.body, out, env, username, usernameUsed);
				}
			} else if (item instanceof PacketLayout.Cond) {
				PacketLayout.Cond c = (PacketLayout.Cond) item;
				if (PacketLayout.evalBoolExpr(c.condition, env)) {
					appendDefaultLayoutValues(c.thenItems, out, env, username, usernameUsed);
				} else {
					appendDefaultLayoutValues(c.elseItems, out, env, username, usernameUsed);
				}
			} else if (item instanceof PacketLayout.Switch) {
				PacketLayout.Switch sw = (PacketLayout.Switch) item;
				PacketLayout.Case c = selectCase(sw, PacketLayout.evalExpr(sw.expr, env));
				if (c != null) appendDefaultLayoutValues(c.body, out, env, username, usernameUsed);
			}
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
		if (loginStart.layout != null) {
			appendDefaultLayoutValues(loginStart.layout.getItems(), ls.values, new HashMap<String, Object>(),
					username, new boolean[] { false });
		} else {
			java.util.UUID offlineUuid = java.util.UUID.nameUUIDFromBytes(
					("OfflinePlayer:" + username).getBytes(java.nio.charset.StandardCharsets.UTF_8));
			for (int i = 0; i < loginStart.args.size(); i++) {
				Class<?> type = loginStart.args.get(i);
				String name = i < loginStart.argsDesc.size() ? loginStart.argsDesc.get(i) : "";
				if (i == 0 || "username".equals(name) || "name".equals(name) || "playerName".equals(name)) {
					ls.values.add(coerce(username, type));
				} else if ("uuidMost".equals(name)) {
					ls.values.add(coerce(Long.valueOf(offlineUuid.getMostSignificantBits()), type));
				} else if ("uuidLeast".equals(name)) {
					ls.values.add(coerce(Long.valueOf(offlineUuid.getLeastSignificantBits()), type));
				} else {
					ls.values.add(defaultValue(type));
				}
			}
		}
		out.add(ls);
		return out;
	}

	/** Records the username from a modern Login Success so the legacy login reply can carry it. */
	public void recordModernLoginSuccess(ParsedPacket source) {
		String username = source == null ? null : fieldString(source, "username", "name");
		if (username == null && source != null && source.values != null && !source.values.isEmpty()
				&& source.values.get(0) instanceof byte[]) {
			// 26.x loginSuccess carries a raw GameProfile in its TODO slot: UUID(16) + name + properties.
			byte[] raw = (byte[]) source.values.get(0);
			if (raw.length > 16) {
				try {
					java.nio.ByteBuffer pb = java.nio.ByteBuffer.wrap(raw);
					pb.position(16);
					int len = Utils.readVarInt(pb);
					if (len > 0 && pb.remaining() >= len) {
						byte[] name = new byte[len];
						pb.get(name);
						username = new String(name, java.nio.charset.StandardCharsets.UTF_8);
					}
				} catch (RuntimeException ignored) {
				}
			}
		}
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
		boolean sourceClassic = source.packet.ownerVersion != null
				&& "classic".equals(source.packet.ownerVersion.networkType);
		// Classic servers have no game mode; legacy servers do not enforce survival, so put
		// clients that understand a game mode field into creative when possible.
		int gameMode = sourceClassic ? 1 : valueInt(source, 3, "Gamemode", "gameMode", "gamemode");
		this.localClientGameMode = gameMode & 3;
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
	 * state followed by the PLAY Join Game packet. For 1.20.2+ the CONFIGURATION phase is
	 * bridged too; 26.2 receives the bundled vanilla registry/tag data so its synced dynamic
	 * registries match the 26.2 block-state/biome ids used by the classic->modern world bridge.
	 */
	public List<ParsedPacket> bridgeLegacyLoginReplyToModern(ParsedPacket source, Versions targetVer) {
		if (source == null || source.packet == null || targetVer == null || !PacketCodec.isModernVersion(targetVer)) return null;
		Packet success = targetVer.getPacket(PacketType.loginSuccess, PacketSession.LOGIN, Packet.CLIENTBOUND);
		Packet join = targetVer.getPacket(PacketType.login, PacketSession.PLAY, Packet.CLIENTBOUND);
		if (success == null && join == null) return null;
		boolean target262 = isConfig262Target(targetVer);
		boolean modernConfig = targetVer.protocolNumber >= 764;
		String username = fieldString(source, "username", "name");
		if (username == null || username.isEmpty()) username = loginUsername == null ? "" : loginUsername;
		int entityId = fieldInt(source, 0, "protocolOrPlayerId", "id", "entityId");
		legacyEntityKinds.put(Integer.valueOf(entityId), Integer.valueOf(-1));
		boolean sourceClassic = source.packet.ownerVersion != null
				&& "classic".equals(source.packet.ownerVersion.networkType);
		// A classic server has no server-controlled game mode and no survival rules to enforce;
		// default its newer clients to creative so they can fly/build like classic creative.
		int gameMode = sourceClassic ? 1 : fieldInt(source, 0, "gameMode", "gamemode");
		this.localClientGameMode = gameMode & 3;
		int dimension = fieldInt(source, 0, "dimension");
		targetHasSkyLight = dimension != -1 && dimension != 1;
		int difficulty = fieldInt(source, 0, "difficulty");
		int maxPlayers = fieldInt(source, 20, "maxPlayerCount", "maxPlayers");
		List<ParsedPacket> out = new ArrayList<ParsedPacket>();
		// 26.2 registry payloads are ~157 KB; enable the normal 256-byte modern compression so
		// the compressed frames stay small (the client handles the threshold before loginSuccess).
		if (target262) {
			Packet compression = targetVer.getPacket(PacketType.compressionThreshold, PacketSession.LOGIN, Packet.CLIENTBOUND);
			if (compression != null) {
				ParsedPacket cp = new ParsedPacket();
				cp.packet = compression;
				cp.values.add(Integer.valueOf(256));
				cp.textDescriptor = "compressionThreshold";
				out.add(cp);
			}
		}
		java.util.UUID profileUuid = java.util.UUID.nameUUIDFromBytes(("OfflinePlayer:" + username)
				.getBytes(java.nio.charset.StandardCharsets.UTF_8));
		java.util.UUID sessionUuid = java.util.UUID.nameUUIDFromBytes(("NetMappSession:" + username)
				.getBytes(java.nio.charset.StandardCharsets.UTF_8));
		if (success != null) {
			ParsedPacket sp = new ParsedPacket();
			sp.packet = success;
			sp.textDescriptor = "loginSuccess";
			boolean hasTodo = success.args != null && success.args.contains(DefinedPacket.TODO.class);
			if (hasTodo) {
				byte[] profile = encodeGameProfile(profileUuid, username);
				for (int i = 0; i < success.args.size(); i++) {
					Class<?> type = success.args.get(i);
					String name = i < success.argsDesc.size() ? success.argsDesc.get(i) : "";
					Object value;
					if (type == DefinedPacket.TODO.class || "gameProfile".equals(name)) {
						value = profile;
					} else if ("options".equals(name)) {
						// 26.4+ Login Success options bitfield: 0x2 when the connection uses compression.
						value = Byte.valueOf((byte) (target262 ? 2 : 0));
					} else if ("sessionIdMost".equals(name) || "uuidMost".equals(name)) {
						value = Long.valueOf(sessionUuid.getMostSignificantBits());
					} else if ("sessionIdLeast".equals(name) || "uuidLeast".equals(name)) {
						value = Long.valueOf(sessionUuid.getLeastSignificantBits());
					} else if ("uuid".equals(name)) {
						value = profileUuid.toString();
					} else if ("username".equals(name) || "name".equals(name)) {
						value = username;
					} else {
						value = defaultValue(type);
					}
					sp.values.add(coerce(value, type));
				}
			} else {
				String uuid = profileUuid.toString();
				for (int i = 0; i < success.args.size(); i++) {
					Class<?> type = success.args.get(i);
					String name = i < success.argsDesc.size() ? success.argsDesc.get(i) : "";
					Object value = defaultValue(type);
					if ("uuid".equals(name) || (i == 0 && "string".equals(name))) value = uuid;
					else if ("username".equals(name) || "name".equals(name) || (i == 1 && "string2".equals(name))) value = username;
					sp.values.add(coerce(value, type));
				}
			}
			out.add(sp);
		}
		if (modernConfig) {
			if (target262) {
				out.addAll(buildConfigPackets262(targetVer));
			}
			Packet finish = targetVer.getPacket(PacketType.finishConfiguration, PacketSession.CONFIGURATION, Packet.CLIENTBOUND);
			if (finish != null) {
				ParsedPacket fp = new ParsedPacket();
				fp.packet = finish;
				fp.textDescriptor = "finishConfiguration";
				out.add(fp);
			}
		}
		if (join != null) {
			ParsedPacket jp = new ParsedPacket();
			jp.packet = join;
			jp.textDescriptor = "joinGame";
			if (join.layout != null) {
				Map<String, Object> overrides = new LinkedHashMap<String, Object>();
				String dimensionKey = dimension == -1 ? "minecraft:the_nether"
						: dimension == 1 ? "minecraft:the_end" : "minecraft:overworld";
				// 26.x reserves entity id 0 as "unassigned" (Entity.getId throws); vanilla starts at 1.
				int localEntityId = entityId != 0 ? entityId : 1;
				overrides.put("id", Integer.valueOf(localEntityId));
				overrides.put("hardcore", Byte.valueOf((byte) 0));
				overrides.put("levelCount", Integer.valueOf(1));
				overrides.put("levelName", dimensionKey);
				overrides.put("maxPlayerCount", Integer.valueOf(maxPlayers));
				overrides.put("viewDistance", Integer.valueOf(8));
				overrides.put("simulationDistance", Integer.valueOf(8));
				overrides.put("reducedDebugInfo", Byte.valueOf((byte) 0));
				overrides.put("showDeathScreen", Byte.valueOf((byte) 1));
				overrides.put("doLimitedCrafting", Byte.valueOf((byte) 0));
				overrides.put("dimensionType", Integer.valueOf(dimension == -1 ? 3
						: dimension == 1 ? 2 : CONFIG_26_2_OVERWORLD_DIMENSION_TYPE_ID));
				overrides.put("dimension", dimensionKey);
				overrides.put("seed", Long.valueOf(0L));
				overrides.put("gameType", Byte.valueOf((byte) (gameMode & 3)));
				overrides.put("previousGameType", Byte.valueOf((byte) -1));
				overrides.put("isDebug", Byte.valueOf((byte) 0));
				overrides.put("isFlat", Byte.valueOf((byte) 0));
				overrides.put("hasLastDeath", Byte.valueOf((byte) 0));
				overrides.put("portalCooldown", Integer.valueOf(0));
				overrides.put("seaLevel", Integer.valueOf(63));
				overrides.put("onlineMode", Byte.valueOf((byte) 0));
				overrides.put("enforcesSecureChat", Byte.valueOf((byte) 0));
				jp.values = buildTargetValues(join, new LinkedHashMap<String, List<Object>>(), overrides);
			} else {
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
			}
			out.add(jp);
		}
		if (sourceClassic) {
			Packet abilities = targetVer.getPacket(PacketType.playerAbilities, PacketSession.PLAY, Packet.CLIENTBOUND);
			if (abilities != null) {
				ParsedPacket ap = buildProxyAbilitiesPacket(abilities, localClientGameMode);
				if (ap != null) out.add(ap);
			}
		}
		if (target262) {
			// Vanilla sends the clientbound GameEvent LEVEL_CHUNKS_LOAD_START (13) right after
			// Join Game; the 26.x client's Loading terrain screen waits for this event before
			// transitioning out of its pre-chunk-load state (and never closes without it).
			Packet gameEvent = targetVer.getPacket(PacketType.gameEvent, PacketSession.PLAY, Packet.CLIENTBOUND);
			if (gameEvent != null && gameEvent.args.size() >= 2) {
				ParsedPacket gp = new ParsedPacket();
				gp.packet = gameEvent;
				gp.values.add(Byte.valueOf((byte) 13));
				gp.values.add(Float.valueOf(0.0F));
				gp.textDescriptor = "levelChunksLoadStart";
				out.add(gp);
			}
		}
		return out;
	}

	private static boolean isConfig262Target(Versions targetVer) {
		if (targetVer == null) return false;
		int p = targetVer.protocolNumber;
		return p == 776 || p == 779;
	}

	/** Encodes a GameProfile for the 26.1+ loginSuccess codec: UUID, name, property count 0. */
	private static byte[] encodeGameProfile(java.util.UUID uuid, String username) {
		byte[] nameBytes = (username == null ? "" : username).getBytes(java.nio.charset.StandardCharsets.UTF_8);
		ByteBuffer buf = ByteBuffer.allocate(16 + 5 + nameBytes.length + 5);
		buf.putLong(uuid.getMostSignificantBits());
		buf.putLong(uuid.getLeastSignificantBits());
		Utils.writeVarInt(buf, nameBytes.length);
		buf.put(nameBytes);
		Utils.writeVarInt(buf, 0);
		byte[] out = new byte[buf.position()];
		buf.flip();
		buf.get(out);
		return out;
	}

	/** Loads and emits the bundled 26.2 configuration-sync packets (features, registries, tags). */
	private List<ParsedPacket> buildConfigPackets262(Versions targetVer) {
		int[] kinds;
		byte[][] bodies;
		if (targetVer != null && targetVer.protocolNumber >= 779) {
			ensureConfig2641Loaded();
			kinds = config2641Kinds;
			bodies = config2641Bodies;
		} else {
			ensureConfig262Loaded();
			kinds = config262Kinds;
			bodies = config262Bodies;
		}
		List<ParsedPacket> out = new ArrayList<ParsedPacket>();
		if (kinds == null || bodies == null) return out;
		for (int i = 0; i < kinds.length; i++) {
			PacketType type = kinds[i] == 0 ? PacketType.updateEnabledFeatures
					: kinds[i] == 1 ? PacketType.registryData : PacketType.tags;
			Packet p = targetVer.getPacket(type, PacketSession.CONFIGURATION, Packet.CLIENTBOUND);
			if (p == null) continue;
			ParsedPacket pp = new ParsedPacket();
			pp.packet = p;
			pp.values.add(new DefinedPacket.RawBody(bodies[i]));
			pp.textDescriptor = "config262_" + type;
			out.add(pp);
		}
		return out;
	}

	private static void ensureConfig262Loaded() {
		if (config262Bodies != null) return;
		synchronized (CONFIG_26_2_LOCK) {
			if (config262Bodies != null) return;
			InputStream raw = Proxy.class.getResourceAsStream("config_26_2.bin.gz");
			if (raw == null) raw = Proxy.class.getResourceAsStream("/io/github/SprainedSpark89/netmapp/version/translation/config_26_2.bin.gz");
			if (raw == null) {
				config262Kinds = new int[0];
				config262Bodies = new byte[0][];
				return;
			}
			try {
				byte[] inflated;
				java.io.ByteArrayOutputStream bytes = new java.io.ByteArrayOutputStream();
				try (GZIPInputStream gzip = new GZIPInputStream(raw)) {
					byte[] chunk = new byte[8192];
					int n;
					while ((n = gzip.read(chunk)) > 0) bytes.write(chunk, 0, n);
				}
				inflated = bytes.toByteArray();
				ByteBuffer buf = ByteBuffer.wrap(inflated);
				int count = Utils.readVarInt(buf);
				int[] kinds = new int[count];
				byte[][] bodies = new byte[count][];
				for (int i = 0; i < count; i++) {
					kinds[i] = buf.get() & 0xFF;
					int len = Utils.readVarInt(buf);
					byte[] body = new byte[len];
					buf.get(body);
					bodies[i] = body;
				}
				config262Kinds = kinds;
				config262Bodies = bodies;
			} catch (IOException | RuntimeException e) {
				config262Kinds = new int[0];
				config262Bodies = new byte[0][];
			}
		}
	}

	private static void ensureConfig2641Loaded() {
		if (config2641Bodies != null) return;
		synchronized (CONFIG_26_4_1_LOCK) {
			if (config2641Bodies != null) return;
			InputStream raw = Proxy.class.getResourceAsStream("config_26_4_1.bin.gz");
			if (raw == null) raw = Proxy.class.getResourceAsStream("/io/github/SprainedSpark89/netmapp/version/translation/config_26_4_1.bin.gz");
			if (raw == null) {
				config2641Kinds = new int[0];
				config2641Bodies = new byte[0][];
				return;
			}
			try {
				java.io.ByteArrayOutputStream bytes = new java.io.ByteArrayOutputStream();
				try (GZIPInputStream gzip = new GZIPInputStream(raw)) {
					byte[] chunk = new byte[8192];
					int n;
					while ((n = gzip.read(chunk)) > 0) bytes.write(chunk, 0, n);
				}
				ByteBuffer buf = ByteBuffer.wrap(bytes.toByteArray());
				int count = Utils.readVarInt(buf);
				int[] kinds = new int[count];
				byte[][] bodies = new byte[count][];
				for (int i = 0; i < count; i++) {
					kinds[i] = buf.get() & 0xFF;
					int len = Utils.readVarInt(buf);
					byte[] body = new byte[len];
					buf.get(body);
					bodies[i] = body;
				}
				config2641Kinds = kinds;
				config2641Bodies = bodies;
			} catch (IOException | RuntimeException e) {
				config2641Kinds = new int[0];
				config2641Bodies = new byte[0][];
			}
		}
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
		return translateInternal(source, sourceVer, targetVer, targetState, targetFlow, true);
	}

	/**
	 * Internal translation entry. {@code applyWorldTransforms} is false only for synthetic packets
	 * built by the world bridges themselves (already in client space), so offsets/clamping and the
	 * world bridge interceptors are not applied a second time.
	 */
	private ParsedPacket translateInternal(ParsedPacket source, Versions sourceVer, Versions targetVer,
			String targetState, String targetFlow, boolean applyWorldTransforms) {
		if (source == null || source.packet == null || targetVer == null) return null;
		if (sourceVer == null) sourceVer = source.packet.ownerVersion;
		Packet sourcePacket = source.packet;
		String state = targetState != null ? targetState : sourcePacket.state;
		String flow = targetFlow != null ? targetFlow : sourcePacket.flow;

		// Local proxy commands: client chat starting with '\' is handled here and never forwarded.
		if (commandsEnabled && Packet.SERVERBOUND.equals(flow) && sourcePacket.packetType == PacketType.chatMessage) {
			String text = fieldString(source, "message");
			if (text == null) {
				List<Object> layoutMessages = PacketInspector.fields(source).get("message");
				if (layoutMessages != null && !layoutMessages.isEmpty() && layoutMessages.get(0) instanceof String) {
					text = (String) layoutMessages.get(0);
				}
			}
			if (text != null && handleProxyCommand(text, sourceVer, targetVer, state, flow)) {
				return ParsedPacket.consumed();
			}
		}
		if (applyWorldTransforms && sourceVer != null && targetVer != null && sourcePacket != null) {
			if (sourcePacket.packetType == PacketType.selectSlot) {
				updateClientHotbarSlot(source);
			} else if (Packet.SERVERBOUND.equals(flow) && sourcePacket.packetType == PacketType.creativeMenuSlot) {
				trackCreativeMenuSlot(source, sourceVer, targetVer, state);
			}
		}
		if (applyWorldTransforms && sourceVer != null && targetVer != null) {
			boolean sourceClassic = "classic".equals(sourceVer.networkType);
			boolean targetClassic = "classic".equals(targetVer.networkType);
			if (!sourceClassic && targetClassic && Packet.SERVERBOUND.equals(flow)) {
				PacketType type = sourcePacket.packetType;
				if (isMovementPacketType(type)) {
					ParsedPacket move = bridgeClientMoveToClassic(source, targetVer, state);
					if (move != null) return move;
				}
				if (type == PacketType.playerHandAction) {
					ParsedPacket removal = bridgeHandActionToClassic(source, sourceVer, targetVer, state);
					return removal != null ? removal : ParsedPacket.consumed();
				}
				if (type == PacketType.playerUseBlock || type == PacketType.playerUse) {
					ParsedPacket placement = bridgeUseBlockToClassic(source, sourceVer, targetVer, state);
					return placement != null ? placement : ParsedPacket.consumed();
				}
			}
			// Optional Enter/chat hook: any non-command classic chat packet recenters the finite view.
			if (recenterOnChat && sourceClassic && !targetClassic && Packet.SERVERBOUND.equals(flow)
					&& sourcePacket.packetType == PacketType.chatMessage) {
				forceRecenterClassicView(classicViewClientVer, classicViewClientState, classicViewSourceVer);
			}
			// Infinite legacy (alpha/beta/1.0-1.2) server -> finite classic client.
			if (Packet.CLIENTBOUND.equals(flow) && targetClassic && !sourceClassic) {
				ParsedPacket reverse = handleInfiniteToClassicPacket(source, sourceVer, targetVer, state, flow);
				if (reverse != null) return reverse;
			}
			if (sourceClassic && !targetClassic) {
				// Classic client -> infinite server: the classic self position packet becomes the
				// server's player position/movement packet.
				if (Packet.SERVERBOUND.equals(flow) && sourcePacket.packetType == PacketType.entityTeleport) {
					ParsedPacket selfMove = bridgeClassicSelfMoveToServer(source, sourceVer, targetVer, state, flow);
					if (selfMove != null) return selfMove;
				}
				// Classic server -> infinite client: self addPlayer/entityTeleport becomes a client teleport.
				if (Packet.CLIENTBOUND.equals(flow)
						&& (sourcePacket.packetType == PacketType.addPlayer || sourcePacket.packetType == PacketType.entityTeleport)) {
					ParsedPacket selfSpawn = bridgeClassicServerSelfToClient(source, sourceVer, targetVer, state, flow);
					if (selfSpawn != null) return selfSpawn;
				}
				// Classic finite level stream: buffer startWorldData/worldChunk and wait for
				// worldDataEnd, which carries the dimensions, before asking the hook to build packets.
				if (isClassicLevelPacket(sourcePacket)) {
					return handleClassicLevelPacket(source, sourceVer, targetVer, state, flow);
				}
			} else if (!sourceClassic && targetClassic && Packet.SERVERBOUND.equals(flow)
					&& sourcePacket.isModern()) {
				// Modern-only control packets have no Classic equivalent.
				if (sourcePacket.packetType == PacketType.acceptTeleport) return ParsedPacket.consumed();
				switch (sourcePacket.packetType) {
				case clientSettings:
				case customPayload:
				case keepAlive:
				case pong:
				case clientTickEnd:
				case playerInput:
				case playerLoaded:
				case chunkBatchReceived:
				case playerMovementAction:
				case ping:
				case playerAbilities:
				case chatSessionUpdate:
				case clientStatus:
				case armSwing:
				case playerUseItem:
				case playerInteractEntity:
				case pickItemFromBlock:
				case pickItemFromEntity:
				case pickItem:
				case placeRecipe:
				case renameItem:
				case editBook:
				case creativeMenuSlot:
				case inventoryMenuClickSlot:
				case menuClickButton:
				case closeInventoryMenu:
				case containerSlotStateChanged:
				case changeGameMode:
				case recipeBookSeenRecipe:
				case selectSlot:
					return ParsedPacket.consumed();
				default:
					break;
				}
			} else if (!sourceClassic && targetClassic && Packet.SERVERBOUND.equals(flow)
					&& (sourcePacket.packetType == PacketType.creativeMenuSlot
							|| sourcePacket.packetType == PacketType.inventoryMenuClickSlot
							|| sourcePacket.packetType == PacketType.closeInventoryMenu)) {
				return ParsedPacket.consumed();
			}
		}

		// Classic protocol 0x01 "blank" padding/heartbeat has no semantic payload or modern target.
		if (sourcePacket.packetType == PacketType.blank) return ParsedPacket.consumed();
		Packet targetPacket = findTarget(targetVer, sourcePacket, state, flow);
		// 0.0.15a predates classic chat; swallow modern chat/command packets instead of warning.
		if (targetPacket == null && Packet.SERVERBOUND.equals(flow) && targetVer != null
				&& "classic".equals(targetVer.networkType) && sourcePacket.isModern()
				&& (sourcePacket.packetType == PacketType.chatMessage
						|| sourcePacket.packetType == PacketType.chatCommand)) {
			return ParsedPacket.consumed();
		}
		// 1.7/1.8 servers send the joined initial chunks in one bulk worldChunks packet.
		// Cross-era bulk transfers (1.7 <-> 1.8) need the zlib/grouped-section payload and
		// the raw 16-bit-state payload converted into each other; 1.9+ clients only know the
		// per-chunk worldChunk packet, so split the bulk packet into follow-up worldChunks.
		if (sourcePacket.packetType == PacketType.worldChunks && sourceVer != null) {
			int sp = sourceVer.protocolNumber;
			int tp = targetVer.protocolNumber;
			boolean src17 = sp >= 4 && sp <= 17;
			boolean src18 = sp >= 44 && sp <= 47;
			if (src17 && tp >= 44 && tp <= 47
					&& targetVer.getPacket(PacketType.worldChunks, state, flow) != null) {
				ParsedPacket converted = translate17BulkTo18Bulk(source, targetVer, state, flow);
				if (converted != null) return converted;
			} else if (src18 && tp >= 4 && tp <= 17
					&& targetVer.getPacket(PacketType.worldChunks, state, flow) != null) {
				ParsedPacket converted = translate18BulkTo17Bulk(source, targetVer, state, flow);
				if (converted != null) return converted;
			}
		}
		if (targetPacket == null && sourcePacket.packetType == PacketType.worldChunks
				&& sourceVer != null
				&& ((sourceVer.protocolNumber >= 44 && sourceVer.protocolNumber <= 47)
						|| (sourceVer.protocolNumber >= 4 && sourceVer.protocolNumber <= 17))
				&& targetVer.getPacket(PacketType.worldChunk, state, flow) != null) {
			return translateWorldChunksBulk(source, sourceVer, targetVer, state, flow);
		}
		if (targetPacket == null) return null;

		// Recipe lists are a repeated variable-shaped structure. The target client looks each
		// serializer id up in its own registry, so keep only entries that exist on both sides
		// before rebuilding the list (unknown serializers otherwise disconnect the client).
		if (sourcePacket.packetType == PacketType.recipes && targetPacket.packetType == PacketType.recipes
				&& sourcePacket.layout != null && targetPacket.layout != null) {
			List<Object> filtered = translateRecipeValues(source.values, sourcePacket.layout, targetPacket.layout, targetVer);
			if (filtered != null) {
				ParsedPacket out = new ParsedPacket();
				out.packet = targetPacket;
				out.values = filtered;
				out.textDescriptor = source.textDescriptor;
				try {
					out.rawData = PacketCodec.frame(targetPacket, filtered, -1);
				} catch (RuntimeException e) {
					out.rawData = null;
				}
				return out;
			}
		}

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
		if (targetPacket.packetType == PacketType.blockEntityUpdate && hasField(targetPacket, "nbt")) {
			Object srcNbt = firstValue(fields, "nbt");
			Class<?> dstNbtType = fieldType(targetPacket, "nbt");
			if ((srcNbt instanceof Nbt || srcNbt == null) && dstNbtType == byte[].class) {
				byte[] raw = nbtRawBytes((Nbt) srcNbt);
				overrides.put("nbt", raw);
				if (hasField(targetPacket, "nbtLength")) {
					overrides.put("nbtLength", Short.valueOf((short) raw.length));
				}
			} else if (srcNbt instanceof byte[] && dstNbtType == DefinedPacket.NBT.class) {
				byte[] raw = (byte[]) srcNbt;
				Nbt parsed = null;
				if (raw.length > 0) {
					try {
						parsed = Nbt.readNamed(ByteBuffer.wrap(raw).slice());
					} catch (RuntimeException ignored) {
					}
				}
				overrides.put("nbt", parsed);
			}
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
				&& isModernChunkTarget(targetPacket) && !legacySectionChunk) {
			Object sx = firstValue(fields, "sizeX");
			Object sy = firstValue(fields, "sizeY");
			Object sz = firstValue(fields, "sizeZ");
			if (!(sx instanceof Number && sy instanceof Number && sz instanceof Number
					&& ((Number) sx).intValue() == 15 && ((Number) sy).intValue() == 127 && ((Number) sz).intValue() == 15)) {
				return null;
			}
		}
		applySpecialConversions(source, sourceVer, targetVer, targetPacket, fields, overrides, flow);
		// Per-connection world session: track/normalize player movement, clamp to world limits and
		// apply server<->client coordinate offsets to absolute positions.
		PlayerMovement playerMovement = applyWorldTransforms
				? applyWorldSessionConversions(source, sourceVer, targetVer, sourcePacket, targetPacket, fields,
						overrides, flow, state)
				: null;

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
		// Movement packets get their final values written by wire slot: this handles synthesized
		// fields, offsets/clamping and versions whose generated spec has unnamed fields.
		if (playerMovement != null) writePlayerMovementTarget(targetPacket, targetValues, playerMovement, flow);
		if (applyWorldTransforms && "classic".equals(targetVer.networkType) && Packet.CLIENTBOUND.equals(flow)) {
			applyClassicEntityMapping(sourcePacket, fields, targetPacket, targetValues);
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
		// Legacy/classic sources only have a single entity yaw; modern clients track head yaw
		// separately (Rotate Head) and keep a stale head angle unless told. Synthesize the head
		// rotation follow-up on spawn/teleport/move for cross-era targets that support it, and
		// likewise for modern sources feeding a legacy target that has a separate head packet.
		if (Packet.CLIENTBOUND.equals(flow) && targetVer != null && sourceVer != null
				&& (!source.packet.isModern() || !targetPacket.isModern())
				&& (targetPacket.packetType == PacketType.addPlayer
						|| targetPacket.packetType == PacketType.addEntity
						|| targetPacket.packetType == PacketType.entityTeleport
						|| targetPacket.packetType == PacketType.entityMoveAngles
						|| targetPacket.packetType == PacketType.entityMovePositionAndAngles)) {
			Packet headPacket = targetVer.getPacket(PacketType.entityHeadAngles, state, flow);
			if (headPacket != null) {
				Object idVal = firstValue(fields, "id");
				if (idVal == null) idVal = firstValue(fields, "entityId");
				if (idVal == null) idVal = firstValue(fields, "protocolOrPlayerId");
				if (idVal == null && !source.values.isEmpty()) idVal = source.values.get(0);
				Object yawVal = firstValue(fields, "yaw");
				Object headByte = null;
				if (source.packet.isModern()) {
					float[] yp = modernSourceYawPitchDegrees(source, fields);
					if (!Float.isNaN(yp[0])) headByte = Byte.valueOf(degreesToClassicAngle(yp[0]));
				} else if (yawVal instanceof Number) {
					int yawInt = ((Number) yawVal).intValue();
					headByte = (sourceVer != null && "classic".equals(sourceVer.networkType))
							? Byte.valueOf(classicYawByteToModernByte(yawInt))
							: Byte.valueOf((byte) (yawInt & 0xFF));
				}
				if (idVal instanceof Number && headByte != null) {
					List<Object> hv = new ArrayList<Object>();
					hv.add(Integer.valueOf(((Number) idVal).intValue()));
					hv.add(headByte);
					ParsedPacket head = makePacket(headPacket, hv, "entityHeadAngles");
					if (head.rawData != null) {
						if (out.followUps == null) out.followUps = new ArrayList<ParsedPacket>();
						out.followUps.add(head);
					}
				}
			}
		}
		// 1.19.3+ clients need a player-info entry before a PLAYER-typed Add Entity packet; classic
		// servers just send their Add Player packet, so synthesize the profile entry first.
		if (targetPacket.packetType == PacketType.addEntity && source.packet.packetType == PacketType.addPlayer
				&& Packet.CLIENTBOUND.equals(flow) && sourceVer != null && "classic".equals(sourceVer.networkType)
				&& targetVer != null && targetVer.protocolNumber >= 776) {
			Object spawnId = firstValue(fields, "id");
			int idValue = spawnId instanceof Number ? ((Number) spawnId).intValue() : -1;
			Object nameValue = firstValue(fields, "name");
			if (nameValue == null) nameValue = firstValue(fields, "username");
			if (idValue >= 0 && nameValue instanceof String && targetVer.getPacket(PacketType.playerInfoUpdate, state, flow) != null) {
				ParsedPacket info = buildPlayerInfoUpdateBeforeSpawn((String) nameValue, targetVer, state, flow, out);
				if (info != null) return info;
			}
		}
		// A pre-1.9 client has no acceptTeleport packet. When a modern server teleported it, the
		// legacy client's next position packet confirms the move; prepend the acceptTeleport the
		// modern server actually requires so it does not time out the connection.
		if (pendingModernTeleportId != null && Packet.SERVERBOUND.equals(flow) && targetVer != null
				&& targetPacket.isModern()
				&& (targetPacket.packetType == PacketType.playerMovePositionAndAngles
						|| targetPacket.packetType == PacketType.playerMovePosition
						|| targetPacket.packetType == PacketType.playerMoveAngles
						|| targetPacket.packetType == PacketType.playerMove)) {
			Packet ack = targetVer.getPacket(PacketType.acceptTeleport, state, flow);
			if (ack != null) {
				ParsedPacket accept = new ParsedPacket();
				accept.packet = ack;
				accept.values.add(pendingModernTeleportId);
				accept.textDescriptor = "acceptTeleport";
				try {
					accept.rawData = PacketCodec.frame(ack, accept.values, -1);
				} catch (RuntimeException ignored) {
					accept.rawData = null;
				}
				List<ParsedPacket> extra = new ArrayList<ParsedPacket>();
				extra.add(out);
				accept.followUps = extra;
				pendingModernTeleportId = null;
				return accept;
			}
		}
		// 1.15 clients only move their ClientChunkCache view center when the server sends
		// SetChunkCacheCenter (unknownC20420733, VarInt chunkX/chunkZ). 18w43a and earlier
		// servers predate that packet, so the client would keep reading chunks as if its
		// center were (0,0) and drop every chunk around a far-away spawn. Synthesize it from
		// the server teleport position whenever the source table lacks the packet.
		if (targetPacket.packetType == PacketType.playerMove && targetPacket.isModern()
				&& sourcePacket.isModern() && targetVer != null && sourceVer != null
				&& Packet.CLIENTBOUND.equals(flow)
				&& targetVer.getPacket(PacketType.unknownC20420733, state, flow) != null
				&& sourceVer.getPacket(PacketType.unknownC20420733, state, flow) == null) {
			double centerX = Double.NaN;
			double centerZ = Double.NaN;
			if (playerMovement != null && playerMovement.state.hasPosition) {
				// Client-visible position: server teleport target plus the configured offset.
				centerX = worldSession.serverToClientX(playerMovement.state.x);
				centerZ = worldSession.serverToClientZ(playerMovement.state.z);
			} else {
				Object x = firstValue(fields, "x");
				Object z = firstValue(fields, "z");
				if (x instanceof Number && z instanceof Number) {
					centerX = ((Number) x).doubleValue();
					centerZ = ((Number) z).doubleValue();
				}
			}
			if (!Double.isNaN(centerX) && !Double.isNaN(centerZ)) {
				Packet center = targetVer.getPacket(PacketType.unknownC20420733, state, flow);
				ParsedPacket cp = new ParsedPacket();
				cp.packet = center;
				cp.values.add(Integer.valueOf((int) Math.floor(centerX / 16.0)));
				cp.values.add(Integer.valueOf((int) Math.floor(centerZ / 16.0)));
				List<ParsedPacket> extra = new ArrayList<ParsedPacket>();
				extra.add(cp);
				out.followUps = extra;
			}
		}
		return out;
	}

	/** Builds a minimal 1.19.3+ playerInfoUpdate (ADD_PLAYER) that must precede an addEntity(player). */
	private static ParsedPacket buildPlayerInfoUpdateBeforeSpawn(String username, Versions targetVer, String state,
			String flow, ParsedPacket spawn) {
		Packet infoPkt = targetVer.getPacket(PacketType.playerInfoUpdate, state, flow);
		if (infoPkt == null) infoPkt = targetVer.getPacket(PacketType.playerInfoUpdate, PacketSession.PLAY, flow);
		if (infoPkt == null) return null;
		String name = username == null ? "" : username;
		byte[] nameBytes = name.getBytes(StandardCharsets.UTF_8);
		java.util.UUID uuid = java.util.UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes(StandardCharsets.UTF_8));
		ByteBuffer buf = ByteBuffer.allocate(64 + nameBytes.length);
		Utils.writeVarInt(buf, 1); // actions: ADD_PLAYER (bit 0)
		Utils.writeVarInt(buf, 1); // entries
		buf.putLong(uuid.getMostSignificantBits());
		buf.putLong(uuid.getLeastSignificantBits());
		Utils.writeVarInt(buf, nameBytes.length);
		buf.put(nameBytes);
		Utils.writeVarInt(buf, 0); // GameProfile properties
		byte[] body = new byte[buf.position()];
		buf.flip();
		buf.get(body);
		ParsedPacket info = makePacket(infoPkt, Collections.<Object>singletonList(new DefinedPacket.RawBody(body)),
				"proxyPlayerInfoUpdate");
		info.followUps = new ArrayList<ParsedPacket>();
		info.followUps.add(spawn);
		if (spawn.followUps != null) {
			// The live relay sends a flat sequence: profile, player spawn, then head rotation.
			info.followUps.addAll(spawn.followUps);
			spawn.followUps = null;
		}
		return info;
	}

	/** Wire shape era of ItemStack fields: 0 = short id + count + short damage + NBT,
	 *  1 = short id + count + NBT (17w47a..1.13.1), 2 = boolean + VarInt id + count + NBT (1.13.2-pre1+). */
	private static int itemWireFormat(int protocol) {
		if (protocol < ItemStackData.NO_DAMAGE_PROTOCOL) return 0;
		if (protocol < ItemStackData.NEW_FORMAT_PROTOCOL) return 1;
		return 2;
	}

	/** Canonical DataSerializer role ids shared across 1.9-1.13.2 (new layout = role id + optional shift). */
	private static int canonicalSerializerRole(int rawSerializer, boolean shifted) {
		if (shifted) return (rawSerializer >= 0 && rawSerializer <= 18) ? rawSerializer : -1;
		switch (rawSerializer) {
		case 0: return 0; // BYTE
		case 1: return 1; // INTEGER
		case 2: return 2; // FLOAT
		case 3: return 3; // STRING
		case 4: return 4; // TEXT
		case 5: return 6; // ITEM_STACK
		case 6: return 7; // BOOLEAN
		case 7: return 8; // ROTATION
		case 8: return 9; // BLOCK_POS
		case 9: return 10; // OPTIONAL_BLOCK_POS
		case 10: return 11; // DIRECTION
		case 11: return 12; // UUID
		case 12: return 13; // OPTIONAL_BLOCK_STATE
		case 13: return 14; // NBT_COMPOUND
		default: return -1;
		}
	}

	private static int encodeSerializerRole(int role, boolean shifted) {
		if (shifted) return role;
		switch (role) {
		case 0: case 1: case 2: case 3: case 4: return role;
		case 5: return -1; // OPTIONAL_TEXT has no pre-18w01a serializer id
		case 6: return 5;
		case 7: return 6;
		case 8: return 7;
		case 9: return 8;
		case 10: return 9;
		case 11: return 10;
		case 12: return 11;
		case 13: return 12;
		case 14: return 13;
		default: return -1; // PARTICLE has no pre-18w01a serializer id
		}
	}

	private static void copyRaw(ByteBuffer in, DataOutputStream out, int n) throws IOException {
		if (n < 0 || in.remaining() < n) throw new IllegalArgumentException("truncated metadata");
		byte[] b = new byte[n];
		in.get(b);
		out.write(b);
	}

	private static void copyVarInt(ByteBuffer in, DataOutputStream out) throws IOException {
		writeVarIntOut(out, Utils.readVarInt(in));
	}

	private static void copyString(ByteBuffer in, DataOutputStream out) throws IOException {
		int len = Utils.readVarInt(in);
		if (len < 0 || in.remaining() < len) throw new IllegalArgumentException("truncated metadata string");
		writeVarIntOut(out, len);
		copyRaw(in, out, len);
	}

	private void writeItemForProtocol(DataOutputStream out, ByteBuffer in, int sourceProtocol,
			int targetProtocol, Versions sourceVer, Versions targetVer, boolean remapItems) throws IOException {
		ItemStackData item = ItemStackData.read(in, sourceProtocol);
		if (remapItems) item = remapItemStack(item, sourceVer, targetVer);
		ByteBuffer tmp = ByteBuffer.allocate(1 << 20);
		ItemStackData.write(tmp, item, targetProtocol);
		out.write(tmp.array(), 0, tmp.position());
	}

	/**
	 * Re-encodes 1.9+ SyncedData metadata entries across versions: maps serializer ids when the
	 * OPTIONAL_TEXT / PARTICLE id shift differs (protocol 352 boundary), and re-encodes embedded
	 * ItemStacks (DataSerializer ITEM_STACK and item particle options) when the item wire format
	 * differs. All other serializer payloads are copied verbatim. Returns null if the metadata
	 * cannot be parsed safely (caller then keeps the original bytes).
	 */
	private byte[] convertModernMetadata(byte[] metadata, int sourceProtocol, int targetProtocol,
			boolean mapContentIds, boolean living, Versions sourceVer, Versions targetVer, boolean remapItems) {
		try {
			ByteBuffer in = ByteBuffer.wrap(metadata);
			ByteArrayOutputStream bos = new ByteArrayOutputStream(metadata.length + 32);
			DataOutputStream out = new DataOutputStream(bos);
			boolean sourceShifted = sourceProtocol >= 352;
			boolean targetShifted = targetProtocol >= 352;
			boolean sourceNewSlots = sourceProtocol >= 461;
			boolean targetNewSlots = targetProtocol >= 461;
			while (in.hasRemaining()) {
				int id = in.get() & 0xFF;
				if (id == 255) {
					out.writeByte(255);
					return bos.toByteArray();
				}
				if (!in.hasRemaining()) return null;
				int rawSer = Utils.readVarInt(in);
				int role = canonicalSerializerRole(rawSer, sourceShifted);
				if (role < 0) return null;
				int outSer = encodeSerializerRole(role, targetShifted);
				int outId = remapMetadataSlot(id, sourceProtocol, targetProtocol, living);
				// Always parse the value (even for a dropped entry) so the following entries stay aligned.
				ByteArrayOutputStream valBos = new ByteArrayOutputStream(16);
				DataOutputStream valOut = new DataOutputStream(valBos);
				switch (role) {
				case 0: copyRaw(in, valOut, 1); break; // BYTE
				case 1: copyVarInt(in, valOut); break; // INTEGER
				case 2: copyRaw(in, valOut, 4); break; // FLOAT
				case 3: case 4: copyString(in, valOut); break; // STRING / TEXT
				case 5: { // OPTIONAL_TEXT
					int present = in.get() & 0xFF;
					valOut.writeByte(present);
					if (present != 0) copyString(in, valOut);
					break;
				}
				case 6: writeItemForProtocol(valOut, in, sourceProtocol, targetProtocol, sourceVer, targetVer, remapItems); break; // ITEM_STACK
				case 7: copyRaw(in, valOut, 1); break; // BOOLEAN
				case 8: copyRaw(in, valOut, 12); break; // ROTATION (3 floats)
				case 9: copyRaw(in, valOut, 8); break; // BLOCK_POS (packed long)
				case 10: { // OPTIONAL_BLOCK_POS
					int present = in.get() & 0xFF;
					valOut.writeByte(present);
					if (present != 0) copyRaw(in, valOut, 8);
					break;
				}
				case 11: copyVarInt(in, valOut); break; // DIRECTION enum id
				case 12: { // UUID optional
					int present = in.get() & 0xFF;
					valOut.writeByte(present);
					if (present != 0) copyRaw(in, valOut, 16);
					break;
				}
				case 13: copyVarInt(in, valOut); break; // OPTIONAL_BLOCK_STATE state id
				case 14: { // NBT_COMPOUND: find end with parser, copy original bytes
					int start = in.position();
					Nbt.readWire(in, sourceProtocol);
					int end = in.position();
					valOut.write(metadata, start, end - start);
					break;
				}
				case 15: { // PARTICLE options
					int particleType = Utils.readVarInt(in);
					writeVarIntOut(valOut, mapContentIds
							? mapMetadataParticleType(sourceProtocol, targetProtocol, particleType) : particleType);
					if (particleType == 3 || particleType == 20) {
						copyVarInt(in, valOut); // block / falling_dust state id
					} else if (particleType == 11) {
						copyRaw(in, valOut, 16); // dust RGBA floats
					} else if (particleType == 27) {
						writeItemForProtocol(valOut, in, sourceProtocol, targetProtocol, sourceVer, targetVer, remapItems); // item particle
					}
					break;
				}
				case 16: // VILLAGER_DATA (type, profession, level)
					copyVarInt(in, valOut); copyVarInt(in, valOut); copyVarInt(in, valOut); break;
				case 17: // OPTIONAL_INT
					copyVarInt(in, valOut); break;
				case 18: // POSE enum
					copyVarInt(in, valOut); break;
				default: return null;
				}
				if (outId >= 0 && outSer >= 0) {
					out.writeByte(outId);
					writeVarIntOut(out, outSer);
					valOut.flush();
					out.write(valBos.toByteArray());
				}
			}
			return null; // no 0xFF terminator
		} catch (RuntimeException | IOException e) {
			return null;
		}
	}

	/** Chunk biome container representation: 0 = embedded in data (18w43a..1.14.4), 1 = raw 1024 ints, 2 = VarInt int[]. */
	private static int biomeContainerKind(Packet packet) {
		if (packet == null || !hasField(packet, "biomes")) return 0;
		Class<?> t = fieldType(packet, "biomes");
		if (t == int[].class) return 2;
		if (t == DefinedPacket.Bytes.class || t == byte[].class) return 1;
		return 0;
	}

	private static boolean truthyValue(Object v) {
		return v instanceof Boolean ? ((Boolean) v).booleanValue()
				: v instanceof Number && ((Number) v).intValue() != 0;
	}

	private static int[] defaultIntBiomes() {
		int[] out = new int[1024];
		java.util.Arrays.fill(out, 1);
		return out;
	}

	private static byte[] defaultRawBiomes() {
		ByteBuffer out = ByteBuffer.allocate(4096).order(java.nio.ByteOrder.BIG_ENDIAN);
		for (int i = 0; i < 1024; i++) out.putInt(1);
		return out.array();
	}

	private static int[] readOldBiomes(byte[] data, int offset) {
		int[] old = new int[256];
		ByteBuffer.wrap(data, offset, 1024).order(java.nio.ByteOrder.BIG_ENDIAN).asIntBuffer().get(old);
		return old;
	}

	private static int[] parseOldBiomes(byte[] data, int offset) {
		return readOldBiomes(data, offset);
	}

	private static int[] parseRawBiomes(byte[] raw) {
		if (raw == null || raw.length != 4096) return null;
		int[] out = new int[1024];
		ByteBuffer.wrap(raw).order(java.nio.ByteOrder.BIG_ENDIAN).asIntBuffer().get(out);
		return out;
	}

	private static byte[] writeRawBiomes(int[] biomes) {
		ByteBuffer out = ByteBuffer.allocate(4096).order(java.nio.ByteOrder.BIG_ENDIAN);
		for (int i = 0; i < 1024; i++) out.putInt(biomes[i]);
		return out.array();
	}

	private static int[] expandOldBiomesTo3D(int[] old) {
		int[] out = new int[1024];
		int p = 0;
		for (int y = 0; y < 64; y++) {
			for (int z4 = 0; z4 < 4; z4++) {
				for (int x4 = 0; x4 < 4; x4++) {
					out[p++] = old[((z4 << 2) << 4) | (x4 << 2)];
				}
			}
		}
		return out;
	}

	private static int[] sample3DToOldBiomes(int[] biomes) {
		int[] old = new int[256];
		for (int z = 0; z < 16; z++) {
			for (int x = 0; x < 16; x++) {
				old[(z << 4) | x] = biomes[(z >> 2) << 2 | (x >> 2)];
			}
		}
		return old;
	}

	private static byte[] writeOldBiomes(int[] old) {
		ByteBuffer out = ByteBuffer.allocate(1024).order(java.nio.ByteOrder.BIG_ENDIAN);
		for (int i = 0; i < 256; i++) out.putInt(old[i]);
		return out.array();
	}

	private static long[] lightMaskWords(Object value) {
		if (value instanceof long[]) return (long[]) value;
		if (value instanceof byte[]) return java.util.BitSet.valueOf((byte[]) value).toLongArray();
		if (value instanceof Number) {
			long n = ((Number) value).longValue();
			return n == 0L ? new long[0] : new long[] { n };
		}
		return new long[0];
	}

	private static long lightMaskLong(long[] words) {
		return words != null && words.length > 0 ? words[0] : 0L;
	}

	private static List<Object> lightUpdateList(Map<String, List<Object>> fields, String listName,
			String conditionalPrefix, long[] maskWords) {
		List<Object> existing = fields.get(listName);
		if (existing != null) return new ArrayList<Object>(existing);
		List<Object> out = new ArrayList<Object>();
		long mask = lightMaskLong(maskWords);
		for (int i = 0; i < 18; i++) {
			if ((mask & (1L << i)) == 0L) continue;
			Object v = firstValue(fields, conditionalPrefix + i);
			if (v instanceof byte[]) out.add(v);
		}
		return out;
	}

	private static void convertLightFields(Packet sourcePacket, Packet targetPacket,
			Map<String, List<Object>> fields, Map<String, Object> overrides) {
		if (!hasField(sourcePacket, "skyYMask") || !hasField(targetPacket, "skyYMask")) return;
		String[] maskNames = { "skyYMask", "blockYMask", "emptySkyYMask", "emptyBlockYMask" };
		long[][] words = new long[4][];
		for (int i = 0; i < 4; i++) words[i] = lightMaskWords(firstValue(fields, maskNames[i]));
		List<Object> sky = lightUpdateList(fields, "skyUpdate", "sky", words[0]);
		List<Object> block = lightUpdateList(fields, "blockUpdate", "block", words[1]);
		if (hasField(targetPacket, "skyUpdate") && hasField(targetPacket, "skyUpdateCount")) {
			fields.put("skyUpdate", new ArrayList<Object>(sky));
			overrides.put("skyUpdateCount", Integer.valueOf(sky.size()));
		}
		if (hasField(targetPacket, "blockUpdate") && hasField(targetPacket, "blockUpdateCount")) {
			fields.put("blockUpdate", new ArrayList<Object>(block));
			overrides.put("blockUpdateCount", Integer.valueOf(block.size()));
		}
		if (hasField(targetPacket, "sky0")) {
			long mask = lightMaskLong(words[0]);
			int idx = 0;
			for (int i = 0; i < 18; i++) {
				if ((mask & (1L << i)) != 0L) {
					overrides.put("sky" + i, idx < sky.size() ? sky.get(idx) : new byte[0]);
					idx++;
				}
			}
		}
		if (hasField(targetPacket, "block0")) {
			long mask = lightMaskLong(words[1]);
			int idx = 0;
			for (int i = 0; i < 18; i++) {
				if ((mask & (1L << i)) != 0L) {
					overrides.put("block" + i, idx < block.size() ? block.get(idx) : new byte[0]);
					idx++;
				}
			}
		}
		for (int i = 0; i < 4; i++) {
			String name = maskNames[i];
			if (!hasField(targetPacket, name)) continue;
			Class<?> t = fieldType(targetPacket, name);
			if (t == long[].class) {
				overrides.put(name, words[i]);
			} else if (t == byte[].class) {
				overrides.put(name, java.util.BitSet.valueOf(words[i]).toByteArray());
			} else if (t == DefinedPacket.VarLong.class) {
				overrides.put(name, Long.valueOf(lightMaskLong(words[i])));
			} else {
				overrides.put(name, Integer.valueOf((int) lightMaskLong(words[i])));
			}
		}
	}

	/**
	 * Maps SyncedData metadata slot ids across the 19w08a (protocol 461) layout change,
	 * which inserted Entity.POSE at id 6 and LivingEntity's sleeping position at id 12.
	 */
	private static int remapMetadataSlot(int id, int sourceProtocol, int targetProtocol, boolean living) {
		int slot = id;
		// Normalize the source slot into the 19w08a (protocol 461..549) layout:
		// Entity added POSE (6), LivingEntity added SLEEPING_POS (12).
		if (sourceProtocol >= 461) {
			if (sourceProtocol >= 550 && living) {
				if (slot == 12) return -1; // 1.15 added STINGER_COUNT at LivingEntity slot 12
				if (slot >= 13) slot -= 1; // sleeping pos 13->12, player 14..->13..
			}
		} else if (slot > 5) {
			if (slot <= 10) slot += 1;
			else slot += living ? 2 : 1;
		}
		// Convert from the 461 layout to the target layout.
		if (targetProtocol >= 550 && living && slot >= 12) {
			slot += 1; // 1.15 inserted STINGER_COUNT at LivingEntity slot 12
		}
		if (targetProtocol < 461) {
			if (slot <= 5) return slot;
			if (slot == 6) return -1; // Entity.POSE
			if (slot <= 11) return slot - 1;
			if (slot == 12) return living ? -1 : slot - 1; // SLEEPING_POS (living only)
			return slot - (living ? 2 : 1);
		}
		return slot;
	}

	/**
	 * 1.7/1.8 bulk chunk packet (worldChunks) -> one 1.9+ worldChunk packet per contained chunk.
	 * The 1.8 bulk payload stores each full chunk's 1.8 section bytes (8192 block states + 2048
	 * block light + optional 2048 sky light + 256 biome bytes per chunk) back-to-back; each
	 * slice is handed to the normal single-chunk translation (which converts the payload to the
	 * 1.9+ paletted format) and the resulting extra packets are attached as followUps.
	 */
	private ParsedPacket translateWorldChunksBulk(ParsedPacket source, Versions srcVer, Versions dstVer,
			String state, String flow) {
		return translateWorldChunksBulkImpl(source, srcVer, dstVer, state, flow);
	}

	private ParsedPacket translateWorldChunksBulkImpl(ParsedPacket source, Versions srcVer, Versions dstVer,
			String state, String flow) {
		try {
			if (source.values == null || source.values.size() < 4) return null;
			Packet targetSingle = dstVer.getPacket(PacketType.worldChunk, state, flow);
			if (targetSingle == null) return null;
			if (srcVer.protocolNumber >= 4 && srcVer.protocolNumber <= 17) {
				return translate17BulkChunks(source, srcVer, dstVer, state, flow, targetSingle);
			}
			int idx = 0;
			int light = ((Number) source.values.get(idx++)).intValue();
			int count = ((Number) source.values.get(idx++)).intValue();
			if (count < 0 || count > 65536) return null;
			int[][] meta = new int[count][3];
			for (int i = 0; i < count; i++) {
				if (idx + 2 >= source.values.size()) return null;
				meta[i][0] = ((Number) source.values.get(idx++)).intValue();
				meta[i][1] = ((Number) source.values.get(idx++)).intValue();
				meta[i][2] = ((Number) source.values.get(idx++)).intValue() & 0xFFFF;
			}
			if (idx >= source.values.size() || !(source.values.get(idx) instanceof byte[])) return null;
			byte[] all = (byte[]) source.values.get(idx);
			Packet singleSrc = srcVer.getPacket(PacketType.worldChunk, state, flow);
			if (singleSrc == null) return null;
			boolean sky = light != 0;
			int off = 0;
			ParsedPacket first = null;
			List<ParsedPacket> extras = new ArrayList<ParsedPacket>();
			for (int i = 0; i < count; i++) {
				int sections = meta[i][2];
				int perChunk = Integer.bitCount(sections) * (8192 + 2048 + (sky ? 2048 : 0)) + 256;
				if (perChunk < 256 || off + perChunk > all.length) return null;
				byte[] chunkData = Arrays.copyOfRange(all, off, off + perChunk);
				off += perChunk;
				ParsedPacket fake = new ParsedPacket();
				fake.packet = singleSrc;
				fake.values = new ArrayList<Object>(Arrays.<Object>asList(
						Integer.valueOf(meta[i][0]), Integer.valueOf(meta[i][1]), Byte.valueOf((byte) 1),
						Short.valueOf((short) sections), chunkData));
				ParsedPacket out = translate(fake, srcVer, dstVer, state, flow);
				if (out == null) continue;
				if (first == null) first = out;
				else extras.add(out);
			}
			if (first == null) return null;
			if (!extras.isEmpty()) first.followUps = extras;
			return first;
		} catch (RuntimeException e) {
			return null;
		}
	}

	/** Inflates a raw zlib stream to exactly {@code expectedLength} bytes. */
	private static byte[] inflateZlib(byte[] compressed, int expectedLength) {
		if (compressed == null || expectedLength < 0) return null;
		byte[] out = new byte[expectedLength];
		Inflater inflater = new Inflater();
		int total = 0;
		try {
			inflater.setInput(compressed);
			while (total < expectedLength) {
				int n = inflater.inflate(out, total, expectedLength - total);
				if (n == 0) {
					if (inflater.finished() || inflater.needsInput() || inflater.needsDictionary()) break;
				}
				total += n;
			}
		} catch (DataFormatException e) {
			return null;
		} finally {
			inflater.end();
		}
		if (total < expectedLength) return null;
		return out;
	}

	private static int nibbleAt(byte[] data, int offset, int index) {
		int b = data[offset + (index >> 1)] & 0xFF;
		return (index & 1) == 0 ? (b & 0xF) : ((b >> 4) & 0xF);
	}

	/** Inflated byte length of one 1.7 chunk's grouped section payload. */
	private static int size17Chunk(int lowMask, int upperMask, boolean light, boolean full) {
		int lc = Integer.bitCount(lowMask);
		int uc = Integer.bitCount(upperMask);
		return lc * (4096 + 2048 + 2048) + (light ? lc * 2048 : 0) + uc * 2048 + (full ? 256 : 0);
	}

	/**
	 * Converts one 1.7 inflated chunk payload (grouped lower block ids, metadata, block light,
	 * optional sky light, optional upper id nibbles, biomes) into the 1.8 chunk data layout
	 * expected by convertModernChunkDataTo19 (grouped 16-bit little-endian block states, block
	 * light, optional sky light, biomes). Block ids/metadata are combined into (id<<4)|meta.
	 */
	private static byte[] convert17ChunkTo18(byte[] inflated, int offset, int lowMask, int upperMask,
			boolean light, boolean full) {
		int lc = Integer.bitCount(lowMask);
		int uc = Integer.bitCount(upperMask);
		int lowerBase = offset;
		int metaBase = lowerBase + lc * 4096;
		int blockLightBase = metaBase + lc * 2048;
		int skyLightBase = blockLightBase + lc * 2048;
		int upperBase = skyLightBase + (light ? lc * 2048 : 0);
		int biomeBase = upperBase + uc * 2048;
		int end = biomeBase + (full ? 256 : 0);
		if (inflated == null || end > inflated.length) return null;
		ByteArrayOutputStream out = new ByteArrayOutputStream(lc * 8192 + lc * 2048 + (light ? lc * 2048 : 0) + (full ? 256 : 0));
		int sectionIndex = 0;
		int upperIndex = 0;
		byte[] states = new byte[8192];
		for (int section = 0; section < 16; section++) {
			if ((lowMask & (1 << section)) == 0) continue;
			int lowOff = lowerBase + sectionIndex * 4096;
			int metaOff = metaBase + sectionIndex * 2048;
			boolean hasUpper = (upperMask & (1 << section)) != 0;
			int upOff = hasUpper ? upperBase + upperIndex * 2048 : -1;
			if (hasUpper) upperIndex++;
			for (int i = 0; i < 4096; i++) {
				int id = inflated[lowOff + i] & 0xFF;
				if (hasUpper) id |= nibbleAt(inflated, upOff, i) << 8;
				int meta = nibbleAt(inflated, metaOff, i);
				int state = (id << 4) | meta;
				states[i << 1] = (byte) (state & 0xFF);
				states[(i << 1) + 1] = (byte) ((state >> 8) & 0xFF);
			}
			out.write(states, 0, 8192);
			sectionIndex++;
		}
		out.write(inflated, blockLightBase, lc * 2048);
		if (light) out.write(inflated, skyLightBase, lc * 2048);
		if (full) out.write(inflated, biomeBase, 256);
		return out.toByteArray();
	}

	/** Builds a 1.9+ worldChunk ParsedPacket from converted 1.8-style chunk data. */
	private ParsedPacket buildModernChunkPacket(Packet targetSingle, int chunkX, int chunkZ, int sections,
			byte[] data18, boolean includeSkyLight, Versions targetVer) {
		byte[] converted = convertModernChunkDataTo19(data18, sections, true, includeSkyLight,
				targetVer.protocolNumber >= 393);
		if (converted == null) return null;
		Map<String, List<Object>> fields = new LinkedHashMap<String, List<Object>>();
		addValue(fields, "chunkX", Integer.valueOf(chunkX));
		addValue(fields, "chunkZ", Integer.valueOf(chunkZ));
		addValue(fields, "full", Byte.valueOf((byte) 1));
		addValue(fields, "sections", Integer.valueOf(sections));
		addValue(fields, "dataLength", Integer.valueOf(converted.length));
		addValue(fields, "data", converted);
		List<Object> values = new ArrayList<Object>();
		Map<String, Object> overrides = new LinkedHashMap<String, Object>();
		Map<String, Integer> used = new HashMap<String, Integer>();
		if (targetSingle.layout != null) buildLayout(targetSingle.layout, fields, overrides, values, used);
		else buildFlat(targetSingle, fields, overrides, values, used);
		ParsedPacket out = new ParsedPacket();
		out.packet = targetSingle;
		out.values = values;
		return out;
	}

	/** Splits a 1.7 bulk worldChunks packet (zlib-compressed 1.7 chunk data) into 1.9+ worldChunk packets. */
	private ParsedPacket translate17BulkChunks(ParsedPacket source, Versions srcVer, Versions dstVer,
			String state, String flow, Packet targetSingle) {
		if (source.values.size() < 4) return null;
		int count = ((Number) source.values.get(0)).intValue();
		int lightByte = ((Number) source.values.get(2)).intValue();
		if (!(source.values.get(3) instanceof byte[])) return null;
		byte[] compressed = (byte[]) source.values.get(3);
		if (count < 0 || count > 65536 || source.values.size() < 4 + count * 4) return null;
		boolean light = lightByte != 0;
		int[] xs = new int[count], zs = new int[count], lows = new int[count], uppers = new int[count];
		int total = 0;
		for (int i = 0; i < count; i++) {
			int base = 4 + i * 4;
			xs[i] = ((Number) source.values.get(base)).intValue();
			zs[i] = ((Number) source.values.get(base + 1)).intValue();
			lows[i] = ((Number) source.values.get(base + 2)).intValue() & 0xFFFF;
			uppers[i] = ((Number) source.values.get(base + 3)).intValue() & 0xFFFF;
			int size = size17Chunk(lows[i], uppers[i], light, true);
			if (size < 0 || total > Integer.MAX_VALUE - size) return null;
			total += size;
		}
		byte[] inflated = inflateZlib(compressed, total);
		if (inflated == null) return null;
		int off = 0;
		ParsedPacket first = null;
		List<ParsedPacket> extras = new ArrayList<ParsedPacket>();
		for (int i = 0; i < count; i++) {
			int size = size17Chunk(lows[i], uppers[i], light, true);
			byte[] data18 = convert17ChunkTo18(inflated, off, lows[i], uppers[i], light, true);
			off += size;
			if (data18 == null) continue;
			ParsedPacket out = buildModernChunkPacket(targetSingle, xs[i], zs[i], lows[i], data18, light, dstVer);
			if (out == null) continue;
			if (first == null) first = out;
			else extras.add(out);
		}
		if (first == null) return null;
		if (!extras.isEmpty()) first.followUps = extras;
		return first;
	}

	/** Builds a translated packet from canonical fields/overrides using the target's layout. */
	private ParsedPacket buildTranslatedPacket(Packet targetPacket, Map<String, List<Object>> fields,
			Map<String, Object> overrides) {
		List<Object> values = new ArrayList<Object>();
		Map<String, Integer> used = new HashMap<String, Integer>();
		if (targetPacket.layout != null) buildLayout(targetPacket.layout, fields, overrides, values, used);
		else buildFlat(targetPacket, fields, overrides, values, used);
		ParsedPacket out = new ParsedPacket();
		out.packet = targetPacket;
		out.values = values;
		try {
			out.rawData = PacketCodec.frame(targetPacket, values, -1);
		} catch (RuntimeException e) {
			out.rawData = null;
		}
		return out;
	}

	/** Compresses bytes into a standard zlib stream (what 1.7 chunk packets carry on the wire). */
	private static byte[] deflateZlib(byte[] raw) {
		Deflater deflater = new Deflater();
		try {
			deflater.setInput(raw);
			deflater.finish();
			ByteArrayOutputStream out = new ByteArrayOutputStream(Math.max(64, raw.length / 4));
			byte[] buf = new byte[8192];
			while (!deflater.finished()) {
				int n = deflater.deflate(buf);
				if (n <= 0) break;
				out.write(buf, 0, n);
			}
			return out.toByteArray();
		} finally {
			deflater.end();
		}
	}

	/**
	 * Converts a 1.8-layout chunk payload (grouped 16-bit block states, block light, optional sky
	 * light, optional biomes) into a 1.7 inflated chunk payload (grouped lower block ids, metadata
	 * nibbles, block light, optional sky light, optional upper-id nibbles, optional biomes).
	 * {@code outUpperMask[0]} receives the section mask of sections that carry non-zero upper ids.
	 */
	private static byte[] convert18ChunkTo17(byte[] data18, int lowMask, boolean full, boolean hasSky,
			int[] outUpperMask) {
		int lc = Integer.bitCount(lowMask);
		int per = 8192 + 2048 + (hasSky ? 2048 : 0);
		if (data18 == null || data18.length != lc * per + (full ? 256 : 0)) return null;
		int[] states = new int[lc * 4096];
		int stateBase = 0;
		int upperMask = 0;
		int sectionIndex = 0;
		for (int section = 0; section < 16; section++) {
			if ((lowMask & (1 << section)) == 0) continue;
			boolean upper = false;
			for (int k = 0; k < 4096; k++) {
				int state = (data18[stateBase + (k << 1)] & 0xFF)
						| ((data18[stateBase + (k << 1) + 1] & 0xFF) << 8);
				states[sectionIndex * 4096 + k] = state;
				if ((state >> 12) != 0) upper = true;
			}
			if (upper) upperMask |= 1 << section;
			stateBase += 8192;
			sectionIndex++;
		}
		int blockLightBase = lc * 8192;
		int skyLightBase = blockLightBase + lc * 2048;
		int upperCount = Integer.bitCount(upperMask);
		int outLen = lc * (4096 + 2048 + 2048) + (hasSky ? lc * 2048 : 0) + upperCount * 2048
				+ (full ? 256 : 0);
		byte[] out = new byte[outLen];
		int pos = 0;
		// lower 8 bits of block id (state >> 4)
		for (int s = 0; s < lc; s++) {
			for (int k = 0; k < 4096; k++) {
				out[pos++] = (byte) ((states[s * 4096 + k] >> 4) & 0xFF);
			}
		}
		// metadata nibbles
		for (int s = 0; s < lc; s++) {
			int off = pos;
			for (int k = 0; k < 4096; k++) putNibble(out, off, k, states[s * 4096 + k] & 0xF);
			pos += 2048;
		}
		// block light
		System.arraycopy(data18, blockLightBase, out, pos, lc * 2048);
		pos += lc * 2048;
		if (hasSky) {
			System.arraycopy(data18, skyLightBase, out, pos, lc * 2048);
			pos += lc * 2048;
		}
		// upper id nibbles for sections flagged in upperMask
		int sIndex = 0;
		for (int section = 0; section < 16; section++) {
			if ((lowMask & (1 << section)) == 0) continue;
			if ((upperMask & (1 << section)) != 0) {
				int off = pos;
				for (int k = 0; k < 4096; k++) {
					putNibble(out, off, k, (states[sIndex * 4096 + k] >> 12) & 0xF);
				}
				pos += 2048;
			}
			sIndex++;
		}
		if (full) {
			System.arraycopy(data18, lc * per, out, pos, 256);
			pos += 256;
		}
		if (outUpperMask != null) outUpperMask[0] = upperMask;
		return pos == outLen ? out : null;
	}

	/** 1.7 bulk worldChunks (zlib-compressed 1.7 chunks) -> 1.8 bulk worldChunks (raw 1.8 chunks). */
	private ParsedPacket translate17BulkTo18Bulk(ParsedPacket source, Versions dstVer, String state,
			String flow) {
		Packet targetBulk = dstVer.getPacket(PacketType.worldChunks, state, flow);
		if (targetBulk == null || source.values.size() < 4) return null;
		int count = ((Number) source.values.get(0)).intValue();
		int lightByte = ((Number) source.values.get(2)).intValue();
		if (!(source.values.get(3) instanceof byte[])) return null;
		byte[] compressed = (byte[]) source.values.get(3);
		if (count < 0 || count > 65536 || source.values.size() < 4 + count * 4) return null;
		boolean light = lightByte != 0;
		int[] xs = new int[count], zs = new int[count], lows = new int[count], uppers = new int[count];
		int total = 0;
		for (int i = 0; i < count; i++) {
			int base = 4 + i * 4;
			xs[i] = ((Number) source.values.get(base)).intValue();
			zs[i] = ((Number) source.values.get(base + 1)).intValue();
			lows[i] = ((Number) source.values.get(base + 2)).intValue() & 0xFFFF;
			uppers[i] = ((Number) source.values.get(base + 3)).intValue() & 0xFFFF;
			int size = size17Chunk(lows[i], uppers[i], light, true);
			if (size < 0 || total > Integer.MAX_VALUE - size) return null;
			total += size;
		}
		byte[] inflated = inflateZlib(compressed, total);
		if (inflated == null) return null;
		ByteArrayOutputStream data = new ByteArrayOutputStream(total);
		int off = 0;
		for (int i = 0; i < count; i++) {
			int size = size17Chunk(lows[i], uppers[i], light, true);
			byte[] data18 = convert17ChunkTo18(inflated, off, lows[i], uppers[i], light, true);
			off += size;
			if (data18 == null) return null;
			data.write(data18, 0, data18.length);
		}
		Map<String, List<Object>> fields = new LinkedHashMap<String, List<Object>>();
		Map<String, Object> overrides = new LinkedHashMap<String, Object>();
		addValue(fields, "light", Byte.valueOf((byte) (light ? 1 : 0)));
		addValue(fields, "count", Integer.valueOf(count));
		for (int i = 0; i < count; i++) {
			addValue(fields, "chunkX", Integer.valueOf(xs[i]));
			addValue(fields, "chunkZ", Integer.valueOf(zs[i]));
			addValue(fields, "sections", Short.valueOf((short) lows[i]));
		}
		addValue(fields, "data", data.toByteArray());
		return buildTranslatedPacket(targetBulk, fields, overrides);
	}

	/** 1.8 bulk worldChunks (raw chunks) -> 1.7 bulk worldChunks (zlib-compressed 1.7 chunks). */
	private ParsedPacket translate18BulkTo17Bulk(ParsedPacket source, Versions dstVer, String state,
			String flow) {
		Packet targetBulk = dstVer.getPacket(PacketType.worldChunks, state, flow);
		if (targetBulk == null || source.values.size() < 4) return null;
		int idx = 0;
		Object lightVal = source.values.get(idx++);
		boolean light = lightVal instanceof Boolean ? ((Boolean) lightVal).booleanValue()
				: lightVal instanceof Number && ((Number) lightVal).intValue() != 0;
		int count = ((Number) source.values.get(idx++)).intValue();
		if (count < 0 || count > 65536 || source.values.size() < idx + count * 3) return null;
		int[] xs = new int[count], zs = new int[count], masks = new int[count];
		for (int i = 0; i < count; i++) {
			xs[i] = ((Number) source.values.get(idx++)).intValue();
			zs[i] = ((Number) source.values.get(idx++)).intValue();
			masks[i] = ((Number) source.values.get(idx++)).intValue() & 0xFFFF;
		}
		if (idx >= source.values.size() || !(source.values.get(idx) instanceof byte[])) return null;
		byte[] all = (byte[]) source.values.get(idx);
		ByteArrayOutputStream raw = new ByteArrayOutputStream(all.length);
		int[] uppers = new int[count];
		int off = 0;
		for (int i = 0; i < count; i++) {
			int lc = Integer.bitCount(masks[i]);
			int perChunk = lc * (8192 + 2048 + (light ? 2048 : 0)) + 256;
			if (perChunk < 256 || off + perChunk > all.length) return null;
			byte[] slice = Arrays.copyOfRange(all, off, off + perChunk);
			off += perChunk;
			int[] um = new int[1];
			byte[] payload = convert18ChunkTo17(slice, masks[i], true, light, um);
			if (payload == null) return null;
			uppers[i] = um[0];
			raw.write(payload, 0, payload.length);
		}
		byte[] compressed = deflateZlib(raw.toByteArray());
		Map<String, List<Object>> fields = new LinkedHashMap<String, List<Object>>();
		Map<String, Object> overrides = new LinkedHashMap<String, Object>();
		addValue(fields, "count", Short.valueOf((short) count));
		addValue(fields, "size", Integer.valueOf(compressed.length));
		addValue(fields, "light", Byte.valueOf((byte) (light ? 1 : 0)));
		addValue(fields, "data", compressed);
		for (int i = 0; i < count; i++) {
			addValue(fields, "chunkX", Integer.valueOf(xs[i]));
			addValue(fields, "chunkZ", Integer.valueOf(zs[i]));
			addValue(fields, "sectionsWithData", Short.valueOf((short) masks[i]));
			addValue(fields, "sectionsWithBlockIdsUpper", Short.valueOf((short) uppers[i]));
		}
		return buildTranslatedPacket(targetBulk, fields, overrides);
	}

	/**
	 * Decodes a 1.9-1.13.2 paletted chunk payload into the 1.8 layout (grouped 16-bit block
	 * states, block light, optional sky light, optional biomes) so legacy 1.7/1.8 clients can
	 * consume chunks from modern servers. Block state ids are kept numeric (direct mode does
	 * not remap content ids).
	 */
	private static byte[] convertModernChunk19To18(byte[] data, int sectionsMask, boolean full,
			boolean hasSky, boolean intBiomes) {
		if (data == null) return null;
		try {
			ByteBuffer in = ByteBuffer.wrap(data);
			int lc = Integer.bitCount(sectionsMask & 0xFFFF);
			int per = 8192 + 2048 + (hasSky ? 2048 : 0);
			byte[] out = new byte[lc * per + (full ? 256 : 0)];
			int lightBase = lc * 8192;
			int skyBase = lightBase + lc * 2048;
			int sectionIndex = 0;
			for (int section = 0; section < 16; section++) {
				if ((sectionsMask & (1 << section)) == 0) continue;
				int bits = in.get() & 0xFF;
				int[] palette = null;
				int paletteSize = 0;
				if (bits <= 8) {
					paletteSize = Utils.readVarInt(in);
					if (paletteSize < 0 || paletteSize > 4096) return null;
					palette = new int[paletteSize];
					for (int k = 0; k < paletteSize; k++) palette[k] = Utils.readVarInt(in);
				}
				int longCount = Utils.readVarInt(in);
				int expected = bits <= 8 ? (bits == 0 ? 0 : 64 * bits) : 64 * bits;
				if (longCount < 0 || longCount != expected || in.remaining() < longCount * 8) return null;
				long[] storage = new long[longCount];
				for (int k = 0; k < longCount; k++) storage[k] = in.getLong();
				int stateBase = sectionIndex * 8192;
				if (bits == 0) {
					int state = paletteSize > 0 ? palette[0] : 0;
					for (int k = 0; k < 4096; k++) {
						out[stateBase + (k << 1)] = (byte) (state & 0xFF);
						out[stateBase + (k << 1) + 1] = (byte) ((state >> 8) & 0xFF);
					}
				} else {
					boolean global = bits >= 9;
					long mask = (1L << bits) - 1L;
					for (int k = 0; k < 4096; k++) {
						int val = bitStorageGet(storage, bits, mask, k);
						int state = global ? val : (val < paletteSize ? palette[val] : 0);
						// Direct mode leaves content ids untouched; the layout carrier is 16-bit.
						state &= 0xFFFF;
						out[stateBase + (k << 1)] = (byte) (state & 0xFF);
						out[stateBase + (k << 1) + 1] = (byte) ((state >> 8) & 0xFF);
					}
				}
				if (in.remaining() < 2048 + (hasSky ? 2048 : 0)) return null;
				in.get(out, lightBase + sectionIndex * 2048, 2048);
				if (hasSky) in.get(out, skyBase + sectionIndex * 2048, 2048);
				sectionIndex++;
			}
			if (full) {
				int biomeOff = lc * per;
				if (intBiomes) {
					if (in.remaining() < 1024) return null;
					for (int i = 0; i < 256; i++) out[biomeOff + i] = (byte) (in.getInt() & 0xFF);
				} else {
					if (in.remaining() < 256) return null;
					in.get(out, biomeOff, 256);
				}
			}
			return out;
		} catch (RuntimeException e) {
			return null;
		}
	}

	/** Known legacy (pre-1.13) plugin channel -> 1.13+ Identifier equivalents. */
	private static final String[][] LEGACY_PLUGIN_CHANNELS = {
			{ "MC|Brand", "minecraft:brand" },
			{ "MC|TrList", "minecraft:trader_list" },
			{ "MC|BOpen", "minecraft:book_open" },
	};

	/**
	 * Maps the option-bearing particle registry ids across the 1.14 particle additions:
	 * 1.13 and older: block=3, dust=11, falling_dust=20, item=27;
	 * 1.14+: block=3, dust=14, falling_dust=23, item=32.
	 */
	private static int mapMetadataParticleType(int sourceProtocol, int targetProtocol, int particleType) {
		boolean sourceOld = sourceProtocol < 477;
		boolean targetOld = targetProtocol < 477;
		if (sourceOld == targetOld) return particleType;
		if (sourceOld) {
			if (particleType == 11) return 14;
			if (particleType == 20) return 23;
			if (particleType == 27) return 32;
		} else {
			if (particleType == 14) return 11;
			if (particleType == 23) return 20;
			if (particleType == 32) return 27;
		}
		return particleType;
	}

	/**
	 * Maps a plugin-message channel between the legacy free-form string form and the 1.13+
	 * Identifier form. Returns the original channel when no conversion is needed.
	 */
	private static String mapPluginChannel(String channel, boolean toIdentifier) {
		if (channel == null) return null;
		if (toIdentifier) {
			for (String[] pair : LEGACY_PLUGIN_CHANNELS) {
				if (pair[0].equalsIgnoreCase(channel)) return pair[1];
			}
			if (isValidIdentifier(channel)) return channel;
			// Unknown legacy plugin channel: sanitize to a valid minecraft: path so the 1.13+
			// Identifier parser does not reject the packet outright.
			String base = channel.regionMatches(true, 0, "MC|", 0, 3) ? channel.substring(3) : channel;
			StringBuilder sb = new StringBuilder(base.length() + 1);
			for (int i = 0; i < base.length(); i++) {
				char c = Character.toLowerCase(base.charAt(i));
				boolean ok = (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')
						|| c == '/' || c == '.' || c == '_' || c == '-';
				sb.append(ok ? c : '_');
			}
			if (sb.length() == 0) sb.append("unknown");
			return "minecraft:" + sb;
		}
		for (String[] pair : LEGACY_PLUGIN_CHANNELS) {
			if (pair[1].equalsIgnoreCase(channel)) return pair[0];
		}
		return channel;
	}

	private static boolean isValidIdentifier(String s) {
		int colon = s.indexOf(':');
		if (colon <= 0 || colon == s.length() - 1 || s.indexOf(':', colon + 1) >= 0) return false;
		for (int i = 0; i < s.length(); i++) {
			if (i == colon) continue;
			char c = s.charAt(i);
			boolean ns = i < colon
					? ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '.' || c == '_' || c == '-')
					: ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '/' || c == '.' || c == '_' || c == '-');
			if (!ns) return false;
		}
		return true;
	}

	/** 18w01a..1.13-pre3 full chunk data (trailing 256 byte biomes) -> 1.13-pre4+ (trailing 256 int biomes). */
	private static byte[] convertModernByteBiomesToInts(byte[] data, boolean full) {
		if (!full || data == null || data.length < 256) return data;
		int biomeStart = data.length - 256;
		byte[] out = new byte[data.length + 768];
		System.arraycopy(data, 0, out, 0, biomeStart);
		int p = biomeStart;
		for (int i = 0; i < 256; i++) {
			int b = data[biomeStart + i] & 0xFF;
			out[p++] = (byte) (b >>> 24);
			out[p++] = (byte) (b >>> 16);
			out[p++] = (byte) (b >>> 8);
			out[p++] = (byte) b;
		}
		return out;
	}

	/** Optional block-state remap callback used while rewriting chunk palettes. */
	private interface StateRemapper {
		int remap(int state);
	}

	/**
	 * Converts an 18w01a..1.13.2 paletted chunk data blob into the 1.14+ chunk data format:
	 * each present section becomes [short nonAirBlockCount, paletted container bytes]
	 * (payload/light arrays removed) and the full-chunk biome tail becomes 256 big-endian ints.
	 * Parses each paletted container to locate the light arrays and count non-air blocks. When
	 * {@code stateRemapper} is non-null (full translation with loaded block lists), palette state
	 * ids are rewritten to the target version's block-state ids; without it they are copied
	 * verbatim (direct mode).
	 */
	private static byte[] convertModernChunkTo114(byte[] data, int sectionsMask, boolean full,
			boolean includeSkyLight, boolean intBiomes, StateRemapper stateRemapper) {
		try {
			ByteBuffer in = ByteBuffer.wrap(data);
			ByteArrayOutputStream out = new ByteArrayOutputStream(data.length + 6144);
			for (int section = 0; section < 16; section++) {
				if ((sectionsMask & (1 << section)) == 0) continue;
				int start = in.position();
				int bits = in.get() & 0xFF;
				int[] palette = null;
				int paletteSize = 0;
				if (bits <= 8) {
					paletteSize = Utils.readVarInt(in);
					if (paletteSize < 0 || paletteSize > 4096) return null;
					palette = new int[paletteSize];
					for (int k = 0; k < paletteSize; k++) {
						int state = Utils.readVarInt(in);
						palette[k] = stateRemapper == null ? state : stateRemapper.remap(state);
					}
				}
				int longCount = Utils.readVarInt(in);
				int expectedLongs = bits == 0 ? 0 : 64 * bits;
				if (longCount != expectedLongs || in.remaining() < longCount * 8) return null;
				long[] storage = new long[longCount];
				for (int k = 0; k < longCount; k++) storage[k] = in.getLong();
				int end = in.position();
				int nonAir = 0;
				int[] states = null;
				if (bits > 0) {
					boolean global = bits >= 9;
					long mask = (1L << bits) - 1L;
					states = new int[4096];
					for (int idx = 0; idx < 4096; idx++) {
						int val = bitStorageGet(storage, bits, mask, idx);
						int state = global ? val : (val < paletteSize ? palette[val] : 0);
						if (global && stateRemapper != null) state = stateRemapper.remap(state);
						states[idx] = state;
						if (state != 0) nonAir++;
					}
				} else if (paletteSize > 0 && palette[0] != 0) {
					nonAir = 4096;
				}
				out.write((nonAir >>> 8) & 0xFF);
				out.write(nonAir & 0xFF);
				if (stateRemapper == null) {
					out.write(data, start, end - start);
				} else if (bits <= 8) {
					out.write(bits);
					writeVarIntBytes(out, paletteSize);
					for (int k = 0; k < paletteSize; k++) writeVarIntBytes(out, palette[k]);
					writeVarIntBytes(out, longCount);
					for (int k = 0; k < longCount; k++) writeLongBE(out, storage[k]);
				} else {
					int maxState = 0;
					for (int state : states) {
						if (state > maxState) maxState = state;
					}
					int newBits = bits;
					while (newBits < 31 && (1L << newBits) <= maxState) newBits++;
					long[] packed = new long[64 * newBits];
					for (int idx = 0; idx < 4096; idx++) bitStorageSet(packed, newBits, idx, states[idx]);
					out.write(newBits);
					writeVarIntBytes(out, packed.length);
					for (int k = 0; k < packed.length; k++) writeLongBE(out, packed[k]);
				}
				in.position(end + 2048 + (includeSkyLight ? 2048 : 0));
			}
			if (full) {
				byte[] biomes = new byte[1024];
				if (intBiomes) {
					if (in.remaining() < 1024) return null;
					in.get(biomes);
				} else {
					if (in.remaining() < 256) return null;
					for (int i = 0; i < 256; i++) {
						biomes[i * 4] = 0;
						biomes[i * 4 + 1] = 0;
						biomes[i * 4 + 2] = 0;
						biomes[i * 4 + 3] = in.get();
					}
				}
				out.write(biomes, 0, biomes.length);
			}
			return out.toByteArray();
		} catch (RuntimeException e) {
			return null;
		}
	}

	private static void writeVarIntBytes(ByteArrayOutputStream out, int value) {
		while ((value & ~0x7F) != 0) {
			out.write((value & 0x7F) | 0x80);
			value >>>= 7;
		}
		out.write(value);
	}

	private static void writeLongBE(ByteArrayOutputStream out, long value) {
		for (int shift = 56; shift >= 0; shift -= 8) out.write((int) (value >>> shift) & 0xFF);
	}

	/** Sets entry {@code index} in a {@code BitStorage} packed long array (inverse of bitStorageGet). */
	private static void bitStorageSet(long[] data, int bits, int index, int value) {
		if (bits <= 0 || index < 0 || index >= 4096) return;
		long mask = (1L << bits) - 1L;
		long v = ((long) value) & mask;
		int bitIndex = index * bits;
		int startLong = bitIndex >> 6;
		int endLong = ((index + 1) * bits - 1) >> 6;
		int offset = bitIndex & 63;
		if (startLong == endLong) {
			long m = mask << offset;
			data[startLong] = (data[startLong] & ~m) | ((v << offset) & m);
			return;
		}
		int lowBits = 64 - offset;
		long lowMask = (1L << lowBits) - 1L;
		data[startLong] = (data[startLong] & ~(lowMask << offset)) | ((v << offset) & (lowMask << offset));
		int highBits = bits - lowBits;
		long highMask = (1L << highBits) - 1L;
		data[endLong] = (data[endLong] & ~highMask) | ((v >>> lowBits) & highMask);
	}

	/** Reads entry {@code index} from a {@code BitStorage} packed long array (same layout as BitStorage.get). */
	private static int bitStorageGet(long[] data, int bits, long mask, int index) {
		int bitIndex = index * bits;
		int startLong = bitIndex >> 6;
		int endLong = (index + 1) * bits - 1 >> 6;
		int offset = bitIndex & 63;
		if (startLong == endLong) return (int) (data[startLong] >>> offset & mask);
		int shift = 64 - offset;
		return (int) ((data[startLong] >>> offset | data[endLong] << shift) & mask);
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
	/**
	 * True for the 1.9-style SyncedData metadata wire format. 1.9 through 1.13.2 keep the same
	 * [byte slot, VarInt serializer, value ... 0xFF] layout. 1.12.2 appends NBT_COMPOUND as
	 * serializer 13; 18w01a (protocol 352) inserts OPTIONAL_TEXT_SERIALIZER at serializer 5,
	 * shifting serializer ids >= 5 by +1 (ITEM_STACK 6, BOOLEAN 7, ROTATION 8, BLOCK_POS 9,
	 * OPTIONAL_BLOCK_POS 10, DIRECTION 11, UUID 12, OPTIONAL_BLOCK_STATE 13, NBT_COMPOUND 14).
	 * 1.14+ changes the format again and is outside this range.
	 */
	private static boolean usesModernMetadata19(Versions ver) {
		if (ver == null) return false;
		int p = ver.protocolNumber;
		return p >= 107 && p <= 404;
	}

	/** True for the paletted chunk section payload (1.9 through 1.13.2 share this format; 1.13 biomes are ints). */
	private static boolean usesPalettedChunk19(Versions ver) {
		return usesModernMetadata19(ver);
	}

	private byte[] encodeModernMetadata(Object[] entries, int entityKind, Versions targetVer) {
		// 1.9+ replaced the 1.8 SyncedData entry layout (type<<5|id, 0x7F terminator, fixed
		// short/int fields) with [byte id, serializer id, serializer value] ... 0xFF and a
		// completely different slot-id layout per entity class. 1.10.2 adds Entity id 5
		// (NO_GRAVITY), shifting all LivingEntity-and-below attribute ids by +1.
		if (usesModernMetadata19(targetVer)) {
			// 1.10+ added Entity id 5 (NO_GRAVITY), shifting LivingEntity-and-below ids by +1.
			int slotShift = targetVer.protocolNumber >= 210 ? 1 : 0;
			// 18w01a (protocol 352) inserted OPTIONAL_TEXT_SERIALIZER at serializer id 5,
			// shifting all later ids; 1.12.2/17w50a still have the unshifted ids.
			int serializerShift = targetVer.protocolNumber >= 352 ? 1 : 0;
			return encodeModernMetadata19(entries, entityKind, slotShift, serializerShift);
		}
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

	/**
	 * Encodes legacy DataWatcher entries into the 1.9-1.9.4 SyncedData layout:
	 * [byte id, byte serializer-id, value] ... 0xFF. Serializer ids: 0 Byte, 1 VarInt Int,
	 * 2 Float, 3 String, 4 Text, 5 Slot, 6 Boolean, 7 Rotation(3 floats), 8 BlockPos long,
	 * 9 Optional BlockPos, 10 Direction, 11 Optional UUID, 12 Optional BlockState (VarInt).
	 */
	private byte[] encodeModernMetadata19(Object[] entries, int entityKind, int slotShift, int serializerShift) {
		Map<Integer, Object[]> byId = new LinkedHashMap<Integer, Object[]>();
		if (entries != null) {
			for (Object o : entries) {
				if (!(o instanceof Object[]) || ((Object[]) o).length < 3) continue;
				Object[] e = (Object[]) o;
				byId.put(Integer.valueOf(((Number) e[1]).intValue()), new Object[] { e[2], Integer.valueOf(((Number) e[0]).intValue()) });
			}
		}
		boolean livingKind = entityKind == -1 || (entityKind >= 48 && entityKind <= 63)
				|| (entityKind >= 90 && entityKind <= 99) || entityKind == 120;
		boolean passiveKind = entityKind == 90 || entityKind == 91 || entityKind == 92 || entityKind == 93
				|| entityKind == 95 || entityKind == 96 || entityKind == 98 || entityKind == 120;
		ByteArrayOutputStream bytes = new ByteArrayOutputStream();
		try {
			DataOutputStream out = new DataOutputStream(bytes);
			Object[] e;
			if ((e = byId.get(Integer.valueOf(0))) != null) {
				out.writeByte(0); out.writeByte(0); out.writeByte(((Number) e[0]).byteValue());
			}
			if ((e = byId.get(Integer.valueOf(1))) != null) {
				out.writeByte(1); out.writeByte(1); writeVarIntOut(out, ((Number) e[0]).intValue());
			}
			if (livingKind && (e = byId.get(Integer.valueOf(8))) != null) {
				// 12w07b MobEntity id8 status-effect color Int -> Living EFFECT_PARTICLES_COLOR(Integer).
				out.writeByte(7 + slotShift); out.writeByte(1); writeVarIntOut(out, ((Number) e[0]).intValue());
			}
			if (passiveKind && (e = byId.get(Integer.valueOf(12))) != null) {
				// 12w07b PassiveEntity id12 age Int -> CHILD Boolean.
				out.writeByte(11 + slotShift); out.writeByte(6 + serializerShift); out.writeByte(((Number) e[0]).intValue() < 0 ? 1 : 0);
			}
			switch (entityKind) {
			case 120: // Villager: profession Int -> VILLAGER_DATA Integer
				if ((e = byId.get(Integer.valueOf(16))) != null) { out.writeByte(12 + slotShift); out.writeByte(1); writeVarIntOut(out, ((Number) e[0]).intValue()); }
				break;
			case 90: // Pig: saddle Byte -> SADDLED Boolean
				if ((e = byId.get(Integer.valueOf(16))) != null) { out.writeByte(12 + slotShift); out.writeByte(6 + serializerShift); out.writeByte(((Number) e[0]).intValue() != 0 ? 1 : 0); }
				break;
			case 91: // Sheep: color/sheared Byte -> COLOR Byte
				if ((e = byId.get(Integer.valueOf(16))) != null) { out.writeByte(12 + slotShift); out.writeByte(0); out.writeByte(((Number) e[0]).byteValue()); }
				break;
			case 58: { // Enderman: id16 block id + id17 metadata -> CARRIED_BLOCK Optional BlockState
				Object[] bid = byId.get(Integer.valueOf(16));
				Object[] bmeta = byId.get(Integer.valueOf(17));
				if (bid != null || bmeta != null) {
					int id = bid == null ? 0 : ((Number) bid[0]).intValue() & 0xFF;
					int meta = bmeta == null ? 0 : ((Number) bmeta[0]).intValue() & 0xF;
					int state = id == 0 ? 0 : ((id << 4) | meta);
					out.writeByte(11 + slotShift); out.writeByte(12 + serializerShift); writeVarIntOut(out, state);
				}
				break;
			}
			case 50: // Creeper: fuse Byte -> FUSE_SPEED Integer; powered Byte -> CHARGED Boolean
				if ((e = byId.get(Integer.valueOf(16))) != null) { out.writeByte(11 + slotShift); out.writeByte(1); writeVarIntOut(out, ((Number) e[0]).intValue()); }
				if ((e = byId.get(Integer.valueOf(17))) != null) { out.writeByte(12 + slotShift); out.writeByte(6 + serializerShift); out.writeByte(((Number) e[0]).intValue() != 0 ? 1 : 0); }
				break;
			case 56: // Ghast: charging Byte -> CHARGING Boolean
				if ((e = byId.get(Integer.valueOf(16))) != null) { out.writeByte(11 + slotShift); out.writeByte(6 + serializerShift); out.writeByte(((Number) e[0]).intValue() != 0 ? 1 : 0); }
				break;
			case 61: // Blaze: flags Byte -> BLAZE_FLAGS Byte
				if ((e = byId.get(Integer.valueOf(16))) != null) { out.writeByte(11 + slotShift); out.writeByte(0); out.writeByte(((Number) e[0]).byteValue()); }
				break;
			case 55: case 62: // Slime / MagmaCube: size Byte -> SIZE Integer
				if ((e = byId.get(Integer.valueOf(16))) != null) { out.writeByte(11 + slotShift); out.writeByte(1); writeVarIntOut(out, ((Number) e[0]).intValue()); }
				break;
			case 52: case 59: // Spider / CaveSpider: flags Byte -> SPIDER_FLAGS Byte
				if ((e = byId.get(Integer.valueOf(16))) != null) { out.writeByte(11 + slotShift); out.writeByte(0); out.writeByte(((Number) e[0]).byteValue()); }
				break;
			case 95: case 98: { // Tameable (wolf/ocelot): flags Byte -> TAMEABLE_FLAGS; owner String -> OWNER_UUID
				if ((e = byId.get(Integer.valueOf(16))) != null) { out.writeByte(12 + slotShift); out.writeByte(0); out.writeByte(((Number) e[0]).byteValue()); }
				if ((e = byId.get(Integer.valueOf(17))) != null) {
					String owner = String.valueOf(e[0]);
					out.writeByte(13 + slotShift); out.writeByte(11 + serializerShift);
					if (owner.isEmpty()) {
						out.writeByte(0);
					} else {
						java.util.UUID uuid = java.util.UUID.nameUUIDFromBytes(("OfflinePlayer:" + owner)
								.getBytes(StandardCharsets.UTF_8));
						out.writeByte(1);
						out.writeLong(uuid.getMostSignificantBits());
						out.writeLong(uuid.getLeastSignificantBits());
					}
				}
				if (entityKind == 95 && (e = byId.get(Integer.valueOf(18))) != null) {
					out.writeByte(14 + slotShift); out.writeByte(2); out.writeFloat(((Number) e[0]).floatValue());
				} else if (entityKind == 98 && (e = byId.get(Integer.valueOf(18))) != null) {
					out.writeByte(14 + slotShift); out.writeByte(1); writeVarIntOut(out, ((Number) e[0]).intValue());
				}
				break;
			}
			case 41: // Boat: id17 ticks, id18 side, id19 damage
			case 40: // Minecart: same ids
				if ((e = byId.get(Integer.valueOf(17))) != null) { out.writeByte(5 + slotShift); out.writeByte(1); writeVarIntOut(out, ((Number) e[0]).intValue()); }
				if ((e = byId.get(Integer.valueOf(18))) != null) { out.writeByte(6 + slotShift); out.writeByte(1); writeVarIntOut(out, ((Number) e[0]).intValue()); }
				if ((e = byId.get(Integer.valueOf(19))) != null) { out.writeByte(7 + slotShift); out.writeByte(2); out.writeFloat(((Number) e[0]).floatValue()); }
				break;
			case -1: // Player: id16 skin/model flags Byte -> MODEL_PARTS Byte
				if ((e = byId.get(Integer.valueOf(16))) != null) { out.writeByte(12 + slotShift); out.writeByte(0); out.writeByte(((Number) e[0]).byteValue()); }
				break;
			default:
				break;
			}
			out.writeByte(0xFF);
			out.flush();
		} catch (IOException ex) {
			return new byte[] { (byte) 0xFF };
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

	/** Builds the NBT text-component ({text:"..."}) used by 1.20.3+/26.x chat and disconnect packets. */
	private static Nbt legacyTextToNbtComponent(String text) {
		List<Object> children = new ArrayList<Object>();
		children.add(new Nbt(Nbt.TAG_STRING, "text", text == null ? "" : text));
		return new Nbt(Nbt.TAG_COMPOUND, "", children);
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

	/** True for the 1.8-1.8.9 single-chunk packet shape [chunkX, chunkZ, full, short sections, byte[] data]. */
	private static boolean is18ChunkTarget(Packet packet) {
		if (packet == null || packet.layout != null || packet.argsDesc == null) return false;
		int si = packet.argsDesc.indexOf("sections");
		int di = packet.argsDesc.indexOf("data");
		if (si < 0 || di < 0 || si >= packet.args.size() || di >= packet.args.size()) return false;
		return packet.args.get(si) == Short.TYPE && packet.args.get(di) == byte[].class;
	}

	/** True for packets whose target x/y/z fields are modern world-unit doubles. */
	private static boolean hasDoubleXYZ(Packet packet) {
		if (packet == null || packet.layout != null || packet.argsDesc == null) return false;
		int ix = packet.argsDesc.indexOf("x");
		int iy = packet.argsDesc.indexOf("y");
		int iz = packet.argsDesc.indexOf("z");
		return ix >= 0 && iy >= 0 && iz >= 0 && ix < packet.args.size() && iy < packet.args.size()
				&& iz < packet.args.size() && packet.args.get(ix) == Double.TYPE
				&& packet.args.get(iy) == Double.TYPE && packet.args.get(iz) == Double.TYPE;
	}

	/** True for 1.8-1.8.9 and 1.9+ section chunk packet shapes (1.9 adds dataLength; 1.9.3 adds block entities). */
	private static boolean isModernChunkTarget(Packet packet) {
		if (packet == null) return false;
		if (is18ChunkTarget(packet)) return true;
		return hasField(packet, "chunkX") && hasField(packet, "chunkZ") && hasField(packet, "full")
				&& hasField(packet, "sections") && hasField(packet, "dataLength") && hasField(packet, "data");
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

	/**
	 * Re-encodes a 1.8-layout chunk payload (all section block-state arrays, then all blocklight
	 * arrays, then all skylight arrays, then biomes) into the 1.9+ paletted chunk format:
	 * per section in mask order: [byte bitsPerBlock, palette (VarInt count + VarInt state ids),
	 * VarInt longCount + big-endian packed longs], blockLight 2048 bytes, optional skyLight 2048;
	 * then biomes 256 bytes on full chunks. State ids are the same blockId<<4|meta values the
	 * legacy chunk carried (1.9's Block.STATE_REGISTRY uses that numbering).
	 */
	private static byte[] convertModernChunkDataTo19(byte[] data18, int lowMask, boolean full,
			boolean includeSkyLight, boolean intBiomes) {
		if (data18 == null) return null;
		int lc = Integer.bitCount(lowMask);
		int perSection = 8192 + 2048 + (includeSkyLight ? 2048 : 0);
		if (data18.length != lc * perSection + (full ? 256 : 0)) return null;
		int blockLightBase = lc * 8192;
		int skyLightBase = blockLightBase + lc * 2048;
		ByteArrayOutputStream out = new ByteArrayOutputStream(lc * 4096 + (full ? 256 : 0));
		try {
			DataOutputStream dos = new DataOutputStream(out);
			int sectionIndex = 0;
			for (int section = 0; section < 16; section++) {
				if ((lowMask & (1 << section)) == 0) continue;
				int stateBase = sectionIndex * 8192;
				int[] states = new int[4096];
				LinkedHashMap<Integer, Integer> paletteMap = new LinkedHashMap<Integer, Integer>();
				int[] values = new int[4096];
				for (int k = 0; k < 4096; k++) {
					int state = (data18[stateBase + (k << 1)] & 0xFF)
							| ((data18[stateBase + (k << 1) + 1] & 0xFF) << 8);
					states[k] = state;
					Integer idx = paletteMap.get(Integer.valueOf(state));
					if (idx == null) {
						idx = Integer.valueOf(paletteMap.size());
						paletteMap.put(Integer.valueOf(state), idx);
					}
					values[k] = idx.intValue();
				}
				int unique = paletteMap.size();
				int bits = 4;
				while (bits < 8 && (1 << bits) < unique) bits++;
				if ((1 << bits) < unique) {
					// Vanilla sections never hit >256 distinct states; keep the palette 8-bit
					// safe form rather than emitting a mismatched global-palette long array.
					bits = 8;
				}
				dos.writeByte(bits);
				writeVarIntOut(dos, paletteMap.size());
				for (Integer stateKey : paletteMap.keySet()) {
					writeVarIntOut(dos, stateKey.intValue());
				}
				long mask = (1L << bits) - 1L;
				long[] raw = new long[(4096 * bits + 63) / 64];
				for (int index = 0; index < 4096; index++) {
					int value = values[index] & (int) mask;
					int bitPos = index * bits;
					int j = bitPos >>> 6;
					int k = ((index + 1) * bits - 1) >>> 6;
					int l = bitPos & 63;
					raw[j] = (raw[j] & ~(mask << l)) | (((long) value & mask) << l);
					if (j != k) {
						int m = 64 - l;
						int n = bits - m;
						raw[k] = (raw[k] >>> n << n) | (((long) value & mask) >>> m);
					}
				}
				writeVarIntOut(dos, raw.length);
				for (long v : raw) dos.writeLong(v);
				dos.write(data18, blockLightBase + sectionIndex * 2048, 2048);
				if (includeSkyLight) {
					dos.write(data18, skyLightBase + sectionIndex * 2048, 2048);
				}
				sectionIndex++;
			}
			if (full) {
				int biomeOff = lc * perSection;
				if (intBiomes) {
					for (int i = 0; i < 256; i++) {
						dos.writeInt(data18[biomeOff + i] & 0xFF);
					}
				} else {
					dos.write(data18, biomeOff, 256);
				}
			}
			dos.flush();
		} catch (IOException e) {
			return null;
		}
		return out.toByteArray();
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
		// 1.9+ clients acknowledge a teleport with a C2S acceptTeleport (VarInt id) instead of
		// echoing a position packet. Legacy servers require a position+look packet whose x/z and
		// minY (feet) match the teleport target before they set teleported=true and tick chunks.
		if (Packet.SERVERBOUND.equals(flow) && sourcePacket.packetType == PacketType.acceptTeleport
				&& !PacketCodec.isModernVersion(targetVer)) {
			Packet ack = targetVer.getPacket(PacketType.playerMovePositionAndAngles, state, flow);
			if (ack == null) ack = targetVer.getPacket(PacketType.playerMovePosition, state, flow);
			if (ack != null) return ack;
		}
		Packet target = targetVer.getPacket(sourcePacket.packetType, state, flow);
		if (target == null && (flow == null || Packet.BOTH.equals(flow))) {
			target = targetVer.getPacket(sourcePacket.packetType, state, Packet.SERVERBOUND);
			if (target == null) target = targetVer.getPacket(sourcePacket.packetType, state, Packet.CLIENTBOUND);
		}
		if (target == null) target = movementFallbackTarget(targetVer, sourcePacket, state, flow);
		// Semantic fallbacks for packet families that were replaced in newer protocols.
		if (target == null && Packet.CLIENTBOUND.equals(flow)) {
			if (sourcePacket.packetType == PacketType.chatMessage) {
				target = targetVer.getPacket(PacketType.systemChat, state, flow);
			} else if (sourcePacket.packetType == PacketType.addPlayer) {
				target = targetVer.getPacket(PacketType.addEntity, state, flow);
			}
		}
		return target;
	}

	/**
	 * Some versions only have a combined position+angles movement packet (for example a1.0.5 has
	 * no separate position, angles or on-ground-only packet). When the exact movement variant does
	 * not exist in the target, fall back to its combined packet; the world session fills the
	 * missing position/angles from the last known player state.
	 */
	private static Packet movementFallbackTarget(Versions targetVer, Packet sourcePacket, String state, String flow) {
		if (!isMovementPacketType(sourcePacket.packetType)) return null;
		boolean serverbound = Packet.SERVERBOUND.equals(flow);
		boolean clientbound = Packet.CLIENTBOUND.equals(flow);
		if (!serverbound && !clientbound) return null;
		if (serverbound) {
			Packet combined = targetVer.getPacket(PacketType.playerMovePositionAndAngles, state, flow);
			if (combined == null) combined = targetVer.getPacket(PacketType.playerMovePositionAndAngles, PacketSession.PLAY, flow);
			return combined;
		}
		// Clientbound non-teleport movement state (rare): use the target's position+angles packet.
		Packet combined = targetVer.getPacket(PacketType.playerMovePositionAndAngles, state, flow);
		if (combined == null) {
			Packet modern = targetVer.getPacket(PacketType.playerMove, state, flow);
			if (modern != null && hasField(modern, "x")) combined = modern;
		}
		return combined;
	}

	// ------------------------------------------------------------------ per-connection world/session framework

	private static boolean isMovementPacketType(PacketType type) {
		return type == PacketType.playerMove || type == PacketType.playerMovePosition
				|| type == PacketType.playerMoveAngles || type == PacketType.playerMovePositionAndAngles;
	}

	private static boolean isClassicLevelPacket(Packet packet) {
		if (packet == null) return false;
		PacketType type = packet.packetType;
		return type == PacketType.startWorldData || type == PacketType.worldChunk || type == PacketType.worldDataEnd;
	}

	/**
	 * Converts a classic finite level into chunks for an alpha+ client. Called when a classic level
	 * stream ends (the classic {@code worldDataEnd} packet): the buffered level holds the raw gzip
	 * payloads from every classic {@code worldChunk} packet plus the width/height/depth that only
	 * arrive in {@code worldDataEnd}.
	 *
	 * <p>The classic block array is gzip-decompressed (4-byte block count prefix + blocks in
	 * {@code index = x + z*width + y*width*depth} order), placed into target chunks at
	 * {@code client = classic + offset}, and surrounded by a bedrock border wall at the old map
	 * edges so an infinite-world client cannot simply walk off the converted map. Alpha/beta/
	 * 1.0-1.2 targets receive native full-column MapChunk packets; 12w07a+/modern targets are built
	 * as legacy section chunks and run through the normal chunk translators.
	 *
	 * <p>Override to customise or replace the conversion; the first returned packet becomes the
	 * translation result and the rest are sent as follow-ups.
	 */
	protected List<ParsedPacket> buildClassicLevelPackets(WorldSession.ClassicLevel level, Versions sourceVer,
			Versions targetVer, String targetState, String flow) {
		if (level == null || targetVer == null) return null;
		ClassicWorld world = decodeClassicWorld(level);
		if (world == null) return null;
		if (!worldSession.hasLimits()) worldSession.setClassicLimits(world.width, world.height, world.depth);
		lastClassicWorld = world;
		lastClassicWorldSourceVer = sourceVer;
		lastClassicWorldTargetVer = targetVer;
		lastClassicWorldOffsetX = worldSession.getBlockOffsetX();
		lastClassicWorldOffsetY = worldSession.getBlockOffsetY();
		lastClassicWorldOffsetZ = worldSession.getBlockOffsetZ();
		return buildClassicWorldPackets(world, sourceVer, targetVer, targetState != null ? targetState : Packet.UNKNOWN,
				flow != null ? flow : Packet.CLIENTBOUND);
	}

	/** Decoded classic level: block array indexed {@code x + z*width + y*width*depth}. */
	private static final class ClassicWorld {
		final int width;
		final int height;
		final int depth;
		final byte[] blocks;

		ClassicWorld(int width, int height, int depth, byte[] blocks) {
			this.width = width;
			this.height = height;
			this.depth = depth;
			this.blocks = blocks;
		}

		int blockId(int x, int y, int z) {
			if (x < 0 || y < 0 || z < 0 || x >= width || y >= height || z >= depth) return 0;
			return blocks[x + z * width + y * width * depth] & 0xFF;
		}
	}

	private static final int ALPHA_CHUNK_HEIGHT = 128;
	private static final int SECTION_FORMAT_MAX_HEIGHT = 256;
	private static final long MAX_CLASSIC_VOLUME = 16L * 1024L * 1024L;

	/** Classic cloth ids 21..36 (red, orange, ... white) to wool metadata values 0..15. */
	private static final int[] CLASSIC_CLOTH_TO_META = new int[] { 14, 1, 4, 5, 13, 3, 9, 3, 11, 10, 2, 2, 6, 7, 8, 0 };
	/** Alpha/beta wool metadata (0 white .. 15 black) back to classic cloth ids 21..36. */
	private static final int[] CLASSIC_CLOTH_FROM_META = new int[] { 36, 22, 32, 28, 23, 24, 33, 34, 35, 27, 30, 29, 31, 25, 21, 34 };

	private static byte[] gunzipBytes(byte[] compressed, int maxBytes) {
		if (compressed == null || compressed.length == 0) return null;
		try {
			InputStream in = new GZIPInputStream(new ByteArrayInputStream(compressed));
			try {
				ByteArrayOutputStream out = new ByteArrayOutputStream(Math.min(Math.max(1024, maxBytes / 4), 1 << 20));
				byte[] buf = new byte[8192];
				int total = 0;
				int n;
				while ((n = in.read(buf)) > 0) {
					total += n;
					if (total > maxBytes) return null;
					out.write(buf, 0, n);
				}
				return out.toByteArray();
			} finally {
				in.close();
			}
		} catch (IOException e) {
			return null;
		}
	}

	private static byte[] gzipClassicLevel(byte[] blocks) {
		try {
			ByteArrayOutputStream out = new ByteArrayOutputStream(Math.max(64, blocks.length / 8));
			GZIPOutputStream gzip = new GZIPOutputStream(out);
			DataOutputStream dos = new DataOutputStream(gzip);
			dos.writeInt(blocks.length);
			dos.write(blocks);
			dos.close();
			return out.toByteArray();
		} catch (IOException e) {
			return null;
		}
	}

	/** Inflates and decodes the raw classic gzip level payloads collected by the world session. */
	private static ClassicWorld decodeClassicWorld(WorldSession.ClassicLevel level) {
		int width = level.getWidth();
		int height = level.getHeight();
		int depth = level.getDepth();
		if (width <= 0 || height <= 0 || depth <= 0) return null;
		long volumeLong = (long) width * (long) height * (long) depth;
		if (volumeLong > MAX_CLASSIC_VOLUME) return null;
		int volume = (int) volumeLong;
		ByteArrayOutputStream compressed = new ByteArrayOutputStream();
		for (byte[] chunk : level.getChunks()) {
			if (chunk != null) compressed.write(chunk, 0, chunk.length);
		}
		// 4-byte block-count prefix + block array, plus a little slack for gzip trailers.
		byte[] inflated = gunzipBytes(compressed.toByteArray(), volume + 64);
		if (inflated == null || inflated.length < 4) return null;
		int declared = ((inflated[0] & 0xFF) << 24) | ((inflated[1] & 0xFF) << 16)
				| ((inflated[2] & 0xFF) << 8) | (inflated[3] & 0xFF);
		int available = inflated.length - 4;
		int copy = Math.min(volume, available);
		if (declared >= 0) copy = Math.min(copy, declared);
		byte[] blocks = new byte[volume];
		if (copy > 0) System.arraycopy(inflated, 4, blocks, 0, copy);
		return new ClassicWorld(width, height, depth, blocks);
	}

	/** Classic block id + metadata -> target alpha+ legacy block id/metadata (full mode maps cloth). */
	private static int mapClassicBlockToTarget(int classicId, int[] metaOut) {
		metaOut[0] = 0;
		int id = classicId & 0xFF;
		if (id >= 21 && id <= 36) {
			metaOut[0] = CLASSIC_CLOTH_TO_META[id - 21];
			return 35; // alpha/beta wool block
		}
		return id;
	}

	/** Classic block at client-space coordinates, including the generated bedrock border walls. */
	private static int classicClientBlock(ClassicWorld world, int offsetX, int offsetY, int offsetZ, int wallMinY,
			int wallMaxY, int clientX, int clientY, int clientZ) {
		int x = clientX - offsetX;
		int y = clientY - offsetY;
		int z = clientZ - offsetZ;
		if (x >= 0 && y >= 0 && z >= 0 && x < world.width && y < world.height && z < world.depth) {
			return world.blocks[x + z * world.width + y * world.width * world.depth] & 0xFF;
		}
		if (clientY >= wallMinY && clientY <= wallMaxY) {
			boolean xWall = (clientX == offsetX - 1 || clientX == offsetX + world.width)
					&& clientZ >= offsetZ - 1 && clientZ <= offsetZ + world.depth;
			boolean zWall = (clientZ == offsetZ - 1 || clientZ == offsetZ + world.depth)
					&& clientX >= offsetX - 1 && clientX <= offsetX + world.width;
			if (xWall || zWall) return 7; // bedrock border mimicking classic's finite map edge
		}
		return 0;
	}

	/**
	 * Builds target chunks for a decoded classic level. Full-column alpha/beta/1.0-1.2 targets get
	 * native MapChunk packets; all section-format targets (12w07a+ and modern) get a synthetic
	 * legacy 1.3.2 section chunk translated through the existing chunk conversion pipeline.
	 */
	private List<ParsedPacket> buildClassicWorldPackets(ClassicWorld world, Versions sourceVer, Versions targetVer,
			String targetState, String flow) {
		Packet targetChunk = targetVer.getPacket(PacketType.worldChunk, targetState, flow);
		if (targetChunk == null) targetChunk = targetVer.getPacket(PacketType.worldChunk);
		if (targetChunk == null) return null;
		int[] targetIds = new int[256];
		int[] targetMeta = new int[256];
		for (int id = 0; id < 256; id++) {
			int[] meta = new int[1];
			if (directTranslation) {
				targetIds[id] = id;
			} else {
				targetIds[id] = mapClassicBlockToTarget(id, meta);
			}
			targetMeta[id] = meta[0];
		}
		int offsetX = worldSession.getBlockOffsetX();
		int offsetY = worldSession.getBlockOffsetY();
		int offsetZ = worldSession.getBlockOffsetZ();
		boolean fullColumn = hasField(targetChunk, "sizeX") && hasField(targetChunk, "sizeY")
				&& hasField(targetChunk, "sizeZ");
		int capacity = fullColumn ? ALPHA_CHUNK_HEIGHT : SECTION_FORMAT_MAX_HEIGHT;
		// Classic's Y is blocks 0..height-1; border walls extend a couple blocks above the top.
		int wallMinY = Math.max(0, offsetY);
		int wallMaxY = Math.min(capacity - 1, offsetY + Math.max(world.height, 1) + 2);
		int wallTop = Math.max(offsetY + world.height - 1, wallMaxY);
		int chunkMinX = Math.floorDiv(offsetX - 1, 16);
		int chunkMaxX = Math.floorDiv(offsetX + world.width, 16);
		int chunkMinZ = Math.floorDiv(offsetZ - 1, 16);
		int chunkMaxZ = Math.floorDiv(offsetZ + world.depth, 16);
		Versions sectionBase = Utils.getVersionByName("1.3.2");
		Versions v1132 = targetVer.protocolNumber >= 440 ? Utils.getVersionByName("1.13.2") : null;
		// 1.13+ clients use flattened block-state ids instead of (blockId<<4)|meta. In full mode
		// map classic blocks straight to target state ids (via 1.13.2 state ids for 1.14+ targets,
		// which the normal 1.13.2->1.14 converter then remaps to the exact target states).
		boolean flattenedTarget = !directTranslation && !fullColumn && targetVer.protocolNumber >= 346;
		Versions stateTarget = flattenedTarget ? (targetVer.protocolNumber >= 440 ? v1132 : targetVer) : null;
		int[] classicTargetStates = stateTarget == null ? null : classicStateIdsForTarget(stateTarget);
		boolean target262 = isConfig262Target(targetVer);
		int[] targetStates262 = null;
		int airState262 = 0;
		if (target262) {
			targetStates262 = classicStateIdsForModern262(sourceVer, targetVer);
			Block airBlock = targetVer.getBlockByName("air");
			if (airBlock != null) airState262 = targetBlockWireValue(airBlock, targetVer);
		}
		Packet preChunk = targetVer.getPacket(PacketType.preChunk, targetState, flow);
		List<ParsedPacket> out = new ArrayList<ParsedPacket>();
		if (target262) {
			// Center the client's chunk cache on the classic map before the initial chunks arrive;
			// otherwise 1.14+ clients drop chunks outside their initial view range around (0,0).
			Packet center = targetVer.getPacket(PacketType.unknownC20420733, targetState, flow);
			if (center != null) {
				int centerChunkX = Math.floorDiv(offsetX + world.width / 2, 16);
				int centerChunkZ = Math.floorDiv(offsetZ + world.depth / 2, 16);
				Map<String, Object> centerOverrides = new LinkedHashMap<String, Object>();
				centerOverrides.put("x", Integer.valueOf(centerChunkX));
				centerOverrides.put("z", Integer.valueOf(centerChunkZ));
				out.add(makePacket(center, buildTargetValues(center, new LinkedHashMap<String, List<Object>>(),
						centerOverrides), "chunkCacheCenter"));
			}
		}
		for (int cz = chunkMinZ; cz <= chunkMaxZ; cz++) {
			for (int cx = chunkMinX; cx <= chunkMaxX; cx++) {
				ParsedPacket chunkPacket;
				if (target262) {
					chunkPacket = buildClassicChunk262(world, targetChunk, cx, cz, offsetX, offsetY, offsetZ,
							wallMinY, wallTop, targetStates262, airState262, targetVer);
				} else if (fullColumn) {
					chunkPacket = buildClassicFullColumnChunk(world, targetChunk, cx, cz, offsetX, offsetY, offsetZ,
							wallMinY, wallMaxY, targetIds, targetMeta, featureHasChunkLight(targetVer));
				} else if (flattenedTarget) {
					chunkPacket = buildClassicFlattenedChunk(world, targetVer, stateTarget, classicTargetStates,
							targetState, flow, cx, cz, offsetX, offsetY, offsetZ, wallMinY, wallTop);
				} else {
					chunkPacket = buildClassicSectionChunk(world, sourceVer, targetVer, targetState, flow, cx, cz,
							offsetX, offsetY, offsetZ, wallMinY, wallTop, targetIds, targetMeta, sectionBase, v1132);
				}
				if (chunkPacket == null) continue;
				if (preChunk != null) {
					Map<String, Object> pre = new LinkedHashMap<String, Object>();
					pre.put("chunkX", Integer.valueOf(cx));
					pre.put("chunkZ", Integer.valueOf(cz));
					pre.put("load", Byte.valueOf((byte) 1));
					out.add(makePacket(preChunk, buildTargetValues(preChunk, new LinkedHashMap<String, List<Object>>(), pre),
							"preChunk"));
				}
				out.add(chunkPacket);
			}
		}
		return out;
	}

	private boolean featureHasChunkLight(Versions targetVer) {
		// ProtocolFeatures defaults mark a1.0.10+ as carrying client light arrays; honour config too.
		return features.has(targetVer, ProtocolFeatures.CHUNK_LIGHT);
	}

	/** Native alpha/beta/full-column MapChunk packet (16x128x16 column, zlib blocks+meta+optional light). */
	private ParsedPacket buildClassicFullColumnChunk(ClassicWorld world, Packet targetChunk, int chunkX, int chunkZ,
			int offsetX, int offsetY, int offsetZ, int wallMinY, int wallMaxY, int[] targetIds, int[] targetMeta,
			boolean includeLight) {
		final int blockCount = 16 * 128 * 16;
		byte[] blocks = new byte[blockCount];
		byte[] meta = new byte[blockCount / 2];
		byte[] blockLight = new byte[blockCount / 2];
		byte[] skyLight = new byte[blockCount / 2];
		int baseX = chunkX * 16;
		int baseZ = chunkZ * 16;
		for (int lx = 0; lx < 16; lx++) {
			for (int lz = 0; lz < 16; lz++) {
				int top = -1;
				for (int y = 0; y < 128; y++) {
					int classicId = classicClientBlock(world, offsetX, offsetY, offsetZ, wallMinY, wallMaxY,
							baseX + lx, y, baseZ + lz);
					int mapped = classicId == 0 ? 0 : targetIds[classicId] & 0xFF;
					int index = (lx << 11) | (lz << 7) | y;
					blocks[index] = (byte) mapped;
					if (mapped != 0) {
						top = y;
						int m = targetMeta[classicId] & 0xF;
						if (m != 0) putNibble(meta, 0, index, m);
					}
				}
				// Alpha light arrays: full sky light above each column's highest block, none below.
				for (int y = top + 1; y < 128; y++) {
					putNibble(skyLight, 0, (lx << 11) | (lz << 7) | y, 15);
				}
			}
		}
		int payloadLen = blockCount + meta.length + (includeLight ? blockLight.length + skyLight.length : 0);
		byte[] payload = new byte[payloadLen];
		int p = 0;
		System.arraycopy(blocks, 0, payload, p, blocks.length);
		p += blocks.length;
		System.arraycopy(meta, 0, payload, p, meta.length);
		p += meta.length;
		if (includeLight) {
			System.arraycopy(blockLight, 0, payload, p, blockLight.length);
			p += blockLight.length;
			System.arraycopy(skyLight, 0, payload, p, skyLight.length);
		}
		byte[] compressed = deflateZlib(payload);
		if (compressed == null) return null;
		Map<String, List<Object>> fields = new LinkedHashMap<String, List<Object>>();
		addValue(fields, "chunkX", Integer.valueOf(baseX)); // legacy MapChunk X/Z are block-space origins
		addValue(fields, "chunkY", Short.valueOf((short) 0));
		addValue(fields, "chunkZ", Integer.valueOf(baseZ));
		addValue(fields, "sizeX", Byte.valueOf((byte) 15));
		addValue(fields, "sizeY", Byte.valueOf((byte) 127));
		addValue(fields, "sizeZ", Byte.valueOf((byte) 15));
		addValue(fields, "compressedSize", Integer.valueOf(compressed.length));
		addValue(fields, "data", compressed);
		return buildTranslatedPacket(targetChunk, fields, new LinkedHashMap<String, Object>());
	}

	/**
	 * Builds a legacy 1.3.2 section-format chunk for one 16-column (Y up to target capacity), then
	 * translates it through the normal Proxy chunk converters to reach 12w07a+/modern targets.
	 */
	private ParsedPacket buildClassicSectionChunk(ClassicWorld world, Versions sourceVer, Versions targetVer,
			String targetState, String flow, int chunkX, int chunkZ, int offsetX, int offsetY, int offsetZ,
			int wallMinY, int wallTop, int[] targetIds, int[] targetMeta, Versions sectionBase, Versions v1132) {
		if (sectionBase == null) return null;
		Packet baseChunk = sectionBase.getPacket(PacketType.worldChunk);
		if (baseChunk == null) return null;
		int capacity = SECTION_FORMAT_MAX_HEIGHT;
		int maxY = Math.min(capacity - 1, Math.max(offsetY + world.height - 1, wallTop));
		int sections = Math.max(1, Math.min(capacity / 16, maxY / 16 + 1));
		int mask = sections >= 16 ? 0xFFFF : ((1 << sections) - 1);
		int perSection = 4096;
		byte[] ids = new byte[sections * perSection];
		byte[] meta = new byte[sections * 2048];
		byte[] blockLight = new byte[sections * 2048];
		byte[] skyLight = new byte[sections * 2048];
		int baseX = chunkX * 16;
		int baseZ = chunkZ * 16;
		for (int lx = 0; lx < 16; lx++) {
			for (int lz = 0; lz < 16; lz++) {
				int top = -1;
				for (int y = 0; y < sections * 16; y++) {
					int classicId = classicClientBlock(world, offsetX, offsetY, offsetZ, wallMinY, wallTop,
							baseX + lx, y, baseZ + lz);
					int mapped = classicId == 0 ? 0 : targetIds[classicId] & 0xFF;
					if (mapped != 0) top = y;
					if (mapped == 0) continue;
					int section = y >> 4;
					int local = (y & 15) * 256 + lz * 16 + lx;
					ids[section * perSection + local] = (byte) mapped;
					int m = targetMeta[classicId] & 0xF;
					if (m != 0) putNibble(meta, section * 2048, local, m);
				}
				for (int y = top + 1; y < sections * 16; y++) {
					int section = y >> 4;
					int local = (y & 15) * 256 + lz * 16 + lx;
					putNibble(skyLight, section * 2048, local, 15);
				}
			}
		}
		int payloadLen = sections * (perSection + 2048 + 2048 + 2048) + 256;
		byte[] payload = new byte[payloadLen];
		int p = 0;
		System.arraycopy(ids, 0, payload, p, ids.length);
		p += ids.length;
		System.arraycopy(meta, 0, payload, p, meta.length);
		p += meta.length;
		System.arraycopy(blockLight, 0, payload, p, blockLight.length);
		p += blockLight.length;
		System.arraycopy(skyLight, 0, payload, p, skyLight.length);
		p += skyLight.length;
		for (int i = 0; i < 256; i++) payload[p + i] = 1; // plains biome
		byte[] compressed = deflateZlib(payload);
		if (compressed == null) return null;
		Map<String, List<Object>> baseFields = new LinkedHashMap<String, List<Object>>();
		addValue(baseFields, "chunkX", Integer.valueOf(chunkX));
		addValue(baseFields, "chunkZ", Integer.valueOf(chunkZ));
		addValue(baseFields, "full", Boolean.TRUE);
		addValue(baseFields, "sectionsWithData", Short.valueOf((short) mask));
		addValue(baseFields, "sectionsWithBlockIdsUpper", Short.valueOf((short) 0));
		addValue(baseFields, "compressedSize", Integer.valueOf(compressed.length));
		addValue(baseFields, "data", compressed);
		ParsedPacket synthetic = makePacket(baseChunk,
				buildTargetValues(baseChunk, baseFields, new LinkedHashMap<String, Object>()), "classicSourceChunk");
		// Synthetic chunk coordinates are already client-space chunk indices; bypass world transforms.
		ParsedPacket converted;
		if (v1132 != null && PacketCodec.isModernVersion(targetVer)) {
			ParsedPacket mid = translateInternal(synthetic, sectionBase, v1132, PacketSession.PLAY, flow, false);
			if (mid == null) return null;
			boolean previousForce = Boolean.TRUE.equals(forceStructuralChunkConversion.get());
			if (targetVer.protocolNumber >= 440) forceStructuralChunkConversion.set(Boolean.TRUE);
			try {
				converted = translateInternal(mid, v1132, targetVer, targetState, flow, false);
			} finally {
				if (targetVer.protocolNumber >= 440) {
					if (previousForce) forceStructuralChunkConversion.set(Boolean.TRUE);
					else forceStructuralChunkConversion.remove();
				}
			}
		} else {
			converted = translateInternal(synthetic, sectionBase, targetVer, targetState, flow, false);
		}
		return converted;
	}

	/** Classic cloth ids 21..36 -> modern wool colour names. */
	private static final String[] CLASSIC_CLOTH_NAMES = { "red", "orange", "yellow", "lime", "green", "light_blue",
			"cyan", "light_blue", "blue", "purple", "magenta", "magenta", "pink", "gray", "light_gray", "white" };
	/** Thread-local flag allowing the structural 1.13.2 -> 1.14 chunk reshape on synthetic bridge chunks in direct mode. */
	private final ThreadLocal<Boolean> forceStructuralChunkConversion = new ThreadLocal<Boolean>();

	/** Candidate modern block names for each classic 0.30 block id (first match wins). */
	private static String[] classicModernNameCandidates(int id) {
		switch (id) {
		case 1: return new String[] { "stone" };
		case 2: return new String[] { "grass_block", "grass" };
		case 3: return new String[] { "dirt" };
		case 4: return new String[] { "cobblestone" };
		case 5: return new String[] { "oak_planks", "planks" };
		case 6: return new String[] { "oak_sapling", "sapling" };
		case 7: return new String[] { "bedrock" };
		case 8: return new String[] { "water", "flowing_water" };
		case 9: return new String[] { "water", "flowing_water" };
		case 10: return new String[] { "lava", "flowing_lava" };
		case 11: return new String[] { "lava", "flowing_lava" };
		case 12: return new String[] { "sand" };
		case 13: return new String[] { "gravel" };
		case 14: return new String[] { "gold_ore" };
		case 15: return new String[] { "iron_ore" };
		case 16: return new String[] { "coal_ore" };
		case 17: return new String[] { "oak_log", "log" };
		case 18: return new String[] { "oak_leaves", "leaves" };
		case 19: return new String[] { "sponge" };
		case 20: return new String[] { "glass" };
		case 37: return new String[] { "dandelion", "yellow_flower" };
		case 38: return new String[] { "poppy", "red_flower" };
		case 39: return new String[] { "brown_mushroom", "mushroom1" };
		case 40: return new String[] { "red_mushroom", "mushroom2" };
		case 41: return new String[] { "gold_block", "gold" };
		case 42: return new String[] { "iron_block", "iron" };
		case 43: return new String[] { "smooth_stone", "double_stone_slab", "slab_full" };
		case 44: return new String[] { "stone_slab", "slab_half" };
		case 45: return new String[] { "bricks", "brick" };
		case 46: return new String[] { "tnt" };
		case 47: return new String[] { "bookshelf" };
		case 48: return new String[] { "mossy_cobblestone", "moss_stone" };
		case 49: return new String[] { "obsidian" };
		default: return new String[0];
		}
	}

	/** Maps each classic block id to the flattened block-state id used by targetVer (1.13+). */
	private int[] classicStateIdsForTarget(Versions targetVer) {
		int[] out = new int[256];
		if (targetVer == null) return out;
		int stoneState = 0;
		Block stone = targetVer.getBlockByName("stone");
		if (stone != null) stoneState = targetBlockWireValue(stone, targetVer);
		for (int id = 1; id < 256; id++) {
			int state = -1;
			if (id >= 21 && id <= 36) {
				String colour = CLASSIC_CLOTH_NAMES[id - 21];
				Block wool = targetVer.getBlockByName(colour + "_wool");
				if (wool != null) state = targetBlockWireValue(wool, targetVer);
				if (state < 0) {
					Block legacyCloth = targetVer.getBlockByName("wool");
					if (legacyCloth != null) {
						state = targetBlockWireValue(legacyCloth, targetVer) + CLASSIC_CLOTH_TO_META[id - 21];
					}
				}
			} else {
				for (String name : classicModernNameCandidates(id)) {
					Block b = targetVer.getBlockByName(name);
					if (b != null) {
						state = targetBlockWireValue(b, targetVer);
						if (state >= 0) break;
					}
				}
			}
			if (state < 0) state = stoneState;
			out[id] = state;
		}
		return out;
	}

	/** Builds 1.8-layout chunk data (16-bit states, block/sky light, biomes) from the classic sampler. */
	private static byte[] buildClassicData18(ClassicWorld world, int chunkX, int chunkZ, int offsetX, int offsetY,
			int offsetZ, int wallMinY, int wallTop, int[] stateIds, int sections) {
		int perSection = 8192 + 2048 + 2048;
		byte[] data18 = new byte[sections * perSection + 256];
		int skyBase = sections * 8192 + sections * 2048;
		int baseX = chunkX * 16;
		int baseZ = chunkZ * 16;
		for (int lx = 0; lx < 16; lx++) {
			for (int lz = 0; lz < 16; lz++) {
				int top = -1;
				for (int y = 0; y < sections * 16; y++) {
					int classicId = classicClientBlock(world, offsetX, offsetY, offsetZ, wallMinY, wallTop,
							baseX + lx, y, baseZ + lz);
					if (classicId == 0) continue;
					int state = classicId < stateIds.length ? stateIds[classicId] : 0;
					top = y;
					int section = y >> 4;
					int local = (y & 15) * 256 + lz * 16 + lx;
					int p = section * 8192 + (local << 1);
					data18[p] = (byte) (state & 0xFF);
					data18[p + 1] = (byte) ((state >> 8) & 0xFF);
				}
				for (int y = top + 1; y < sections * 16; y++) {
					int section = y >> 4;
					int local = (y & 15) * 256 + lz * 16 + lx;
					putNibble(data18, skyBase + section * 2048, local, 15);
				}
			}
		}
		int biomeBase = sections * perSection;
		for (int i = 0; i < 256; i++) data18[biomeBase + i] = 1; // plains
		return data18;
	}

	/**
	 * Full-mode 1.13+ chunk: classic blocks are mapped to target flattened state ids. 1.13.x targets
	 * are built directly; 1.14+ targets go through a synthetic 1.13.2 paletted chunk that the
	 * normal 1.13.2 -> 1.14+ converter reshapes and remaps.
	 */
	private ParsedPacket buildClassicFlattenedChunk(ClassicWorld world, Versions targetVer, Versions stateSourceVer,
			int[] stateIds, String targetState, String flow, int chunkX, int chunkZ, int offsetX, int offsetY,
			int offsetZ, int wallMinY, int wallTop) {
		int maxY = Math.min(SECTION_FORMAT_MAX_HEIGHT - 1, Math.max(offsetY + world.height - 1, wallTop));
		int sections = Math.max(1, Math.min(SECTION_FORMAT_MAX_HEIGHT / 16, maxY / 16 + 1));
		int mask = sections >= 16 ? 0xFFFF : ((1 << sections) - 1);
		byte[] data18 = buildClassicData18(world, chunkX, chunkZ, offsetX, offsetY, offsetZ, wallMinY, wallTop, stateIds,
				sections);
		if (targetVer.protocolNumber >= 440) {
			Versions v1132 = Utils.getVersionByName("1.13.2");
			if (v1132 == null) return null;
			Packet packet13 = v1132.getPacket(PacketType.worldChunk);
			ParsedPacket mid = buildModernChunkPacket(packet13, chunkX, chunkZ, mask, data18, true, v1132);
			if (mid == null) return null;
			return translateInternal(mid, v1132, targetVer, targetState, flow, false);
		}
		Packet targetSingle = targetVer.getPacket(PacketType.worldChunk, targetState, flow);
		if (targetSingle == null) targetSingle = targetVer.getPacket(PacketType.worldChunk);
		if (targetSingle == null) return null;
		ParsedPacket built = buildModernChunkPacket(targetSingle, chunkX, chunkZ, mask, data18, true, targetVer);
		if (built == null) return null;
		return makePacket(built.packet, built.values, "classicChunk");
	}

	/** Full-mode classic block id -> 26.2 flattened block-state id (direct mode keeps numeric ids). */
	private int[] classicStateIdsForModern262(Versions sourceVer, Versions targetVer) {
		int[] out = new int[256];
		if (targetVer == null) return out;
		if (directTranslation) {
			for (int id = 0; id < out.length; id++) out[id] = id;
			return out;
		}
		Versions v1132 = Utils.getVersionByName("1.13.2");
		if (v1132 != null) {
			int[] base = classicStateIdsForTarget(v1132);
			for (int id = 1; id < out.length; id++) {
				int mapped = remapSourceBlockState(base[id], v1132, targetVer);
				out[id] = mapped >= 0 ? mapped : base[id];
			}
		} else {
			int[] direct = classicStateIdsForTarget(targetVer);
			System.arraycopy(direct, 0, out, 0, out.length);
		}
		Block air = targetVer.getBlockByName("air");
		int airState = air != null ? targetBlockWireValue(air, targetVer) : 0;
		out[0] = airState >= 0 ? airState : 0;
		return out;
	}

	/**
	 * Builds a 26.2 (26.1+ section wire format) worldChunk for one classic chunk:
	 * 24 sections, each [short nonEmptyBlockCount, short fluidCount, block paletted container,
	 * biome paletted container]. Palette long arrays are fixed size (no VarInt length), heightmaps
	 * are sent as an empty map and the embedded light data carries full computed sky light.
	 */
	private ParsedPacket buildClassicChunk262(ClassicWorld world, Packet targetChunk, int chunkX, int chunkZ,
			int offsetX, int offsetY, int offsetZ, int wallMinY, int wallTop, int[] stateIds, int airState,
			Versions targetVer) {
		final int sectionCount = 24; // overworld: minY -64, height 384
		int baseX = chunkX * 16;
		int baseZ = chunkZ * 16;
		ByteArrayOutputStream data = new ByteArrayOutputStream(sectionCount * 64);
		for (int sec = 0; sec < sectionCount; sec++) {
			int[] states = new int[4096];
			int nonAir = 0;
			int fluid = 0;
			int baseY = (sec - 4) * 16;
			for (int ly = 0; ly < 16; ly++) {
				int y = baseY + ly;
				for (int lz = 0; lz < 16; lz++) {
					for (int lx = 0; lx < 16; lx++) {
						int classicId = classicClientBlock(world, offsetX, offsetY, offsetZ, wallMinY, wallTop,
								baseX + lx, y, baseZ + lz);
						int state = airState;
						if (classicId != 0 && classicId < stateIds.length) {
							state = stateIds[classicId];
							if (state == 0) state = airState;
						}
						states[(ly << 8) | (lz << 4) | lx] = state;
						if (state != airState) {
							nonAir++;
							if (classicId >= 8 && classicId <= 11) fluid++;
						}
					}
				}
			}
			data.write((nonAir >>> 8) & 0xFF);
			data.write(nonAir & 0xFF);
			data.write((fluid >>> 8) & 0xFF);
			data.write(fluid & 0xFF);
			writePalettedContainer262(data, states, 4096, airState);
			// Biome container: single-value plains for the whole 4x4x4 section.
			data.write(0);
			writeVarIntBytes(data, configPlainsBiomeId(targetVer));
		}
		byte[] chunkData = data.toByteArray();
		byte[] skyUpdates = buildClassicSkyLight262(world, chunkX, chunkZ, offsetX, offsetY, offsetZ, wallMinY, wallTop,
				sectionCount);
		try {
			ByteArrayOutputStream body = new ByteArrayOutputStream(chunkData.length + skyUpdates.length + 256);
			body.write((chunkX >>> 24) & 0xFF);
			body.write((chunkX >>> 16) & 0xFF);
			body.write((chunkX >>> 8) & 0xFF);
			body.write(chunkX & 0xFF);
			body.write((chunkZ >>> 24) & 0xFF);
			body.write((chunkZ >>> 16) & 0xFF);
			body.write((chunkZ >>> 8) & 0xFF);
			body.write(chunkZ & 0xFF);
			writeVarIntBytes(body, 0); // heightmapCount (empty map)
			writeVarIntBytes(body, chunkData.length);
			body.write(chunkData);
			writeVarIntBytes(body, 0); // blockEntityCount
			long sectionBits = 0L;
			for (int sec = 0; sec < sectionCount; sec++) sectionBits |= 1L << (sec + 1);
			// skyYMask (long[]), blockYMask, emptySkyYMask, emptyBlockYMask
			writeFixedLongArray(body, sectionBits);
			writeVarIntBytes(body, 0);
			writeVarIntBytes(body, 0);
			writeFixedLongArray(body, sectionBits);
			// skyUpdate list (one 2048-byte layer per marked section), then empty blockUpdate list.
			writeVarIntBytes(body, sectionCount);
			for (int sec = 0; sec < sectionCount; sec++) {
				writeVarIntBytes(body, 2048);
				body.write(skyUpdates, sec * 2048, 2048);
			}
			writeVarIntBytes(body, 0);
			ParsedPacket out = new ParsedPacket();
			out.packet = targetChunk;
			out.values.add(new DefinedPacket.RawBody(body.toByteArray()));
			out.textDescriptor = "classicChunk262";
			try {
				out.rawData = PacketCodec.frame(targetChunk, out.values, -1);
			} catch (RuntimeException ignored) {
				out.rawData = null;
			}
			return out;
		} catch (IOException e) {
			return null;
		}
	}

	/** Writes a 26.2 paletted container: byte bits, palette (if any), fixed-size packed long array. */
	private static void writePalettedContainer262(ByteArrayOutputStream out, int[] states, int entries, int airState) {
		LinkedHashMap<Integer, Integer> palette = new LinkedHashMap<Integer, Integer>();
		for (int state : states) {
			if (!palette.containsKey(Integer.valueOf(state))) palette.put(Integer.valueOf(state), Integer.valueOf(palette.size()));
		}
		if (palette.size() <= 1) {
			int only = palette.isEmpty() ? airState : palette.keySet().iterator().next().intValue();
			out.write(0);
			writeVarIntBytes(out, only);
			return;
		}
		int bits = 1;
		while ((1 << bits) < palette.size()) bits++;
		if (bits > 8) bits = 8; // classic content has far fewer than 256 distinct states per section
		// 26.1/26.2 Strategy maps palette bit counts 1..4 to its FOUR_BITS_LINEAR configuration,
		// so the wire "bits" byte and fixed long-array size are always 4 for palettes <= 16.
		int storageBits = bits <= 4 ? 4 : bits;
		out.write(storageBits);
		writeVarIntBytes(out, palette.size());
		for (Integer state : palette.keySet()) writeVarIntBytes(out, state.intValue());
		int valuesPerLong = 64 / storageBits;
		int longCount = (entries + valuesPerLong - 1) / valuesPerLong;
		long[] storage = new long[longCount];
		for (int i = 0; i < states.length && i < entries; i++) {
			int pidx = palette.get(Integer.valueOf(states[i])).intValue();
			bitStorageSet(storage, storageBits, i, pidx);
		}
		for (long word : storage) writeLongBE(out, word);
	}

	/** Builds 24 sky-light layers (2048 bytes each) for a classic chunk at world y -64..319. */
	private static byte[] buildClassicSkyLight262(ClassicWorld world, int chunkX, int chunkZ, int offsetX, int offsetY,
			int offsetZ, int wallMinY, int wallTop, int sectionCount) {
		byte[] layers = new byte[sectionCount * 2048];
		int baseX = chunkX * 16;
		int baseZ = chunkZ * 16;
		int[] tops = new int[256];
		for (int lx = 0; lx < 16; lx++) {
			for (int lz = 0; lz < 16; lz++) {
				int top = -65;
				for (int y = 319; y >= -64; y--) {
					if (classicClientBlock(world, offsetX, offsetY, offsetZ, wallMinY, wallTop, baseX + lx, y,
							baseZ + lz) != 0) {
						top = y;
						break;
					}
				}
				tops[(lz << 4) | lx] = top;
			}
		}
		for (int sec = 0; sec < sectionCount; sec++) {
			int baseY = (sec - 4) * 16;
			int layerOff = sec * 2048;
			for (int ly = 0; ly < 16; ly++) {
				int y = baseY + ly;
				for (int lz = 0; lz < 16; lz++) {
					for (int lx = 0; lx < 16; lx++) {
						if (y > tops[(lz << 4) | lx]) {
							int idx = (ly << 8) | (lz << 4) | lx;
							layers[layerOff + (idx >> 1)] |= (byte) (idx % 2 == 0 ? 0x0F : 0xF0);
						}
					}
				}
			}
		}
		return layers;
	}

	/** Writes a one-element long[] (VarInt length + big-endian long). */
	private static void writeFixedLongArray(ByteArrayOutputStream out, long value) throws IOException {
		writeVarIntBytes(out, 1);
		writeLongBE(out, value);
	}

	// ------------------------------------------------------------------ reverse bridge: infinite legacy server -> finite classic client

	/**
	 * Decoded source chunk in the classic/alpha column layout: 16x128x16, indexed
	 * {@code (x << 11) | (z << 7) | y}. Each entry is either packed legacy {@code (blockId<<4)|meta}
	 * (pre-1.13 sources) or a flattened block-state id (1.13+ sources).
	 */
	private static final class LegacySourceChunk {
		final int[] states;

		LegacySourceChunk(int[] states) {
			this.states = states;
		}
	}

	/** Result of decoding one source chunk packet: states + stored section mask for partial updates. */
	private static final class DecodedSourceChunk {
		final int[] states;
		final int storedMask; // bits 0..7 = Y sections 0..127 present in states
		final boolean full;

		DecodedSourceChunk(int[] states, int storedMask, boolean full) {
			this.states = states;
			this.storedMask = storedMask;
			this.full = full;
		}
	}

	private static boolean versionAtOrAfter(Versions version, String label) {
		int index = Utils.versionList.indexOf(version);
		Versions from = Utils.getVersionByName(label);
		int fromIndex = from == null ? -1 : Utils.versionList.indexOf(from);
		return index >= 0 && fromIndex >= 0 && index >= fromIndex;
	}

	private static boolean versionBefore(Versions version, String label) {
		return !versionAtOrAfter(version, label);
	}

	/**
	 * 25w07a changed block/biome palette long arrays from a VarInt length prefix to a fixed size
	 * computed from the bits-per-entry. Snapshot protocol numbers live in a separate high range,
	 * so this cannot use version-list order (which puts release tables first).
	 */
	private static boolean usesFixedPaletteLongs(Versions version) {
		if (version == null) return false;
		int protocol = version.protocolNumber;
		return protocol >= 776 || protocol >= 1073742058;
	}

	private static int numberValue(Object value, int fallback) {
		return value instanceof Number ? ((Number) value).intValue() : fallback;
	}

	private static int sectionMask(Object value) {
		if (value instanceof Number) return ((Number) value).intValue() & 0xFFFF;
		if (value instanceof long[]) {
			long[] words = (long[]) value;
			return words.length == 0 ? 0 : (int) (words[0] & 0xFFFFL);
		}
		if (value instanceof int[]) {
			int[] words = (int[]) value;
			return words.length == 0 ? 0 : words[0] & 0xFFFF;
		}
		return 0;
	}

	private static int readVarIntBuf(ByteBuffer buf) {
		int value = 0;
		for (int shift = 0; shift < 35; shift += 7) {
			if (!buf.hasRemaining()) return Integer.MIN_VALUE;
			int b = buf.get() & 0xFF;
			value |= (b & 0x7F) << shift;
			if ((b & 0x80) == 0) return value;
		}
		return Integer.MIN_VALUE;
	}

	private static int paddedLongCount(int entries, int bits) {
		if (bits <= 0) return 0;
		int perLong = 64 / bits;
		if (perLong <= 0) return 0;
		return (entries + perLong - 1) / perLong;
	}

	private static int bitStorageGetPadded(long[] data, int bits, long mask, int index) {
		int perLong = 64 / bits;
		int longIndex = index / perLong;
		if (longIndex < 0 || longIndex >= data.length) return 0;
		int offset = (index % perLong) * bits;
		return (int) ((data[longIndex] >>> offset) & mask);
	}

	/**
	 * Reads one 1.14+ block palette container. For 1.18+ a bits-per-entry of 0 means a single
	 * VarInt value; for 25w07a+ containers the long array has no VarInt length prefix.
	 */
	private static int[] readModernPaletteContainer(ByteBuffer in, int entries, boolean padded, boolean allowSingleValue,
			boolean fixedLongs) {
		if (!in.hasRemaining()) return null;
		int bits = in.get() & 0xFF;
		int[] out = new int[entries];
		if (bits == 0 && allowSingleValue) {
			int single = readVarIntBuf(in);
			if (single == Integer.MIN_VALUE) return null;
			Arrays.fill(out, single);
			return out;
		}
		if (bits < 0 || bits > 24) return null;
		int[] palette = null;
		if (bits <= 8) {
			int paletteSize = readVarIntBuf(in);
			if (paletteSize < 1 || paletteSize > 4096) return null;
			palette = new int[paletteSize];
			for (int i = 0; i < paletteSize; i++) {
				palette[i] = readVarIntBuf(in);
				if (palette[i] == Integer.MIN_VALUE) return null;
			}
		}
		if (bits == 0) {
			int state = palette != null && palette.length > 0 ? palette[0] : 0;
			Arrays.fill(out, state);
			return out;
		}
		int longCount;
		if (fixedLongs) {
			longCount = paddedLongCount(entries, bits);
		} else {
			longCount = readVarIntBuf(in);
			if (longCount < 0 || longCount > 16384) return null;
		}
		int expected = padded ? paddedLongCount(entries, bits) : (entries * bits + 63) / 64;
		if (longCount < expected) return null;
		if ((long) in.remaining() < (long) longCount * 8L) return null;
		long[] storage = new long[longCount];
		for (int i = 0; i < longCount; i++) storage[i] = in.getLong();
		long mask = (1L << bits) - 1L;
		for (int i = 0; i < entries; i++) {
			int value = padded ? bitStorageGetPadded(storage, bits, mask, i) : bitStorageGet(storage, bits, mask, i);
			if (palette == null) {
				out[i] = value;
			} else {
				out[i] = value >= 0 && value < palette.length ? palette[value] : 0;
			}
		}
		return out;
	}

	private static void storeLegacyStates(int[] target, int[] sectionStates, int section) {
		if (section < 0 || section >= 8 || sectionStates == null) return;
		for (int k = 0; k < 4096; k++) {
			int lx = k & 15;
			int lz = (k >> 4) & 15;
			int ly = (k >> 8) & 15;
			target[(lx << 11) | (lz << 7) | (section * 16 + ly)] = sectionStates[k];
		}
	}

	/** Decodes a 1.8-layout chunk payload (raw states, light, biomes) into classic-order states. */
	private static DecodedSourceChunk decode18ChunkStates(byte[] data18, int mask, boolean full, boolean hasSky) {
		if (data18 == null) return null;
		int lc = Integer.bitCount(mask & 0xFFFF);
		int per = 8192 + 2048 + (hasSky ? 2048 : 0);
		int needed = lc * per + (full ? 256 : 0);
		if (data18.length < needed) return null;
		int[] states = new int[32768];
		int storedMask = 0;
		int sectionIndex = 0;
		for (int section = 0; section < 16; section++) {
			if ((mask & (1 << section)) == 0) continue;
			int base = sectionIndex * 8192;
			if (section < 8) {
				storedMask |= 1 << section;
				for (int k = 0; k < 4096; k++) {
					int state = (data18[base + (k << 1)] & 0xFF) | ((data18[base + (k << 1) + 1] & 0xFF) << 8);
					int lx = k & 15, lz = (k >> 4) & 15, ly = (k >> 8) & 15;
					states[(lx << 11) | (lz << 7) | (section * 16 + ly)] = state;
				}
			}
			sectionIndex++;
		}
		return new DecodedSourceChunk(states, storedMask, full);
	}

	/** Decodes a 1.14-1.17.1 chunk `data` blob (sections: nonAir short + block palette container). */
	private static DecodedSourceChunk decode114ChunkStates(byte[] data, int mask, boolean full, Versions sourceVer) {
		if (data == null) return null;
		ByteBuffer in = ByteBuffer.wrap(data);
		boolean padded = versionAtOrAfter(sourceVer, "20w17a");
		int[] states = new int[32768];
		int storedMask = 0;
		try {
			for (int section = 0; section < 16; section++) {
				if ((mask & (1 << section)) == 0) continue;
				if (in.remaining() < 2) return null;
				in.getShort(); // non-air block count
				int[] sectionStates = readModernPaletteContainer(in, 4096, padded, false, false);
				if (sectionStates == null) return null;
				if (section < 8) {
					storedMask |= 1 << section;
					storeLegacyStates(states, sectionStates, section);
				}
			}
		} catch (RuntimeException e) {
			return null;
		}
		return new DecodedSourceChunk(states, storedMask, full);
	}

	/** Decodes a 1.18+ chunk `data` blob (24 sections, each block palette container + biome container). */
	private static DecodedSourceChunk decode118ChunkStates(byte[] data, Versions sourceVer) {
		if (data == null) return null;
		ByteBuffer in = ByteBuffer.wrap(data);
		boolean fixedLongs = usesFixedPaletteLongs(sourceVer);
		int[] states = new int[32768];
		try {
			for (int section = 0; section < 8; section++) {
				int[] blockStates = readModernPaletteContainer(in, 4096, true, true, fixedLongs);
				if (blockStates == null) return null;
				storeLegacyStates(states, blockStates, section);
				int[] biomes = readModernPaletteContainer(in, 64, true, true, fixedLongs);
				if (biomes == null) return null;
			}
		} catch (RuntimeException e) {
			return null;
		}
		return new DecodedSourceChunk(states, 0xFF, true);
	}

	private DecodedSourceChunk decodeLegacyFullColumnSourceChunk(ParsedPacket source, Versions sourceVer) {
		Packet p = source.packet;
		if (!hasField(p, "sizeX") || !hasField(p, "sizeY") || !hasField(p, "sizeZ")) return null;
		if (packetInt(source, "sizeX", -1) != 15 || packetInt(source, "sizeY", -1) != 127
				|| packetInt(source, "sizeZ", -1) != 15) return null;
		Object raw = packetField(source, "data");
		if (!(raw instanceof byte[])) return null;
		boolean hasLight = features.has(sourceVer, ProtocolFeatures.CHUNK_LIGHT);
		int expected = 32768 + 16384 + (hasLight ? 16384 + 16384 : 0);
		byte[] inflated = inflateZlib((byte[]) raw, expected);
		if (inflated == null || inflated.length < expected) return null;
		int[] states = new int[32768];
		for (int i = 0; i < 32768; i++) {
			states[i] = ((inflated[i] & 0xFF) << 4) | nibbleAt(inflated, 32768, i);
		}
		return new DecodedSourceChunk(states, 0xFF, true);
	}

	/** Decodes 12w07a-1.6.x legacy per-section chunks (chunk indices, grouped zlib payload). */
	private DecodedSourceChunk decodeLegacySectionSourceChunk(ParsedPacket source) {
		Object raw = packetField(source, "data");
		if (!(raw instanceof byte[])) return null;
		int lowMask = valueInt(source, 0, "sectionsWithData") & 0xFFFF;
		int highMask = valueInt(source, 0, "sectionsWithBlockIdsUpper") & 0xFFFF;
		boolean full = truthyValue(packetField(source, "full"));
		int lc = Integer.bitCount(lowMask);
		int hc = Integer.bitCount(highMask & lowMask);
		int noSkyLen = lc * (4096 + 2048 + 2048) + hc * 2048 + (full ? 256 : 0);
		int skyLen = lc * (4096 + 2048 + 2048 + 2048) + hc * 2048 + (full ? 256 : 0);
		byte[] inflated = inflateZlib((byte[]) raw, skyLen);
		boolean sourceHasSky = inflated != null;
		if (inflated == null) inflated = inflateZlib((byte[]) raw, noSkyLen);
		if (inflated == null) return null;
		int idsOff = 0;
		int metaOff = idsOff + lc * 4096;
		int blockLightOff = metaOff + lc * 2048;
		int skyLightOff = blockLightOff + lc * 2048;
		int upperOff = skyLightOff + (sourceHasSky ? lc * 2048 : 0);
		int[] states = new int[32768];
		int storedMask = 0;
		int sectionIndex = 0;
		int upperIndex = 0;
		for (int section = 0; section < 16; section++) {
			if ((lowMask & (1 << section)) == 0) continue;
			boolean hasUpper = (highMask & (1 << section)) != 0;
			if (section < 8) {
				storedMask |= 1 << section;
				int idsBase = idsOff + sectionIndex * 4096;
				int metaBase = metaOff + sectionIndex * 2048;
				int upperBase = hasUpper ? upperOff + upperIndex * 2048 : -1;
				for (int k = 0; k < 4096; k++) {
					int lower = inflated[idsBase + k] & 0xFF;
					int meta = nibbleAt(inflated, metaBase, k);
					int upper = hasUpper ? nibbleAt(inflated, upperBase, k) : 0;
					int state = (upper << 12) | (lower << 4) | meta;
					int lx = k & 15, lz = (k >> 4) & 15, ly = (k >> 8) & 15;
					states[(lx << 11) | (lz << 7) | (section * 16 + ly)] = state;
				}
			}
			if (hasUpper) upperIndex++;
			sectionIndex++;
		}
		return new DecodedSourceChunk(states, storedMask, full);
	}

	private DecodedSourceChunk decodeModernSourceChunk(ParsedPacket source, Versions sourceVer) {
		Map<String, List<Object>> fields = PacketInspector.fields(source);
		Object rawData = firstValue(fields, "data");
		if (!(rawData instanceof byte[])) return null;
		byte[] data = (byte[]) rawData;
		Packet p = source.packet;
		if (hasField(p, "sectionsWithData")) {
			// 1.7 single chunk: zlib grouped sections
			int lowMask = numberValue(firstValue(fields, "sectionsWithData"), 0) & 0xFFFF;
			int upperMask = numberValue(firstValue(fields, "sectionsWithBlockIdsUpper"), 0) & 0xFFFF;
			boolean full = truthyValue(firstValue(fields, "full"));
			byte[] inflated = inflateZlib(data, size17Chunk(lowMask, upperMask, targetHasSkyLight, full));
			if (inflated == null) return null;
			byte[] data18 = convert17ChunkTo18(inflated, 0, lowMask, upperMask, targetHasSkyLight, full);
			if (data18 == null) return null;
			return decode18ChunkStates(data18, lowMask, full, targetHasSkyLight);
		}
		if (hasField(p, "full") && hasField(p, "sections") && !hasField(p, "dataLength")) {
			// 1.8 raw chunk
			boolean full = truthyValue(firstValue(fields, "full"));
			int mask = sectionMask(firstValue(fields, "sections"));
			return decode18ChunkStates(data, mask, full, targetHasSkyLight);
		}
		if (versionBefore(sourceVer, "18w43a")) {
			// 1.9-1.13.2 paletted chunk (still includes inline block/sky light arrays)
			boolean full = truthyValue(firstValue(fields, "full"));
			int mask = sectionMask(firstValue(fields, "sections"));
			byte[] data18 = convertModernChunk19To18(data, mask, full, targetHasSkyLight,
					sourceVer.protocolNumber >= 393);
			if (data18 == null) return null;
			return decode18ChunkStates(data18, mask, full, targetHasSkyLight);
		}
		if (versionBefore(sourceVer, "1.18")) {
			// 1.14-1.17.1 sections (short nonAir + palette containers)
			boolean full = hasField(p, "full") ? truthyValue(firstValue(fields, "full")) : true;
			int mask = sectionMask(firstValue(fields, "sections"));
			return decode114ChunkStates(data, mask, full, sourceVer);
		}
		// 1.18+ merged chunk sections (24 palette block containers + biome containers)
		return decode118ChunkStates(data, sourceVer);
	}

	private DecodedSourceChunk decodeSourceChunk(ParsedPacket source, Versions sourceVer) {
		if (sourceVer == null || sourceVer.networkType == null || "classic".equals(sourceVer.networkType)) return null;
		if (PacketCodec.isModernVersion(sourceVer)) return decodeModernSourceChunk(source, sourceVer);
		if (hasField(source.packet, "sizeX")) return decodeLegacyFullColumnSourceChunk(source, sourceVer);
		if (hasField(source.packet, "sectionsWithData") && hasField(source.packet, "full")) {
			return decodeLegacySectionSourceChunk(source);
		}
		return null;
	}

	private static long chunkKey(int cx, int cz) {
		return (((long) cx) << 32) | (cz & 0xFFFFFFFFL);
	}

	private static Object packetField(ParsedPacket source, String name) {
		if (source == null || source.packet == null || source.packet.argsDesc == null) return null;
		int idx = source.packet.argsDesc.indexOf(name);
		return idx >= 0 && idx < source.values.size() ? source.values.get(idx) : null;
	}

	private static int packetInt(ParsedPacket source, String name, int fallback) {
		Object v = packetField(source, name);
		return v instanceof Number ? ((Number) v).intValue() : fallback;
	}

	private static float classicAngleToDegrees(int angle) {
		return ((angle & 0xFF) * 360.0F) / 256.0F;
	}

	private static byte degreesToClassicAngle(float degrees) {
		return (byte) (Math.round(degrees * 256.0D / 360.0D) & 0xFF);
	}

	/**
	 * Classic and modern horizontal yaw share the same positive (clockwise) turn direction but use
	 * opposite zero references: classic yaw 0 faces north (-Z) while modern yaw 0 faces south (+Z).
	 * Both directions therefore convert by adding 180 degrees (byte angle +128).
	 */
	private static float flipClassicModernYaw(float degrees) {
		double result = (degrees + 180.0D) % 360.0D;
		if (result < 0.0D) result += 360.0D;
		return (float) result;
	}

	private static float classicEntityYawToDegrees(int angle) {
		return flipClassicModernYaw(classicAngleToDegrees(angle));
	}

	private static float classicPitchToDegrees(int angle) {
		// Pitch is signed: a float of 315 would be clamped to +90 rather than read as -45.
		return (byte) angle * (360.0F / 256.0F);
	}

	private static byte degreesToClassicEntityYaw(float degrees) {
		return degreesToClassicAngle(flipClassicModernYaw(degrees));
	}

	private static byte degreesToClassicPitch(float degrees) {
		return degreesToClassicAngle(degrees);
	}

	/** True for the first public classic client build (c0.0.15a): self teleports only via PLAYER_JOIN. */
	private static boolean isClassic15(Versions ver) {
		return ver != null && "classic".equals(ver.networkType) && "c0.0.15a".equals(ver.version);
	}

	/** True for c0.0.16a: the client negates received player yaw and ignores self PLAYER_TELEPORT. */
	private static boolean isClassic16(Versions ver) {
		return ver != null && "classic".equals(ver.networkType) && "c0.0.16a".equals(ver.version);
	}

	// c0.0.15a truncates its eye position times 32: 1.62 blocks above a whole block is 51 units.
	private static final int CLASSIC_15_EYE_UNITS = (int) (WorldSession.EYE_HEIGHT * 32.0D);
	// Its self PLAYER_JOIN centers a 1.8-block bounding box on the wire position.
	private static final int CLASSIC_15_SPAWN_CENTER_UNITS = (int) (0.9D * 32.0D);

	/**
	 * Converts classic fixed-point Y to feet Y. Movement uses eye height; a spawn with
	 * a block-centered Y has a separate convention from regular movement.
	 */
	private static double classicWireFeetY(int unitsY, boolean addPlayer) {
		double wireY = unitsY / 32.0D;
		if (addPlayer && (unitsY & 31) == 16) return wireY - 0.5D;
		return wireY - WorldSession.EYE_HEIGHT;
	}

	private static double classicSelfFeetY(Versions server, int unitsY, boolean spawn) {
		if (spawn && isClassic15(server) && (unitsY & 31) != 16) {
			return (unitsY - CLASSIC_15_SPAWN_CENTER_UNITS) / 32.0D;
		}
		return classicWireFeetY(unitsY, spawn);
	}

	/** Converts feet Y to classic fixed-point wire Y (eye = feet + 1.62). */
	private static short classicWireYFromFeet(double feetY) {
		return (short) Math.round((feetY + WorldSession.EYE_HEIGHT) * 32.0D);
	}

	/** Classic yaw wire byte for a modern/self client packet (self c0.0.16a negates the wire yaw). */
	private static byte classicSelfYawByte(Versions classicClient, float modernYawDegrees) {
		byte standard = degreesToClassicEntityYaw(modernYawDegrees);
		return isClassic16(classicClient) ? (byte) (-standard) : standard;
	}

	/** c0.0.15a and c0.0.16a clients only accept self teleports through PLAYER_JOIN (id -1). */
	private static boolean classicSelfTeleportUsesAddPlayer(Versions classicClient) {
		return isClassic15(classicClient) || isClassic16(classicClient);
	}

	/** 256-step angle byte classic yaw -> modern yaw byte (+180 degrees). */
	private static byte classicYawByteToModernByte(int classicAngle) {
		return (byte) (((classicAngle & 0xFF) + 128) & 0xFF);
	}

	private static byte classicPitchByteToModernByte(int classicAngle) {
		return (byte) (classicAngle & 0xFF);
	}

	private static ParsedPacket asFollowUpResult(List<ParsedPacket> packets) {
		if (packets == null || packets.isEmpty()) return ParsedPacket.consumed();
		ParsedPacket first = null;
		List<ParsedPacket> extra = new ArrayList<ParsedPacket>();
		for (ParsedPacket p : packets) {
			if (p == null || p.packet == null) continue;
			if (first == null) first = p;
			else extra.add(p);
		}
		if (first == null) return ParsedPacket.consumed();
		if (!extra.isEmpty()) {
			if (first.followUps == null) first.followUps = new ArrayList<ParsedPacket>();
			first.followUps.addAll(extra);
		}
		return first;
	}

	/** Intercepts clientbound packets from an infinite alpha/beta server for a finite classic client. */
	private ParsedPacket handleInfiniteToClassicPacket(ParsedPacket source, Versions sourceVer, Versions targetVer,
			String state, String flow) {
		PacketType type = source.packet.packetType;
		if (type == PacketType.worldChunk) {
			DecodedSourceChunk decoded = decodeSourceChunk(source, sourceVer);
			if (decoded != null) {
				// Legacy full-column MapChunk X/Z are block origins; modern/section chunks use chunk indices.
				boolean legacyFullColumn = !PacketCodec.isModernVersion(sourceVer) && hasField(source.packet, "sizeX");
				int rawCx = packetInt(source, "chunkX", 0);
				int rawCz = packetInt(source, "chunkZ", 0);
				int cx = legacyFullColumn ? Math.floorDiv(rawCx, 16) : rawCx;
				int cz = legacyFullColumn ? Math.floorDiv(rawCz, 16) : rawCz;
				long key = chunkKey(cx, cz);
				int[] merged = decoded.states;
				if (!decoded.full) {
					LegacySourceChunk previous = classicSourceChunks.get(Long.valueOf(key));
					if (previous != null) {
						merged = previous.states.clone();
						int mask = decoded.storedMask & 0xFF;
						for (int section = 0; section < 8; section++) {
							if ((mask & (1 << section)) == 0) continue;
							for (int lx = 0; lx < 16; lx++) {
								for (int lz = 0; lz < 16; lz++) {
									int base = (lx << 11) | (lz << 7) | (section * 16);
									for (int ly = 0; ly < 16; ly++) merged[base | ly] = decoded.states[base | ly];
								}
							}
						}
					}
				}
				classicSourceChunks.put(Long.valueOf(key), new LegacySourceChunk(merged));
				synchronized (classicViewLock) {
					if (classicViewBuilt && chunkInsideCurrentView(cx, cz)) {
						classicViewSourceVer = sourceVer;
						scheduleClassicViewResend();
					}
				}
			}
			return ParsedPacket.consumed();
		}
		if (type == PacketType.preChunk || type == PacketType.worldChunks) return ParsedPacket.consumed();
		if (isMovementPacketType(type)) {
			if (!MovementSlots.of(source.packet).hasPosition()) return ParsedPacket.consumed();
			PlayerMovement movement = applyPlayerMovement(source, sourceVer, targetVer, source.packet, null, flow,
					state);
			if (movement == null || movement.state == null || !movement.state.hasPosition) {
				return ParsedPacket.consumed();
			}
			WorldSession.PlayerState snapshot = movement.state;
			synchronized (classicViewLock) {
				int pcx = Math.floorDiv((int) Math.floor(snapshot.x), 16);
				int pcz = Math.floorDiv((int) Math.floor(snapshot.z), 16);
				boolean recenter = needsClassicRecenterLocked(pcx, pcz, worldSession.getClassicViewRadius(),
						worldSession.getClassicRecenterMode());
				List<ParsedPacket> stream = null;
				if (recenter) stream = recenterClassicViewLocked(targetVer, state, snapshot.x, snapshot.z, sourceVer);
				ParsedPacket self = buildClassicSelfPacket(targetVer, state, snapshot, recenter);
				if (stream != null && !stream.isEmpty()) {
					if (self != null) stream.add(self);
					return asFollowUpResult(stream);
				}
				return self != null ? self : ParsedPacket.consumed();
			}
		}
		if (type == PacketType.blockUpdate || type == PacketType.blocksUpdate) {
			return handleBlockChangeToClassic(source, sourceVer, targetVer, state, type);
		}
		return null;
	}

	/** Rebuilds and queues the finite classic view around the player's current server position. */
	private boolean forceRecenterClassicView(Versions classicClient, String clientState, Versions mapSource) {
		if (classicClient == null || !"classic".equals(classicClient.networkType)) return false;
		WorldSession.PlayerState st = worldSession.getPlayerState();
		if (!st.hasPosition) return false;
		List<ParsedPacket> stream;
		synchronized (classicViewLock) {
			Versions source = mapSource != null ? mapSource : classicViewSourceVer;
			stream = recenterClassicViewLocked(classicClient, clientState, st.x, st.z, source);
			if (stream != null) {
				ParsedPacket self = buildClassicSelfPacket(classicClient, clientState, st, true);
				if (self != null) stream.add(self);
			}
		}
		if (stream == null) return false;
		for (ParsedPacket packet : stream) queueToClient(packet);
		return true;
	}

	private boolean chunkInsideCurrentView(int cx, int cz) {
		if (!classicViewBuilt) return false;
		int minCx = Math.floorDiv(classicViewOriginX, 16);
		int minCz = Math.floorDiv(classicViewOriginZ, 16);
		int chunksX = (classicViewWidth + 15) / 16;
		int chunksZ = (classicViewDepth + 15) / 16;
		return cx >= minCx && cx < minCx + chunksX && cz >= minCz && cz < minCz + chunksZ;
	}

	private boolean needsClassicRecenterLocked(int pcx, int pcz, int radius, WorldSession.ClassicRecenterMode mode) {
		if (!classicViewBuilt) return true;
		if (mode == null) mode = WorldSession.ClassicRecenterMode.EDGE;
		switch (mode) {
		case OFF:
			return false;
		case CENTER:
			return pcx != classicViewCenterChunkX || pcz != classicViewCenterChunkZ;
		case PAGE: {
			int chunks = 2 * radius + 1;
			int pageX = Math.floorDiv(pcx, chunks) * chunks;
			int pageZ = Math.floorDiv(pcz, chunks) * chunks;
			return pageX != Math.floorDiv(classicViewOriginX, 16)
					|| pageZ != Math.floorDiv(classicViewOriginZ, 16);
		}
		case EDGE:
		default: {
			int band = Math.max(1, radius);
			return Math.abs(pcx - classicViewCenterChunkX) >= band
					|| Math.abs(pcz - classicViewCenterChunkZ) >= band;
		}
		}
	}

	/** Re-centers the finite classic view on the player's current chunk/page and returns the level stream. */
	private List<ParsedPacket> recenterClassicViewLocked(Versions classicClient, String clientState, double serverX,
			double serverZ, Versions sourceVer) {
		int radius = worldSession.getClassicViewRadius();
		int height = worldSession.getClassicViewHeight();
		WorldSession.ClassicRecenterMode mode = worldSession.getClassicRecenterMode();
		int pcx = Math.floorDiv((int) Math.floor(serverX), 16);
		int pcz = Math.floorDiv((int) Math.floor(serverZ), 16);
		int chunks = 2 * radius + 1;
		int originChunkX;
		int originChunkZ;
		if (mode == WorldSession.ClassicRecenterMode.PAGE) {
			// Fixed chunk-aligned pages, same size as the view; the page flips when the player leaves it.
			originChunkX = Math.floorDiv(pcx, chunks) * chunks;
			originChunkZ = Math.floorDiv(pcz, chunks) * chunks;
			classicViewCenterChunkX = originChunkX + radius;
			classicViewCenterChunkZ = originChunkZ + radius;
		} else {
			originChunkX = pcx - radius;
			originChunkZ = pcz - radius;
			classicViewCenterChunkX = pcx;
			classicViewCenterChunkZ = pcz;
		}
		classicViewOriginX = originChunkX * 16;
		classicViewOriginY = 0;
		classicViewOriginZ = originChunkZ * 16;
		classicViewWidth = chunks * 16;
		classicViewHeight = height;
		classicViewDepth = chunks * 16;
		classicViewSourceVer = sourceVer;
		classicViewClientVer = classicClient;
		classicViewClientState = clientState;
		classicViewBuilt = true;
		// client = server - view origin, so classic block/player coordinates become level-local.
		worldSession.setOffset(-classicViewOriginX, -classicViewOriginY, -classicViewOriginZ);
		return buildClassicViewLevelPacketsLocked(classicClient, clientState);
	}

	private void scheduleClassicViewResend() {
		if (!classicResendScheduled.compareAndSet(false, true)) return;
		final Versions clientVer = classicViewClientVer;
		final String clientState = classicViewClientState;
		if (clientVer == null) {
			classicResendScheduled.set(false);
			return;
		}
		CLASSIC_RESEND_EXECUTOR.schedule(new Runnable() {
			@Override
			public void run() {
				classicResendScheduled.set(false);
				List<ParsedPacket> packets;
				synchronized (classicViewLock) {
					if (!classicViewBuilt) return;
					packets = buildClassicViewLevelPacketsLocked(clientVer, clientState);
				}
				if (packets != null) {
					for (ParsedPacket packet : packets) queueToClient(packet);
				}
			}
		}, 250L, TimeUnit.MILLISECONDS);
	}

	/** Builds a classic LevelInit + LevelData chunks + LevelEnd stream for the current view window. */
	private List<ParsedPacket> buildClassicViewLevelPacketsLocked(Versions classicClient, String clientState) {
		if (classicClient == null) return null;
		Packet startPkt = classicClient.getPacket(PacketType.startWorldData, clientState, Packet.CLIENTBOUND);
		Packet chunkPkt = classicClient.getPacket(PacketType.worldChunk, clientState, Packet.CLIENTBOUND);
		Packet endPkt = classicClient.getPacket(PacketType.worldDataEnd, clientState, Packet.CLIENTBOUND);
		if (startPkt == null || chunkPkt == null || endPkt == null) return null;
		int width = classicViewWidth;
		int height = classicViewHeight;
		int depth = classicViewDepth;
		long volumeLong = (long) width * (long) height * (long) depth;
		if (volumeLong <= 0 || volumeLong > MAX_CLASSIC_VOLUME) return null;
		int volume = (int) volumeLong;
		byte[] blocks = new byte[volume];
		Versions sourceVer = classicViewSourceVer;
		Map<Integer, Integer> mapCache = new HashMap<Integer, Integer>();
		for (int j = 0; j < depth; j++) {
			int serverZ = classicViewOriginZ + j;
			int cz = Math.floorDiv(serverZ, 16);
			int lz = Math.floorMod(serverZ, 16);
			for (int i = 0; i < width; i++) {
				int serverX = classicViewOriginX + i;
				int cx = Math.floorDiv(serverX, 16);
				int lx = Math.floorMod(serverX, 16);
				LegacySourceChunk chunk = classicSourceChunks.get(Long.valueOf(chunkKey(cx, cz)));
				if (chunk == null) continue;
				int columnBase = i + j * width;
				int sourceBase = (lx << 11) | (lz << 7);
				for (int ly = 0; ly < height; ly++) {
					int serverY = classicViewOriginY + ly;
					if (serverY < 0 || serverY >= 128) continue;
					int idx = sourceBase | serverY;
					int sourceState = chunk.states[idx];
					if (sourceState == 0) continue;
					int classicId = classicBlockFromSourceState(sourceVer, classicClient, sourceState, mapCache);
					if (classicId != 0) blocks[columnBase + ly * width * depth] = (byte) classicId;
				}
			}
		}
		byte[] compressed = gzipClassicLevel(blocks);
		if (compressed == null) return null;
		List<ParsedPacket> out = new ArrayList<ParsedPacket>();
		Map<String, List<Object>> noFields = new LinkedHashMap<String, List<Object>>();
		out.add(makePacket(startPkt, buildTargetValues(startPkt, noFields, new LinkedHashMap<String, Object>()),
				"classicLevelInit"));
		int total = compressed.length;
		for (int off = 0; off < total; off += 1024) {
			int len = Math.min(1024, total - off);
			byte[] data = new byte[1024];
			System.arraycopy(compressed, off, data, 0, len);
			int percent = (int) Math.min(100L, ((long) (off + len) * 100L) / total);
			Map<String, Object> overrides = new LinkedHashMap<String, Object>();
			overrides.put("dataLength", Short.valueOf((short) len));
			overrides.put("data", data);
			overrides.put("progress", Byte.valueOf((byte) percent));
			out.add(makePacket(chunkPkt, buildTargetValues(chunkPkt, noFields, overrides), "classicLevelData"));
		}
		Map<String, Object> end = new LinkedHashMap<String, Object>();
		end.put("width", Short.valueOf((short) width));
		end.put("height", Short.valueOf((short) height));
		end.put("depth", Short.valueOf((short) depth));
		out.add(makePacket(endPkt, buildTargetValues(endPkt, noFields, end), "classicLevelEnd"));
		return out;
	}

	/** Modern source block index: default state id -> block, used to resolve flattened state ids. */
	private static final class ModernBlockIndex {
		final long[] stateIds;
		final Block[] blocks;

		ModernBlockIndex(long[] stateIds, Block[] blocks) {
			this.stateIds = stateIds;
			this.blocks = blocks;
		}
	}

	private ModernBlockIndex modernBlockIndex(Versions sourceVer) {
		ModernBlockIndex cached = modernBlockIndexes.get(sourceVer);
		if (cached != null) return cached;
		List<Block> blocks = new ArrayList<Block>();
		if (sourceVer != null && sourceVer.blocks != null) {
			for (Block b : sourceVer.blocks) if (b != null) blocks.add(b);
		}
		Collections.sort(blocks, new java.util.Comparator<Block>() {
			@Override
			public int compare(Block a, Block b) {
				return Long.compare(a.blockId, b.blockId);
			}
		});
		long[] ids = new long[blocks.size()];
		for (int i = 0; i < blocks.size(); i++) ids[i] = blocks.get(i).blockId;
		ModernBlockIndex index = new ModernBlockIndex(ids, blocks.toArray(new Block[blocks.size()]));
		ModernBlockIndex previous = modernBlockIndexes.putIfAbsent(sourceVer, index);
		return previous != null ? previous : index;
	}

	private static String normalizedBlockName(Block block) {
		if (block == null) return "";
		String name = block.blockName != null && !block.blockName.isEmpty() ? block.blockName : block.blockIdString;
		if (name == null) return "";
		name = name.toLowerCase(Locale.ROOT);
		int colon = name.indexOf(':');
		if (colon >= 0) name = name.substring(colon + 1);
		return name;
	}

	/** Resolves a modern flattened state id to its base block using the nearest default state id. */
	private Block modernBlockForState(Versions sourceVer, int state) {
		ModernBlockIndex index = modernBlockIndex(sourceVer);
		int lo = 0, hi = index.stateIds.length - 1, found = -1;
		long wanted = state & 0xFFFFFFFFL;
		while (lo <= hi) {
			int mid = (lo + hi) >>> 1;
			if (index.stateIds[mid] <= wanted) {
				found = mid;
				lo = mid + 1;
			} else {
				hi = mid - 1;
			}
		}
		return found >= 0 ? index.blocks[found] : null;
	}

	/** Maps a modern (1.13+ flattened) block-state id to the classic client's 0..49 block registry. */
	private int modernStateToClassicBlock(Versions sourceVer, Versions classicClient, int state) {
		Block sourceBlock = modernBlockForState(sourceVer, state);
		if (sourceBlock == null) return 1;
		String name = normalizedBlockName(sourceBlock);
		if (name.isEmpty() || "air".equals(name) || "cave_air".equals(name) || "void_air".equals(name)) return 0;
		int mapped = classicBlockIdForModernName(name);
		if (mapped >= 0) return mapped;
		// Fall back to the content remapper for less common names.
		ContentRemapper.BlockTable table = contentRemapper.blockTable(sourceVer, classicClient);
		ContentRemapper.Match<Block> match = table.match(sourceBlock);
		if (match != null && match.isMapped() && match.target != null) {
			long id = match.target.blockId;
			if (id >= 0 && id <= 49) return (int) id;
		}
		return 1; // stone fallback
	}

	/** Explicit modern block name -> classic 0.30 block id mapping (returns -1 when unknown). */
	private static int classicBlockIdForModernName(String name) {
		if (name.endsWith("_wool") || "wool".equals(name) || name.startsWith("cloth")) {
			String color = name;
			if (color.endsWith("_wool")) color = color.substring(0, color.length() - 5);
			if ("white".equals(color)) return 36;
			if ("orange".equals(color)) return 22;
			if ("magenta".equals(color)) return 32;
			if ("light_blue".equals(color)) return 28;
			if ("yellow".equals(color)) return 23;
			if ("lime".equals(color)) return 24;
			if ("pink".equals(color)) return 33;
			if ("gray".equals(color)) return 34;
			if ("light_gray".equals(color) || "silver".equals(color)) return 35;
			if ("cyan".equals(color)) return 27;
			if ("purple".equals(color)) return 30;
			if ("blue".equals(color)) return 29;
			if ("brown".equals(color)) return 31;
			if ("green".equals(color)) return 25;
			if ("red".equals(color)) return 21;
			if ("black".equals(color)) return 34;
			return 35;
		}
		if (name.equals("stone") || name.equals("granite") || name.equals("polished_granite") || name.equals("diorite")
				|| name.equals("polished_diorite") || name.equals("andesite") || name.equals("polished_andesite")
				|| name.equals("stone_bricks") || name.equals("mossy_stone_bricks") || name.equals("cracked_stone_bricks")
				|| name.equals("chiseled_stone_bricks") || name.equals("smooth_stone") || name.equals("infested_stone")
				|| name.equals("stone_stairs") || name.equals("stone_slab") || name.equals("smooth_stone_slab")
				|| name.equals("smooth_sandstone") || name.equals("cut_sandstone") || name.equals("chiseled_sandstone")) {
			if (name.equals("stone_slab") || name.equals("smooth_stone_slab")) return 44;
			return 1;
		}
		if (name.equals("grass_block") || name.equals("grass")) return 2;
		if (name.equals("dirt") || name.equals("coarse_dirt") || name.equals("podzol") || name.equals("mycelium")
				|| name.equals("grass_path") || name.equals("dirt_path") || name.equals("farmland")) return 3;
		if (name.equals("cobblestone") || name.equals("cobblestone_stairs") || name.equals("cobblestone_slab")) {
			if (name.equals("cobblestone_slab")) return 44;
			return 4;
		}
		if (name.equals("planks") || name.endsWith("_planks")) return 5;
		if (name.equals("sapling") || name.endsWith("_sapling")) return 6;
		if (name.equals("bedrock")) return 7;
		if (name.equals("flowing_water")) return 8;
		if (name.equals("water") || name.equals("water_still") || name.equals("water_moving")) return 9;
		if (name.equals("flowing_lava")) return 10;
		if (name.equals("lava") || name.equals("lava_still") || name.equals("lava_moving")) return 11;
		if (name.equals("sand") || name.equals("red_sand") || name.equals("suspicious_sand")) return 12;
		if (name.equals("gravel") || name.equals("suspicious_gravel")) return 13;
		if (name.equals("gold_ore") || name.equals("deepslate_gold_ore")) return 14;
		if (name.equals("iron_ore") || name.equals("deepslate_iron_ore")) return 15;
		if (name.equals("coal_ore") || name.equals("deepslate_coal_ore")) return 16;
		if (name.equals("log") || name.endsWith("_log") || name.endsWith("_wood") || name.endsWith("_stem")
				|| name.endsWith("_hyphae")) return 17;
		if (name.equals("leaves") || name.endsWith("_leaves")) return 18;
		if (name.equals("sponge") || name.equals("wet_sponge")) return 19;
		if (name.equals("glass") || name.equals("glass_pane") || name.endsWith("_stained_glass")
				|| name.endsWith("_stained_glass_pane")) return 20;
		if (name.equals("yellow_flower") || name.equals("dandelion") || name.equals("flower")) return 37;
		if (name.equals("red_flower") || name.equals("poppy") || name.equals("rose") || name.endsWith("_tulip")
				|| name.equals("oxeye_daisy") || name.equals("cornflower") || name.equals("lily_of_the_valley")
				|| name.equals("azure_bluet") || name.equals("blue_orchid") || name.equals("allium")
				|| name.equals("wither_rose") || name.equals("sunflower") || name.equals("lilac")
				|| name.equals("rose_bush") || name.equals("peony")) return 38;
		if (name.equals("brown_mushroom") || name.equals("mushroom1")) return 39;
		if (name.equals("red_mushroom") || name.equals("mushroom2")) return 40;
		if (name.equals("gold_block") || name.equals("gold")) return 41;
		if (name.equals("iron_block") || name.equals("iron")) return 42;
		if (name.equals("double_stone_slab") || name.equals("slab_full") || name.endsWith("_slab")
				&& name.startsWith("double_")) return 43;
		if (name.equals("bricks") || name.equals("brick_block") || name.equals("brick")) return 45;
		if (name.equals("tnt")) return 46;
		if (name.equals("bookshelf")) return 47;
		if (name.equals("mossy_cobblestone") || name.equals("moss_stone")) return 48;
		if (name.equals("obsidian")) return 49;
		return -1;
	}

	/** Maps a source chunk/block state (legacy packed or modern flattened) to the classic block registry. */
	private int classicBlockFromSourceState(Versions sourceVer, Versions classicClient, int state,
			Map<Integer, Integer> cache) {
		Integer cached = cache.get(Integer.valueOf(state));
		if (cached != null) return cached.intValue();
		boolean flattened = sourceVer != null && sourceVer.protocolNumber >= 346;
		int out;
		if (flattened) {
			out = directTranslation ? (state & 0xFF) : modernStateToClassicBlock(sourceVer, classicClient, state);
		} else {
			int sourceId = (state >> 4) & 0xFFF;
			int meta = state & 0xF;
			if (directTranslation) {
				out = sourceId & 0xFF;
			} else if (sourceId == 35) {
				out = CLASSIC_CLOTH_FROM_META[meta & 0xF];
			} else if ((sourceId >= 0 && sourceId <= 20) || (sourceId >= 37 && sourceId <= 49)) {
				out = sourceId;
			} else {
				Block mapped = remapBlockByWireId(sourceId, meta, sourceVer, classicClient);
				out = mapped != null ? (int) (mapped.blockId & 0xFF) : 1; // fallback: stone
			}
		}
		cache.put(Integer.valueOf(state), Integer.valueOf(out));
		return out;
	}

	/** Maps a legacy source alpha/beta block id + metadata to the classic client's block registry. */
	private int classicBlockFromSource(Versions sourceVer, Versions classicClient, int sourceId, int meta,
			Map<Integer, Integer> cache) {
		return classicBlockFromSourceState(sourceVer, classicClient, ((sourceId & 0xFFF) << 4) | (meta & 0xF), cache);
	}

	/** Builds a classic self spawn/teleport packet from a server-space player state. */
	private ParsedPacket buildClassicSelfPacket(Versions classicClient, String state, WorldSession.PlayerState snapshot,
			boolean spawn) {
		if (classicClient == null || snapshot == null || !snapshot.hasPosition) return null;
		double clientX = worldSession.serverToClientX(snapshot.x);
		double clientFeetY = worldSession.serverToClientY(snapshot.feetY);
		double clientZ = worldSession.serverToClientZ(snapshot.z);
		int fx = (int) Math.round(clientX * 32.0D);
		int fy = classicWireYFromFeet(clientFeetY); // classic player Y is the eye height (feet + 1.62)
		int fz = (int) Math.round(clientZ * 32.0D);
		float yaw = snapshot.hasAngles ? snapshot.yaw : 0.0F;
		float pitch = snapshot.hasAngles ? snapshot.pitch : 0.0F;
		Packet packet = null;
		if (spawn) packet = classicClient.getPacket(PacketType.addPlayer, state, Packet.CLIENTBOUND);
		if (!spawn && !classicSelfTeleportUsesAddPlayer(classicClient)) {
			packet = classicClient.getPacket(PacketType.entityTeleport, state, Packet.CLIENTBOUND);
		}
		if (packet == null && spawn) packet = classicClient.getPacket(PacketType.addPlayer, state, Packet.CLIENTBOUND);
		if (packet == null) packet = classicClient.getPacket(PacketType.entityTeleport, state, Packet.CLIENTBOUND);
		if (packet == null) return null;
		Map<String, Object> overrides = new LinkedHashMap<String, Object>();
		overrides.put("id", Byte.valueOf((byte) -1));
		if (hasField(packet, "name")) overrides.put("name", loginUsername != null ? loginUsername : "player");
		overrides.put("x", Short.valueOf((short) fx));
		overrides.put("y", Short.valueOf((short) fy));
		overrides.put("z", Short.valueOf((short) fz));
		overrides.put("yaw", Byte.valueOf(classicSelfYawByte(classicClient, yaw)));
		overrides.put("pitch", Byte.valueOf(degreesToClassicPitch(pitch)));
		if (spawn && packet.packetType == PacketType.addPlayer) {
			// Spawn Player (id -1) sets the classic client's respawn point (used by the R key).
			synchronized (classicViewLock) {
				classicSpawnKnown = true;
				classicSpawnUnitsX = fx;
				classicSpawnUnitsY = fy;
				classicSpawnUnitsZ = fz;
				classicAtSpawn = true;
			}
		}
		return makePacket(packet, buildTargetValues(packet, new LinkedHashMap<String, List<Object>>(), overrides),
				spawn ? "classicSelfSpawn" : "classicSelfTeleport");
	}

	private void updateClientHotbarSlot(ParsedPacket source) {
		if (source == null) return;
		Map<String, List<Object>> fields = PacketInspector.fields(source);
		Object raw = firstValue(fields, "slot");
		if (raw == null && !source.values.isEmpty()) raw = source.values.get(0);
		if (raw instanceof Number) {
			int slot = ((Number) raw).intValue();
			if (slot >= 0 && slot <= 8) clientHotbarSlot = slot;
		}
	}

	private void trackCreativeMenuSlot(ParsedPacket source, Versions clientVer, Versions targetVer, String state) {
		if (source == null) return;
		Map<String, List<Object>> fields = PacketInspector.fields(source);
		Object slotRaw = firstValue(fields, "slotNum");
		if (slotRaw == null) slotRaw = firstValue(fields, "slot");
		if (!(slotRaw instanceof Number)) return;
		int slotNum = ((Number) slotRaw).intValue();
		if (slotNum < 36 || slotNum > 44) return;
		int hotbar = slotNum - 36;
		ItemStackData stack = null;
		Object rawStack = firstValue(fields, "itemStack");
		if (rawStack == null) rawStack = firstValue(fields, "item");
		if (rawStack instanceof ItemStackData) stack = (ItemStackData) rawStack;
		if (stack == null) {
			for (Object v : source.values) {
				if (v instanceof ItemStackData) {
					stack = (ItemStackData) v;
					break;
				}
			}
		}
		if (stack == null || stack.isEmpty() || stack.amount <= 0) {
			clientHotbarItemIds[hotbar] = -1;
			clientHotbarItemDamage[hotbar] = 0;
			return;
		}
		if (targetVer != null && "classic".equals(targetVer.networkType)) {
			int classicBlock = classicBlockForClientItem(clientVer, stack.id, stack.damage);
			if (classicBlock <= 0 || !classicPlacementAllowed(targetVer, classicBlock)) {
				ParsedPacket clear = buildGiveItemPacket(clientVer, state, hotbar, ItemStackData.EMPTY);
				if (clear != null) queueToClient(clear);
				if (warnedClassicGiveItems.add(Integer.valueOf(stack.id))) {
					reply(clientVer, state, "Item id " + stack.id + " is not available on classic server "
							+ targetVer.version + "; slot cleared.");
				}
				clientHotbarItemIds[hotbar] = -1;
				clientHotbarItemDamage[hotbar] = 0;
				return;
			}
		}
		clientHotbarItemIds[hotbar] = stack.id;
		clientHotbarItemDamage[hotbar] = stack.damage;
	}

	/** 26.1 (protocol 775) changed BlockPos packing to x<<38 | z<<12 | y. */
	private static boolean usesNewBlockPosPacking(Versions ver) {
		return ver != null && ver.protocolNumber >= 775;
	}

	private static int[] unpackBlockPosition(Object value, Versions ver) {
		if (!(value instanceof Number)) return null;
		long packed = ((Number) value).longValue();
		int x = (int) (packed >> 38);
		int y, z;
		if (usesNewBlockPosPacking(ver)) {
			// 26.1+: x in the top 26 bits, z in the next 26 bits, signed y in the low 12 bits.
			y = (int) (packed << 52 >> 52);
			z = (int) (packed << 26 >> 38);
		} else {
			// 1.8-1.21.11: x in the top 26 bits, signed y in the next 12 bits, z in the low 26.
			y = (int) (packed << 26 >> 52);
			z = (int) (packed << 38 >> 38);
		}
		return new int[] { x, y, z };
	}

	private static int[] extractBlockPosition(ParsedPacket source, Versions sourceVer) {
		if (source == null) return null;
		Map<String, List<Object>> fields = PacketInspector.fields(source);
		Object pos = firstValue(fields, "pos");
		if (pos == null) pos = firstValue(fields, "blockHit_pos");
		if (pos == null) pos = firstValue(fields, "position");
		if (pos != null) {
			int[] unpacked = unpackBlockPosition(pos, sourceVer);
			if (unpacked != null) return unpacked;
		}
		Object x = firstValue(fields, "x");
		Object y = firstValue(fields, "y");
		Object z = firstValue(fields, "z");
		if (x instanceof Number && y instanceof Number && z instanceof Number) {
			return new int[] { ((Number) x).intValue(), ((Number) y).intValue(), ((Number) z).intValue() };
		}
		return null;
	}

	private static int fieldIntByNames(Map<String, List<Object>> fields, int fallback, String... names) {
		for (String name : names) {
			Object v = firstValue(fields, name);
			if (v instanceof Number) return ((Number) v).intValue();
		}
		return fallback;
	}

	private ParsedPacket classicBlockUsePacket(Versions classicVer, String state, int x, int y, int z, int action,
			int blockId) {
		Packet use = classicVer.getPacket(PacketType.playerUse, state, Packet.SERVERBOUND);
		if (use == null) use = classicVer.getPacket(PacketType.playerUse, Packet.UNKNOWN, Packet.SERVERBOUND);
		if (use == null) use = classicVer.getPacket(PacketType.playerUse);
		if (use == null) return null;
		Map<String, Object> overrides = new LinkedHashMap<String, Object>();
		overrides.put("x", Short.valueOf((short) x));
		overrides.put("y", Short.valueOf((short) y));
		overrides.put("z", Short.valueOf((short) z));
		if (hasField(use, "action")) overrides.put("action", Byte.valueOf((byte) action));
		if (hasField(use, "blockId")) overrides.put("blockId", Byte.valueOf((byte) blockId));
		return makePacket(use, buildTargetValues(use, new LinkedHashMap<String, List<Object>>(), overrides),
				action == 1 ? "classicPlaceBlock" : "classicBreakBlock");
	}

	private static Item findClientItemById(Versions clientVer, int id) {
		if (clientVer == null) return null;
		ContentRegistry.load(clientVer);
		for (Item item : clientVer.items) {
			if (item.itemId == id || item.internalId == id) return item;
		}
		return null;
	}

	private int classicBlockForClientItem(Versions clientVer, int itemId, int damage) {
		if (directTranslation) return itemId & 0xFF;
		Item item = findClientItemById(clientVer, itemId);
		if (item == null) return -1;
		String raw = item.itemName != null && !item.itemName.isEmpty() ? item.itemName : item.itemIdString;
		String name = ContentRegistry.normalizeName(raw);
		if (name.isEmpty()) return -1;
		if (("wool".equals(name) || "cloth".equals(name)) && damage >= 0
				&& damage < CLASSIC_CLOTH_FROM_META.length) {
			return CLASSIC_CLOTH_FROM_META[damage & 15];
		}
		if ("grass".equals(name)) return 2;
		return classicBlockIdForModernName(name);
	}

	/** True when the target classic server version can accept a client block placement of this id. */
	private static boolean classicPlacementAllowed(Versions classicVer, int blockId) {
		if (classicVer == null || blockId <= 0) return false;
		if (classicVer.protocolNumber == 7) {
			// Late classic (0.28-0.30) servers validate placements against their creative tile list.
			switch (blockId) {
			case 2: case 7: case 8: case 9: case 10: case 11: case 43:
				return false;
			default:
				return blockId <= 49;
			}
		}
		ContentRegistry.load(classicVer);
		for (Block block : classicVer.blocks) {
			if (block.blockId == blockId) return true;
		}
		return false;
	}

	private ParsedPacket bridgeHandActionToClassic(ParsedPacket source, Versions sourceVer,
			Versions classicVer, String state) {
		Map<String, List<Object>> fields = PacketInspector.fields(source);
		int action = fieldIntByNames(fields, -1, "action", "status");
		boolean modern = source.packet.isModern();
		if (modern) {
			if (action != 0 && action != 2) return null;
		} else {
			// Survival digs complete with action 3 through Beta 1.2, and action 2 from Beta 1.3.
			int finishedDig = versionBefore(sourceVer, "b1.3") ? 3 : 2;
			if (action != (localClientGameMode == 1 ? 0 : finishedDig)) return null;
		}
		int[] pos = extractBlockPosition(source, sourceVer);
		if (pos == null) return null;
		int serverX = worldSession.clientToServerBlockX(pos[0]);
		int serverY = worldSession.clientToServerBlockY(pos[1]);
		int serverZ = worldSession.clientToServerBlockZ(pos[2]);
		// Native Classic clients send a valid selected tile even when removing a block.
		return classicBlockUsePacket(classicVer, state, serverX, serverY, serverZ, 0, modern ? 0 : 1);
	}

	private ParsedPacket bridgeUseBlockToClassic(ParsedPacket source, Versions sourceVer,
			Versions classicVer, String state) {
		Map<String, List<Object>> fields = PacketInspector.fields(source);
		if (source.packet.packetType == PacketType.playerUseBlock) {
			int hand = fieldIntByNames(fields, 0, "hand");
			if (hand != 0) return null;
		}
		int[] pos = extractBlockPosition(source, sourceVer);
		if (pos == null) return null;
		int face = fieldIntByNames(fields, -1, "face", "blockHit_direction", "direction");
		if (face < 0 || face > 5) return null;
		int serverX = worldSession.clientToServerBlockX(pos[0]);
		int serverY = worldSession.clientToServerBlockY(pos[1]);
		int serverZ = worldSession.clientToServerBlockZ(pos[2]);
		int heldId;
		int heldDamage;
		Object rawItem = firstValue(fields, "itemInHand");
		if (rawItem instanceof ItemStackData) {
			ItemStackData stack = (ItemStackData) rawItem;
			if (stack.isEmpty()) return null;
			heldId = stack.id;
			heldDamage = stack.damage;
		} else if (!source.packet.isModern()) {
			// Alpha sends a bare block ID; other legacy layouts can name the item and count.
			heldId = fieldIntByNames(fields, -1, "blockId", "itemId");
			if (heldId <= 0 || heldId > 255 || fieldIntByNames(fields, 1, "count") <= 0) return null;
			heldDamage = fieldIntByNames(fields, 0, "damage");
		} else {
			int slot = clientHotbarSlot;
			if (slot < 0 || slot > 8) slot = 0;
			heldId = clientHotbarItemIds[slot];
			heldDamage = clientHotbarItemDamage[slot];
		}
		if (heldId < 0) return null;
		int classicBlock = classicBlockForClientItem(sourceVer, heldId, heldDamage);
		if (classicBlock <= 0) return null;
		if (!classicPlacementAllowed(classicVer, classicBlock)) {
			if (warnedClassicPlacements.add(Integer.valueOf(classicBlock))) {
				reply(sourceVer, PacketSession.PLAY, "Classic server " + classicVer.version
						+ " cannot store block id " + classicBlock + "; that item was not placed.");
			}
			return null;
		}
		// Java clients target a block and place against the clicked face. Do not trust the
		// initial classic world cache here: it is stale after either client edits blocks, and treating
		// a cached air position as replaceable puts the block inside the clicked face instead of
		// adjacent to it (classic servers then reject or place it at the wrong coordinates).
		int placeX = serverX, placeY = serverY, placeZ = serverZ;
		switch (face) {
		case 0: placeY--; break; // down
		case 1: placeY++; break; // up
		case 2: placeZ--; break; // north
		case 3: placeZ++; break; // south
		case 4: placeX--; break; // west
		case 5: placeX++; break; // east
		default: break;
		}
		return classicBlockUsePacket(classicVer, state, placeX, placeY, placeZ, 1, classicBlock);
	}

	/** C2S: combine client position and look updates into an absolute Classic move. */
	private ParsedPacket bridgeClientMoveToClassic(ParsedPacket source, Versions classicVer, String state) {
		Packet target = classicVer.getPacket(PacketType.entityTeleport, state, Packet.SERVERBOUND);
		if (target == null) target = classicVer.getPacket(PacketType.entityTeleport, Packet.UNKNOWN, Packet.SERVERBOUND);
		if (target == null) target = classicVer.getPacket(PacketType.entityTeleport);
		if (target == null) return null;
		MovementSlots slots = MovementSlots.of(source.packet);
		Map<String, List<Object>> fields = PacketInspector.fields(source);
		double x = Double.NaN, feetY = Double.NaN, z = Double.NaN;
		if (slots.hasPosition()) {
			x = numberAt(source.values, slots.x);
			feetY = slots.minY >= 0 ? numberAt(source.values, slots.minY) : (slots.y >= 0 ? numberAt(source.values, slots.y) : Double.NaN);
			z = numberAt(source.values, slots.z);
		} else {
			x = fieldNumber(fields, "x");
			feetY = fieldNumber(fields, "minY");
			if (Double.isNaN(feetY)) feetY = fieldNumber(fields, "y");
			z = fieldNumber(fields, "z");
		}
		double yaw = Double.NaN, pitch = Double.NaN;
		if (slots.hasAngles()) {
			yaw = numberAt(source.values, slots.yaw);
			pitch = numberAt(source.values, slots.pitch);
		} else {
			yaw = fieldNumber(fields, "yaw");
			if (Double.isNaN(yaw)) yaw = fieldNumber(fields, "yRot");
			pitch = fieldNumber(fields, "pitch");
			if (Double.isNaN(pitch)) pitch = fieldNumber(fields, "xRot");
		}
		WorldSession.PlayerState st;
		synchronized (worldSession) {
			st = worldSession.getPlayerState();
			if (!Double.isNaN(x) && !Double.isNaN(feetY) && !Double.isNaN(z)) {
				st.x = worldSession.clientToServerX(x);
				st.feetY = worldSession.clientToServerY(feetY);
				st.z = worldSession.clientToServerZ(z);
				st.hasPosition = true;
			}
			if (!Double.isNaN(yaw) && !Double.isNaN(pitch)) {
				st.yaw = (float) yaw;
				st.pitch = (float) pitch;
				st.hasAngles = true;
			}
			worldSession.setPlayerState(st);
		}
		// A look packet can arrive before the first position; retain it without inventing a position.
		if (!st.hasPosition) return ParsedPacket.consumed();
		Map<String, Object> overrides = new LinkedHashMap<String, Object>();
		overrides.put("id", Byte.valueOf((byte) -1));
		overrides.put("x", Short.valueOf((short) Math.round(st.x * 32.0D)));
		short eyeY = isClassic15(classicVer)
				? (short) ((st.feetY + WorldSession.EYE_HEIGHT) * 32.0D)
				: classicWireYFromFeet(st.feetY);
		overrides.put("y", Short.valueOf(eyeY));
		overrides.put("z", Short.valueOf((short) Math.round(st.z * 32.0D)));
		float finalYaw = st.hasAngles ? st.yaw : 0.0F;
		float finalPitch = st.hasAngles ? st.pitch : 0.0F;
		overrides.put("yaw", Byte.valueOf(degreesToClassicEntityYaw(finalYaw)));
		overrides.put("pitch", Byte.valueOf(degreesToClassicPitch(finalPitch)));
		return makePacket(target, buildTargetValues(target, new LinkedHashMap<String, List<Object>>(), overrides),
				"classicSelfMove");
	}

	private static double fieldNumber(Map<String, List<Object>> fields, String name) {
		if (fields == null) return Double.NaN;
		List<Object> list = fields.get(name);
		if (list == null || list.isEmpty()) return Double.NaN;
		Object v = list.get(0);
		return v instanceof Number ? ((Number) v).doubleValue() : Double.NaN;
	}

	/** C2S: classic self Position and Orientation -> target server player position/movement packet. */
	private ParsedPacket bridgeClassicSelfMoveToServer(ParsedPacket source, Versions classicVer, Versions serverVer,
			String state, String flow) {
		int id = packetInt(source, "id", 0);
		if (id != -1 && id != 255) return null;
		int unitsX = packetInt(source, "x", 0);
		int unitsY = packetInt(source, "y", 0);
		int unitsZ = packetInt(source, "z", 0);
		double clientX = unitsX / 32.0D;
		double clientZ = unitsZ / 32.0D;
		float yaw = classicEntityYawToDegrees(packetInt(source, "yaw", 0));
		float pitch = classicPitchToDegrees(packetInt(source, "pitch", 0));
		boolean respawnPressed = false;
		synchronized (classicViewLock) {
			if (classicSpawnKnown) {
				boolean atSpawn = Math.abs(unitsX - classicSpawnUnitsX) <= 2
						&& Math.abs(unitsY - classicSpawnUnitsY) <= 2
						&& Math.abs(unitsZ - classicSpawnUnitsZ) <= 2;
				// Classic has no dedicated respawn packet: pressing R moves the player to the spawn
				// point set by Spawn Player (0x07 id -1) and sends that position. Detect the jump.
				if (recenterOnRespawn && atSpawn && !classicAtSpawn) respawnPressed = true;
				classicAtSpawn = atSpawn;
			}
		}
		double serverX = worldSession.clientToServerX(clientX);
		// Classic self movement carries the eye position (feet + 1.62) in wire Y.
		double serverFeetY = worldSession.clientToServerY(unitsY / 32.0D - WorldSession.EYE_HEIGHT);
		double serverZ = worldSession.clientToServerZ(clientZ);
		WorldSession.PlayerState snapshot;
		synchronized (worldSession) {
			WorldSession.PlayerState st = worldSession.getPlayerState();
			st.hasPosition = true;
			st.x = serverX;
			st.feetY = serverFeetY;
			st.z = serverZ;
			st.hasAngles = true;
			st.yaw = yaw;
			st.pitch = pitch;
			st.hasOnGround = true;
			st.onGround = true;
			worldSession.setPlayerState(st);
			snapshot = st.copy();
		}
		ParsedPacket move = buildServerboundMovePacket(serverVer, state, snapshot);
		List<ParsedPacket> resend = null;
		synchronized (classicViewLock) {
			if (classicViewBuilt) {
				int pcx = Math.floorDiv((int) Math.floor(serverX), 16);
				int pcz = Math.floorDiv((int) Math.floor(serverZ), 16);
				boolean recenter = respawnPressed || needsClassicRecenterLocked(pcx, pcz,
						worldSession.getClassicViewRadius(), worldSession.getClassicRecenterMode());
				if (recenter) {
					resend = recenterClassicViewLocked(classicVer, state, serverX, serverZ, serverVer);
				}
				if (resend != null) {
					ParsedPacket self = buildClassicSelfPacket(classicVer, state, snapshot, true);
					if (self != null) resend.add(self);
				}
			}
		}
		if (resend != null) {
			for (ParsedPacket packet : resend) queueToClient(packet);
		}
		return move != null ? move : ParsedPacket.consumed();
	}

	private ParsedPacket buildServerboundMovePacket(Versions serverVer, String state, WorldSession.PlayerState snapshot) {
		Packet target = serverVer.getPacket(PacketType.playerMovePositionAndAngles, state, Packet.SERVERBOUND);
		if (target == null) {
			target = serverVer.getPacket(PacketType.playerMovePositionAndAngles, PacketSession.PLAY,
					Packet.SERVERBOUND);
		}
		if (target == null) target = serverVer.getPacket(PacketType.playerMovePosition, state, Packet.SERVERBOUND);
		if (target == null) return null;
		List<Object> values = buildTargetValues(target, new LinkedHashMap<String, List<Object>>(),
				new LinkedHashMap<String, Object>());
		PlayerMovement movement = new PlayerMovement();
		movement.state = snapshot;
		movement.serverbound = true;
		writePlayerMovementTarget(target, values, movement, Packet.SERVERBOUND);
		return makePacket(target, values, "proxyPlayerMove");
	}

	/** S2C: classic server self addPlayer/entityTeleport -> alpha+ client teleport packet. */
	private ParsedPacket bridgeClassicServerSelfToClient(ParsedPacket source, Versions classicServer,
			Versions clientVer, String state, String flow) {
		int id = packetInt(source, "id", 0);
		if (id != -1 && id != 255) return null;
		double serverX = packetInt(source, "x", 0) / 32.0D;
		double serverZ = packetInt(source, "z", 0) / 32.0D;
		boolean spawnJoin = source.packet.packetType == PacketType.addPlayer;
		double feetY = classicSelfFeetY(classicServer, packetInt(source, "y", 0), spawnJoin);
		float yaw = classicEntityYawToDegrees(packetInt(source, "yaw", 0));
		float pitch = classicPitchToDegrees(packetInt(source, "pitch", 0));
		synchronized (worldSession) {
			WorldSession.PlayerState st = worldSession.getPlayerState();
			st.hasPosition = true;
			st.x = serverX;
			st.feetY = feetY;
			st.z = serverZ;
			st.hasAngles = true;
			st.yaw = yaw;
			st.pitch = pitch;
			worldSession.setPlayerState(st);
		}
		return buildClientTeleportPacket(clientVer, state, worldSession.serverToClientX(serverX),
				worldSession.serverToClientY(feetY), worldSession.serverToClientZ(serverZ), yaw, pitch, false);
	}

	private ParsedPacket handleBlockChangeToClassic(ParsedPacket source, Versions sourceVer, Versions classicVer,
			String state, PacketType type) {
		synchronized (classicViewLock) {
			if (!classicViewBuilt) return ParsedPacket.consumed();
			Packet setBlock = classicVer.getPacket(PacketType.blockUpdate, state, Packet.CLIENTBOUND);
			if (setBlock == null) return ParsedPacket.consumed();
			Map<Integer, Integer> mapCache = new HashMap<Integer, Integer>();
			List<ParsedPacket> updates = new ArrayList<ParsedPacket>();
			Map<String, List<Object>> fields = PacketInspector.fields(source);
			if (type == PacketType.blockUpdate) {
				int x = packetInt(source, "x", 0);
				int y = packetInt(source, "y", 0);
				int z = packetInt(source, "z", 0);
				Object packedPos = firstValue(fields, "pos");
				if (firstValue(fields, "x") == null && packedPos instanceof Number) {
					int[] xyz = unpackBlockPosition(packedPos, sourceVer);
					if (xyz != null) {
						x = xyz[0];
						y = xyz[1];
						z = xyz[2];
					}
				}
				int sourceState;
				Object blockState = firstValue(fields, "blockState");
				if (blockState instanceof Number) {
					sourceState = ((Number) blockState).intValue();
					// Pre-1.13 legacy wire states are packed (id<<4)|meta; 1.13+ are flattened state ids.
					if (sourceVer.protocolNumber < 346 && !PacketCodec.isModernVersion(sourceVer)) {
						sourceState = sourceState & 0xFFFF;
					}
				} else {
					int blockId = packetInt(source, "blockId", 0);
					int meta = packetInt(source, "metadata", 0);
					sourceState = ((blockId & 0xFFF) << 4) | (meta & 0xF);
				}
				ParsedPacket one = classicSetBlockPacketState(setBlock, classicVer, sourceVer, x, y, z, sourceState,
						mapCache);
				if (one != null) updates.add(one);
			} else {
				int chunkX = packetInt(source, "chunkX", 0);
				int chunkZ = packetInt(source, "chunkZ", 0);
				Object posObj = firstValue(fields, "positions");
				Object idsObj = firstValue(fields, "blockIds");
				Object metaObj = firstValue(fields, "metadata");
				if (posObj instanceof short[] && idsObj instanceof byte[]) {
					short[] positions = (short[]) posObj;
					byte[] ids = (byte[]) idsObj;
					byte[] metas = metaObj instanceof byte[] ? (byte[]) metaObj : new byte[ids.length];
					int n = Math.min(positions.length, ids.length);
					for (int i = 0; i < n; i++) {
						int packed = positions[i] & 0xFFFF;
						int lx = (packed >> 12) & 0xF;
						int lz = (packed >> 8) & 0xF;
						int y = packed & 0xFF;
						int blockId = ids[i] & 0xFF;
						int meta = i < metas.length ? metas[i] & 0xF : 0;
						int sourceState = ((blockId & 0xFFF) << 4) | (meta & 0xF);
						ParsedPacket one = classicSetBlockPacketState(setBlock, classicVer, sourceVer,
								chunkX * 16 + lx, y, chunkZ * 16 + lz, sourceState, mapCache);
						if (one != null) updates.add(one);
					}
				} else {
					// Modern repeated [packedPosition, blockState] records (visitable through layout fields).
					List<Object> positions = fields.get("packedPosition");
					List<Object> states = fields.get("blockState");
					if (positions != null && states != null) {
						int n = Math.min(positions.size(), states.size());
						for (int i = 0; i < n; i++) {
							Object p = positions.get(i), s = states.get(i);
							if (!(p instanceof Number) || !(s instanceof Number)) continue;
							int packed = ((Number) p).intValue() & 0xFFFF;
							int lx = (packed >> 12) & 0xF;
							int lz = (packed >> 8) & 0xF;
							int y = packed & 0xFF;
							ParsedPacket one = classicSetBlockPacketState(setBlock, classicVer, sourceVer,
									chunkX * 16 + lx, y, chunkZ * 16 + lz, ((Number) s).intValue(), mapCache);
							if (one != null) updates.add(one);
						}
					}
				}
			}
			return updates.isEmpty() ? ParsedPacket.consumed() : asFollowUpResult(updates);
		}
	}

	private ParsedPacket classicSetBlockPacket(Packet setBlock, Versions classicVer, Versions sourceVer,
			int serverX, int serverY, int serverZ, int blockId, int meta, Map<Integer, Integer> mapCache) {
		return classicSetBlockPacketState(setBlock, classicVer, sourceVer, serverX, serverY, serverZ,
				((blockId & 0xFFF) << 4) | (meta & 0xF), mapCache);
	}

	private ParsedPacket classicSetBlockPacketState(Packet setBlock, Versions classicVer, Versions sourceVer,
			int serverX, int serverY, int serverZ, int sourceState, Map<Integer, Integer> mapCache) {
		int clientX = worldSession.serverToClientBlockX(serverX);
		int clientY = worldSession.serverToClientBlockY(serverY);
		int clientZ = worldSession.serverToClientBlockZ(serverZ);
		if (clientX < 0 || clientY < 0 || clientZ < 0 || clientX >= classicViewWidth
				|| clientY >= classicViewHeight || clientZ >= classicViewDepth) {
			return null;
		}
		int classicId = classicBlockFromSourceState(sourceVer, classicVer, sourceState, mapCache);
		Map<String, Object> overrides = new LinkedHashMap<String, Object>();
		overrides.put("x", Short.valueOf((short) clientX));
		overrides.put("y", Short.valueOf((short) clientY));
		overrides.put("z", Short.valueOf((short) clientZ));
		overrides.put("blockId", Byte.valueOf((byte) classicId));
		return makePacket(setBlock, buildTargetValues(setBlock, new LinkedHashMap<String, List<Object>>(), overrides),
				"classicSetBlock");
	}

	/**
	 * Called after a local proxy command changes the offset or the world limits. Override this to
	 * react, for example by resending chunks or moving spawned entities to match the new offset.
	 */
	protected void onWorldTransformChanged(WorldSession session, Versions clientVer, Versions serverVer, String state) {
	}

	private ParsedPacket handleClassicLevelPacket(ParsedPacket source, Versions sourceVer, Versions targetVer,
			String state, String flow) {
		Packet packet = source.packet;
		if (packet.packetType == PacketType.startWorldData) {
			worldSession.beginClassicLevel();
			return ParsedPacket.consumed();
		}
		if (packet.packetType == PacketType.worldChunk) {
			Object data = fieldValue(source, "data");
			byte[] payload = data instanceof byte[] ? (byte[]) data : new byte[0];
			// Only the first dataLength bytes of the fixed 1024-byte classic array are part of the stream.
			int length = valueInt(source, 0, "dataLength");
			if (length >= 0 && length <= payload.length) payload = Arrays.copyOf(payload, length);
			int progress = valueInt(source, 2, "progress");
			worldSession.appendClassicChunk(payload, progress);
			return ParsedPacket.consumed();
		}
		if (packet.packetType == PacketType.worldDataEnd) {
			// Dimensions only arrive here, after every worldChunk payload.
			int width = valueInt(source, 0, "width", "levelWidth");
			int height = valueInt(source, 1, "height", "levelHeight");
			int depth = valueInt(source, 2, "depth", "levelDepth");
			WorldSession.ClassicLevel level = worldSession.completeClassicLevel(width, height, depth);
			List<ParsedPacket> built = buildClassicLevelPackets(level, sourceVer, targetVer, state, flow);
			if (built == null || built.isEmpty()) return ParsedPacket.consumed();
			ParsedPacket first = null;
			List<ParsedPacket> extra = new ArrayList<ParsedPacket>();
			for (ParsedPacket candidate : built) {
				if (candidate == null || candidate.packet == null) continue;
				if (first == null) first = candidate;
				else extra.add(candidate);
			}
			if (first == null) return ParsedPacket.consumed();
			if (!extra.isEmpty()) {
				if (first.followUps == null) first.followUps = new ArrayList<ParsedPacket>();
				first.followUps.addAll(extra);
			}
			return first;
		}
		return ParsedPacket.consumed();
	}

	// ------------------------------------------------------------------ classic target entity ids

	private synchronized int classicEntityIdForServer(int serverId) {
		Integer existing = serverToClassicEntityIds.get(Integer.valueOf(serverId));
		if (existing != null) return existing.intValue();
		int candidate = -1;
		for (int attempt = 0; attempt < 128; attempt++) {
			int id = nextClassicEntityId.getAndIncrement() & 0x7F;
			if (!classicToServerEntityIds.containsKey(Integer.valueOf(id))) {
				candidate = id;
				break;
			}
		}
		if (candidate < 0) candidate = serverId & 0x7F; // all 128 slots busy: fall back to low bits
		serverToClassicEntityIds.put(Integer.valueOf(serverId), Integer.valueOf(candidate));
		classicToServerEntityIds.put(Integer.valueOf(candidate), Integer.valueOf(serverId));
		return candidate;
	}

	private synchronized Integer classicEntityIdLookup(int serverId) {
		Integer mapped = serverToClassicEntityIds.get(Integer.valueOf(serverId));
		return mapped;
	}

	/** Rewrites the entity/player id field of classic-target packets to a valid 0..127 classic id. */
	private void applyClassicEntityMapping(Packet sourcePacket, Map<String, List<Object>> fields, Packet targetPacket,
			List<Object> targetValues) {
		if (sourcePacket == null || targetPacket == null || targetPacket.argsDesc == null) return;
		int idIndex = targetPacket.argsDesc.indexOf("id");
		if (idIndex < 0 || idIndex >= targetValues.size()) return;
		PacketType type = targetPacket.packetType;
		boolean spawn = type == PacketType.addPlayer || type == PacketType.addMob || type == PacketType.addEntity;
		boolean tracked = spawn || type == PacketType.entityTeleport || type == PacketType.entityMove
				|| type == PacketType.entityMovePosition || type == PacketType.entityMoveAngles
				|| type == PacketType.entityMovePositionAndAngles || type == PacketType.entityData
				|| type == PacketType.entityEquipment || type == PacketType.entityAnimation
				|| type == PacketType.entityHeadAngles || type == PacketType.entityVelocity
				|| type == PacketType.entityPassengers;
		if (!tracked) return;
		Object rawId = firstValue(fields, "id");
		if (!(rawId instanceof Number)) return;
		int serverId = ((Number) rawId).intValue();
		int classicId;
		if (serverId < 0) {
			classicId = -1; // classic self id
		} else if (spawn) {
			classicId = classicEntityIdForServer(serverId);
		} else {
			Integer mapped = classicEntityIdLookup(serverId);
			classicId = mapped != null ? mapped.intValue() : (serverId & 0x7F);
		}
		targetValues.set(idIndex, Byte.valueOf((byte) classicId));
	}

	// ------------------------------------------------------------------ local proxy commands

	/**
	 * Handles client chat messages starting with {@code \}. Returns true when the message was a
	 * proxy command and must not be forwarded to the server. Override to add commands, calling
	 * super first for the built-ins.
	 */
	protected boolean handleProxyCommand(String rawMessage, Versions clientVer, Versions serverVer, String state,
			String flow) {
		if (rawMessage == null) return false;
		String trimmed = rawMessage.trim();
		if (!trimmed.startsWith("\\")) return false;
		String body = trimmed.substring(1).trim();
		String[] parts = body.isEmpty() ? new String[0] : body.split("\\s+");
		String cmd = parts.length == 0 ? "help" : parts[0].toLowerCase(Locale.ROOT);
		WorldSession session = worldSession;
		if ("help".equals(cmd)) {
			reply(clientVer, state, "NetMapp proxy commands (prefix \\, handled locally, never sent to the server):\n"
					+ "\\info - client/server versions, mode, position, offset, limits, view state\n"
					+ "\\where - show server/client position, yaw/pitch, offset and world limits\n"
					+ "\\block [x y z] - identify the block at server coords (or the block you are looking at)\n"
					+ "\\find <name|id> - find a block by name/id in client and server content lists\n"
					+ "\\chunks - show cached/missing chunks in the limited-client view\n"
					+ "\\offset [x y z | reset] - show or set the offset (client coordinate = server coordinate + offset)\n"
					+ "\\limit [minX minY minZ maxX maxY maxZ | clear] - show or set server-space world limits\n"
					+ "\\view [radius [height] | reset | mode edge|page|center|off | respawn on|off | chat on|off]\n"
					+ "\\recenter - rebuild the limited-client view around your current position\n"
					+ "\\center - teleport to the center of the configured world limits\n"
					+ "\\tp <x> <y> <z> [yaw pitch] - teleport to server-space coordinates\n"
					+ "\\give <item|id> [count] [slot] - put an item in a hotbar slot (classic server or creative client)\n"
					+ "\\gamemode [survival|creative|adventure|spectator|0-3] - change client-side game mode on a classic server");
			return true;
		}
		if ("gamemode".equals(cmd) || "gm".equals(cmd)) {
			handleGamemodeCommand(parts, clientVer, serverVer, state);
			return true;
		}
		if ("give".equals(cmd)) {
			handleGiveCommand(parts, clientVer, serverVer, state);
			return true;
		}
		if ("view".equals(cmd) || "size".equals(cmd)) {
			if (parts.length == 1 || "show".equalsIgnoreCase(parts[1])) {
				reply(clientVer, state, describeClassicView(session));
				return true;
			}
			boolean changed = false;
			if (parts.length == 2 && "reset".equalsIgnoreCase(parts[1])) {
				session.resetClassicView();
				changed = true;
			} else if (parts.length == 3 && "mode".equalsIgnoreCase(parts[1])) {
				WorldSession.ClassicRecenterMode mode = WorldSession.ClassicRecenterMode.parse(parts[2]);
				if (mode == null) {
					reply(clientVer, state, "Usage: \\view mode edge|page|center|off");
					return true;
				}
				session.setClassicRecenterMode(mode);
				changed = true;
			} else if (parts.length == 3 && "respawn".equalsIgnoreCase(parts[1])
					&& ("on".equalsIgnoreCase(parts[2]) || "off".equalsIgnoreCase(parts[2]))) {
				setRecenterOnRespawn("on".equalsIgnoreCase(parts[2]));
				reply(clientVer, state, "R-key respawn recenter hook is " + (recenterOnRespawn ? "on." : "off."));
				return true;
			} else if (parts.length == 3 && "chat".equalsIgnoreCase(parts[1])
					&& ("on".equalsIgnoreCase(parts[2]) || "off".equalsIgnoreCase(parts[2]))) {
				setRecenterOnChat("on".equalsIgnoreCase(parts[2]));
				reply(clientVer, state, "Enter/chat recenter hook is " + (recenterOnChat ? "on." : "off."));
				return true;
			} else {
				if (parts.length < 2 || parts.length > 3) {
					reply(clientVer, state, "Usage: \\view [radius [height] | reset | mode edge|page|center|off | respawn on|off | chat on|off]");
					return true;
				}
				int radius;
				int height = session.getClassicViewHeight();
				try {
					radius = Integer.parseInt(parts[1]);
					if (parts.length == 3) height = Integer.parseInt(parts[2]);
				} catch (NumberFormatException e) {
					reply(clientVer, state, "Usage: \\view [radius [height] | reset | mode edge|page|center|off | respawn on|off | chat on|off]");
					return true;
				}
				if (radius < 0 || radius > WorldSession.MAX_CLASSIC_VIEW_RADIUS) {
					reply(clientVer, state, "View radius must be between 0 and " + WorldSession.MAX_CLASSIC_VIEW_RADIUS
							+ " chunks.");
					return true;
				}
				if (height < WorldSession.MIN_CLASSIC_VIEW_HEIGHT || height > WorldSession.MAX_CLASSIC_VIEW_HEIGHT
						|| height % 16 != 0) {
					reply(clientVer, state, "View height must be a multiple of 16 between "
							+ WorldSession.MIN_CLASSIC_VIEW_HEIGHT + " and " + WorldSession.MAX_CLASSIC_VIEW_HEIGHT
							+ " blocks.");
					return true;
				}
				session.setClassicViewRadius(radius);
				session.setClassicViewHeight(height);
				changed = true;
			}
			if (changed) onWorldTransformChanged(session, clientVer, serverVer, state);
			boolean rebuilt = false;
			if ("classic".equals(clientVer.networkType) && !"classic".equals(serverVer.networkType)) {
				Versions mapSource = classicViewSourceVer != null ? classicViewSourceVer : serverVer;
				rebuilt = forceRecenterClassicView(clientVer, state, mapSource);
			}
			reply(clientVer, state, describeClassicView(session)
					+ (rebuilt ? " Rebuilding the finite level." : ""));
			return true;
		}
		if ("recenter".equals(cmd) || "refresh".equals(cmd)) {
			if (!"classic".equals(clientVer.networkType) || "classic".equals(serverVer.networkType)) {
				reply(clientVer, state, "\\recenter is only used by a limited (classic) client viewing an infinite server.");
				return true;
			}
			Versions mapSource = classicViewSourceVer != null ? classicViewSourceVer : serverVer;
			boolean ok = forceRecenterClassicView(clientVer, state, mapSource);
			reply(clientVer, state, ok ? "Recentered the limited-client view." : "Could not recenter: no player position/world data yet.");
			return true;
		}
		if ("info".equals(cmd) || "versions".equals(cmd) || "version".equals(cmd)) {
			WorldSession.PlayerState st = session.getPlayerState();
			StringBuilder sb = new StringBuilder();
			sb.append("Client: ").append(clientVer == null ? "?" : clientVer.version + " (" + clientVer.networkType + ")");
			sb.append(" | Server: ").append(serverVer == null ? "?" : serverVer.version + " (" + serverVer.networkType + ")");
			sb.append(" | Mode: ").append(directTranslation ? "direct (structural only)" : "full (content remap)");
			sb.append(" | Commands: ").append(commandsEnabled ? "on" : "off");
			sb.append(String.format(Locale.ROOT, " | Offset: %.2f, %.2f, %.2f", session.getOffsetX(),
					session.getOffsetY(), session.getOffsetZ()));
			sb.append(" | Limits: ").append(describeLimits(session));
			if (st.hasPosition) {
				sb.append(String.format(Locale.ROOT, " | Player server: %.2f, %.2f, %.2f", st.x, st.feetY, st.z));
				if (st.hasAngles) sb.append(String.format(Locale.ROOT, " yaw/pitch %.1f/%.1f", st.yaw, st.pitch));
			} else {
				sb.append(" | Player: unknown");
			}
			sb.append(" | Client game mode: ").append(gameModeName(localClientGameMode))
					.append(" | Hotbar slot: ").append(clientHotbarSlot);
			sb.append(" | ").append(describeClassicView(session));
			synchronized (classicViewLock) {
				if (classicViewBuilt) {
					sb.append(String.format(Locale.ROOT, " | View origin: %d, %d, %d size %dx%dx%d (center chunk %d, %d)",
							classicViewOriginX, classicViewOriginY, classicViewOriginZ, classicViewWidth, classicViewHeight,
							classicViewDepth, classicViewCenterChunkX, classicViewCenterChunkZ));
				}
			}
			if (lastClassicWorld != null) {
				sb.append(" | Classic world: ").append(lastClassicWorld.width).append("x").append(lastClassicWorld.height)
						.append("x").append(lastClassicWorld.depth).append(" -> ")
						.append(lastClassicWorldTargetVer == null ? "?" : lastClassicWorldTargetVer.version);
			}
			reply(clientVer, state, sb.toString());
			return true;
		}
		if ("block".equals(cmd) || "what".equals(cmd) || "look".equals(cmd)) {
			handleBlockIdentifyCommand(parts, clientVer, serverVer, state);
			return true;
		}
		if ("find".equals(cmd) || "id".equals(cmd) || "blockid".equals(cmd)) {
			handleFindCommand(parts, clientVer, serverVer, state);
			return true;
		}
		if ("chunks".equals(cmd) || "viewinfo".equals(cmd)) {
			reply(clientVer, state, describeClassicView(session) + " | " + describeViewChunks());
			return true;
		}
		if ("where".equals(cmd)) {
			WorldSession.PlayerState st = session.getPlayerState();
			StringBuilder sb = new StringBuilder();
			if (st.hasPosition) {
				sb.append(String.format(Locale.ROOT, "Server position: %.2f, %.2f, %.2f", st.x, st.feetY, st.z));
				sb.append(String.format(Locale.ROOT, " | Client position: %.2f, %.2f, %.2f",
						session.serverToClientX(st.x), session.serverToClientY(st.feetY),
						session.serverToClientZ(st.z)));
			} else {
				sb.append("Player position unknown");
			}
			if (st.hasAngles) sb.append(String.format(Locale.ROOT, " | Yaw/Pitch: %.1f/%.1f", st.yaw, st.pitch));
			sb.append(String.format(Locale.ROOT, " | Offset: %.2f, %.2f, %.2f", session.getOffsetX(),
					session.getOffsetY(), session.getOffsetZ()));
			sb.append(" | Limits: ").append(describeLimits(session));
			WorldSession.ClassicLevel level = session.getClassicLevel();
			if (level != null) {
				sb.append(" | Classic level: ").append(level.getChunkCount()).append(" chunk(s)");
				if (level.isComplete()) {
					sb.append(" ").append(level.getWidth()).append("x").append(level.getHeight()).append("x")
							.append(level.getDepth());
				}
			}
			reply(clientVer, state, sb.toString());
			return true;
		}
		if ("offset".equals(cmd)) {
			if (parts.length == 1 || "show".equalsIgnoreCase(parts[1])) {
				reply(clientVer, state, String.format(Locale.ROOT,
						"Offset: %.2f, %.2f, %.2f (client = server + offset)", session.getOffsetX(),
						session.getOffsetY(), session.getOffsetZ()));
				return true;
			}
			if (parts.length == 2 && ("reset".equalsIgnoreCase(parts[1]) || "0".equals(parts[1]))) {
				session.setOffset(0.0D, 0.0D, 0.0D);
				onWorldTransformChanged(session, clientVer, serverVer, state);
				reply(clientVer, state, "Offset reset to 0, 0, 0.");
				return true;
			}
			double[] v = parseNumbers(parts, 1, 3);
			if (v == null) {
				reply(clientVer, state, "Usage: \\offset [x y z | reset]");
				return true;
			}
			session.setOffset(v[0], v[1], v[2]);
			onWorldTransformChanged(session, clientVer, serverVer, state);
			reply(clientVer, state, String.format(Locale.ROOT,
					"Offset set to %.2f, %.2f, %.2f (client = server + offset). Existing chunks/blocks are not moved automatically.",
					v[0], v[1], v[2]));
			return true;
		}
		if ("limit".equals(cmd) || "limits".equals(cmd)) {
			if (parts.length == 1 || "show".equalsIgnoreCase(parts[1])) {
				reply(clientVer, state, "Limits: " + describeLimits(session));
				return true;
			}
			if (parts.length == 2 && ("clear".equalsIgnoreCase(parts[1]) || "none".equalsIgnoreCase(parts[1])
					|| "off".equalsIgnoreCase(parts[1]) || "reset".equalsIgnoreCase(parts[1]))) {
				session.clearLimits();
				onWorldTransformChanged(session, clientVer, serverVer, state);
				reply(clientVer, state, "World limits cleared.");
				return true;
			}
			double[] v = parseNumbers(parts, 1, 6);
			if (v == null) {
				reply(clientVer, state, "Usage: \\limit [minX minY minZ maxX maxY maxZ | clear]");
				return true;
			}
			session.setLimits(v[0], v[1], v[2], v[3], v[4], v[5]);
			onWorldTransformChanged(session, clientVer, serverVer, state);
			reply(clientVer, state, "Limits set: " + describeLimits(session));
			return true;
		}
		if ("center".equals(cmd)) {
			if (!session.hasLimits()) {
				reply(clientVer, state,
						"No world limits are set. Use \\limit <minX> <minY> <minZ> <maxX> <maxY> <maxZ> first.");
				return true;
			}
			double cx = session.getCenterX();
			double cy = session.getCenterY();
			double cz = session.getCenterZ();
			if (teleportClientTo(session, clientVer, state, cx, cy, cz, null, null)) {
				reply(clientVer, state, String.format(Locale.ROOT,
						"Teleported to world center (server coordinates %.2f, %.2f, %.2f).", cx, cy, cz));
			} else {
				reply(clientVer, state, "Could not build a teleport packet for this client version.");
			}
			return true;
		}
		if ("tp".equals(cmd) || "teleport".equals(cmd)) {
			if (parts.length != 4 && parts.length != 6) {
				reply(clientVer, state, "Usage: \\tp <x> <y> <z> [yaw pitch]");
				return true;
			}
			double[] v = parseNumbers(parts, 1, parts.length - 1);
			if (v == null) {
				reply(clientVer, state, "Usage: \\tp <x> <y> <z> [yaw pitch]");
				return true;
			}
			Float yaw = v.length == 5 ? Float.valueOf((float) v[3]) : null;
			Float pitch = v.length == 5 ? Float.valueOf((float) v[4]) : null;
			if (teleportClientTo(session, clientVer, state, v[0], v[1], v[2], yaw, pitch)) {
				reply(clientVer, state, String.format(Locale.ROOT,
						"Teleported to server coordinates %.2f, %.2f, %.2f.", v[0], v[1], v[2]));
			} else {
				reply(clientVer, state, "Could not build a teleport packet for this client version.");
			}
			return true;
		}
		reply(clientVer, state, "Unknown proxy command \\" + cmd + ". Try \\help.");
		return true;
	}

	private String describeClassicView(WorldSession session) {
		return "Finite view for limited clients: radius " + session.getClassicViewRadius() + " chunk(s), "
				+ session.getClassicViewWidth() + "x" + session.getClassicViewHeight() + "x"
				+ session.getClassicViewWidth() + " blocks, mode "
				+ session.getClassicRecenterMode().name().toLowerCase(Locale.ROOT) + ", respawn hook "
				+ (recenterOnRespawn ? "on" : "off") + ", chat hook " + (recenterOnChat ? "on" : "off");
	}

	private String describeViewChunks() {
		synchronized (classicViewLock) {
			if (!classicViewBuilt) return "No active classic view";
			int chunksX = (classicViewWidth + 15) / 16;
			int chunksZ = (classicViewDepth + 15) / 16;
			int minCx = Math.floorDiv(classicViewOriginX, 16);
			int minCz = Math.floorDiv(classicViewOriginZ, 16);
			int loaded = 0;
			int missing = 0;
			StringBuilder missingList = new StringBuilder();
			for (int cz = minCz; cz < minCz + chunksZ; cz++) {
				for (int cx = minCx; cx < minCx + chunksX; cx++) {
					if (classicSourceChunks.containsKey(Long.valueOf(chunkKey(cx, cz)))) {
						loaded++;
					} else {
						missing++;
						if (missingList.length() < 70) {
							if (missingList.length() > 0) missingList.append(" ");
							missingList.append(cx).append(",").append(cz);
						}
					}
				}
			}
			StringBuilder sb = new StringBuilder();
			sb.append("Active view: ").append(loaded).append("/").append(chunksX * chunksZ).append(" chunks loaded");
			if (missing > 0) sb.append(" (").append(missing).append(" missing: ").append(missingList).append(missing > 4 ? " ..." : "").append(")");
			sb.append(" | origin=").append(classicViewOriginX).append(",").append(classicViewOriginY).append(",")
					.append(classicViewOriginZ).append(" size=").append(classicViewWidth).append("x")
					.append(classicViewHeight).append("x").append(classicViewDepth);
			sb.append(" | centerChunk=").append(classicViewCenterChunkX).append(",").append(classicViewCenterChunkZ);
			sb.append(" | cachedSourceChunks=").append(classicSourceChunks.size());
			return sb.toString();
		}
	}

	/** Returns the source block state at server-space coords, 0 for air, or -1 when not known/cached. */
	private int lookupServerBlockState(int x, int y, int z) {
		ClassicWorld classicWorld = lastClassicWorld;
		if (classicWorld != null) {
			if (x < 0 || y < 0 || z < 0 || x >= classicWorld.width || y >= classicWorld.height || z >= classicWorld.depth) {
				return 0;
			}
			return classicWorld.blocks[x + z * classicWorld.width + y * classicWorld.width * classicWorld.depth] & 0xFF;
		}
		LegacySourceChunk chunk = classicSourceChunks.get(Long.valueOf(chunkKey(Math.floorDiv(x, 16), Math.floorDiv(z, 16))));
		if (chunk == null) return -1;
		if (y < 0 || y >= 128) return 0;
		int lx = Math.floorMod(x, 16);
		int lz = Math.floorMod(z, 16);
		return chunk.states[(lx << 11) | (lz << 7) | y];
	}

	/** Ray-casts from the player's eye along their look direction; returns server block coords or null. */
	private int[] raycastBlock(int maxDistance) {
		WorldSession.PlayerState st = worldSession.getPlayerState();
		if (!st.hasPosition) return null;
		double yaw = Math.toRadians(st.hasAngles ? st.yaw : 0.0D);
		double pitch = Math.toRadians(st.hasAngles ? st.pitch : 0.0D);
		double dx = -Math.sin(yaw) * Math.cos(pitch);
		double dy = -Math.sin(pitch);
		double dz = Math.cos(yaw) * Math.cos(pitch);
		double eyeX = st.x;
		double eyeY = st.feetY + WorldSession.EYE_HEIGHT;
		double eyeZ = st.z;
		int lastX = Integer.MIN_VALUE, lastY = 0, lastZ = 0;
		for (double t = 0.0D; t <= maxDistance; t += 0.05D) {
			int bx = (int) Math.floor(eyeX + dx * t);
			int by = (int) Math.floor(eyeY + dy * t);
			int bz = (int) Math.floor(eyeZ + dz * t);
			if (bx == lastX && by == lastY && bz == lastZ) continue;
			lastX = bx;
			lastY = by;
			lastZ = bz;
			int state = lookupServerBlockState(bx, by, bz);
			if (state > 0) return new int[] { bx, by, bz };
		}
		return null;
	}

	private static String legacyBlockName(Versions ver, int blockId, int meta) {
		if (ver == null) return "?";
		String fallback = null;
		for (Block b : ver.blocks) {
			if (b.blockId == (blockId & 0xFFFFFFFFL)) {
				String name = normalizedBlockName(b);
				if ((int) b.damageValue == (meta & 0xF)) return name;
				if (fallback == null) fallback = name;
			}
		}
		return fallback != null ? fallback : "unknown";
	}

	private void handleBlockIdentifyCommand(String[] parts, Versions clientVer, Versions serverVer, String state) {
		int x, y, z;
		boolean fromLook = false;
		if (parts.length == 1 || (parts.length == 2 && ("look".equalsIgnoreCase(parts[1]) || "target".equalsIgnoreCase(parts[1])))) {
			int[] hit = raycastBlock(8);
			if (hit == null) {
				reply(clientVer, state, "No block found within 8 blocks of your look direction (or no player position/world cache yet).");
				return;
			}
			x = hit[0]; y = hit[1]; z = hit[2];
			fromLook = true;
		} else if (parts.length == 4) {
			double[] v = parseNumbers(parts, 1, 3);
			if (v == null) {
				reply(clientVer, state, "Usage: \\block [x y z]");
				return;
			}
			x = (int) Math.floor(v[0]); y = (int) Math.floor(v[1]); z = (int) Math.floor(v[2]);
		} else {
			reply(clientVer, state, "Usage: \\block [x y z]");
			return;
		}
		int sourceState = lookupServerBlockState(x, y, z);
		if (sourceState < 0) {
			reply(clientVer, state, "Block at server (" + x + ", " + y + ", " + z + "): not known yet (no cached world data there).");
			return;
		}
		StringBuilder sb = new StringBuilder();
		sb.append(fromLook ? "Looking at " : "Block at ");
		sb.append("server (").append(x).append(", ").append(y).append(", ").append(z).append("): ");
		ClassicWorld classicWorld = lastClassicWorld;
		if (classicWorld != null) {
			int classicId = sourceState;
			sb.append("classic[").append(lastClassicWorldSourceVer == null ? "?" : lastClassicWorldSourceVer.version).append("] id ")
					.append(classicId).append(" (").append(legacyBlockName(lastClassicWorldSourceVer, classicId, 0)).append(")");
			if (clientVer != null) {
				if (clientVer.protocolNumber >= 346 && !directTranslation) {
					int[] stateIds = classicStateIdsForTarget(clientVer);
					int mappedState = classicId < stateIds.length ? stateIds[classicId] : 0;
					Block targetBlock = modernBlockForState(clientVer, mappedState);
					sb.append(" -> client[").append(clientVer.version).append("] state ").append(mappedState);
					if (targetBlock != null) sb.append(" (").append(normalizedBlockName(targetBlock)).append(")");
				} else if (directTranslation) {
					sb.append(" -> client[").append(clientVer.version).append("] id ").append(classicId).append(" (")
							.append(legacyBlockName(clientVer, classicId, 0)).append(") [direct: unmapped]");
				} else {
					int[] meta = new int[1];
					int mappedId = mapClassicBlockToTarget(classicId, meta);
					sb.append(" -> client[").append(clientVer.version).append("] id ").append(mappedId);
					if (meta[0] != 0) sb.append(" meta ").append(meta[0]);
					sb.append(" (").append(legacyBlockName(clientVer, mappedId, meta[0])).append(")");
				}
			}
			sb.append(" | client coords (").append(worldSession.serverToClientBlockX(x)).append(", ")
					.append(worldSession.serverToClientBlockY(y)).append(", ").append(worldSession.serverToClientBlockZ(z)).append(")");
			if (x < 0 || y < 0 || z < 0 || x >= classicWorld.width || y >= classicWorld.height || z >= classicWorld.depth) {
				sb.append(" [outside classic map]");
			}
		} else {
			Versions sourceVer = classicViewSourceVer != null ? classicViewSourceVer : serverVer;
			boolean flattened = sourceVer != null && sourceVer.protocolNumber >= 346;
			if (flattened) {
				Block sourceBlock = modernBlockForState(sourceVer, sourceState);
				sb.append("source[").append(sourceVer == null ? "?" : sourceVer.version).append("] state ").append(sourceState)
						.append(" (").append(sourceBlock == null ? "air/unknown" : normalizedBlockName(sourceBlock)).append(")");
			} else {
				int id = (sourceState >> 4) & 0xFFF;
				int meta = sourceState & 0xF;
				sb.append("source[").append(sourceVer == null ? "?" : sourceVer.version).append("] id ").append(id);
				if (meta != 0) sb.append(" meta ").append(meta);
				sb.append(" (").append(legacyBlockName(sourceVer, id, meta)).append(")");
			}
			if (clientVer != null) {
				sb.append(" -> client[").append(clientVer.version).append("]");
				if ("classic".equals(clientVer.networkType)) {
					Map<Integer, Integer> cache = new HashMap<Integer, Integer>();
					int classicId = classicBlockFromSourceState(sourceVer, clientVer, sourceState, cache);
					sb.append(" classic id ").append(classicId).append(" (").append(legacyBlockName(clientVer, classicId, 0)).append(")");
				}
			}
			sb.append(" | client coords (").append(worldSession.serverToClientBlockX(x)).append(", ")
					.append(worldSession.serverToClientBlockY(y)).append(", ").append(worldSession.serverToClientBlockZ(z)).append(")");
		}
		reply(clientVer, state, sb.toString());
	}

	private static void appendFindResult(StringBuilder sb, String side, Versions ver, String query) {
		if (ver == null) {
			sb.append(" | ").append(side).append(" ?");
			return;
		}
		Block found = ver.getBlockByName(query);
		if (found == null) {
			try {
				long id = Long.parseLong(query);
				for (Block b : ver.blocks) {
					if (b.blockId == id) {
						found = b;
						break;
					}
				}
			} catch (NumberFormatException ignored) {
			}
		}
		if (found == null) {
			String q = query.toLowerCase(Locale.ROOT);
			for (Block b : ver.blocks) {
				String name = normalizedBlockName(b);
				if (name.equals(q) || name.contains(q)) {
					found = b;
					break;
				}
			}
		}
		sb.append(" | ").append(side).append(" ").append(ver.version).append(": ");
		if (found == null) {
			sb.append("not found");
		} else {
			sb.append(found.blockName).append(" blockId=").append(found.blockId);
			if (found.damageValue != 0) sb.append(" damage=").append(found.damageValue);
		}
	}

	private static String gameModeName(int mode) {
		switch (mode & 3) {
		case 1: return "creative";
		case 2: return "adventure";
		case 3: return "spectator";
		default: return "survival";
		}
	}

	private static boolean isVersionAtLeast(Versions version, String name) {
		if (version == null) return false;
		Versions other = Utils.getVersionByName(name);
		int a = Utils.versionList.indexOf(version);
		int b = other == null ? -1 : Utils.versionList.indexOf(other);
		return a >= 0 && b >= 0 && a >= b;
	}

	/** True when the client has the gameEvent/data pair needed for CHANGE_GAME_MODE (beta 1.8+). */
	private static boolean clientSupportsGameMode(Versions clientVer) {
		if (clientVer == null || "classic".equals(clientVer.networkType)) return false;
		Packet ge = clientboundPacket(clientVer, PacketType.gameEvent, PacketSession.PLAY);
		return ge != null && ge.args != null && ge.args.size() >= 2;
	}

	private static int maxGameModeForClient(Versions clientVer) {
		if (PacketCodec.isModernVersion(clientVer)) {
			return isVersionAtLeast(clientVer, "1.8") ? 3 : 2;
		}
		if (isVersionAtLeast(clientVer, "1.3.2")) return 2;
		return 1; // beta 1.8+ has survival/creative; adventure/spectator came later
	}

	/** Queues clientbound gameEvent(3, mode) and playerAbilities for the client's game mode. */
	private boolean applyGameModeToClient(Versions clientVer, String state, int mode) {
		Packet ge = clientboundPacket(clientVer, PacketType.gameEvent, state);
		if (ge == null || ge.args == null || ge.args.size() < 2) return false;
		List<Object> geValues = new ArrayList<Object>();
		for (int i = 0; i < ge.args.size(); i++) {
			Class<?> type = ge.args.get(i);
			Object value;
			if (i == 0) value = Integer.valueOf(3); // CHANGE_GAME_MODE
			else if (i == 1) value = Float.valueOf((float) mode);
			else value = defaultValue(type);
			geValues.add(coerce(value, type));
		}
		queueToClient(makePacket(ge, geValues, "proxyGameModeEvent"));
		Packet abilities = clientboundPacket(clientVer, PacketType.playerAbilities, state);
		if (abilities != null) {
			ParsedPacket ap = buildProxyAbilitiesPacket(abilities, mode);
			if (ap != null) queueToClient(ap);
		}
		localClientGameMode = mode & 3;
		return true;
	}

	private void handleGamemodeCommand(String[] parts, Versions clientVer, Versions serverVer, String state) {
		boolean classicServer = serverVer != null && "classic".equals(serverVer.networkType);
		if (!classicServer) {
			reply(clientVer, state, "\\gamemode only applies to classic servers (the server controls game mode on other versions).");
			return;
		}
		if (!clientSupportsGameMode(clientVer)) {
			reply(clientVer, state, "\\gamemode needs a client after Survival Test with game-mode control packets; "
					+ (clientVer == null ? "unknown client" : clientVer.version) + " does not support it.");
			return;
		}
		if (parts.length == 1 || "show".equalsIgnoreCase(parts[1]) || "status".equalsIgnoreCase(parts[1])) {
			reply(clientVer, state, "Client game mode: " + gameModeName(localClientGameMode) + " ("
					+ localClientGameMode + "), client-side on classic server " + serverVer.version
					+ ". Supported: survival, creative" + (maxGameModeForClient(clientVer) >= 2 ? ", adventure" : "")
					+ (maxGameModeForClient(clientVer) >= 3 ? ", spectator" : "") + ".");
			return;
		}
		if (parts.length != 2) {
			reply(clientVer, state, "Usage: \\gamemode [survival|creative|adventure|spectator|0-3]");
			return;
		}
		int mode = parseGameMode(parts[1]);
		if (mode < 0) {
			reply(clientVer, state, "Usage: \\gamemode [survival|creative|adventure|spectator|0-3]");
			return;
		}
		int maxMode = maxGameModeForClient(clientVer);
		if (mode > maxMode) {
			reply(clientVer, state, "Client " + clientVer.version + " does not support game mode "
					+ gameModeName(mode) + " (only " + (maxMode == 1 ? "survival/creative"
							: maxMode == 2 ? "survival/creative/adventure" : "survival/creative/adventure/spectator")
					+ ").");
			return;
		}
		if (!applyGameModeToClient(clientVer, state, mode)) {
			reply(clientVer, state, "Could not build a game-mode packet for client " + clientVer.version + ".");
			return;
		}
		reply(clientVer, state, "Client game mode set to " + gameModeName(mode)
				+ " (client-side; the classic server has no server-side game mode).");
	}

	private static int parseGameMode(String value) {
		if (value == null) return -1;
		String v = value.trim().toLowerCase(Locale.ROOT);
		if ("0".equals(v) || "s".equals(v) || "survival".equals(v)) return 0;
		if ("1".equals(v) || "c".equals(v) || "creative".equals(v)) return 1;
		if ("2".equals(v) || "a".equals(v) || "adventure".equals(v)) return 2;
		if ("3".equals(v) || "sp".equals(v) || "spectator".equals(v)) return 3;
		return -1;
	}

	private static final class GiveItem {
		final ItemStackData stack;
		final String label;

		GiveItem(ItemStackData stack, String label) {
			this.stack = stack;
			this.label = label;
		}
	}

	private static boolean allDigits(String s) {
		if (s == null || s.isEmpty()) return false;
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c < '0' || c > '9') return false;
		}
		return true;
	}

	private static Integer legacyWoolMeta(String normalized) {
		if (normalized == null) return null;
		String color = normalized;
		if (color.endsWith("_wool")) color = color.substring(0, color.length() - 5);
		else if (!"wool".equals(color) && !"cloth".equals(color)) return null;
		if ("white".equals(color) || "wool".equals(color) || "cloth".equals(color)) return Integer.valueOf(0);
		if ("orange".equals(color)) return Integer.valueOf(1);
		if ("magenta".equals(color)) return Integer.valueOf(2);
		if ("light_blue".equals(color)) return Integer.valueOf(3);
		if ("yellow".equals(color)) return Integer.valueOf(4);
		if ("lime".equals(color)) return Integer.valueOf(5);
		if ("pink".equals(color)) return Integer.valueOf(6);
		if ("gray".equals(color) || "grey".equals(color)) return Integer.valueOf(7);
		if ("light_gray".equals(color) || "light_grey".equals(color) || "silver".equals(color)) return Integer.valueOf(8);
		if ("cyan".equals(color)) return Integer.valueOf(9);
		if ("purple".equals(color)) return Integer.valueOf(10);
		if ("blue".equals(color)) return Integer.valueOf(11);
		if ("brown".equals(color)) return Integer.valueOf(12);
		if ("green".equals(color)) return Integer.valueOf(13);
		if ("red".equals(color)) return Integer.valueOf(14);
		if ("black".equals(color)) return Integer.valueOf(15);
		return null;
	}

	private GiveItem resolveGiveItem(Versions clientVer, String query, int count) {
		if (clientVer == null || query == null || query.isEmpty()) return null;
		ContentRegistry.load(clientVer);
		String name = query.trim();
		Integer explicitMeta = null;
		int lastColon = name.lastIndexOf(':');
		if (lastColon > 0 && lastColon < name.length() - 1 && allDigits(name.substring(lastColon + 1))) {
			try {
				explicitMeta = Integer.valueOf(Integer.parseInt(name.substring(lastColon + 1)));
				name = name.substring(0, lastColon);
			} catch (NumberFormatException ignored) {
			}
		}
		int damage = explicitMeta == null ? 0 : explicitMeta.intValue();
		Item item = null;
		if (allDigits(name)) {
			long numeric = Long.parseLong(name);
			for (Item candidate : clientVer.items) {
				if (candidate.itemId == numeric || candidate.internalId == numeric) {
					item = candidate;
					break;
				}
			}
			if (item == null) {
				// Legacy fallback: interpret numeric id as a block/item id directly.
				if (clientVer.protocolNumber < ItemStackData.NO_DAMAGE_PROTOCOL) {
					return new GiveItem(new ItemStackData((int) numeric, count, damage, null), String.valueOf(numeric));
				}
				return null;
			}
		} else {
			item = clientVer.getItemByName(name);
			String norm = ContentRegistry.normalizeName(name);
			if (item == null) {
				Integer woolMeta = legacyWoolMeta(norm);
				if (woolMeta != null) {
					item = clientVer.getItemByName("wool");
					if (item == null) item = clientVer.getItemByName("cloth");
					if (item != null && explicitMeta == null) damage = woolMeta.intValue();
				}
			}
			if (item == null && "grass_block".equals(norm)) item = clientVer.getItemByName("grass");
			if (item == null && norm.endsWith("_planks")) item = clientVer.getItemByName("planks");
			if (item == null) {
				Block block = clientVer.getBlockByName(name);
				if (block != null && clientVer.protocolNumber < ItemStackData.NO_DAMAGE_PROTOCOL
						&& block.blockId > 0 && block.blockId < 256) {
					int dmg = explicitMeta != null ? explicitMeta.intValue() : (int) block.damageValue;
					String label = block.blockName != null ? ContentRegistry.normalizeName(block.blockName)
							: ContentRegistry.normalizeName(block.blockIdString);
					return new GiveItem(new ItemStackData((int) block.blockId, count, dmg, null), label);
				}
			}
		}
		if (item == null) return null;
		long wire = ContentRemapper.itemWireId(item, clientVer);
		if (wire < 0L || wire > Integer.MAX_VALUE) return null;
		if (explicitMeta == null && item.damage != 0) damage = item.damage;
		String label = item.itemName != null && !item.itemName.isEmpty() ? item.itemName : item.itemIdString;
		return new GiveItem(new ItemStackData((int) wire, count, damage, null), ContentRegistry.normalizeName(label));
	}

	private ParsedPacket buildGiveItemPacket(Versions clientVer, String state, int hotbarSlot, ItemStackData stack) {
		if (clientVer == null || "classic".equals(clientVer.networkType)) return null;
		Map<String, List<Object>> noFields = new LinkedHashMap<String, List<Object>>();
		Packet setInv = clientboundPacket(clientVer, PacketType.setPlayerInventory, state);
		if (setInv != null) {
			Map<String, Object> overrides = new LinkedHashMap<String, Object>();
			overrides.put("slot", Integer.valueOf(hotbarSlot));
			if (hasField(setInv, "contents")) overrides.put("contents", stack);
			else if (hasField(setInv, "item")) overrides.put("item", stack);
			return makePacket(setInv, buildTargetValues(setInv, noFields, overrides), "proxyGive");
		}
		Packet slotPkt = clientboundPacket(clientVer, PacketType.inventoryMenuSlotContent, state);
		if (slotPkt == null) return null;
		Map<String, Object> overrides = new LinkedHashMap<String, Object>();
		if (hasField(slotPkt, "menuId")) overrides.put("menuId", Integer.valueOf(0));
		if (hasField(slotPkt, "stateId")) overrides.put("stateId", Integer.valueOf(0));
		overrides.put("slot", Integer.valueOf(36 + hotbarSlot));
		if (hasField(slotPkt, "item")) {
			overrides.put("item", stack);
		} else {
			if (hasField(slotPkt, "itemId")) overrides.put("itemId", Integer.valueOf(stack.id));
			if (hasField(slotPkt, "count")) overrides.put("count", Integer.valueOf(stack.amount));
			if (hasField(slotPkt, "damage")) overrides.put("damage", Integer.valueOf(stack.damage));
			if (hasField(slotPkt, "nbt")) overrides.put("nbt", null);
		}
		return makePacket(slotPkt, buildTargetValues(slotPkt, noFields, overrides), "proxyGive");
	}

	private void handleGiveCommand(String[] parts, Versions clientVer, Versions serverVer, String state) {
		if (parts.length < 2 || parts.length > 4) {
			reply(clientVer, state, "Usage: \\give <item|id> [count] [slot]");
			return;
		}
		if (clientVer == null || "classic".equals(clientVer.networkType)) {
			reply(clientVer, state, "This classic client keeps its inventory locally and has no inventory update packet; "
					+ "use the classic block picker (or a newer client) instead.");
			return;
		}
		boolean classicServer = serverVer != null && "classic".equals(serverVer.networkType);
		if (!classicServer && localClientGameMode != 1) {
			reply(clientVer, state, "\\give needs a classic server or a creative client (current client mode: "
					+ gameModeName(localClientGameMode) + ").");
			return;
		}
		int count = 1;
		int slot = -1;
		if (parts.length >= 3) {
			try {
				count = Integer.parseInt(parts[2]);
			} catch (NumberFormatException e) {
				reply(clientVer, state, "Usage: \\give <item|id> [count] [slot]");
				return;
			}
			if (count < 1 || count > 64) {
				reply(clientVer, state, "Count must be between 1 and 64.");
				return;
			}
		}
		if (parts.length == 4) {
			try {
				slot = Integer.parseInt(parts[3]);
			} catch (NumberFormatException e) {
				reply(clientVer, state, "Usage: \\give <item|id> [count] [slot]");
				return;
			}
			if (slot < 0 || slot > 8) {
				reply(clientVer, state, "Hotbar slot must be between 0 and 8.");
				return;
			}
		}
		if (slot < 0) slot = clientHotbarSlot;
		if (slot < 0 || slot > 8) slot = 0;
		GiveItem give = resolveGiveItem(clientVer, parts[1], count);
		if (give == null) {
			reply(clientVer, state, "Unknown item '" + parts[1] + "' for client " + clientVer.version
					+ ". Try a version item name or numeric item id.");
			return;
		}
		if (classicServer) {
			int classicBlock = classicBlockForClientItem(clientVer, give.stack.id, give.stack.damage);
			if (classicBlock <= 0 || !classicPlacementAllowed(serverVer, classicBlock)) {
				reply(clientVer, state, "Item '" + parts[1] + "' is not available on classic server "
						+ serverVer.version + " (only blocks known to that server version can be given).");
				return;
			}
		}
		ParsedPacket packet = buildGiveItemPacket(clientVer, state, slot, give.stack);
		if (packet == null) {
			reply(clientVer, state, "Client " + clientVer.version + " has no supported item/inventory packet for \\give.");
			return;
		}
		queueToClient(packet);
		clientHotbarItemIds[slot] = give.stack.id;
		clientHotbarItemDamage[slot] = give.stack.damage;
		reply(clientVer, state, "Gave " + count + "x " + give.label + " (item id " + give.stack.id
				+ ") to hotbar slot " + slot + (classicServer ? " (client-side; classic server has no inventory)" : "") + ".");
	}

	private void handleFindCommand(String[] parts, Versions clientVer, Versions serverVer, String state) {
		if (parts.length < 2) {
			reply(clientVer, state, "Usage: \\find <block name|id>");
			return;
		}
		String query = parts[1];
		StringBuilder sb = new StringBuilder("Find '").append(query).append("':");
		appendFindResult(sb, "client", clientVer, query);
		appendFindResult(sb, "server", serverVer, query);
		reply(clientVer, state, sb.toString());
	}

	private static String describeLimits(WorldSession session) {
		if (!session.hasLimits()) return "none";
		return String.format(Locale.ROOT, "[%.2f..%.2f, %.2f..%.2f, %.2f..%.2f]", session.getMinX(),
				session.getMaxX(), session.getMinY(), session.getMaxY(), session.getMinZ(), session.getMaxZ());
	}

	private static double[] parseNumbers(String[] parts, int from, int count) {
		if (parts == null || from < 0 || count < 0 || parts.length < from + count) return null;
		double[] out = new double[count];
		for (int i = 0; i < count; i++) {
			try {
				double v = Double.parseDouble(parts[from + i]);
				if (Double.isNaN(v) || Double.isInfinite(v)) return null;
				out[i] = v;
			} catch (NumberFormatException e) {
				return null;
			}
		}
		return out;
	}

	private boolean reply(Versions clientVer, String state, String text) {
		if (text == null) return false;
		boolean sent = false;
		String[] lines = text.split("\n");
		for (String line : lines) {
			if (line == null || line.isEmpty()) continue;
			if (sendProxyMessage(clientVer, state, line)) sent = true;
		}
		return sent;
	}

	private static Packet clientboundPacket(Versions version, PacketType type, String state) {
		if (version == null || type == null) return null;
		Packet p = version.getPacket(type, state, Packet.CLIENTBOUND);
		if (p == null) p = version.getPacket(type, PacketSession.PLAY, Packet.CLIENTBOUND);
		if (p == null) p = version.getPacket(type, Packet.UNKNOWN, Packet.CLIENTBOUND);
		return p;
	}

	/**
	 * Queues a plain-text chat/system message to the client, choosing the right clientbound chat
	 * packet (legacy/plain chatMessage, JSON chatMessage or 1.19+ systemChat) for its version.
	 */
	protected boolean sendProxyMessage(Versions clientVer, String state, String text) {
		if (clientVer == null || text == null) return false;
		boolean modern = PacketCodec.isModernVersion(clientVer);
		Map<String, List<Object>> noFields = new LinkedHashMap<String, List<Object>>();
		Packet chat = clientboundPacket(clientVer, PacketType.chatMessage, state);
		if (chat != null && hasField(chat, "message")) {
			Map<String, Object> overrides = new LinkedHashMap<String, Object>();
			overrides.put("message", modern ? legacyTextToJson(text) : text);
			if (hasField(chat, "type")) overrides.put("type", Byte.valueOf((byte) 0));
			queueToClient(makePacket(chat, buildTargetValues(chat, noFields, overrides), "proxyMessage"));
			return true;
		}
		Packet system = clientboundPacket(clientVer, PacketType.systemChat, state);
		if (system != null && system.layout == null && !system.args.isEmpty() && !system.argsDesc.isEmpty()) {
			String first = system.argsDesc.get(0);
			Class<?> firstType = system.args.get(0);
			Object content;
			if (firstType == String.class) {
				content = legacyTextToJson(text);
			} else if (firstType == Nbt.class || firstType == DefinedPacket.NBT.class) {
				// 1.20.3+ system chat carries a chat component as NBT instead of a JSON string.
				List<Object> children = new ArrayList<Object>();
				children.add(new Nbt(Nbt.TAG_STRING, "text", text));
				content = new Nbt(Nbt.TAG_COMPOUND, "", children);
			} else {
				return false;
			}
			Map<String, Object> overrides = new LinkedHashMap<String, Object>();
			overrides.put(first, content);
			queueToClient(makePacket(system, buildTargetValues(system, noFields, overrides), "proxyMessage"));
			return true;
		}
		return false;
	}

	/**
	 * Teleports the client to server-space coordinates (the offset is applied for the client) and
	 * remembers the target as the last known player state, including the legacy teleport echo target.
	 */
	protected boolean teleportClientTo(WorldSession session, Versions clientVer, String state, double serverX,
			double serverFeetY, double serverZ, Float yawOpt, Float pitchOpt) {
		if (session == null) session = worldSession;
		WorldSession.PlayerState st = session.getPlayerState();
		float yaw = yawOpt != null ? yawOpt.floatValue() : (st.hasAngles ? st.yaw : 0.0F);
		float pitch = pitchOpt != null ? pitchOpt.floatValue() : (st.hasAngles ? st.pitch : 0.0F);
		boolean onGround = st.hasOnGround && st.onGround;
		ParsedPacket teleport = buildClientTeleportPacket(clientVer, state, session.serverToClientX(serverX),
				session.serverToClientY(serverFeetY), session.serverToClientZ(serverZ), yaw, pitch, onGround);
		if (teleport == null) return false;
		st.hasPosition = true;
		st.x = serverX;
		st.feetY = serverFeetY;
		st.z = serverZ;
		st.hasAngles = true;
		st.yaw = yaw;
		st.pitch = pitch;
		if (!st.hasOnGround) {
			st.hasOnGround = true;
			st.onGround = false;
		}
		session.setPlayerState(st);
		legacyTeleportX = serverX;
		legacyTeleportFeetY = serverFeetY;
		legacyTeleportZ = serverZ;
		legacyTeleportYaw = yaw;
		legacyTeleportPitch = pitch;
		legacyTeleportKnown = true;
		queueToClient(teleport);
		return true;
	}

	/**
	 * Builds a clientbound teleport packet for the given client version, already in client-space
	 * coordinates. Modern clients receive {@code playerMove} (position+look); legacy clients receive
	 * their position+look packet with the stance/eye pair filled in when present.
	 */
	public ParsedPacket buildClientTeleportPacket(Versions clientVer, String state, double clientX,
			double clientFeetY, double clientZ, float yaw, float pitch, boolean onGround) {
		if (clientVer == null) return null;
		if ("classic".equals(clientVer.networkType)) {
			Packet classic = null;
			if (!classicSelfTeleportUsesAddPlayer(clientVer)) {
				classic = clientboundPacket(clientVer, PacketType.entityTeleport, state);
			}
			if (classic == null) classic = clientboundPacket(clientVer, PacketType.addPlayer, state);
			if (classic == null) classic = clientboundPacket(clientVer, PacketType.entityTeleport, state);
			if (classic == null || !hasField(classic, "x")) return null;
			Map<String, Object> overrides = new LinkedHashMap<String, Object>();
			overrides.put("id", Byte.valueOf((byte) -1));
			if (hasField(classic, "name")) overrides.put("name", loginUsername != null ? loginUsername : "player");
			overrides.put("x", Short.valueOf((short) Math.round(clientX * 32.0D)));
			// Classic player coordinates carry the eye position: feet + 1.62 blocks.
			overrides.put("y", Short.valueOf(classicWireYFromFeet(clientFeetY)));
			overrides.put("z", Short.valueOf((short) Math.round(clientZ * 32.0D)));
			overrides.put("yaw", Byte.valueOf(classicSelfYawByte(clientVer, yaw)));
			overrides.put("pitch", Byte.valueOf(degreesToClassicPitch(pitch)));
			return makePacket(classic, buildTargetValues(classic, new LinkedHashMap<String, List<Object>>(), overrides),
					"classicClientTeleport");
		}
		// 26.x unified playerMove packet (ClientboundPlayerPositionPacket): VarInt teleport id,
		// PositionMoveRotation (6 doubles + 2 floats) and Relative set as a big-endian int mask.
		Packet relativeMove = clientboundPacket(clientVer, PacketType.playerMove, state);
		if (relativeMove != null && relativeMove.argsDesc != null && relativeMove.argsDesc.contains("change")
				&& relativeMove.argsDesc.contains("relatives")) {
			int teleportId = nextClientTeleportId.getAndIncrement();
			ByteBuffer payload = ByteBuffer.allocate(5 + 48 + 8 + 4);
			Utils.writeVarInt(payload, teleportId);
			payload.putDouble(clientX);
			payload.putDouble(clientFeetY);
			payload.putDouble(clientZ);
			payload.putDouble(0.0D);
			payload.putDouble(0.0D);
			payload.putDouble(0.0D);
			payload.putFloat(yaw);
			payload.putFloat(pitch);
			payload.putInt(0); // absolute position/rotation
			byte[] body = new byte[payload.position()];
			payload.flip();
			payload.get(body);
			List<Object> raw = new ArrayList<Object>();
			raw.add(new DefinedPacket.RawBody(body));
			return makePacket(relativeMove, raw, "clientTeleport");
		}
		Packet p = null;
		if (PacketCodec.isModernVersion(clientVer)) {
			p = clientboundPacket(clientVer, PacketType.playerMove, state);
			if (p != null && !MovementSlots.of(p).hasPosition()) p = null;
		}
		if (p == null) {
			p = clientboundPacket(clientVer, PacketType.playerMovePositionAndAngles, state);
			if (p == null) p = clientboundPacket(clientVer, PacketType.playerMovePosition, state);
		}
		if (p == null) return null;
		MovementSlots slots = MovementSlots.of(p);
		if (!slots.hasPosition()) return null;
		List<Object> values = buildTargetValues(p, new LinkedHashMap<String, List<Object>>(),
				new LinkedHashMap<String, Object>());
		setCoercedValue(p, values, slots.x, Double.valueOf(clientX), "x");
		setCoercedValue(p, values, slots.z, Double.valueOf(clientZ), "z");
		if (slots.hasStancePair()) {
			// The client subtracts its float eye offset from minY. Match it exactly so the
			// resulting bounding box starts on top of a solid block rather than just inside it.
			setCoercedValue(p, values, slots.minY, Double.valueOf(clientFeetY + LEGACY_EYE_HEIGHT), "minY");
			setCoercedValue(p, values, slots.y, Double.valueOf(clientFeetY), "y");
		} else if (slots.minY >= 0) {
			setCoercedValue(p, values, slots.minY, Double.valueOf(clientFeetY), "minY");
		} else if (slots.y >= 0) {
			setCoercedValue(p, values, slots.y, Double.valueOf(clientFeetY), "y");
		}
		if (slots.yaw >= 0) setCoercedValue(p, values, slots.yaw, Float.valueOf(yaw), "yaw");
		if (slots.pitch >= 0) setCoercedValue(p, values, slots.pitch, Float.valueOf(pitch), "pitch");
		if (slots.onGround >= 0) {
			setCoercedValue(p, values, slots.onGround, Boolean.valueOf(onGround), "onGround");
		}
		if (slots.teleportId >= 0) {
			setCoercedValue(p, values, slots.teleportId, Integer.valueOf(nextClientTeleportId.getAndIncrement()),
					"teleportId");
		}
		if (slots.flags >= 0) setCoercedValue(p, values, slots.flags, Integer.valueOf(0), "flags");
		return makePacket(p, values, "clientTeleport");
	}

	/** Builds a clientbound playerAbilities packet for a game mode (flags + speeds / legacy booleans). */
	private static ParsedPacket buildProxyAbilitiesPacket(Packet abilities, int mode) {
		if (abilities == null || abilities.args == null) return null;
		boolean creative = mode == 1;
		boolean spectator = mode == 3;
		boolean invulnerable = creative || spectator;
		boolean mayfly = creative || spectator;
		boolean flying = spectator;
		boolean instabuild = creative;
		int flags = (invulnerable ? 1 : 0) | (flying ? 2 : 0) | (mayfly ? 4 : 0) | (instabuild ? 8 : 0);
		List<Object> values = new ArrayList<Object>();
		int floatCount = 0;
		for (int i = 0; i < abilities.args.size(); i++) {
			Class<?> type = abilities.args.get(i);
			String name = i < abilities.argsDesc.size() ? abilities.argsDesc.get(i) : "";
			String lower = name == null ? "" : name.toLowerCase(Locale.ROOT);
			Object value;
			if (type == Boolean.TYPE) {
				boolean b;
				if (lower.contains("creative")) b = instabuild;
				else if (lower.contains("canfly")) b = mayfly;
				else if (lower.contains("flying")) b = flying;
				else if (lower.contains("invincible")) b = invulnerable;
				else if (i == 0) b = invulnerable;
				else if (i == 1) b = flying;
				else if (i == 2) b = mayfly;
				else b = instabuild;
				value = Boolean.valueOf(b);
			} else if (type == Float.TYPE) {
				if (lower.contains("fly")) value = Float.valueOf(0.05F);
				else if (lower.contains("walk")) value = Float.valueOf(0.1F);
				else value = Float.valueOf(floatCount++ == 0 ? 0.05F : 0.1F);
			} else if (type == Byte.TYPE) {
				if (i == 0 || lower.contains("flag") || lower.contains("bitfield") || lower.contains("invincible")
						|| lower.contains("byte")) {
					value = Integer.valueOf(flags);
				} else {
					// 1.2.5-1.5.2 carry flying/walking speeds as bytes scaled by 255 (0.05*255=12, 0.1*255=25).
					boolean walking = lower.contains("walk");
					value = Integer.valueOf(Math.round((walking ? 0.1F : 0.05F) * 255.0F));
				}
			} else {
				value = defaultValue(type);
			}
			values.add(coerce(value, type));
		}
		return makePacket(abilities, values, "proxyPlayerAbilities");
	}

	private static List<Object> buildTargetValues(Packet target, Map<String, List<Object>> fields,
			Map<String, Object> overrides) {
		List<Object> values = new ArrayList<Object>();
		Map<String, Integer> used = new HashMap<String, Integer>();
		if (target.layout != null) {
			buildLayout(target.layout, fields, overrides, values, used);
		} else {
			buildFlat(target, fields, overrides, values, used);
		}
		return values;
	}

	private static ParsedPacket makePacket(Packet target, List<Object> values, String descriptor) {
		ParsedPacket out = new ParsedPacket();
		out.packet = target;
		out.values = values;
		out.textDescriptor = descriptor;
		try {
			out.rawData = PacketCodec.frame(target, values, -1);
		} catch (RuntimeException e) {
			out.rawData = null;
		}
		return out;
	}

	// ------------------------------------------------------------------ player movement state + fallbacks

	private static final class PlayerMovement {
		WorldSession.PlayerState state;
		boolean serverbound;
		boolean clamped;
		/** Source teleport id when the source is a modern clientbound teleport packet. */
		Integer teleportId;
	}

	/**
	 * Wire slots of a player movement/teleport packet. Resolves canonical names first (including
	 * the legacy minY/y stance pair and the modern yRot/xRot rotation names) and falls back to wire
	 * position/type for generated specs whose fields are unnamed ("double, double, ...").
	 */
	private static final class MovementSlots {
		int x = -1;
		int y = -1;
		int minY = -1;
		int z = -1;
		int yaw = -1;
		int pitch = -1;
		int onGround = -1;
		int teleportId = -1;
		int flags = -1;

		boolean hasPosition() {
			return x >= 0 && z >= 0 && (y >= 0 || minY >= 0);
		}

		boolean hasAngles() {
			return yaw >= 0 && pitch >= 0;
		}

		/** True when both legacy stance fields are present (minY and y). */
		boolean hasStancePair() {
			return minY >= 0 && y >= 0;
		}

		boolean hasAny() {
			return hasPosition() || hasAngles() || onGround >= 0 || teleportId >= 0 || flags >= 0;
		}

		boolean isAssigned(int index) {
			return index == x || index == y || index == minY || index == z || index == yaw || index == pitch
					|| index == onGround || index == teleportId || index == flags;
		}

		List<Integer> unassignedOfType(Packet packet, Class<?> type, int count) {
			List<Integer> out = new ArrayList<Integer>();
			for (int i = 0; i < count; i++) {
				if (!isAssigned(i) && packet.args.get(i) == type) out.add(Integer.valueOf(i));
			}
			return out;
		}

		static MovementSlots of(Packet packet) {
			MovementSlots s = new MovementSlots();
			if (packet == null || packet.layout != null || packet.args == null || packet.argsDesc == null) return s;
			int n = Math.min(packet.args.size(), packet.argsDesc.size());
			for (int i = 0; i < n; i++) {
				String name = packet.argsDesc.get(i);
				if (name == null) continue;
				if ("x".equals(name)) {
					if (s.x < 0) s.x = i;
				} else if ("y".equals(name)) {
					if (s.y < 0) s.y = i;
				} else if ("minY".equals(name)) {
					if (s.minY < 0) s.minY = i;
				} else if ("z".equals(name)) {
					if (s.z < 0) s.z = i;
				} else if ("yaw".equals(name) || "yRot".equals(name) || "yrot".equals(name)) {
					if (s.yaw < 0) s.yaw = i;
				} else if ("pitch".equals(name) || "xRot".equals(name) || "xrot".equals(name)) {
					if (s.pitch < 0) s.pitch = i;
				} else if ("onGround".equals(name)) {
					if (s.onGround < 0) s.onGround = i;
				} else if ("teleportId".equals(name)) {
					if (s.teleportId < 0) s.teleportId = i;
				} else if ("flags".equals(name)) {
					if (s.flags < 0) s.flags = i;
				}
			}
			// Positional fallback for unnamed generated fields ("double, double, double, float, float, onGround").
			PacketType type = packet.packetType;
			int numericCount = 0;
			for (int i = 0; i < n; i++) {
				Class<?> t = packet.args.get(i);
				if ((t == Double.TYPE || t == Float.TYPE) && !s.isAssigned(i)) numericCount++;
			}
			boolean teleportShape = type == PacketType.playerMove && numericCount >= 5;
			boolean wantsPosition = type == PacketType.playerMovePosition
					|| type == PacketType.playerMovePositionAndAngles || teleportShape;
			boolean wantsAngles = type == PacketType.playerMoveAngles
					|| type == PacketType.playerMovePositionAndAngles || teleportShape;
			if (s.x < 0 && wantsPosition) {
				List<Integer> doubles = s.unassignedOfType(packet, Double.TYPE, n);
				List<Integer> floats = s.unassignedOfType(packet, Float.TYPE, n);
				int[] pos = new int[] { -1, -1, -1 };
				int found = 0;
				for (Integer idx : doubles) {
					if (found < 3) pos[found++] = idx.intValue();
				}
				for (Integer idx : floats) {
					if (found < 3) pos[found++] = idx.intValue();
				}
				if (found == 3) {
					s.x = pos[0];
					s.y = pos[1];
					s.z = pos[2];
				}
			}
			if (s.yaw < 0 && wantsAngles) {
				List<Integer> floats = s.unassignedOfType(packet, Float.TYPE, n);
				if (floats.size() >= 2) {
					s.yaw = floats.get(0).intValue();
					s.pitch = floats.get(1).intValue();
				}
			}
			return s;
		}
	}

	private PlayerMovement applyWorldSessionConversions(ParsedPacket source, Versions sourceVer, Versions targetVer,
			Packet sourcePacket, Packet targetPacket, Map<String, List<Object>> fields,
			Map<String, Object> overrides, String flow, String state) {
		PlayerMovement movement = applyPlayerMovement(source, sourceVer, targetVer, sourcePacket, targetPacket, flow,
				state);
		if (movement == null && !isMovementPacketType(targetPacket.packetType)) {
			applyAbsoluteOffsets(targetPacket, fields, overrides, flow, sourceVer, targetVer);
		}
		return movement;
	}

	private PlayerMovement applyPlayerMovement(ParsedPacket source, Versions sourceVer, Versions targetVer,
			Packet sourcePacket, Packet targetPacket, String flow, String state) {
		boolean serverbound = Packet.SERVERBOUND.equals(flow);
		boolean clientbound = Packet.CLIENTBOUND.equals(flow);
		if (!serverbound && !clientbound) return null;
		if (isMovementPacketType(sourcePacket.packetType)) {
			MovementSlots src = MovementSlots.of(sourcePacket);
			if (!src.hasAny()) return null;
			PlayerMovement result = new PlayerMovement();
			result.serverbound = serverbound;
			if (clientbound && src.teleportId >= 0) {
				Object tid = valueAt(source.values, src.teleportId);
				if (tid instanceof Number) result.teleportId = Integer.valueOf(((Number) tid).intValue());
			}
			synchronized (worldSession) {
				WorldSession.PlayerState snapshot = worldSession.getPlayerState();
				if (src.hasPosition()) {
					double rawX = numberAt(source.values, src.x);
					double rawZ = numberAt(source.values, src.z);
					double rawFeet;
					if (serverbound) {
						// Client movement: stance layouts carry feet in minY, eye in y.
						rawFeet = src.minY >= 0 ? numberAt(source.values, src.minY) : Double.NaN;
						if (Double.isNaN(rawFeet) && src.y >= 0) rawFeet = numberAt(source.values, src.y);
					} else if (src.hasStancePair()) {
						// Legacy server teleport: wire y is feet, minY is eye height above it.
						rawFeet = numberAt(source.values, src.y);
						if (Double.isNaN(rawFeet)) {
							double eye = numberAt(source.values, src.minY);
							if (!Double.isNaN(eye)) rawFeet = eye - WorldSession.EYE_HEIGHT;
						}
					} else if (src.minY >= 0) {
						rawFeet = numberAt(source.values, src.minY);
					} else {
						rawFeet = src.y >= 0 ? numberAt(source.values, src.y) : Double.NaN;
					}
					if (!Double.isNaN(rawX) && !Double.isNaN(rawFeet) && !Double.isNaN(rawZ)) {
						// Source coordinates are client space for serverbound traffic, server space for clientbound.
						double sx = serverbound ? worldSession.clientToServerX(rawX) : rawX;
						double sy = serverbound ? worldSession.clientToServerY(rawFeet) : rawFeet;
						double sz = serverbound ? worldSession.clientToServerZ(rawZ) : rawZ;
						if (serverbound && worldSession.hasLimits() && worldSession.isClampPlayerToLimits()) {
							double cx = worldSession.clampX(sx);
							double cy = worldSession.clampY(sy);
							double cz = worldSession.clampZ(sz);
							if (cx != sx || cy != sy || cz != sz) {
								sx = cx;
								sy = cy;
								sz = cz;
								result.clamped = true;
							}
						}
						snapshot.x = sx;
						snapshot.feetY = sy;
						snapshot.z = sz;
						snapshot.hasPosition = true;
					}
				}
				if (src.hasAngles()) {
					double yaw = numberAt(source.values, src.yaw);
					double pitch = numberAt(source.values, src.pitch);
					if (!Double.isNaN(yaw) && !Double.isNaN(pitch)) {
						snapshot.yaw = (float) yaw;
						snapshot.pitch = (float) pitch;
						snapshot.hasAngles = true;
					}
				}
				if (src.onGround >= 0) {
					Object ground = valueAt(source.values, src.onGround);
					if (ground != null) {
						snapshot.onGround = truthyValue(ground);
						snapshot.hasOnGround = true;
					}
				}
				worldSession.setPlayerState(snapshot);
				result.state = snapshot.copy();
			}
			if (result.clamped && serverbound) queueClientResync(sourceVer, state, result.state);
			return result;
		}
		// A modern client confirms a teleport with acceptTeleport(id); when the modern target expects
		// real fields (including unnamed 1.20.2+ fields), feed it the remembered teleport target.
		if (serverbound && sourcePacket.packetType == PacketType.acceptTeleport
				&& isMovementPacketType(targetPacket.packetType) && legacyTeleportKnown) {
			PlayerMovement result = new PlayerMovement();
			result.serverbound = true;
			synchronized (worldSession) {
				WorldSession.PlayerState snapshot = worldSession.getPlayerState();
				snapshot.x = legacyTeleportX;
				snapshot.feetY = legacyTeleportFeetY;
				snapshot.z = legacyTeleportZ;
				snapshot.hasPosition = true;
				// The ack echoes the teleport's look angles, not any later movement angles.
				snapshot.yaw = legacyTeleportYaw;
				snapshot.pitch = legacyTeleportPitch;
				snapshot.hasAngles = true;
				snapshot.onGround = false;
				snapshot.hasOnGround = true;
				worldSession.setPlayerState(snapshot);
				result.state = snapshot.copy();
			}
			return result;
		}
		return null;
	}

	private void queueClientResync(Versions clientVer, String state, WorldSession.PlayerState snapshot) {
		if (clientVer == null || snapshot == null || !snapshot.hasPosition) return;
		float yaw = snapshot.hasAngles ? snapshot.yaw : 0.0F;
		float pitch = snapshot.hasAngles ? snapshot.pitch : 0.0F;
		// Remember the server-space target so a modern client's acceptTeleport maps back correctly.
		legacyTeleportX = snapshot.x;
		legacyTeleportFeetY = snapshot.feetY;
		legacyTeleportZ = snapshot.z;
		legacyTeleportYaw = yaw;
		legacyTeleportPitch = pitch;
		legacyTeleportKnown = true;
		ParsedPacket teleport = buildClientTeleportPacket(clientVer, state, worldSession.serverToClientX(snapshot.x),
				worldSession.serverToClientY(snapshot.feetY), worldSession.serverToClientZ(snapshot.z), yaw, pitch,
				snapshot.hasOnGround && snapshot.onGround);
		if (teleport != null) queueToClient(teleport);
	}

	/** Writes the target movement packet's wire values from the normalized state of this translation call. */
	private void writePlayerMovementTarget(Packet targetPacket, List<Object> targetValues, PlayerMovement movement,
			String flow) {
		if (movement == null || movement.state == null) return;
		MovementSlots dst = MovementSlots.of(targetPacket);
		if (!dst.hasAny()) return;
		WorldSession.PlayerState st = movement.state;
		boolean serverbound = Packet.SERVERBOUND.equals(flow);
		if (dst.hasPosition() && st.hasPosition) {
			// Serverbound target: server space. Clientbound target: server space + offset.
			double x = serverbound ? st.x : worldSession.serverToClientX(st.x);
			double feetY = serverbound ? st.feetY : worldSession.serverToClientY(st.feetY);
			double z = serverbound ? st.z : worldSession.serverToClientZ(st.z);
			setCoercedValue(targetPacket, targetValues, dst.x, Double.valueOf(x), "x");
			setCoercedValue(targetPacket, targetValues, dst.z, Double.valueOf(z), "z");
			if (dst.hasStancePair()) {
				if (serverbound) {
					// Legacy client movement: minY is feet (bounding box minimum), y is eye/stance.
					setCoercedValue(targetPacket, targetValues, dst.minY, Double.valueOf(feetY), "minY");
					setCoercedValue(targetPacket, targetValues, dst.y, Double.valueOf(feetY + WorldSession.EYE_HEIGHT),
							"y");
				} else {
					// Legacy server teleport: minY is eye, y is feet.
					setCoercedValue(targetPacket, targetValues, dst.minY,
							Double.valueOf(feetY + LEGACY_EYE_HEIGHT), "minY");
					setCoercedValue(targetPacket, targetValues, dst.y, Double.valueOf(feetY), "y");
				}
			} else if (dst.minY >= 0) {
				setCoercedValue(targetPacket, targetValues, dst.minY, Double.valueOf(feetY), "minY");
			} else if (dst.y >= 0) {
				setCoercedValue(targetPacket, targetValues, dst.y, Double.valueOf(feetY), "y");
			}
		}
		if (dst.hasAngles() && st.hasAngles) {
			setCoercedValue(targetPacket, targetValues, dst.yaw, Float.valueOf(st.yaw), "yaw");
			setCoercedValue(targetPacket, targetValues, dst.pitch, Float.valueOf(st.pitch), "pitch");
		}
		if (dst.onGround >= 0 && st.hasOnGround) {
			setCoercedValue(targetPacket, targetValues, dst.onGround, Boolean.valueOf(st.onGround), "onGround");
		}
		// Modern clients acknowledge teleports by id; keep a modern source's id (same server
		// teleport) and allocate a fresh one when synthesizing from a legacy server teleport.
		if (dst.teleportId >= 0 && !serverbound) {
			int id = movement.teleportId != null ? movement.teleportId.intValue()
					: nextClientTeleportId.getAndIncrement();
			setCoercedValue(targetPacket, targetValues, dst.teleportId, Integer.valueOf(id), "teleportId");
		}
	}

	private static void setCoercedValue(Packet packet, List<Object> values, int index, Object raw, String fieldName) {
		if (index < 0) return;
		Class<?> type = null;
		if (packet != null && packet.args != null && index < packet.args.size()) type = packet.args.get(index);
		if (type == null && packet != null && fieldName != null && packet.argsDesc != null) {
			int idx = packet.argsDesc.indexOf(fieldName);
			if (idx >= 0 && idx < packet.args.size()) type = packet.args.get(idx);
		}
		Object value = type == null ? raw : coerce(raw, type);
		while (values.size() <= index) values.add(null);
		values.set(index, value);
	}

	private static double numberAt(List<Object> values, int index) {
		if (values == null || index < 0 || index >= values.size()) return Double.NaN;
		Object v = values.get(index);
		return v instanceof Number ? ((Number) v).doubleValue() : Double.NaN;
	}

	private static Object valueAt(List<Object> values, int index) {
		return values == null || index < 0 || index >= values.size() ? null : values.get(index);
	}

	// ------------------------------------------------------------------ absolute coordinate offsets

	/**
	 * Applies the session offset to absolute block/player/entity coordinates (never relative move
	 * deltas). Clientbound packets add the offset; serverbound packets subtract it. Player movement
	 * packets are handled separately by the player-state logic above.
	 */
	protected void applyAbsoluteOffsets(Packet targetPacket, Map<String, List<Object>> fields,
			Map<String, Object> overrides, String flow, Versions sourceVer, Versions targetVer) {
		if (targetPacket == null || !worldSession.hasOffset()) return;
		boolean serverbound = Packet.SERVERBOUND.equals(flow);
		boolean clientbound = Packet.CLIENTBOUND.equals(flow);
		if (!serverbound && !clientbound) return;
		double sign = clientbound ? 1.0D : -1.0D;
		double dx = worldSession.getOffsetX() * sign;
		double dy = worldSession.getOffsetY() * sign;
		double dz = worldSession.getOffsetZ() * sign;
		PacketType type = targetPacket.packetType;
		if (isBlockCoordPacket(type)) {
			shiftBlockCoordinates(targetPacket, fields, overrides, (int) Math.round(dx), (int) Math.round(dy),
					(int) Math.round(dz), sourceVer, targetVer);
			return;
		}
		if (isWorldPositionPacket(type)) {
			shiftWorldCoordinates(targetPacket, fields, overrides, dx, dy, dz);
			return;
		}
		if (isChunkPacketType(type) && worldSession.isChunkAligned()) {
			// Chunk packets only shift as-is when the offset is a whole number of chunks (multiples of 16);
			// non-aligned offsets need the chunk payload itself moved (for example in buildClassicLevelPackets).
			int chunkSign = clientbound ? 1 : -1;
			int cbx = worldSession.getChunkOffsetX() * chunkSign;
			int cbz = worldSession.getChunkOffsetZ() * chunkSign;
			int blockDx = (int) Math.round(dx);
			int blockDz = (int) Math.round(dz);
			if (cbx != 0 || cbz != 0) {
				shiftChunkCoordinates(targetPacket, fields, overrides, cbx, cbz, blockDx, blockDz);
			}
		}
	}

	private static boolean isBlockCoordPacket(PacketType type) {
		if (type == null) return false;
		switch (type) {
		case blockUpdate:
		case playerUse:
		case playerUseBlock:
		case blockEvent:
		case blockEntityUpdate:
		case signUpdate:
		case blockMiningProgress:
		case spawnPoint:
		case addPainting:
		case worldEvent:
		case openSignEditor:
		case structureBlock:
		case nbtQuery:
		case queryBlockEntityNbt:
		case pickItemFromBlock:
			return true;
		default:
			return false;
		}
	}

	private static boolean isWorldPositionPacket(PacketType type) {
		if (type == null) return false;
		switch (type) {
		case addMob:
		case addPlayer:
		case addEntity:
		case entityTeleport:
		case addExperienceOrb:
		case addGlobalEntity:
		case entityPositionSync:
		case vehicleMove:
		case moveMinecart:
		case lookAt:
		case explosion:
		case particle:
			return true;
		default:
			return false;
		}
	}

	private static boolean isChunkPacketType(PacketType type) {
		return type == PacketType.worldChunk || type == PacketType.preChunk || type == PacketType.forgetWorldChunk;
	}

	private static Object effectiveValue(Map<String, Object> overrides, Map<String, List<Object>> fields, String name) {
		if (overrides != null && overrides.containsKey(name)) return overrides.get(name);
		return firstValue(fields, name);
	}

	private static double effectiveNumber(Map<String, Object> overrides, Map<String, List<Object>> fields,
			String name) {
		Object v = effectiveValue(overrides, fields, name);
		return v instanceof Number ? ((Number) v).doubleValue() : Double.NaN;
	}

	/** Finds the packed-position field of a block packet ("pos", "blockHit_pos", ...). */
	private static String findPositionField(Packet packet) {
		if (packet == null || packet.argsDesc == null) return null;
		for (String name : packet.argsDesc) {
			if (name == null) continue;
			if ("pos".equals(name) || "blockPos".equals(name) || name.endsWith("_pos") || name.endsWith("Pos")) {
				return name;
			}
		}
		return null;
	}

	private static void shiftBlockCoordinates(Packet targetPacket, Map<String, List<Object>> fields,
			Map<String, Object> overrides, int bx, int by, int bz, Versions sourceVer, Versions targetVer) {
		boolean targetXYZ = hasField(targetPacket, "x") && hasField(targetPacket, "y") && hasField(targetPacket, "z");
		String posField = findPositionField(targetPacket);
		if (!targetXYZ && posField == null) return;
		double ex = effectiveNumber(overrides, fields, "x");
		double ey = effectiveNumber(overrides, fields, "y");
		double ez = effectiveNumber(overrides, fields, "z");
		boolean have = !Double.isNaN(ex) && !Double.isNaN(ey) && !Double.isNaN(ez);
		if (!have && posField != null) {
			Object packed = effectiveValue(overrides, fields, posField);
			int[] xyz = unpackBlockPosition(packed, sourceVer);
			if (xyz != null) {
				ex = xyz[0];
				ey = xyz[1];
				ez = xyz[2];
				have = true;
			}
		}
		if (!have) return;
		int sx = (int) Math.round(ex) + bx;
		int sy = (int) Math.round(ey) + by;
		int sz = (int) Math.round(ez) + bz;
		if (targetXYZ) {
			overrides.put("x", Integer.valueOf(sx));
			overrides.put("y", Integer.valueOf(sy));
			overrides.put("z", Integer.valueOf(sz));
		}
		if (posField != null) overrides.put(posField, Long.valueOf(packPosition(sx, sy, sz, targetVer)));
	}

	private static void shiftWorldCoordinates(Packet targetPacket, Map<String, List<Object>> fields,
			Map<String, Object> overrides, double dx, double dy, double dz) {
		Class<?> xt = fieldType(targetPacket, "x");
		if (xt == null) return;
		boolean integral = xt == Byte.TYPE || xt == Short.TYPE || xt == Integer.TYPE || xt == Long.TYPE;
		if (!integral && xt != Float.TYPE && xt != Double.TYPE) return;
		String[] names = new String[] { "x", "y", "z" };
		double[] deltas = new double[] { dx, dy, dz };
		for (int i = 0; i < 3; i++) {
			Class<?> ft = fieldType(targetPacket, names[i]);
			if (ft == null) continue;
			double eff = effectiveNumber(overrides, fields, names[i]);
			if (Double.isNaN(eff)) continue;
			boolean fieldIntegral = ft == Byte.TYPE || ft == Short.TYPE || ft == Integer.TYPE || ft == Long.TYPE;
			if (fieldIntegral) {
				// Spawn/teleport coordinate packets encode integers as 1/32-block fixed point.
				overrides.put(names[i], Long.valueOf(Math.round(eff + deltas[i] * 32.0D)));
			} else if (ft == Float.TYPE || ft == Double.TYPE) {
				overrides.put(names[i], Double.valueOf(eff + deltas[i]));
			}
		}
	}

	private static void shiftChunkCoordinates(Packet targetPacket, Map<String, List<Object>> fields,
			Map<String, Object> overrides, int cbx, int cbz, int blockDx, int blockDz) {
		// Legacy full-column MapChunk packets (alpha/beta/1.0-1.2) store block-space X/Z origins;
		// 12w07a+ MapChunk and preChunk packets store chunk indices.
		boolean fullColumn = hasField(targetPacket, "sizeX") && hasField(targetPacket, "sizeZ");
		int shiftX = fullColumn ? blockDx : cbx;
		int shiftZ = fullColumn ? blockDz : cbz;
		if (hasField(targetPacket, "chunkX") && hasField(targetPacket, "chunkZ")) {
			shiftIntField(fields, overrides, "chunkX", shiftX);
			shiftIntField(fields, overrides, "chunkZ", shiftZ);
		} else if (hasField(targetPacket, "x") && hasField(targetPacket, "z")) {
			shiftIntField(fields, overrides, "x", shiftX);
			shiftIntField(fields, overrides, "z", shiftZ);
		}
	}

	private static void shiftIntField(Map<String, List<Object>> fields, Map<String, Object> overrides, String name,
			int delta) {
		if (delta == 0) return;
		double eff = effectiveNumber(overrides, fields, name);
		if (Double.isNaN(eff)) return;
		overrides.put(name, Integer.valueOf((int) Math.round(eff) + delta));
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
			if (raw == ABSENT && type == byte[].class && !name.toLowerCase().contains("nbt")) {
				out.add(new byte[0]);
			} else {
				out.add(raw == ABSENT ? defaultValue(type) : coerce(raw, type));
			}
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
					value = (f.lengthExpr != null || (f.type == byte[].class && (name == null || !name.toLowerCase().contains("nbt"))))
							? new byte[0] : defaultValue(f.type);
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

	/**
	 * Rebuilds a repeated recipe list, dropping entries whose serializer does not exist in the
	 * target version. The common named-field pass cannot filter repeated variable-shaped records
	 * because each record contributes different field names depending on its serializer.
	 */
	private static List<Object> translateRecipeValues(List<Object> sourceValues, PacketLayout sourceLayout,
			PacketLayout targetLayout, Versions targetVer) {
		if (sourceValues == null || sourceValues.isEmpty()) return null;
		List<PacketLayout.Item> srcItems = sourceLayout.getItems();
		List<PacketLayout.Item> dstItems = targetLayout.getItems();
		if (srcItems.size() != 2 || dstItems.size() != 2) return null;
		if (!(srcItems.get(0) instanceof PacketLayout.Field) || !(srcItems.get(1) instanceof PacketLayout.Repeat)) return null;
		if (!(dstItems.get(0) instanceof PacketLayout.Field) || !(dstItems.get(1) instanceof PacketLayout.Repeat)) return null;
		PacketLayout.Repeat srcRepeat = (PacketLayout.Repeat) srcItems.get(1);
		PacketLayout.Repeat dstRepeat = (PacketLayout.Repeat) dstItems.get(1);
		Object countValue = sourceValues.get(0);
		if (!(countValue instanceof Number)) return null;
		int count = ((Number) countValue).intValue();
		int cursor = 1;
		List<Map<String, List<Object>>> kept = new ArrayList<Map<String, List<Object>>>();
		for (int i = 0; i < count; i++) {
			int start = cursor;
			cursor = skipLayoutItems(srcRepeat.body, sourceValues, cursor, new HashMap<String, Object>());
			if (cursor <= start || cursor > sourceValues.size()) return null;
			Map<String, List<Object>> recordFields = new LinkedHashMap<String, List<Object>>();
			collectItems(srcRepeat.body, sourceValues.subList(start, cursor), new int[] { 0 },
					new HashMap<String, Object>(), recordFields);
			String serializer = firstString(recordFields.get("serializer"));
			String bareSerializer = bareRecipeSerializer(serializer);
			if (recipeSerializerSupported(targetVer, bareSerializer)) {
				if (serializer != null) {
					List<Object> serializerValues = recordFields.get("serializer");
					if (serializerValues != null && !serializerValues.isEmpty()) {
						serializerValues.set(0, formatRecipeSerializer(serializer, targetVer == null ? 0 : targetVer.protocolNumber));
					}
				}
				kept.add(recordFields);
			}
		}
		if (cursor != sourceValues.size()) return null;
		List<Object> out = new ArrayList<Object>();
		out.add(Integer.valueOf(kept.size()));
		for (Map<String, List<Object>> recordFields : kept) {
			buildItems(dstRepeat.body, recordFields, new LinkedHashMap<String, Object>(), out,
					new HashMap<String, Integer>(), new HashMap<String, Object>());
		}
		return out;
	}

	private static int skipLayoutItems(List<PacketLayout.Item> items, List<Object> values, int cursor,
			Map<String, Object> env) {
		for (PacketLayout.Item item : items) {
			if (item instanceof PacketLayout.Field) {
				if (cursor >= values.size()) return -1;
				PacketLayout.Field f = (PacketLayout.Field) item;
				Object value = values.get(cursor++);
				if (f.name != null) env.put(f.name, value);
			} else if (item instanceof PacketLayout.Repeat) {
				PacketLayout.Repeat r = (PacketLayout.Repeat) item;
				long n = PacketLayout.evalLongExpr(r.countExpr, env);
				if (n < 0 || n > 1000000L) return -1;
				for (long i = 0; i < n; i++) {
					cursor = skipLayoutItems(r.body, values, cursor, env);
					if (cursor < 0) return -1;
				}
			} else if (item instanceof PacketLayout.Cond) {
				PacketLayout.Cond c = (PacketLayout.Cond) item;
				List<PacketLayout.Item> branch = PacketLayout.evalBoolExpr(c.condition, env) ? c.thenItems : c.elseItems;
				cursor = skipLayoutItems(branch, values, cursor, env);
				if (cursor < 0) return -1;
			} else if (item instanceof PacketLayout.Switch) {
				PacketLayout.Switch sw = (PacketLayout.Switch) item;
				PacketLayout.Case c = selectCase(sw, PacketLayout.evalExpr(sw.expr, env));
				if (c != null) {
					cursor = skipLayoutItems(c.body, values, cursor, env);
					if (cursor < 0) return -1;
				}
			}
		}
		return cursor;
	}

	private static String firstString(List<Object> values) {
		if (values == null || values.isEmpty() || values.get(0) == null) return null;
		return String.valueOf(values.get(0));
	}

	private static String bareRecipeSerializer(String serializer) {
		if (serializer == null) return null;
		return serializer.startsWith("minecraft:") ? serializer.substring(10) : serializer;
	}

	/** 19w03a+ (protocol 453+) writes namespaced registry ids; earlier versions use bare names. */
	private static String formatRecipeSerializer(String serializer, int targetProtocol) {
		if (serializer == null) return null;
		String bare = bareRecipeSerializer(serializer);
		if (targetProtocol >= 453) {
			return bare.indexOf(':') >= 0 ? bare : "minecraft:" + bare;
		}
		return bare;
	}

	private static boolean recipeSerializerSupported(Versions target, String serializer) {
		if (serializer == null) return true;
		if (target.protocolNumber > 498) return true;
		if (recipeSerializerSet(target.protocolNumber).contains(serializer)) return true;
		// Unknown/custom serializer names (e.g. data-pack/mod serializers) are preserved; only
		// names that existed in another vanilla 1.13/1.14 version are known to be rejected here.
		return !KNOWN_RECIPE_SERIALIZERS.contains(serializer);
	}

	private static final Set<String> KNOWN_RECIPE_SERIALIZERS = buildKnownRecipeSerializers();

	private static Set<String> buildKnownRecipeSerializers() {
		Set<String> all = new HashSet<String>();
		for (int protocol : new int[] { 404, 440, 448, 451, 453, 456, 490 }) all.addAll(recipeSerializerSet(protocol));
		return all;
	}

	private static Set<String> recipeSerializerSet(int protocol) {
		Set<String> s = new HashSet<String>();
		s.add("crafting_shaped");
		s.add("crafting_shapeless");
		s.add("smelting");
		s.add("crafting_special_armordye");
		s.add("crafting_special_bannerduplicate");
		s.add("crafting_special_bookcloning");
		s.add("crafting_special_firework_rocket");
		s.add("crafting_special_firework_star");
		s.add("crafting_special_firework_star_fade");
		s.add("crafting_special_mapcloning");
		s.add("crafting_special_mapextending");
		s.add("crafting_special_shielddecoration");
		s.add("crafting_special_shulkerboxcoloring");
		s.add("crafting_special_tippedarrow");
		if (protocol < 440) {
			s.add("crafting_special_banneraddpattern");
			s.add("crafting_special_repairitem");
			return s;
		}
		s.add("crafting_special_suspiciousstew");
		if (protocol <= 447 || protocol >= 490) s.add("crafting_special_repairitem");
		if (protocol >= 451) {
			s.add("blasting");
			s.add("smoking");
		}
		if (protocol >= 453) s.add("campfire_cooking");
		if (protocol >= 456) s.add("stonecutting");
		return s;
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
			} else if (PacketLayout.matchesLabel(c.label, value)) {
				return c;
			}
		}
		return def;
	}

	// ------------------------------------------------------------------ special conversions

	private static float rotationToDegrees(Object value) {
		if (!(value instanceof Number)) return 0.0F;
		if (value instanceof Float || value instanceof Double) return ((Number) value).floatValue();
		return classicAngleToDegrees(((Number) value).intValue());
	}

	private static float angleValueToDegrees(Object value) {
		if (!(value instanceof Number)) return Float.NaN;
		if (value instanceof Float || value instanceof Double) return ((Number) value).floatValue();
		return classicAngleToDegrees(((Number) value).intValue());
	}

	/**
	 * Extracts a modern source packet's horizontal yaw and pitch in modern degrees. Packet field
	 * canonicalisation maps every version's wire yRot to "yaw" and wire xRot to "pitch" (addEntity
	 * keeps its raw yRot/xRot names because it also carries yHeadRot).
	 */
	private static float[] modernSourceYawPitchDegrees(ParsedPacket source, Map<String, List<Object>> fields) {
		Object yaw = firstValue(fields, "yaw");
		if (yaw == null) yaw = firstValue(fields, "yRot");
		Object pitch = firstValue(fields, "pitch");
		if (pitch == null) pitch = firstValue(fields, "xRot");
		return new float[] { angleValueToDegrees(yaw), angleValueToDegrees(pitch) };
	}

	/** Ordered names of the two rotation fields (wire yRot = horizontal yaw first, then xRot = pitch). */
	private static String[] rotationTargetFields(Packet packet) {
		List<String> names = new ArrayList<String>();
		if (packet == null) return new String[] { null, null };
		if (packet.argsDesc != null) {
			for (String n : packet.argsDesc) names.add(n);
		}
		if (packet.layout != null) collectLayoutFieldNames(packet.layout.getItems(), names);
		String first = null, second = null;
		for (String n : names) {
			if (n == null) continue;
			if ("yaw".equals(n) || "pitch".equals(n) || "yRot".equals(n) || "xRot".equals(n)) {
				if (first == null) first = n;
				else if (second == null && !first.equals(n)) second = n;
			}
		}
		return new String[] { first, second };
	}

	private static void collectLayoutFieldNames(List<PacketLayout.Item> items, List<String> out) {
		for (PacketLayout.Item item : items) {
			if (item instanceof PacketLayout.Field) {
				if (((PacketLayout.Field) item).name != null) out.add(((PacketLayout.Field) item).name);
			} else if (item instanceof PacketLayout.Repeat) {
				collectLayoutFieldNames(((PacketLayout.Repeat) item).body, out);
			} else if (item instanceof PacketLayout.Cond) {
				PacketLayout.Cond c = (PacketLayout.Cond) item;
				collectLayoutFieldNames(c.thenItems, out);
				collectLayoutFieldNames(c.elseItems, out);
			} else if (item instanceof PacketLayout.Switch) {
				for (PacketLayout.Case c : ((PacketLayout.Switch) item).cases) collectLayoutFieldNames(c.body, out);
			}
		}
	}

	private static void putRotation(Map<String, Object> overrides, Packet targetPacket, String field, float degrees) {
		Class<?> type = fieldType(targetPacket, field);
		if (type == Float.TYPE || type == Double.TYPE) {
			overrides.put(field, Float.valueOf(degrees));
		} else if (type == Byte.TYPE) {
			overrides.put(field, Byte.valueOf(degreesToClassicAngle(degrees)));
		}
	}

	/**
	 * Hook for pure-wire structural conversions. Adds values to {@code overrides} under canonical
	 * target field names (these win over source values copied by name).
	 */
	protected void applySpecialConversions(ParsedPacket source, Versions sourceVer, Versions targetVer,
			Packet targetPacket, Map<String, List<Object>> fields, Map<String, Object> overrides, String flow) {
		// Full-translation content mapping: remap every embedded ItemStack in the source fields
		// before any structural item-stack conversion below runs. Direct mode leaves them untouched.
		if (!directTranslation && sourceVer != null && targetVer != null) {
			remapItemStacksInFields(fields, sourceVer, targetVer);
		}
		boolean sourceIsClassic = sourceVer != null && "classic".equals(sourceVer.networkType);
		if (targetPacket.packetType == PacketType.login && Packet.CLIENTBOUND.equals(flow)) {
			boolean hasGameMode = hasField(targetPacket, "gameMode");
			boolean hasGameType = hasField(targetPacket, "gameType");
			if (sourceIsClassic && (hasGameMode || hasGameType)) {
				// Classic servers have no game mode; use creative when the client understands it.
				Object one = Integer.valueOf(1);
				if (hasGameMode) overrides.put("gameMode", coerce(one, fieldType(targetPacket, "gameMode")));
				if (hasGameType) overrides.put("gameType", coerce(one, fieldType(targetPacket, "gameType")));
				localClientGameMode = 1;
			} else {
				Object gm = firstValue(fields, "gameMode");
				if (gm == null) gm = firstValue(fields, "gameType");
				if (gm instanceof Number) localClientGameMode = ((Number) gm).intValue() & 3;
			}
		}
		if (targetPacket.packetType == PacketType.gameEvent && Packet.CLIENTBOUND.equals(flow)) {
			Object ev = firstValue(fields, "event");
			if (ev == null) ev = firstValue(fields, "id");
			if (ev == null && !source.values.isEmpty()) ev = source.values.get(0);
			Object dat = firstValue(fields, "data");
			if (dat == null) dat = firstValue(fields, "param");
			if (dat == null && source.values.size() > 1) dat = source.values.get(1);
			if (ev instanceof Number && ((Number) ev).intValue() == 3 && dat instanceof Number) {
				localClientGameMode = Math.round(((Number) dat).floatValue()) & 3;
			}
		}
		// Legacy/classic player spawns map to the modern generic Add Entity packet. Fill the player
		// entity type id (needed by 26.x clients, where addEntity.type is a registry id), the
		// offline player UUID and the packed angle bytes.
		if (targetPacket.packetType == PacketType.addEntity && source.packet.packetType == PacketType.addPlayer) {
			if (targetVer != null && targetVer.protocolNumber >= 776 && hasField(targetPacket, "type")) {
				overrides.put("type", Integer.valueOf(configPlayerEntityTypeId(targetVer)));
			}
			Object name = firstValue(fields, "name");
			if (name == null) name = firstValue(fields, "username");
			if (name instanceof String && hasField(targetPacket, "uuidMost") && hasField(targetPacket, "uuidLeast")) {
				java.util.UUID uuid = java.util.UUID.nameUUIDFromBytes(
						("OfflinePlayer:" + name).getBytes(StandardCharsets.UTF_8));
				overrides.put("uuidMost", Long.valueOf(uuid.getMostSignificantBits()));
				overrides.put("uuidLeast", Long.valueOf(uuid.getLeastSignificantBits()));
			}
			Object yaw = firstValue(fields, "yaw");
			if (yaw == null) yaw = firstValue(fields, "yRot");
			Object pitch = firstValue(fields, "pitch");
			if (pitch == null) pitch = firstValue(fields, "xRot");
			if (yaw instanceof Number) {
				byte angle = sourceIsClassic
						? classicYawByteToModernByte(((Number) yaw).intValue())
						: (byte) (((Number) yaw).intValue() & 0xFF);
				if (hasField(targetPacket, "yRot")) overrides.put("yRot", Byte.valueOf(angle));
				if (hasField(targetPacket, "yHeadRot")) overrides.put("yHeadRot", Byte.valueOf(angle));
			}
			if (pitch instanceof Number && hasField(targetPacket, "xRot")) {
				byte angle = sourceIsClassic
						? classicPitchByteToModernByte(((Number) pitch).intValue())
						: (byte) (((Number) pitch).intValue() & 0xFF);
				overrides.put("xRot", Byte.valueOf(angle));
			}
		}
		// Legacy and pre-1.20.2 modern Named Entity Spawn packets use the non-classic yaw origin.
		// Legacy entity teleports use the same pair of packed angles.
		if (sourceIsClassic && !"classic".equals(targetVer.networkType) && Packet.CLIENTBOUND.equals(flow)
				&& (targetPacket.packetType == PacketType.addPlayer
						|| (!targetPacket.isModern() && targetPacket.packetType == PacketType.entityTeleport))) {
			Object yaw = firstValue(fields, "yaw");
			Object pitch = firstValue(fields, "pitch");
			if (yaw instanceof Number && hasField(targetPacket, "yaw")) {
				putRotation(overrides, targetPacket, "yaw", classicEntityYawToDegrees(((Number) yaw).intValue()));
			}
			if (pitch instanceof Number && hasField(targetPacket, "pitch")) {
				putRotation(overrides, targetPacket, "pitch", classicPitchToDegrees(((Number) pitch).intValue()));
			}
		}
		// Modern entity teleports carry PositionMoveRotation floats (degrees) from 1.21.2+;
		// convert legacy/classic 256-step angle bytes into degrees for those target fields.
		if (targetPacket.packetType == PacketType.entityTeleport && targetPacket.isModern()
				&& Packet.CLIENTBOUND.equals(flow)) {
			Object yaw = firstValue(fields, "yaw");
			if (yaw == null) yaw = firstValue(fields, "yRot");
			Object pitch = firstValue(fields, "pitch");
			if (pitch == null) pitch = firstValue(fields, "xRot");
			if (yaw instanceof Number || pitch instanceof Number) {
				// Target rotation fields are wire yRot then xRot; canonical names swap between
				// older tables (yaw,pitch) and generated specs (pitch,yaw), so use field order.
				String firstName = null, secondName = null;
				if (targetPacket.argsDesc != null) {
					for (String n : targetPacket.argsDesc) {
						if (n == null) continue;
						if ("yaw".equals(n) || "pitch".equals(n) || "yRot".equals(n) || "xRot".equals(n)) {
							if (firstName == null) firstName = n;
							else if (secondName == null) secondName = n;
						}
					}
				}
				if (firstName != null && yaw instanceof Number) {
					float yawDeg = sourceIsClassic ? classicEntityYawToDegrees(((Number) yaw).intValue())
							: rotationToDegrees(yaw);
					putRotation(overrides, targetPacket, firstName, yawDeg);
				}
				if (secondName != null && pitch instanceof Number) {
					float pitchDeg = sourceIsClassic ? classicPitchToDegrees(((Number) pitch).intValue())
							: rotationToDegrees(pitch);
					putRotation(overrides, targetPacket, secondName, pitchDeg);
				}
			}
		}
		// Separate entity movement/rotation updates (classic/legacy/modern -> modern): relative
		// 1/32-block deltas and rotation bytes. Modern tables name the fields differently
		// (xa/ya/za, properties, and canonical pitch/yaw swapped in generated 26.x specs), so
		// map explicitly by field order/name and convert angles to degrees for float targets.
		if (targetPacket.isModern() && Packet.CLIENTBOUND.equals(flow)
				&& (targetPacket.packetType == PacketType.entityMovePosition
						|| targetPacket.packetType == PacketType.entityMoveAngles
						|| targetPacket.packetType == PacketType.entityMovePositionAndAngles)) {
			if (targetPacket.packetType != PacketType.entityMoveAngles) {
				Object dx = firstValue(fields, "dx");
				if (dx == null) dx = firstValue(fields, "xa");
				Object dy = firstValue(fields, "dy");
				if (dy == null) dy = firstValue(fields, "ya");
				Object dz = firstValue(fields, "dz");
				if (dz == null) dz = firstValue(fields, "za");
				if (dx instanceof Number) {
					if (hasField(targetPacket, "xa")) overrides.put("xa", Short.valueOf(((Number) dx).shortValue()));
					else if (hasField(targetPacket, "dx")) overrides.put("dx", dx);
				}
				if (dy instanceof Number) {
					if (hasField(targetPacket, "ya")) overrides.put("ya", Short.valueOf(((Number) dy).shortValue()));
					else if (hasField(targetPacket, "dy")) overrides.put("dy", dy);
				}
				if (dz instanceof Number) {
					if (hasField(targetPacket, "za")) overrides.put("za", Short.valueOf(((Number) dz).shortValue()));
					else if (hasField(targetPacket, "dz")) overrides.put("dz", dz);
				}
				int srcProps = -1;
				if (hasField(source.packet, "properties") && firstValue(fields, "properties") instanceof Number) {
					srcProps = ((Number) firstValue(fields, "properties")).intValue();
				}
				if (hasField(targetPacket, "properties")) {
					boolean onGround = truthyValue(firstValue(fields, "onGround"));
					if (srcProps >= 0) onGround = (srcProps & 1) != 0;
					// stepCount 0 -> linear short xa/ya/za form in the VecDelta layout.
					overrides.put("properties", Integer.valueOf(onGround ? 1 : 0));
				} else if (hasField(targetPacket, "onGround") && srcProps >= 0) {
					overrides.put("onGround", coerce(Integer.valueOf(srcProps & 1), fieldType(targetPacket, "onGround")));
				}
			}
			if (targetPacket.packetType != PacketType.entityMovePosition) {
				float yawDeg = Float.NaN, pitchDeg = Float.NaN;
				if (source.packet.isModern()) {
					float[] yp = modernSourceYawPitchDegrees(source, fields);
					yawDeg = yp[0];
					pitchDeg = yp[1];
				} else {
					Object yaw = firstValue(fields, "yaw");
					Object pitch = firstValue(fields, "pitch");
					if (yaw instanceof Number) {
						yawDeg = sourceIsClassic ? classicEntityYawToDegrees(((Number) yaw).intValue())
								: angleValueToDegrees(yaw);
					}
					if (pitch instanceof Number) {
						pitchDeg = sourceIsClassic ? classicPitchToDegrees(((Number) pitch).intValue())
								: angleValueToDegrees(pitch);
					}
				}
				String[] rot = rotationTargetFields(targetPacket);
				if (rot[0] != null && !Float.isNaN(yawDeg) && hasField(targetPacket, rot[0])) {
					putRotation(overrides, targetPacket, rot[0], yawDeg);
				}
				if (rot[1] != null && !Float.isNaN(pitchDeg) && hasField(targetPacket, rot[1])) {
					putRotation(overrides, targetPacket, rot[1], pitchDeg);
				}
			}
		}
		// Modern server -> classic client: classic entity/player packets store 1/32-block fixed
		// point coordinates with the player's eye/centre as Y, and +180-degree shifted yaw bytes.
		if (source.packet.isModern() && sourceVer != null && sourceVer != targetVer
				&& targetVer != null && "classic".equals(targetVer.networkType)
				&& Packet.CLIENTBOUND.equals(flow)
				&& (targetPacket.packetType == PacketType.addPlayer
						|| targetPacket.packetType == PacketType.entityTeleport)) {
			Object sx = firstValue(fields, "x");
			Object sy = firstValue(fields, "y");
			Object sz = firstValue(fields, "z");
			if (sx instanceof Number && sy instanceof Number && sz instanceof Number) {
				overrides.put("x", Short.valueOf((short) Math.round(((Number) sx).doubleValue() * 32.0D)));
				overrides.put("y", Short.valueOf(classicWireYFromFeet(((Number) sy).doubleValue())));
				overrides.put("z", Short.valueOf((short) Math.round(((Number) sz).doubleValue() * 32.0D)));
			}
			float[] yawPitch = modernSourceYawPitchDegrees(source, fields);
			if (!Float.isNaN(yawPitch[0])) overrides.put("yaw", Byte.valueOf(degreesToClassicEntityYaw(yawPitch[0])));
			if (!Float.isNaN(yawPitch[1])) overrides.put("pitch", Byte.valueOf(degreesToClassicPitch(yawPitch[1])));
		}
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
				Object rawUser = firstValue(fields, "username");
				if (rawUser == null) rawUser = firstValue(fields, "name");
				if (rawUser instanceof String && !((String) rawUser).isEmpty()) loginUsername = (String) rawUser;
				if (hasField(targetPacket, "protocolOrPlayerId")) {
					overrides.put("protocolOrPlayerId", targetVer.protocolNumber);
				}
				if (hasField(targetPacket, "protocol")) {
					overrides.put("protocol", targetVer.protocolNumber);
				}
			} else if (Packet.CLIENTBOUND.equals(flow)) {
				if ("classic".equals(targetVer.networkType)) {
					// Classic Server Identification: protocol version, server name, MOTD, user type.
					Object rawUser = firstValue(fields, "username");
					String serverName = loginUsername != null && !loginUsername.isEmpty() ? loginUsername
							: rawUser instanceof String && !((String) rawUser).isEmpty() ? (String) rawUser : "NetMapp";
					overrides.put("protocol", Byte.valueOf((byte) (targetVer.protocolNumber > 0 ? targetVer.protocolNumber : 0)));
					if (hasField(targetPacket, "username")) overrides.put("username", serverName);
					if (hasField(targetPacket, "mppass")) overrides.put("mppass", "");
					if (hasField(targetPacket, "unused")) overrides.put("unused", Byte.valueOf((byte) 0));
				} else if ("alpha".equals(targetVer.networkType)) {
					// Alpha clients expect the server login reply to confirm with {0, "", ""}.
					if (hasField(targetPacket, "protocolOrPlayerId")) overrides.put("protocolOrPlayerId", Integer.valueOf(0));
					if (hasField(targetPacket, "username")) overrides.put("username", "");
					if (hasField(targetPacket, "password")) overrides.put("password", "");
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

		// Plugin-message channels: 1.8-1.12/18w01a use free-form strings such as "MC|Brand",
		// while 1.13-pre4+ (protocol 386+) reads a validated Identifier (lowercase namespace:path,
		// only [a-z0-9/._-]). The vanilla brand payload bytes are already a VarInt-length UTF-8
		// string on both sides, so only the channel name needs mapping. Without this a 1.13.2
		// client throws "Non [a-z0-9/._-] character in path of location: minecraft.MC|Brand".
		if (targetPacket.packetType == PacketType.customPayload && hasField(targetPacket, "channel")) {
			Object ch = firstValue(fields, "channel");
			if (ch instanceof String) {
				boolean targetIdentifier = targetVer != null && targetVer.protocolNumber >= 386;
				boolean sourceIdentifier = sourceVer != null && sourceVer.protocolNumber >= 386;
				if (targetIdentifier != sourceIdentifier) {
					String mapped = mapPluginChannel((String) ch, targetIdentifier);
					if (mapped != null && !mapped.equals(ch)) overrides.put("channel", mapped);
				}
			}
		}

		// Modern paletted chunks from 18w01a..1.13-pre3 store 256 byte biomes at the end of
		// full chunk data; 1.13-pre4+ (protocol 386+) reads 256 big-endian int biome ids.
		// The paletted section body + light arrays are unchanged, so only the biome tail grows.
		if (targetPacket.packetType == PacketType.worldChunk && source.packet.isModern()
				&& targetPacket.isModern() && sourceVer != null && targetVer != null
				&& sourceVer.protocolNumber >= 352 && sourceVer.protocolNumber < 386
				&& targetVer.protocolNumber >= 386 && targetVer.protocolNumber < 477) {
			Object rawChunk = firstValue(fields, "data");
			Object fullVal = firstValue(fields, "full");
			boolean full = fullVal instanceof Boolean ? ((Boolean) fullVal).booleanValue()
					: fullVal instanceof Number && ((Number) fullVal).intValue() != 0;
			if (rawChunk instanceof byte[]) {
				byte[] converted = convertModernByteBiomesToInts((byte[]) rawChunk, full);
				if (converted != (byte[]) rawChunk) {
					overrides.put("data", converted);
					if (hasField(targetPacket, "dataLength")) {
						overrides.put("dataLength", Integer.valueOf(converted.length));
					}
				}
			}
		}

		// 1.7.x single chunk data: zlib-compressed grouped section payload (lower ids, metadata,
		// block light, optional sky light, optional upper-id nibbles, biomes). Convert to the
		// 1.8 layout first, then to the 1.9+ paletted format for modern targets.
		if (targetPacket.packetType == PacketType.worldChunk && source.packet.isModern()
				&& targetPacket.isModern() && sourceVer != null && targetVer != null
				&& sourceVer.protocolNumber >= 4 && sourceVer.protocolNumber <= 17) {
			Object raw17 = firstValue(fields, "data");
			Object lowVal = firstValue(fields, "sectionsWithData");
			Object upperVal = firstValue(fields, "sectionsWithBlockIdsUpper");
			Object fullVal = firstValue(fields, "full");
			boolean full = fullVal instanceof Boolean ? ((Boolean) fullVal).booleanValue()
					: fullVal instanceof Number && ((Number) fullVal).intValue() != 0;
			int lowMask = lowVal instanceof Number ? ((Number) lowVal).intValue() & 0xFFFF : 0;
			int upperMask = upperVal instanceof Number ? ((Number) upperVal).intValue() & 0xFFFF : 0;
			if (raw17 instanceof byte[] && ((byte[]) raw17).length > 0) {
				boolean sky = targetHasSkyLight;
				int expected = size17Chunk(lowMask, upperMask, sky, full);
				byte[] inflated = expected >= 0 ? inflateZlib((byte[]) raw17, expected) : null;
				byte[] data18 = inflated != null
						? convert17ChunkTo18(inflated, 0, lowMask, upperMask, sky, full) : null;
				if (data18 != null) {
					if (usesPalettedChunk19(targetVer)) {
						byte[] converted = convertModernChunkDataTo19(data18, lowMask, full, sky,
								targetVer.protocolNumber >= 393);
						if (converted != null) {
							overrides.put("data", converted);
							if (hasField(targetPacket, "sections")) {
								overrides.put("sections", Integer.valueOf(lowMask));
							}
							if (hasField(targetPacket, "dataLength")) {
								overrides.put("dataLength", Integer.valueOf(converted.length));
							}
						}
					} else {
						overrides.put("data", data18);
						if (hasField(targetPacket, "sections")) {
							overrides.put("sections", Integer.valueOf(lowMask));
						}
					}
				}
			}
		}

		// 1.8.x single chunk data (8192 raw 16-bit block states + 2048 block light + optional
		// 2048 sky light + 256 byte biomes per section) -> 1.9+ paletted chunk data. 1.7/1.8
		// servers send their initial chunks via the bulk worldChunks packet, which is split into
		// this single-chunk path by translateWorldChunksBulk; later single worldChunk updates
		// from a 1.8 server also need the payload conversion.
		if (targetPacket.packetType == PacketType.worldChunk && source.packet.isModern()
				&& targetPacket.isModern() && sourceVer != null && targetVer != null
				&& sourceVer.protocolNumber >= 44 && sourceVer.protocolNumber <= 47
				&& usesPalettedChunk19(targetVer)) {
			Object raw18 = firstValue(fields, "data");
			Object sectionsVal = firstValue(fields, "sections");
			Object fullVal = firstValue(fields, "full");
			boolean full = fullVal instanceof Boolean ? ((Boolean) fullVal).booleanValue()
					: fullVal instanceof Number && ((Number) fullVal).intValue() != 0;
			int mask = sectionsVal instanceof Number ? ((Number) sectionsVal).intValue() & 0xFFFF : 0;
			if (raw18 instanceof byte[]) {
				byte[] converted = convertModernChunkDataTo19((byte[]) raw18, mask, full, targetHasSkyLight,
						targetVer.protocolNumber >= 393);
				if (converted != null) {
					overrides.put("data", converted);
					if (hasField(targetPacket, "dataLength")) {
						overrides.put("dataLength", Integer.valueOf(converted.length));
					}
				}
			}
		}

		// 1.8.x single chunk -> 1.7.x target: repack into the grouped 1.7 section payload and
		// zlib-compress it.
		if (targetPacket.packetType == PacketType.worldChunk && source.packet.isModern()
				&& targetPacket.isModern() && sourceVer != null && targetVer != null
				&& sourceVer.protocolNumber >= 44 && sourceVer.protocolNumber <= 47
				&& targetVer.protocolNumber >= 4 && targetVer.protocolNumber <= 17) {
			Object raw18 = firstValue(fields, "data");
			Object sectionsVal = firstValue(fields, "sections");
			Object fullVal = firstValue(fields, "full");
			boolean full = fullVal instanceof Boolean ? ((Boolean) fullVal).booleanValue()
					: fullVal instanceof Number && ((Number) fullVal).intValue() != 0;
			int mask = sectionsVal instanceof Number ? ((Number) sectionsVal).intValue() & 0xFFFF : 0;
			if (raw18 instanceof byte[]) {
				int[] um = new int[1];
				byte[] raw17 = convert18ChunkTo17((byte[]) raw18, mask, full, targetHasSkyLight, um);
				if (raw17 != null) {
					byte[] compressed = deflateZlib(raw17);
					overrides.put("data", compressed);
					overrides.put("sectionsWithData", Short.valueOf((short) mask));
					overrides.put("sectionsWithBlockIdsUpper", Short.valueOf((short) um[0]));
					overrides.put("compressedSize", Integer.valueOf(compressed.length));
				}
			}
		}

		// 1.9-1.13.2 paletted single chunk -> 1.7/1.8 target: decode the paletted sections back
		// into the 1.8 raw-state layout (then 1.7 grouped+zlib form for 1.7 targets).
		if (targetPacket.packetType == PacketType.worldChunk && source.packet.isModern()
				&& targetPacket.isModern() && sourceVer != null && targetVer != null
				&& sourceVer.protocolNumber >= 107 && sourceVer.protocolNumber <= 440
				&& targetVer.protocolNumber >= 4 && targetVer.protocolNumber <= 47) {
			Object raw19 = firstValue(fields, "data");
			Object sectionsVal = firstValue(fields, "sections");
			Object fullVal = firstValue(fields, "full");
			boolean full = fullVal instanceof Boolean ? ((Boolean) fullVal).booleanValue()
					: fullVal instanceof Number && ((Number) fullVal).intValue() != 0;
			int mask = sectionsVal instanceof Number ? ((Number) sectionsVal).intValue() & 0xFFFF : 0;
			if (raw19 instanceof byte[]) {
				byte[] data18 = convertModernChunk19To18((byte[]) raw19, mask, full, targetHasSkyLight,
						sourceVer.protocolNumber >= 393);
				if (data18 != null) {
					if (targetVer.protocolNumber >= 44) {
						overrides.put("data", data18);
						if (hasField(targetPacket, "sections")) overrides.put("sections", Short.valueOf((short) mask));
					} else {
						int[] um = new int[1];
						byte[] raw17 = convert18ChunkTo17(data18, mask, full, targetHasSkyLight, um);
						if (raw17 != null) {
							byte[] compressed = deflateZlib(raw17);
							overrides.put("data", compressed);
							overrides.put("sectionsWithData", Short.valueOf((short) mask));
							overrides.put("sectionsWithBlockIdsUpper", Short.valueOf((short) um[0]));
							overrides.put("compressedSize", Integer.valueOf(compressed.length));
						}
					}
				}
			}
		}

		// 1.14+ chunk packet layout: 18w43a reshaped the chunk data (short non-air block count
		// before each paletted section, block/sky light arrays removed from chunk data) and
		// 18w44a added a heightmaps NBT compound to the packet before dataLength. This is a
		// chunk payload format reshape (analogous to legacy 12w06a -> 12w07a/anvil format
		// changes), so it is full-translation only: direct mode leaves chunk data untouched.
		if ((!directTranslation || Boolean.TRUE.equals(forceStructuralChunkConversion.get()))
				&& targetPacket.packetType == PacketType.worldChunk && source.packet.isModern()
				&& targetPacket.isModern() && sourceVer != null && targetVer != null
				&& sourceVer.protocolNumber >= 352 && sourceVer.protocolNumber < 440
				&& targetVer.protocolNumber >= 440) {
			Object rawChunk = firstValue(fields, "data");
			Object sectionsVal = firstValue(fields, "sections");
			Object fullVal = firstValue(fields, "full");
			boolean full = fullVal instanceof Boolean ? ((Boolean) fullVal).booleanValue()
					: fullVal instanceof Number && ((Number) fullVal).intValue() != 0;
			int sectionsMask = sectionsVal instanceof Number ? ((Number) sectionsVal).intValue() : 0;
			if (rawChunk instanceof byte[]) {
				StateRemapper stateRemapper = null;
				ContentRemapper.BlockTable blockTable = contentRemapper.blockTable(sourceVer, targetVer);
				if (!blockTable.sources.isEmpty() && !blockTable.targets.isEmpty()) {
					stateRemapper = state -> remapSourceBlockState(state, sourceVer, targetVer);
				}
				byte[] converted = convertModernChunkTo114((byte[]) rawChunk, sectionsMask, full,
						targetHasSkyLight, sourceVer.protocolNumber >= 393, stateRemapper);
				if (converted != null) {
					overrides.put("data", converted);
					if (hasField(targetPacket, "dataLength")) {
						overrides.put("dataLength", Integer.valueOf(converted.length));
					}
				}
			}
		}

		// 1.15/1.16/1.17 chunk biomes and section masks changed several times:
		//   1.15..1.16-pre6  full-chunk 4x4x64 biomes as 1024 raw big-endian ints (4096 bytes)
		//   1.16-pre7..20w27a same, plus forgetOldData
		//   20w28a..1.16.2-pre1  same, biomes as VarInt-length int[]; 1.16.2-pre2 drops forgetOldData
		//   20w45a..20w51a  VarInt sections + int[] biomes (no full flag)
		//   21w03a..1.17.1  long[] sections bitset + int[] biomes
		// The biome/container representation conversions are payload conversions and stay
		// full-translation-only; direct mode only fills a missing biome container with a safe
		// plains default where required to keep the target packet layout decodable.
		if (targetPacket.packetType == PacketType.worldChunk && source.packet.isModern()
				&& targetPacket.isModern() && sourceVer != null && targetVer != null
				&& hasField(source.packet, "sections") && hasField(targetPacket, "sections")) {
			int srcKind = biomeContainerKind(source.packet);
			int tgtKind = biomeContainerKind(targetPacket);
			Object fullVal = firstValue(fields, "full");
			boolean srcFull = hasField(source.packet, "full") ? truthyValue(fullVal) : true;
			Object rawData = firstValue(fields, "data");
			if (srcKind != tgtKind) {
				if (directTranslation) {
					if (tgtKind == 1) overrides.put("biomes", defaultRawBiomes());
					else if (tgtKind == 2) overrides.put("biomes", defaultIntBiomes());
				} else {
					// Block-state conversion earlier in this method may already have replaced the
					// chunk payload (e.g. 1.13.2 -> 1.14+ sections); strip/append the embedded biome
					// tail on that effective payload rather than on the original source bytes.
					byte[] effectiveData = overrides.containsKey("data") && overrides.get("data") instanceof byte[]
							? (byte[]) overrides.get("data")
							: (rawData instanceof byte[] ? (byte[]) rawData : null);
					int[] biomes3d = null;
					if (srcKind == 2) {
						Object v = firstValue(fields, "biomes");
						if (v instanceof int[]) biomes3d = (int[]) v;
					} else if (srcKind == 1) {
						Object v = firstValue(fields, "biomes");
						if (v instanceof byte[]) biomes3d = parseRawBiomes((byte[]) v);
					} else if (srcFull && rawData instanceof byte[] && ((byte[]) rawData).length >= 1024) {
						byte[] data = (byte[]) rawData;
						biomes3d = expandOldBiomesTo3D(parseOldBiomes(data, data.length - 1024));
					}
					if (biomes3d == null || biomes3d.length != 1024) biomes3d = defaultIntBiomes();
					if (tgtKind == 1) {
						overrides.put("biomes", writeRawBiomes(biomes3d));
					} else if (tgtKind == 2) {
						overrides.put("biomes", biomes3d);
					} else if (srcFull) {
						// Target 18w43a..1.14.4 keeps the old 256 2D biome ints inside chunk data.
						if (effectiveData != null) {
							byte[] oldTail = writeOldBiomes(sample3DToOldBiomes(biomes3d));
							byte[] data = effectiveData;
							byte[] combined = Arrays.copyOf(data, data.length + oldTail.length);
							System.arraycopy(oldTail, 0, combined, data.length, oldTail.length);
							overrides.put("data", combined);
							overrides.put("dataLength", Integer.valueOf(combined.length));
							if (hasField(targetPacket, "full")) overrides.put("full", Byte.valueOf((byte) 1));
						}
					}
					// Source 18w43a..1.14.4 carried the old tail in data; remove it when the target
					// stores biomes in its own field.
					if (srcKind == 0 && tgtKind != 0 && srcFull && effectiveData != null
							&& effectiveData.length >= 1024) {
						byte[] stripped = Arrays.copyOf(effectiveData, effectiveData.length - 1024);
						overrides.put("data", stripped);
						overrides.put("dataLength", Integer.valueOf(stripped.length));
					}
				}
			}
			// Sections bitmask switched from VarInt to a BitSet long[] in 1.17.
			Class<?> srcSec = fieldType(source.packet, "sections");
			Class<?> tgtSec = fieldType(targetPacket, "sections");
			if (srcSec != null && tgtSec != null && srcSec != tgtSec) {
				boolean srcLong = srcSec == long[].class;
				boolean tgtLong = tgtSec == long[].class;
				if (!srcLong && tgtLong) {
					Object v = firstValue(fields, "sections");
					long mask = v instanceof Number ? ((Number) v).longValue() & 0x3FFFFL : 0L;
					overrides.put("sections", mask == 0L ? new long[0] : new long[] { mask });
				} else if (srcLong && !tgtLong) {
					Object v = firstValue(fields, "sections");
					long mask = v instanceof long[] && ((long[]) v).length > 0 ? ((long[]) v)[0] & 0x3FFFFL : 0L;
					overrides.put("sections", Integer.valueOf((int) mask));
				}
			}
			// 1.17 dropped the full-chunk byte because every 1.17 chunk packet is full.
			if (hasField(targetPacket, "full") && !hasField(source.packet, "full")) {
				overrides.put("full", Byte.valueOf((byte) 1));
			}
		}

		// 1.18 replaced the per-chunk block-entity NBT list with BlockEntityInfo entries
		// (packed XZ, Y, registry type id, nullable tag). The two representations are not
		// interchangeable without registry/position conversion, so drop the list when crossing
		// that boundary instead of writing bogus zero-type entries.
		if (targetPacket.packetType == PacketType.worldChunk && source.packet.isModern()
				&& targetPacket.isModern() && hasField(targetPacket, "blockEntityCount")
				&& hasField(source.packet, "blockEntityXZ") != hasField(targetPacket, "blockEntityXZ")) {
			overrides.put("blockEntityCount", Integer.valueOf(0));
		}

		// Standalone light updates and embedded 1.18+ chunk lighting use the same three mask
		// encodings: VarInt/VarLong bitmask (1.15/1.16), long[] BitSet (1.17..26.2), and byte[]
		// BitSet (26.3+). 1.17 also changed update arrays from conditional sky0..17 fields to
		// VarInt-prefixed lists. Translate the packet field representation structurally.
		if (targetPacket.isModern() && source.packet.isModern()
				&& (targetPacket.packetType == PacketType.worldChunk
						|| targetPacket.packetType == PacketType.unknownC08834914)) {
			convertLightFields(source.packet, targetPacket, fields, overrides);
		}

		if (targetPacket.packetType == PacketType.worldChunk && targetPacket.isModern()
				&& hasField(targetPacket, "biomes")) {
			int tgtKind = biomeContainerKind(targetPacket);
			int srcKind = source.packet.isModern() ? biomeContainerKind(source.packet) : -1;
			if (srcKind != tgtKind && !overrides.containsKey("biomes")) {
				if (tgtKind == 1) overrides.put("biomes", defaultRawBiomes());
				else if (tgtKind == 2) overrides.put("biomes", defaultIntBiomes());
			}
		}

		// 18w44a+ clients read the chunk heightmaps NBT unconditionally inside WorldChunk.update
		// (null crashes with an NPE before setLoaded/light updates). Even in direct mode an
		// 18w43a source has no heightmaps field, so supply a real empty compound tag.
		if (targetPacket.packetType == PacketType.worldChunk && targetPacket.isModern()
				&& targetVer != null && targetVer.protocolNumber >= 441
				&& hasField(targetPacket, "heightmaps") && firstValue(fields, "heightmaps") == null) {
			overrides.put("heightmaps", new Nbt(Nbt.TAG_COMPOUND, "", new ArrayList<Object>()));
		}
		// 1.14.4's chunk renderer workers look up block entities through a RegionRenderCache using
		// WorldChunk.getBlockEntity(IMMEDIATE), which creates a missing block entity and mutates the
		// client's shared World.blockEntities list off-thread. With flat block-state ids carried
		// unchanged in direct mode, many positions decode as 1.14.4 blocks that own block entities;
		// if the packet did not seed them on the main thread, the render workers create thousands
		// concurrently and corrupt the world lists (NullPointerException/ConcurrentModificationException
		// in World.tickBlockEntities). Keep the block states untouched, but include a minimal
		// block-entity tag for each such position so the client creates them while handling the
		// chunk packet on the main thread.
		if (directTranslation && targetPacket.packetType == PacketType.worldChunk && targetPacket.isModern()
				&& source.packet.isModern() && sourceVer != null && targetVer != null
				&& targetVer.protocolNumber == 498 && sourceVer.protocolNumber >= 440
				&& sourceVer.protocolNumber != targetVer.protocolNumber
				&& hasField(targetPacket, "blockEntityCount") && hasField(targetPacket, "blockEntity")) {
			List<Object> existing = fields.get("blockEntity");
			if (existing == null) existing = new ArrayList<Object>();
			Object rawChunk = firstValue(fields, "data");
			Object sectionMask = firstValue(fields, "sections");
			Object chunkXValue = firstValue(fields, "chunkX");
			Object chunkZValue = firstValue(fields, "chunkZ");
			if (rawChunk instanceof byte[] && sectionMask instanceof Number
					&& chunkXValue instanceof Number && chunkZValue instanceof Number) {
				Set<Long> occupied = new HashSet<Long>();
				for (Object entry : existing) {
					if (!(entry instanceof Nbt)) continue;
					int ex = nbtInt((Nbt) entry, "x");
					int ey = nbtInt((Nbt) entry, "y");
					int ez = nbtInt((Nbt) entry, "z");
					if (ex != Integer.MIN_VALUE && ey != Integer.MIN_VALUE && ez != Integer.MIN_VALUE) {
						occupied.add(blockPosKey1144(ex, ey, ez));
					}
				}
				List<Object> seeded = synthesize1144BlockEntities((byte[]) rawChunk,
						((Number) sectionMask).intValue(), ((Number) chunkXValue).intValue(),
						((Number) chunkZValue).intValue(), occupied);
				if (seeded != null && !seeded.isEmpty()) {
					List<Object> combined = new ArrayList<Object>(existing);
					combined.addAll(seeded);
					fields.put("blockEntity", combined);
					overrides.put("blockEntityCount", Integer.valueOf(combined.size()));
				}
			}
		}

		// 1.14 Join Game replaced difficulty with a server view distance; older sources lack
		// the field, so use a sensible non-zero default instead of 0.
		if (targetPacket.packetType == PacketType.login && targetPacket.isModern()
				&& hasField(targetPacket, "viewDistance") && firstValue(fields, "viewDistance") == null) {
			overrides.put("viewDistance", Integer.valueOf(10));
		}

		// Legacy plain-text chat / disconnect reasons must become 1.8 JSON text components (or
		// 26.x NBT text components), or the modern client disconnects with a decode error.
		if (targetPacket.isModern() && !source.packet.isModern()) {
			if (targetPacket.packetType == PacketType.chatMessage && source.packet.packetType == PacketType.chatMessage
					&& hasField(targetPacket, "message")) {
				Object message = firstValue(fields, "message");
				if (message instanceof String) overrides.put("message", legacyTextToJson((String) message));
			} else if (targetPacket.packetType == PacketType.disconnect && source.packet.packetType == PacketType.disconnect
					&& hasField(targetPacket, "reason")) {
				Object reason = firstValue(fields, "reason");
				if (reason instanceof String) {
					Class<?> rt = fieldType(targetPacket, "reason");
					overrides.put("reason", rt == Nbt.class || rt == DefinedPacket.NBT.class
							? legacyTextToNbtComponent((String) reason) : legacyTextToJson((String) reason));
				}
			}
			// Legacy chatMessage -> 1.19+ systemChat (26.x carries the component as NBT).
			if (targetPacket.packetType == PacketType.systemChat && source.packet.packetType == PacketType.chatMessage
					&& hasField(targetPacket, "content")) {
				Object message = firstValue(fields, "message");
				if (message == null) message = firstValue(fields, "content");
				if (message instanceof String) {
					Class<?> ct = fieldType(targetPacket, "content");
					overrides.put("content", ct == Nbt.class || ct == DefinedPacket.NBT.class
							? legacyTextToNbtComponent((String) message) : legacyTextToJson((String) message));
				}
				if (hasField(targetPacket, "overlay")) overrides.put("overlay", Byte.valueOf((byte) 0));
			}
		}

		// Track whether a spawned modern entity is living: metadata slot shifts at 19w08a differ
		// between living entities (Entity POSE + LivingEntity sleeping position) and non-living ones.
		if (targetPacket.isModern()
				&& (targetPacket.packetType == PacketType.addPlayer || targetPacket.packetType == PacketType.addMob
						|| targetPacket.packetType == PacketType.addEntity)) {
			Object spawnId = firstValue(fields, "id");
			if (spawnId instanceof Number) {
				boolean living = targetPacket.packetType != PacketType.addEntity;
				modernEntityLiving.put(Integer.valueOf(((Number) spawnId).intValue()), Boolean.valueOf(living));
			}
		}

		// Modern SyncedData metadata can embed ItemStacks too (dropped item entities, equipment,
		// etc.). When the two versions use different item wire formats, DataSerializer id
		// layouts or metadata slot layouts (19w08a inserted POSE / sleeping position slots),
		// re-encode the metadata entries while keeping untouched serializer payloads verbatim.
		boolean remapMetadataItems = sourceVer != null && targetVer != null && sourceVer != targetVer
				&& !directTranslation && hasItemContent(sourceVer, targetVer);
		if (source.packet.isModern() && targetPacket.isModern() && hasField(targetPacket, "metadata")
				&& sourceVer != null && targetVer != null
				&& sourceVer.protocolNumber >= 107 && targetVer.protocolNumber >= 107
				&& (itemWireFormat(sourceVer.protocolNumber) != itemWireFormat(targetVer.protocolNumber)
						|| (sourceVer.protocolNumber >= 352) != (targetVer.protocolNumber >= 352)
						|| (sourceVer.protocolNumber >= 461) != (targetVer.protocolNumber >= 461)
						|| remapMetadataItems)) {
			Object rawMeta = firstValue(fields, "metadata");
			if (rawMeta instanceof byte[]) {
				Object metaId = firstValue(fields, "id");
				Boolean knownLiving = metaId instanceof Number
						? modernEntityLiving.get(Integer.valueOf(((Number) metaId).intValue())) : null;
				boolean living = knownLiving == null || knownLiving.booleanValue();
				byte[] conv = convertModernMetadata((byte[]) rawMeta, sourceVer.protocolNumber,
						targetVer.protocolNumber, !directTranslation, living, sourceVer, targetVer, remapMetadataItems);
				if (conv != null) overrides.put("metadata", conv);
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
				int rawKind = ((Number) firstValue(fields, "type")).intValue();
				entityKind = rawKind;
				// 1.11+ changed the addMob type from byte to VarInt; legacy type ids are unsigned bytes.
				int typeIdx = targetPacket.argsDesc.indexOf("type");
				if (typeIdx >= 0 && typeIdx < targetPacket.args.size()
						&& targetPacket.args.get(typeIdx) == DefinedPacket.VarInt.class) {
					overrides.put("type", Integer.valueOf(rawKind & 0xFF));
				}
				if (entId != Integer.MIN_VALUE) legacyEntityKinds.put(Integer.valueOf(entId), Integer.valueOf(entityKind));
			} else if (targetPacket.packetType == PacketType.addPlayer) {
				entityKind = -1; // player DataWatcher layout
				if (entId != Integer.MIN_VALUE) legacyEntityKinds.put(Integer.valueOf(entId), Integer.valueOf(-1));
			} else if (entId != Integer.MIN_VALUE) {
				Integer known = legacyEntityKinds.get(Integer.valueOf(entId));
				if (known != null) entityKind = known.intValue();
			}
			byte[] emptyMeta = usesModernMetadata19(targetVer) ? new byte[] { (byte) 0xFF } : new byte[] { 0x7F };
			overrides.put("metadata", rawData instanceof Object[]
					? encodeModernMetadata((Object[]) rawData, entityKind, targetVer)
					: emptyMeta);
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
				&& isModernChunkTarget(targetPacket)) {
			// Legacy full-column MapChunk X/Z are block-space origins; modern chunks use chunk indices.
			if (hasField(source.packet, "sizeX") && !hasField(targetPacket, "sizeX")) {
				Object srcX = firstValue(fields, "chunkX");
				Object srcZ = firstValue(fields, "chunkZ");
				if (srcX instanceof Number && srcZ instanceof Number) {
					overrides.put("chunkX", Integer.valueOf(Math.floorDiv(((Number) srcX).intValue(), 16)));
					overrides.put("chunkZ", Integer.valueOf(Math.floorDiv(((Number) srcZ).intValue(), 16)));
				}
			}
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
				if (converted != null && usesPalettedChunk19(targetVer)) {
					converted = convertModernChunkDataTo19(converted, lowMask, full, targetHasSkyLight,
							targetVer.protocolNumber >= 393);
				}
				if (converted != null) {
					overrides.put("full", Integer.valueOf(full ? 1 : 0));
					overrides.put("sections", Integer.valueOf(lowMask));
					overrides.put("data", converted);
					if (hasField(targetPacket, "dataLength")) {
						overrides.put("dataLength", Integer.valueOf(converted.length));
					}
					if (hasField(targetPacket, "count")) overrides.put("count", Integer.valueOf(0));
				}
			} else if (raw instanceof byte[]) {
				byte[] converted = convertLegacyFullChunkToModern((byte[]) raw, targetHasSkyLight);
				if (converted != null && usesPalettedChunk19(targetVer)) {
					converted = convertModernChunkDataTo19(converted, 0x00FF, true, targetHasSkyLight,
							targetVer.protocolNumber >= 393);
				}
				if (converted != null) {
					overrides.put("full", Integer.valueOf(1));
					overrides.put("sections", Integer.valueOf(0x00FF));
					overrides.put("data", converted);
					if (hasField(targetPacket, "dataLength")) {
						overrides.put("dataLength", Integer.valueOf(converted.length));
					}
					if (hasField(targetPacket, "count")) overrides.put("count", Integer.valueOf(0));
				}
			}
		}
		if (targetPacket.packetType == PacketType.login && targetPacket.isModern() && source.packet.isModern()) {
			Object dim = firstValue(fields, "dimension");
			if (dim instanceof Number) {
				int d = ((Number) dim).intValue();
				targetHasSkyLight = d != -1 && d != 1;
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
			overrides.put("pos", packPosition(x, y, z, targetVer));
		}
		if (targetXYZ && pos != null && (x == null || y == null || z == null)) {
			int[] xyz = unpackBlockPosition(pos, sourceVer);
			if (xyz != null) {
				overrides.put("x", Integer.valueOf(xyz[0]));
				overrides.put("y", Integer.valueOf(xyz[1]));
				overrides.put("z", Integer.valueOf(xyz[2]));
			}
		}

		// c0.0.15a renders remote players from the same eye-space Y on spawn and movement.
		boolean classic15RemotePlayer = isClassic15(sourceVer) && !"classic".equals(targetVer.networkType)
				&& Packet.CLIENTBOUND.equals(flow)
				&& (source.packet.packetType == PacketType.addPlayer
						|| source.packet.packetType == PacketType.entityTeleport);
		if (classic15RemotePlayer && y instanceof Number && !hasDoubleXYZ(targetPacket)) {
			overrides.put("y", Integer.valueOf(((Number) y).intValue() - CLASSIC_15_EYE_UNITS));
		}
		// Legacy spawn/teleport packets use fixed-point coordinates (1/32 block); 1.9+ targets
		// switched those packets to world-unit doubles. Scale when the target fields are doubles.
		if (!source.packet.isModern() && targetPacket.isModern() && hasDoubleXYZ(targetPacket)
				&& (targetPacket.packetType == PacketType.addMob || targetPacket.packetType == PacketType.addPlayer
						|| targetPacket.packetType == PacketType.addEntity
						|| targetPacket.packetType == PacketType.entityTeleport
						|| targetPacket.packetType == PacketType.addExperienceOrb
						|| targetPacket.packetType == PacketType.addGlobalEntity)) {
			if (x instanceof Number) overrides.put("x", Double.valueOf(((Number) x).doubleValue() / 32.0D));
			if (y instanceof Number) {
				double feetY;
				if (classic15RemotePlayer) {
					feetY = (((Number) y).intValue() - CLASSIC_15_EYE_UNITS) / 32.0D;
				} else if (sourceIsClassic) {
					// Classic player/entity packets carry the eye position (feet + 1.62); spawn
					// PLAYER_JOIN packets from classic servers use spawn-block-centre Y.
					feetY = classicWireFeetY(((Number) y).intValue(),
							source.packet.packetType == PacketType.addPlayer);
				} else {
					feetY = ((Number) y).doubleValue() / 32.0D;
				}
				overrides.put("y", Double.valueOf(feetY));
			}
			if (z instanceof Number) overrides.put("z", Double.valueOf(((Number) z).doubleValue() / 32.0D));
		}

		// Modern spawn packets require a UUID; legacy spawns have none. Use the player-name UUID
		// for addPlayer (filled in the metadata block below) and a deterministic UUID otherwise.
		if (!source.packet.isModern() && targetPacket.isModern()
				&& hasField(targetPacket, "uuidMost") && hasField(targetPacket, "uuidLeast")
				&& firstValue(fields, "uuidMost") == null && !overrides.containsKey("uuidMost")
				&& targetPacket.packetType != PacketType.addPlayer) {
			Object sid = firstValue(fields, "id");
			Object stype = firstValue(fields, "type");
			String seed = "NetMapp:" + targetPacket.packetType + ":" + sid + ":" + stype;
			java.util.UUID uuid = java.util.UUID.nameUUIDFromBytes(seed.getBytes(StandardCharsets.UTF_8));
			overrides.put("uuidMost", Long.valueOf(uuid.getMostSignificantBits()));
			overrides.put("uuidLeast", Long.valueOf(uuid.getLeastSignificantBits()));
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
			Object tid = firstValue(fields, "teleportId");
			if (tid instanceof Number) pendingModernTeleportId = Integer.valueOf(((Number) tid).intValue());
			Object sy = firstValue(fields, "y");
			if (sy instanceof Number) {
				double feetY = ((Number) sy).doubleValue();
				if (hasField(targetPacket, "minY")) overrides.put("minY", Double.valueOf(feetY + LEGACY_EYE_HEIGHT));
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
			Object sx = firstValue(fields, "x");
			Object sz = firstValue(fields, "z");
			if (!Double.isNaN(feet) && sx instanceof Number && sz instanceof Number) {
				legacyTeleportX = ((Number) sx).doubleValue();
				legacyTeleportFeetY = feet;
				legacyTeleportZ = ((Number) sz).doubleValue();
				Object syaw = firstValue(fields, "yaw");
				Object spitch = firstValue(fields, "pitch");
				legacyTeleportYaw = syaw instanceof Number ? ((Number) syaw).floatValue() : 0.0f;
				legacyTeleportPitch = spitch instanceof Number ? ((Number) spitch).floatValue() : 0.0f;
				legacyTeleportKnown = true;
			}
		}

		// 1.9+ clients confirm a legacy server teleport with acceptTeleport(id) only. Synthesize
		// the legacy client's PositionAndLook reply at the stored teleport target so the legacy
		// server marks the client as teleported and starts ticking pending chunks.
		if (source.packet.packetType == PacketType.acceptTeleport && !targetPacket.isModern()
				&& (targetPacket.packetType == PacketType.playerMovePosition
						|| targetPacket.packetType == PacketType.playerMovePositionAndAngles)) {
			double feet = legacyTeleportFeetY;
			if (hasField(targetPacket, "x")) overrides.put("x", Double.valueOf(legacyTeleportX));
			if (hasField(targetPacket, "minY")) overrides.put("minY", Double.valueOf(feet));
			if (hasField(targetPacket, "y")) overrides.put("y", Double.valueOf(feet + 1.62D));
			if (hasField(targetPacket, "z")) overrides.put("z", Double.valueOf(legacyTeleportZ));
			if (hasField(targetPacket, "yaw")) overrides.put("yaw", Float.valueOf(legacyTeleportYaw));
			if (hasField(targetPacket, "pitch")) overrides.put("pitch", Float.valueOf(legacyTeleportPitch));
			if (hasField(targetPacket, "onGround")) overrides.put("onGround", Byte.valueOf((byte) 0));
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
				if (id >= 0 && !directTranslation) {
					id = remapItemId(id, damage, sourceVer, targetVer);
				}
				ItemStackData stack = id < 0 ? ItemStackData.EMPTY : new ItemStackData(id, amount, damage, null);
				if (hasField(targetPacket, "item")) overrides.put("item", stack);
				if (hasField(targetPacket, "itemInHand")) overrides.put("itemInHand", stack);
			}
		}
		// Legacy target with split itemId/count/damage fields: remap the id in place when no
		// ItemStack object was present on the source side.
		if (!directTranslation && !(sourceStack instanceof ItemStackData) && hasField(targetPacket, "itemId")) {
			Object outId = overrides.containsKey("itemId") ? overrides.get("itemId") : firstValue(fields, "itemId");
			Object outDamage = overrides.containsKey("damage") ? overrides.get("damage") : firstValue(fields, "damage");
			if (outId instanceof Number && ((Number) outId).intValue() >= 0) {
				int oldId = ((Number) outId).intValue();
				int oldDamage = outDamage instanceof Number ? ((Number) outDamage).intValue() : 0;
				int newId = remapItemId(oldId, oldDamage, sourceVer, targetVer);
				if (newId != oldId) overrides.put("itemId", Integer.valueOf(newId));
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

		// Full translation: map every repeated blockState directly to the target version's block
		// state id (or packed legacy state) before any legacy/bulk representation consumes the list.
		boolean autoBlockStateRemap = false;
		if (targetPacket.packetType == PacketType.blocksUpdate && !directTranslation) {
			autoBlockStateRemap = remapBlockStatesInFields(fields, sourceVer, targetVer);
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
			} else {
				// 1.8-era blocksUpdate carries raw 4-byte (short packedPosition, short blockState) records.
				Object rawUpdates = firstValue(fields, "updates");
				if (rawUpdates instanceof byte[]) {
					byte[] up = (byte[]) rawUpdates;
					int n = up.length / 4;
					short[] blockPos = new short[n];
					byte[] ids = new byte[n];
					byte[] meta = new byte[n];
					ByteBuffer pair = ByteBuffer.wrap(up);
					for (int i = 0; i < n; i++) {
						blockPos[i] = pair.getShort();
						int state = pair.getShort() & 0xFFFF;
						ids[i] = (byte) ((state >> 4) & 0xFF);
						meta[i] = (byte) (state & 0xF);
					}
					overrides.put("positions", blockPos);
					overrides.put("blockIds", ids);
					overrides.put("metadata", meta);
					if (hasField(targetPacket, "blockChangeCount")) overrides.put("blockChangeCount", Integer.valueOf(n));
				}
			}
		}
		// Full-translation mode legacy fallback. Skip when the direct content remapper already
		// produced the target-state list, so legacy rules never compound a second mapping on it.
		if (!directTranslation && !autoBlockStateRemap && Packet.CLIENTBOUND.equals(flow) && targetVer != null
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
			// Automated content remapping (full mode) always reads the ORIGINAL source values and
			// maps them directly to the target version's Block list. Legacy BlockRemapper is only
			// used as a fallback when direct content remapping has no target block, so mappings
			// are never compounded source -> intermediate -> target.
			boolean sourceFlattened = sourceVer != null && sourceVer.protocolNumber >= 346;
			boolean autoBlockApplied = false;
			if (!directTranslation && sourceVer != null && targetVer != null) {
				if (hasField(targetPacket, "blockState")) {
					int oldState = overrides.containsKey("blockState") && overrides.get("blockState") instanceof Number
							? ((Number) overrides.get("blockState")).intValue()
							: (blockState instanceof Number ? ((Number) blockState).intValue() : 0);
					int newState = oldState;
					if (sourceFlattened && blockState instanceof Number) {
						newState = remapSourceBlockState(((Number) blockState).intValue(), sourceVer, targetVer);
						if (hasBlockContent(sourceVer, targetVer)) autoBlockApplied = true;
					} else if (!sourceFlattened && blockId instanceof Number) {
						int srcId = ((Number) blockId).intValue() & 0xFF;
						int srcMeta = metadata instanceof Number ? ((Number) metadata).intValue() & 0xF : 0;
						Block targetBlock = remapBlockByWireId(srcId, srcMeta, sourceVer, targetVer);
						if (targetBlock != null) {
							int mapped = targetBlockWireValue(targetBlock, targetVer);
							if (mapped >= 0) newState = mapped;
							autoBlockApplied = true;
						}
					}
					if (newState != oldState) overrides.put("blockState", Integer.valueOf(newState));
				} else if (hasField(targetPacket, "blockId") && (blockId != null || blockState != null)) {
					Block targetBlock = null;
					if (sourceFlattened && blockState instanceof Number) {
						targetBlock = remapBlockByWireId(((Number) blockState).intValue(), 0L, sourceVer, targetVer);
					} else if (!sourceFlattened && blockId instanceof Number) {
						int srcId = ((Number) blockId).intValue() & 0xFF;
						int srcMeta = metadata instanceof Number ? ((Number) metadata).intValue() & 0xF : 0;
						targetBlock = remapBlockByWireId(srcId, srcMeta, sourceVer, targetVer);
					}
					if (targetBlock != null) {
						overrides.put("blockId", Integer.valueOf(targetLegacyBlockId(targetBlock)));
						if (hasField(targetPacket, "metadata")) {
							overrides.put("metadata", Integer.valueOf(ContentRemapper.legacyMetadata(targetBlock)));
						}
						autoBlockApplied = true;
					}
				}
			}
			// Legacy fallback for pre-1.2.0 targets when no direct content mapping was produced.
			if (!directTranslation && !autoBlockApplied && !sourceFlattened
					&& hasField(targetPacket, "blockId") && targetVer != null) {
				Object rawBlockId = overrides.containsKey("blockId") ? overrides.get("blockId") : blockId;
				if (rawBlockId instanceof Number) {
					int id = ((Number) rawBlockId).intValue() & 0xFF;
					int mapped = BlockRemapper.remapId(id, targetVer);
					if (mapped != id) overrides.put("blockId", mapped);
				}
			}
		}
	}

	// 1.14.4 Block.STATE_REGISTRY state ids whose block implements EntityBlock (block entity provider).
	// Generated from the 1.14.4 client registry (11271 states, 1351 block-entity states). Direct
	// mode leaves state ids untouched, so target 1.14.4 chunks can decode to these states even when
	// the source version meant a different block.
	private static final int[] BLOCK_ENTITY_STATE_RANGES_1144 = new int[] {
			233, 244, 1048, 1303, 1399, 1410, 1951, 1951, 2032, 2055, 3371, 3570,
			3733, 3780, 3962, 3963, 5116, 5124, 5129, 5129, 5235, 5242, 5628, 5640,
			5954, 6073, 6086, 6109, 6142, 6189, 6192, 6201, 6299, 6310, 7361, 7680,
			8688, 8712, 8736, 8837, 9113, 9114, 11135, 11162, 11177, 11192,
			11198, 11213, 11216, 11247, 11252, 11261
	};
	private static final long[] BLOCK_ENTITY_STATES_1144 = buildStateBits(BLOCK_ENTITY_STATE_RANGES_1144);

	private static long[] buildStateBits(int[] ranges) {
		int max = ranges[ranges.length - 1] + 1;
		long[] bits = new long[(max + 63) >>> 6];
		for (int i = 0; i + 1 < ranges.length; i += 2) {
			for (int id = ranges[i]; id <= ranges[i + 1]; id++) {
				bits[id >>> 6] |= 1L << (id & 63);
			}
		}
		return bits;
	}

	private static boolean is1144BlockEntityState(int stateId) {
		return stateId >= 0 && (stateId >>> 6) < BLOCK_ENTITY_STATES_1144.length
				&& (BLOCK_ENTITY_STATES_1144[stateId >>> 6] & (1L << (stateId & 63))) != 0L;
	}

	private static long blockPosKey1144(int x, int y, int z) {
		return ((long) (x + 30000000) << 38) | ((long) (y & 0xFFF) << 26) | (long) (z + 30000000);
	}

	private static int nbtInt(Nbt compound, String name) {
		if (compound == null || !(compound.value instanceof List)) return Integer.MIN_VALUE;
		for (Object child : (List<?>) compound.value) {
			if (!(child instanceof Nbt)) continue;
			Nbt tag = (Nbt) child;
			if (name.equals(tag.name) && tag.value instanceof Number) {
				return ((Number) tag.value).intValue();
			}
		}
		return Integer.MIN_VALUE;
	}

	private static int readVarIntFrom(ByteBuffer buf) {
		int value = 0;
		for (int shift = 0; shift < 35; shift += 7) {
			if (!buf.hasRemaining()) return Integer.MIN_VALUE;
			int b = buf.get() & 0xFF;
			value |= (b & 0x7F) << shift;
			if ((b & 0x80) == 0) return value;
		}
		return Integer.MIN_VALUE;
	}

	/**
	 * Decodes the 1.14+ (18w43a+) chunk section palettes and returns minimal NBT compounds for
	 * positions whose target 1.14.4 block state owns a block entity. The chunk block-state bytes
	 * are not changed; these entries only make the client create those block entities on the main
	 * thread instead of having chunk render workers create them concurrently.
	 */
	private static List<Object> synthesize1144BlockEntities(byte[] data, int sectionMask, int chunkX,
			int chunkZ, Set<Long> occupied) {
		if (data == null || data.length == 0) return null;
		ByteBuffer buf = ByteBuffer.wrap(data);
		List<Object> out = new ArrayList<Object>();
		int worldBaseX = chunkX << 4;
		int worldBaseZ = chunkZ << 4;
		try {
			for (int section = 0; section < 16; section++) {
				if ((sectionMask & (1 << section)) == 0) continue;
				if (buf.remaining() < 3) return null;
				buf.getShort(); // non-air block count
				int rawBits = buf.get() & 0xFF;
				int bits;
				boolean direct;
				if (rawBits <= 4) {
					bits = 4;
					direct = false;
				} else if (rawBits <= 8) {
					bits = rawBits;
					direct = false;
				} else {
					// 1.14.4 Block.STATE_REGISTRY has 11271 entries -> ceil(log2) = 14 bits.
					bits = 14;
					direct = true;
				}
				int[] palette = null;
				boolean[] paletteHasBlockEntity = null;
				if (!direct) {
					int paletteSize = readVarIntFrom(buf);
					if (paletteSize < 0 || paletteSize > 4096) return null;
					palette = new int[paletteSize];
					paletteHasBlockEntity = new boolean[paletteSize];
					for (int i = 0; i < paletteSize; i++) {
						int state = readVarIntFrom(buf);
						if (state == Integer.MIN_VALUE) return null;
						palette[i] = state;
						paletteHasBlockEntity[i] = is1144BlockEntityState(state);
					}
				}
				int longCount = readVarIntFrom(buf);
				if (longCount < 0 || longCount > 4096 || buf.remaining() < longCount * 8) return null;
				long[] storage = new long[longCount];
				for (int i = 0; i < longCount; i++) storage[i] = buf.getLong();
				int expectedLongs = (4096 * bits + 63) >>> 6;
				if (longCount != expectedLongs) return null;
				long mask = (1L << bits) - 1L;
				for (int index = 0; index < 4096; index++) {
					int bitIndex = index * bits;
					int longIndex = bitIndex >>> 6;
					int offset = bitIndex & 63;
					long value = storage[longIndex] >>> offset;
					if (offset + bits > 64 && longIndex + 1 < storage.length) {
						value |= storage[longIndex + 1] << (64 - offset);
					}
					int paletteIndex = (int) (value & mask);
					if (direct) {
						if (!is1144BlockEntityState(paletteIndex)) continue;
					} else {
						if (paletteIndex >= palette.length || !paletteHasBlockEntity[paletteIndex]) continue;
					}
					int x = index & 15;
					int y = (index >>> 8) & 15;
					int z = (index >>> 4) & 15;
					int worldX = worldBaseX + x;
					int worldY = (section << 4) + y;
					int worldZ = worldBaseZ + z;
					long key = blockPosKey1144(worldX, worldY, worldZ);
					if (occupied.contains(key)) continue;
					occupied.add(key);
					List<Object> children = new ArrayList<Object>(3);
					children.add(new Nbt(Nbt.TAG_INT, "x", Integer.valueOf(worldX)));
					children.add(new Nbt(Nbt.TAG_INT, "y", Integer.valueOf(worldY)));
					children.add(new Nbt(Nbt.TAG_INT, "z", Integer.valueOf(worldZ)));
					out.add(new Nbt(Nbt.TAG_COMPOUND, "", children));
				}
			}
		} catch (RuntimeException e) {
			return null;
		}
		return out;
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

	private static long packPosition(Object x, Object y, Object z, Versions ver) {
		long px = asLong(x) & 0x3FFFFFFL;
		long py = asLong(y) & 0xFFFL;
		long pz = asLong(z) & 0x3FFFFFFL;
		if (usesNewBlockPosPacking(ver)) return (px << 38) | (pz << 12) | py;
		return (px << 38) | (py << 26) | pz;
	}

	private static long asLong(Object value) {
		return value instanceof Number ? ((Number) value).longValue() : 0L;
	}

	/** True when the target packet declares a canonical field with this name (flat or structured). */
	private static byte[] nbtRawBytes(Nbt nbt) {
		if (nbt == null) return new byte[] { Nbt.TAG_END };
		String name = nbt.name == null ? "" : nbt.name;
		int nameBytes = name.getBytes(StandardCharsets.UTF_8).length;
		int size = 1 + 2 + nameBytes + Nbt.payloadSize(nbt.type, nbt.value, nbt);
		ByteBuffer buf = ByteBuffer.allocate(size);
		Nbt.writeNamed(buf, nbt);
		byte[] out = new byte[buf.position()];
		buf.flip();
		buf.get(out);
		return out;
	}

	private static Class<?> fieldType(Packet packet, String name) {
		if (packet == null || name == null) return null;
		if (packet.layout != null) {
			Class<?> t = layoutFieldType(packet.layout.getItems(), name);
			if (t != null) return t;
		}
		if (packet.argsDesc != null) {
			int idx = packet.argsDesc.indexOf(name);
			if (idx >= 0 && idx < packet.args.size()) return packet.args.get(idx);
		}
		return null;
	}

	private static Class<?> layoutFieldType(List<PacketLayout.Item> items, String name) {
		for (PacketLayout.Item item : items) {
			if (item instanceof PacketLayout.Field) {
				PacketLayout.Field f = (PacketLayout.Field) item;
				if (name.equals(f.name)) return f.type;
			} else if (item instanceof PacketLayout.Repeat) {
				Class<?> t = layoutFieldType(((PacketLayout.Repeat) item).body, name);
				if (t != null) return t;
			} else if (item instanceof PacketLayout.Cond) {
				PacketLayout.Cond c = (PacketLayout.Cond) item;
				Class<?> t = layoutFieldType(c.thenItems, name);
				if (t == null) t = layoutFieldType(c.elseItems, name);
				if (t != null) return t;
			} else if (item instanceof PacketLayout.Switch) {
				for (PacketLayout.Case c : ((PacketLayout.Switch) item).cases) {
					Class<?> t = layoutFieldType(c.body, name);
					if (t != null) return t;
				}
			}
		}
		return null;
	}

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
		if (type == DefinedPacket.LpVec3.class) return new byte[] { 0 };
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
		if (type == DefinedPacket.LpVec3.class) {
			if (raw instanceof byte[] && ((byte[]) raw).length > 0) return raw;
			if (raw instanceof byte[] || raw instanceof Number) return raw;
			return new byte[] { 0 };
		}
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
