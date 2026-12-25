package io.github.SprainedSpark89.netmapp.version.base;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Detects the protocol version of a new connection from the first packet(s) in the receive buffer,
 * without hardcoding specific version classes. Works for:
 *
 * <ul>
 * <li>1.7+ clients: the VarInt-framed handshake packet (protocol version in the handshake),</li>
 * <li>classic clients: fixed-width login packet (protocol byte, or the protocol-less c0.0.15a
 * login),</li>
 * <li>alpha / beta / legacy release clients: login packet whose first field is the protocol
 * number.</li>
 * </ul>
 *
 * <p>Several versions can share the same protocol number (and even the same login packet) while
 * having different packet tables, e.g. alpha protocol 10 spans a1.0.5 through a1.0.10 and beta
 * protocol 8 spans b1.1_02 and b1.2. Since the login cannot tell those apart, detection picks the
 * newest version compatible with the observed login packet, unless a version override is configured
 * ({@code protocol.version.<networkType>.<protocol>=<version>}, see
 * {@link #detect(ByteBuffer, Set, Map)}).
 *
 * <p>Detection never consumes bytes from the buffer; callers advance it once the version is known.
 */
public final class VersionDetector {

	private VersionDetector() {
	}

	/** Result of detecting a connection's version. */
	public static final class Detection {
		public final Versions version;
		public final boolean modern;
		/** Initial state for {@link PacketSession}: HANDSHAKE for modern, {@link Packet#UNKNOWN} for legacy. */
		public final String state;

		public Detection(Versions version, boolean modern, String state) {
			this.version = version;
			this.modern = modern;
			this.state = state;
		}
	}

	/** A legacy pre-version handshake packet (id 2, username string) that can be answered before version detection. */
	public static final class LegacyHandshake {
		public final Versions version;
		public final Packet packet;
		/** Number of bytes this packet occupies in the buffer. */
		public final int length;
		/** Username carried by the handshake (before any ';' in pre-1.3 "user;host:port" keys). */
		public final String username;

		public LegacyHandshake(Versions version, Packet packet, int length, String username) {
			this.version = version;
			this.packet = packet;
			this.length = length;
			this.username = username;
		}
	}

	/**
	 * True when {@code networkType} is allowed by the configured type set. Empty/null allows
	 * everything; {@code *} or {@code all} allows everything; a trailing {@code *} acts as a prefix
	 * wildcard (e.g. {@code beta*} matches beta prerelease/preview/test build).
	 */
	public static boolean allows(Set<String> allowedNetworkTypes, String networkType) {
		if (allowedNetworkTypes == null || allowedNetworkTypes.isEmpty()) return true;
		if (networkType == null) return false;
		for (String raw : allowedNetworkTypes) {
			if (raw == null) continue;
			String pattern = raw.trim();
			if (pattern.isEmpty()) continue;
			if (pattern.equals("*") || pattern.equalsIgnoreCase("all")) return true;
			if (pattern.endsWith("*")) {
				if (networkType.startsWith(pattern.substring(0, pattern.length() - 1))) return true;
			} else if (pattern.equalsIgnoreCase(networkType)) {
				return true;
			}
		}
		return false;
	}

	/** Normalizes a network type for version-override keys (lower case, spaces/underscores to '-'). */
	public static String normalizeNetworkType(String networkType) {
		if (networkType == null) return "*";
		return networkType.trim().toLowerCase(Locale.ROOT).replace(' ', '-').replace('_', '-');
	}

	/** Standard override map key: {@code networkType:protocolNumber} (both lower-case network type). */
	public static String overrideKey(String networkType, int protocol) {
		return normalizeNetworkType(networkType) + ":" + protocol;
	}

	/** Finds a configured version override for a network type + protocol (exact key, then {@code *}). */
	public static String findOverride(Map<String, String> versionOverrides, String networkType, int protocol) {
		if (versionOverrides == null || versionOverrides.isEmpty()) return null;
		String value = versionOverrides.get(overrideKey(networkType, protocol));
		if (value == null) value = versionOverrides.get("*:" + protocol);
		return value == null || value.trim().isEmpty() ? null : value.trim();
	}

	/**
	 * Tries to detect the version from the buffered first bytes.
	 *
	 * @return the detected version, or {@code null} if more bytes are needed / the data is not a
	 *         recognised login or handshake yet
	 * @throws IllegalArgumentException when a 1.7+ handshake carries a protocol number with no
	 *         supported version, a restricted listener does not allow the version's network type,
	 *         or a configured version override does not match the incoming login/handshake
	 */
	public static Detection detect(ByteBuffer buf, Set<String> allowedNetworkTypes) {
		return detect(buf, allowedNetworkTypes, null);
	}

	/**
	 * Same as {@link #detect(ByteBuffer, Set)} with configured version overrides. Overrides are
	 * keyed by {@link #overrideKey(String, int)} ({@code "alpha:10"}); {@code "*:<protocol>"} is
	 * used as a global fallback.
	 */
	public static Detection detect(ByteBuffer buf, Set<String> allowedNetworkTypes, Map<String, String> versionOverrides) {
		Detection modern = detectModernHandshake(buf, allowedNetworkTypes, versionOverrides);
		if (modern != null) return modern;
		// 1.5.x-1.6.x clients (protocols 60-78) open with an unframed handshake packet (id 2)
		// carrying [byte protocolVersion, String username, String host, int port]. Recognise it
		// before the pre-1.5 username-only handshake fallback so those clients take the encrypted
		// legacy login path instead of being answered with a one-string handshake reply.
		Detection versionedHandshake = detectVersionedLegacyHandshake(buf, allowedNetworkTypes, versionOverrides);
		if (versionedHandshake != null) return versionedHandshake;
		return detectLegacyLogin(buf, allowedNetworkTypes, versionOverrides);
	}

	/**
	 * Recognises the pre-1.7 versioned client handshake (id 2, byte protocol version + username +
	 * host + port) used by 1.5.x/1.6.x clients. Leaves the buffer untouched.
	 */
	public static Detection detectVersionedLegacyHandshake(ByteBuffer buf, Set<String> allowedNetworkTypes,
			Map<String, String> versionOverrides) {
		if (buf == null || buf.remaining() < 2) return null;
		if ((buf.get(buf.position()) & 0xFF) != 2) return null;
		for (Versions v : Utils.versionList) {
			if (PacketCodec.isModernVersion(v) || !allows(allowedNetworkTypes, v.networkType)) continue;
			Packet handshake = v.getPacket(PacketType.handshake);
			if (handshake == null || handshake.isModern() || handshake.args == null || handshake.args.size() < 4) continue;
			// The version byte is signed on the wire; 1.3+ protocols fit in 0-127.
			if (v.protocolNumber < 0 || v.protocolNumber > 127) continue;
			ByteBuffer dup = buf.duplicate();
			ParsedPacket parsed;
			try {
				parsed = PacketCodec.read(handshake, dup);
			} catch (RuntimeException e) {
				continue;
			}
			if (parsed == null || dup.hasRemaining() || parsed.values.isEmpty()) continue;
			Object first = parsed.values.get(0);
			if (!(first instanceof Number)) continue;
			int protocol = ((Number) first).byteValue() & 0xFF;
			if (protocol != v.protocolNumber) continue;
			String overrideName = findOverride(versionOverrides, v.networkType, protocol);
			if (overrideName != null && !matchesVersion(v, overrideName)) continue;
			return new Detection(v, false, Packet.UNKNOWN);
		}
		return null;
	}

	/**
	 * Tries to detect a modern (1.7+) handshake frame. Leaves the buffer untouched.
	 */
	public static Detection detectModernHandshake(ByteBuffer buf, Set<String> allowedNetworkTypes) {
		return detectModernHandshake(buf, allowedNetworkTypes, null);
	}

	public static Detection detectModernHandshake(ByteBuffer buf, Set<String> allowedNetworkTypes, Map<String, String> versionOverrides) {
		if (buf == null || buf.remaining() < 2) return null;
		ByteBuffer dup = buf.duplicate();
		int frameLength;
		try {
			frameLength = Utils.readVarInt(dup);
		} catch (BufferUnderflowException e) {
			return null;
		}
		// Smallest valid handshake: id(1) + protocol(1) + address len(1) + port(2) + next state(1)
		if (frameLength < 6 || frameLength > PacketCodec.MAX_PACKET_SIZE) return null;
		if (dup.remaining() < frameLength) return null;
		ByteBuffer frame = dup.slice();
		frame.limit(frameLength);
		try {
			int packetId = Utils.readVarInt(frame);
			if (packetId != 0) return null; // handshake is always id 0 in 1.7+
			int protocol = Utils.readVarInt(frame);
			int addressLength = Utils.readVarInt(frame);
			if (addressLength < 0 || frame.remaining() < addressLength + 3) return null;
			frame.position(frame.position() + addressLength);
			frame.getShort(); // server port (unsigned short)
			int nextState = Utils.readVarInt(frame);
			if (nextState != 1 && nextState != 2) return null; // 1 = status, 2 = login

			String overrideName = findOverride(versionOverrides, "modern", protocol);
			Versions version = null;
			Versions snapshotCandidate = null;
			for (Versions v : Utils.versionList) {
				if (!PacketCodec.isModernVersion(v) || v.protocolNumber != protocol) continue;
				if (overrideName != null) {
					if (!matchesVersion(v, overrideName)) continue;
					if (!allows(allowedNetworkTypes, v.networkType)) {
						throw new IllegalArgumentException("Configured version " + v.version + " (" + v.networkType + ") is not allowed on this listener");
					}
					version = v;
					break;
				}
				if (!allows(allowedNetworkTypes, v.networkType)) continue;
				// Same protocol can be shared by a release and an early snapshot (e.g. 1.7.10 and
				// 14w02a both protocol 5). Prefer the release; snapshots stay reachable through
				// protocol.version.modern.<protocol>=<snapshot>.
				if (isSnapshotLabel(v.version)) snapshotCandidate = v;
				else version = v;
			}
			if (overrideName == null && version == null) version = snapshotCandidate;
			if (version == null) {
				if (overrideName != null) {
					throw new IllegalArgumentException("Configured version '" + overrideName + "' does not match modern protocol " + protocol);
				}
				throw new IllegalArgumentException("Unsupported modern protocol version " + protocol);
			}
			Packet handshake = version.getPacket("HANDSHAKE", Packet.SERVERBOUND, packetId);
			if (handshake == null || handshake.packetType != PacketType.handshake) return null;
			return new Detection(version, true, PacketSession.HANDSHAKE);
		} catch (BufferUnderflowException e) {
			return null;
		}
	}

	/**
	 * Tries to detect a legacy/classic login packet (id 0 or 1) by parsing the buffer with each
	 * version's login packet schema and matching the protocol number against the version list.
	 */
	public static Detection detectLegacyLogin(ByteBuffer buf, Set<String> allowedNetworkTypes) {
		return detectLegacyLogin(buf, allowedNetworkTypes, null);
	}

	public static Detection detectLegacyLogin(ByteBuffer buf, Set<String> allowedNetworkTypes, Map<String, String> versionOverrides) {
		if (buf == null || buf.remaining() < 2) return null;

		// First pass: logins that carry an explicit protocol number. The login packet is the first
		// packet of a connection and the client waits for a reply, so a schema only matches when it
		// consumes the whole buffered packet. Several versions may share the same protocol number
		// and login packet while differing in packet tables, so pick the newest compatible version
		// (or the configured override).
		for (Versions v : Utils.versionList) {
			if (PacketCodec.isModernVersion(v) || !allows(allowedNetworkTypes, v.networkType)) continue;
			Packet login = v.getPacket(PacketType.login);
			if (login == null || login.isModern()) continue;
			if (!hasProtocolField(login)) continue;
			ByteBuffer dup = buf.duplicate();
			ParsedPacket parsed = PacketCodec.read(login, dup);
			if (parsed == null || parsed.values.isEmpty()) continue;
			// Classic clients pipeline movement packets right after login, so trailing bytes
			// are allowed for classic logins. Other legacy clients wait for the login reply,
			// so their first packet must consume the whole buffer (disambiguates shared schemas).
			boolean classic = "classic".equals(v.networkType);
			if (dup.hasRemaining() && !classic) continue;
			Object first = parsed.values.get(0);
			if (!(first instanceof Number)) continue;
			int protocol = ((Number) first).intValue();
			// Classic protocol bytes are stored signed but are small positive numbers.
			if (login.args.get(0) == Byte.TYPE) protocol = ((Number) first).byteValue() & 0xFF;

			String overrideName = findOverride(versionOverrides, v.networkType, protocol);
			Versions target = null;
			for (Versions candidate : Utils.versionList) {
				if (PacketCodec.isModernVersion(candidate)) continue;
				if (!allows(allowedNetworkTypes, candidate.networkType)) continue;
				if (!v.networkType.equals(candidate.networkType)) continue;
				if (candidate.protocolNumber != protocol) continue;
				Packet candidateLogin = candidate.getPacket(PacketType.login);
				if (candidateLogin == null || candidateLogin.isModern()) continue;
				boolean allowTrailing = "classic".equals(candidate.networkType);
				if (overrideName != null) {
					if (!matchesVersion(candidate, overrideName)) continue;
					if (parsesLogin(candidateLogin, buf, allowTrailing)) {
						target = candidate;
						break;
					}
				} else if (parsesLogin(candidateLogin, buf, allowTrailing)) {
					target = candidate; // keep scanning: last match is the newest compatible version
				}
			}
			if (overrideName != null) {
				if (target == null) {
					throw new IllegalArgumentException("Configured version '" + overrideName + "' for " + v.networkType + " protocol " + protocol + " does not match the login packet");
				}
				return new Detection(target, false, Packet.UNKNOWN);
			}
			if (target != null) {
				return new Detection(target, false, Packet.UNKNOWN);
			}
		}

		// Second pass: protocol-less logins (c0.0.15a). Avoid mistaking a partial protocol-bearing
		// classic/alpha login for it: the byte after the packet id would be a known classic protocol
		// or a NUL protocol byte; a protocol-less classic username starts printable.
		for (Versions v : Utils.versionList) {
			if (PacketCodec.isModernVersion(v) || !allows(allowedNetworkTypes, v.networkType)) continue;
			Packet login = v.getPacket(PacketType.login);
			if (login == null || login.isModern() || hasProtocolField(login)) continue;
			if (looksLikeProtocolByte(buf, v, allowedNetworkTypes)) continue;
			if ((buf.get(buf.position() + 1) & 0xFF) < 0x20) continue;
			ByteBuffer dup = buf.duplicate();
			ParsedPacket parsed = PacketCodec.read(login, dup);
			if (parsed != null && (!dup.hasRemaining() || "classic".equals(v.networkType))) {
				return new Detection(v, false, Packet.UNKNOWN);
			}
		}
		return null;
	}

	/**
	 * Tries to parse a legacy pre-version handshake packet (type {@code handshake}, id 2, username
	 * string). Leaves the buffer untouched.
	 */
	public static LegacyHandshake detectLegacyHandshake(ByteBuffer buf, Set<String> allowedNetworkTypes) {
		if (buf == null || buf.remaining() < 1) return null;
		LegacyHandshake best = null;
		int bestLength = -1;
		for (Packet hand : Utils.getHandshakePackets(Utils.getTCPVersions())) {
			if (hand.isModern()) continue;
			Versions owner = hand.ownerVersion != null ? hand.ownerVersion : Utils.getVersionFromPacket(hand);
			if (owner != null && !allows(allowedNetworkTypes, owner.networkType)) continue;
			ByteBuffer dup = buf.duplicate();
			ParsedPacket parsed = PacketCodec.read(hand, dup);
			if (parsed == null) continue;
			int consumed = buf.remaining() - dup.remaining();
			String username = legacyHandshakeUsername(hand, parsed);
			// The handshake is sent alone (clients wait for the response), so the right schema is
			// the one that consumes the whole buffer. This also disambiguates pre-1.5 UTF-8
			// handshakes from Beta 1.5+ UTF-16BE handshakes without knowing the client version yet.
			if (!dup.hasRemaining()) return new LegacyHandshake(owner, hand, consumed, username);
			if (consumed > bestLength) {
				bestLength = consumed;
				best = new LegacyHandshake(owner, hand, consumed, username);
			}
		}
		return best;
	}

	private static String legacyHandshakeUsername(Packet hand, ParsedPacket parsed) {
		int index = -1;
		if (hand.argsDesc != null) {
			for (int i = 0; i < hand.argsDesc.size(); i++) {
				String name = hand.argsDesc.get(i);
				if (name != null && name.toLowerCase(java.util.Locale.ROOT).contains("user")) {
					index = i;
					break;
				}
			}
		}
		if (index < 0) index = 0;
		if (index >= parsed.values.size()) return null;
		Object value = parsed.values.get(index);
		if (!(value instanceof String)) return null;
		String name = (String) value;
		// Pre-1.3 handshakes carry "username;address:port" in the single key string.
		int separator = name.indexOf(';');
		return separator >= 0 ? name.substring(0, separator) : name;
	}

	/** True for snapshot labels like 14w02a / 13w41b (tie-breaker for protocols shared with a release). */
	private static boolean isSnapshotLabel(String name) {
		return name != null && name.matches("\\d{2}w\\d{2}[a-z]");
	}

	private static boolean matchesVersion(Versions version, String name) {
		return version.version.equalsIgnoreCase(name) || version.matches(name);
	}

	private static boolean parsesLogin(Packet login, ByteBuffer buf, boolean allowTrailing) {
		ByteBuffer dup = buf.duplicate();
		ParsedPacket parsed = PacketCodec.read(login, dup);
		return parsed != null && (allowTrailing || !dup.hasRemaining());
	}

	private static boolean hasProtocolField(Packet login) {
		if (login.args == null || login.args.isEmpty()) return false;
		Class<?> first = login.args.get(0);
		return first == Integer.TYPE || first == Short.TYPE || first == Byte.TYPE;
	}

	private static boolean looksLikeProtocolByte(ByteBuffer buf, Versions owner, Set<String> allowedNetworkTypes) {
		if (buf.remaining() < 2) return false;
		int b = buf.get(buf.position() + 1) & 0xFF;
		for (Versions v : Utils.versionList) {
			if (PacketCodec.isModernVersion(v) || !allows(allowedNetworkTypes, v.networkType)) continue;
			if (!owner.networkType.equals(v.networkType)) continue;
			Packet login = v.getPacket(PacketType.login);
			if (login == null || !hasProtocolField(login)) continue;
			if (v.protocolNumber == b) return true;
		}
		return false;
	}
}
