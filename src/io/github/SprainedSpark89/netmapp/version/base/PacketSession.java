package io.github.SprainedSpark89.netmapp.version.base;

import java.nio.ByteBuffer;
import java.util.List;

/**
 * Stateful packet handling for one direction of a connection: remembers the protocol version,
 * current protocol state (HANDSHAKE / STATUS / LOGIN / PLAY) and 1.7+ compression threshold, reads
 * complete packets from a buffer, dispatches them to a {@link PacketListener} and frames outgoing
 * packets. It performs no socket I/O itself, so the same session works for a server, a client or a
 * proxy leg.
 *
 * <p>State transitions handled automatically for modern versions:
 * <ul>
 * <li>reading or writing {@code handshake} moves HANDSHAKE to STATUS (next state 1) or LOGIN (2),</li>
 * <li>reading or writing {@code compressionThreshold} updates {@link #compressionThreshold} (the
 * packet itself is always encoded with the previous setting, so the first one goes out
 * uncompressed),</li>
 * <li>reading or writing {@code loginSuccess} moves LOGIN to PLAY (or to CONFIGURATION for
 * 1.20.2+ / protocol 764+, where {@code finishConfiguration} then moves CONFIGURATION to PLAY
 * and {@code startConfiguration}/{@code configurationAcknowledged} moves PLAY back to CONFIGURATION).</li>
 * </ul>
 */
public class PacketSession {
	public static final String HANDSHAKE = "HANDSHAKE";
	public static final String STATUS = "STATUS";
	public static final String LOGIN = "LOGIN";
	public static final String CONFIGURATION = "CONFIGURATION";
	public static final String PLAY = "PLAY";

	public Versions version;
	/** Current protocol state; legacy versions use {@link Packet#UNKNOWN}. */
	public volatile String state;
	/** Active 1.7+ compression threshold, or {@code -1} when compression is disabled. */
	public volatile int compressionThreshold = -1;
	/**
	 * 26.4+ splits login into loginFinished (carrying connection option flags) and the client's
	 * acknowledgement; the server only enables compression when it processes that
	 * acknowledgement. The threshold from setup_compression is held here until then.
	 */
	private volatile boolean compressionPending;
	private volatile int pendingCompressionThreshold = -1;
	/**
	 * True after loginSuccess was exchanged for 1.20.2+ and before the client's serverbound
	 * loginAcknowledged arrives. The acknowledgement is still encoded with the LOGIN table even
	 * though the session already moved to CONFIGURATION.
	 */
	private volatile boolean awaitingLoginAck;
	/**
	 * True after we sent clientbound finishConfiguration and before the remote client's
	 * serverbound finishConfiguration arrives. The client's remaining CONFIGURATION packets
	 * (brand, client settings, ...) must still be decoded with the CONFIGURATION table even
	 * though the server-side session already moved to PLAY.
	 */
	private volatile boolean awaitingClientFinishAck;
	public PacketListener listener;

	public PacketSession(Versions version, PacketListener listener) {
		this.version = version;
		this.listener = listener;
		this.state = PacketCodec.isModernVersion(version) ? HANDSHAKE : Packet.UNKNOWN;
	}

	/** Reads and transitions one packet; returns null when the buffer only holds a partial packet. */
	public ParsedPacket read(ByteBuffer in, String flow) {
		String readState = state;
		boolean serverbound = Packet.SERVERBOUND.equals(flow);
		if (serverbound && version != null && version.protocolNumber >= 764) {
			if (awaitingLoginAck) {
				// The first serverbound packet after loginSuccess is loginAcknowledged in LOGIN,
				// even if we already queued configuration data + finishConfiguration behind it.
				readState = LOGIN;
			} else if (awaitingClientFinishAck) {
				// Keep decoding the client's trailing configuration packets with CONFIGURATION
				// until its finishConfiguration acknowledgement arrives.
				readState = CONFIGURATION;
			}
		}
		ParsedPacket parsed = PacketCodec.read(version, readState, flow, compressionThreshold, in);
		if (parsed != null && parsed.packet != null) {
			PacketType type = parsed.packet.packetType;
			if (serverbound && type == PacketType.loginAcknowledged) {
				awaitingLoginAck = false;
			}
			if (serverbound && type == PacketType.finishConfiguration && awaitingClientFinishAck
					&& CONFIGURATION.equals(parsed.packet.state)) {
				awaitingClientFinishAck = false;
				state = PLAY;
			}
			afterRead(parsed);
		}
		return parsed;
	}

	/**
	 * Reads every complete packet currently in {@code in}, advances the buffer past them and calls
	 * the listener for each. Stops on a partial packet (leaving it in the buffer).
	 *
	 * @return number of packets handled
	 */
	public int handle(ByteBuffer in, String flow) {
		int count = 0;
		while (in.hasRemaining()) {
			ParsedPacket parsed = read(in, flow);
			if (parsed == null) break;
			count++;
			if (listener != null) listener.onPacket(this, parsed);
		}
		return count;
	}

	/** Frames a packet for this version/compression and applies outgoing state transitions. */
	public byte[] encode(Packet packet, List<?> values) {
		byte[] frame = PacketCodec.frame(packet, values, compressionThreshold);
		afterWrite(packet, values);
		return frame;
	}

	/** Re-encodes a parsed packet (its own packet + values). */
	public byte[] encode(ParsedPacket parsed) {
		return encode(parsed.packet, parsed.values);
	}

	protected void afterRead(ParsedPacket parsed) {
		if (parsed.packet == null || !parsed.packet.isModern()) return;
		PacketType type = parsed.packet.packetType;
		List<Object> values = parsed.values;
		if (type == PacketType.handshake && HANDSHAKE.equals(state) && Packet.SERVERBOUND.equals(parsed.packet.flow)) {
			applyHandshakeState(values);
		} else if (type == PacketType.compressionThreshold && !values.isEmpty()) {
			applyCompressionThreshold(values.get(0));
		} else if (type == PacketType.loginSuccess && LOGIN.equals(state)) {
			// 1.20.2+ (protocol 764) inserts the CONFIGURATION phase between LOGIN and PLAY.
			boolean modernConfig = version != null && version.protocolNumber >= 764;
			state = modernConfig ? CONFIGURATION : PLAY;
			if (modernConfig && Packet.CLIENTBOUND.equals(parsed.packet.flow)) awaitingLoginAck = true;
		} else if (type == PacketType.loginAcknowledged) {
			awaitingLoginAck = false;
			if (Packet.SERVERBOUND.equals(parsed.packet.flow)) enablePendingCompression();
		} else if (type == PacketType.finishConfiguration && CONFIGURATION.equals(state)) {
			awaitingClientFinishAck = false;
			state = PLAY;
		} else if ((type == PacketType.startConfiguration || type == PacketType.configurationAcknowledged)
				&& PLAY.equals(state)) {
			state = CONFIGURATION;
		}
	}

	protected void afterWrite(Packet packet, List<?> values) {
		if (packet == null || !packet.isModern()) return;
		PacketType type = packet.packetType;
		if (type == PacketType.handshake && HANDSHAKE.equals(state) && Packet.SERVERBOUND.equals(packet.flow)) {
			applyHandshakeState(values);
		} else if (type == PacketType.compressionThreshold && values != null && !values.isEmpty()) {
			applyCompressionThreshold(values.get(0));
		} else if (type == PacketType.loginSuccess && LOGIN.equals(state)) {
			boolean modernConfig = version != null && version.protocolNumber >= 764;
			state = modernConfig ? CONFIGURATION : PLAY;
			if (modernConfig && Packet.CLIENTBOUND.equals(packet.flow)) awaitingLoginAck = true;
		} else if (type == PacketType.loginAcknowledged) {
			awaitingLoginAck = false;
			if (Packet.SERVERBOUND.equals(packet.flow)) enablePendingCompression();
		} else if (type == PacketType.finishConfiguration && CONFIGURATION.equals(state)) {
			boolean toClient = Packet.CLIENTBOUND.equals(packet.flow);
			state = PLAY;
			if (toClient && version != null && version.protocolNumber >= 764) awaitingClientFinishAck = true;
		} else if ((type == PacketType.startConfiguration || type == PacketType.configurationAcknowledged)
				&& PLAY.equals(state)) {
			state = CONFIGURATION;
		}
	}

	private void applyHandshakeState(List<?> values) {
		// handshake values: protocol version, server address, port, next state (1 = status, 2 = login)
		if (values == null || values.isEmpty()) return;
		Integer next = asInt(values.get(values.size() - 1));
		if (next == null) return;
		if (next.intValue() == 1) state = STATUS;
		else if (next.intValue() == 2) state = LOGIN;
	}

	private boolean defersCompressionUntilLoginAck() {
		if (version == null || !PacketCodec.isModernVersion(version)) return false;
		return version.getPacket(PacketType.applyOptions, LOGIN, Packet.CLIENTBOUND) != null
				|| version.getPacket(PacketType.optionsApplied, LOGIN, Packet.SERVERBOUND) != null;
	}

	private void applyCompressionThreshold(Object value) {
		Integer threshold = asInt(value);
		if (threshold == null) return;
		int t = threshold.intValue() < 0 ? -1 : threshold.intValue();
		if (t >= 0 && defersCompressionUntilLoginAck()) {
			pendingCompressionThreshold = t;
			compressionPending = true;
			return;
		}
		compressionPending = false;
		compressionThreshold = t;
	}

	private void enablePendingCompression() {
		if (!compressionPending) return;
		compressionPending = false;
		compressionThreshold = pendingCompressionThreshold;
	}

	private static Integer asInt(Object value) {
		return value instanceof Number ? Integer.valueOf(((Number) value).intValue()) : null;
	}
}
