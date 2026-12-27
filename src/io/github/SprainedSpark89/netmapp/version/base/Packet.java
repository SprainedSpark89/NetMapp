package io.github.SprainedSpark89.netmapp.version.base;

import java.nio.ByteBuffer;
import java.util.*;

public abstract class Packet {
	/** Direction marker: server to client. */
	public static final String CLIENTBOUND = "CLIENTBOUND";
	/** Direction marker: client to server. */
	public static final String SERVERBOUND = "SERVERBOUND";
	/** Direction marker for pre-Netty packets that may travel both ways. */
	public static final String BOTH = "BOTH";
	/** Direction marker used when no direction is known (e.g. legacy flat tables not yet marked). */
	public static final String UNKNOWN = "*";

	public List<Class<?>> args = new ArrayList<Class<?>>();
	public List<String> argsDesc = new ArrayList<String>();
	/** The spec text this packet was declared with (set by {@link DefinedPacket}). */
	public String specText;
	/** Structured layout for specs using repeat / if / switch; null for flat specs and hand-written packets. */
	public PacketLayout layout;
	public PacketType packetType;
	public int packetID;
	public SpecialRead read;

	/**
	 * True for 1.7+ (Netty) packets. Decides the wire conventions (VarInt packet ids/strings, per-state id
	 * space) independently of {@link #flow}, so pre-Netty packets can carry direction markers too.
	 */
	public boolean modern;

	/**
	 * Protocol state for 1.7+ (Netty) versions: HANDSHAKE, STATUS, LOGIN, CONFIGURATION (1.20.2+) or PLAY.
	 * Legacy single-id-space versions leave this as "*".
	 */
	public String state = "*";

	/**
	 * Direction: CLIENTBOUND or SERVERBOUND for 1.7+ packets; CLIENTBOUND, SERVERBOUND or BOTH for
	 * pre-Netty legacy packets; "*" when unknown.
	 */
	public String flow = "*";

	/** True when some fields of this packet are not modelled yet (loops, conditionals, helpers). */
	public boolean needsReview = false;
	/** Human readable reason for {@link #needsReview}. */
	public String reviewNote;

	/**
	 * Version table this packet is registered in (set by {@link Versions#register(Packet)}).
	 * Lets protocol dependent field encodings (e.g. {@link ItemStackData}) pick the right form.
	 */
	public Versions ownerVersion;

	public Packet(List<Class<?>> inputs, List<String> descriptions) {
		args.addAll(inputs);
		argsDesc.addAll(descriptions);
	}

	/** True for 1.7+ packets that live in a state/direction id space (modern encoding rules). */
	public boolean isModern() {
		return modern;
	}

	/** Marks which side may send this packet (CLIENTBOUND / SERVERBOUND / BOTH); returns this for chaining. */
	public Packet flow(String flow) {
		this.flow = flow;
		return this;
	}

	/** True when the packet can be sent server to client (CLIENTBOUND or BOTH). */
	public boolean isClientbound() {
		return CLIENTBOUND.equals(flow) || BOTH.equals(flow);
	}

	/** True when the packet can be sent client to server (SERVERBOUND or BOTH). */
	public boolean isServerbound() {
		return SERVERBOUND.equals(flow) || BOTH.equals(flow);
	}

	/** True when the packet can travel in both directions. */
	public boolean isBoth() {
		return BOTH.equals(flow);
	}

	/** Marks this packet's schema as approximate; see the generated version table comments. */
	public Packet needsReview(String note) {
		this.needsReview = true;
		this.reviewNote = note;
		return this;
	}

	public void read(ByteBuffer buf, ParsedPacket out, StringBuilder desc, Class<?> arg) {
		
	}

	/**
	 * Write counterpart of {@link #read(ByteBuffer, ParsedPacket, StringBuilder, Class)} for packets
	 * that have a {@link SpecialRead} sequence. Called by {@link PacketWriter} after the regular
	 * args before {@link SpecialRead#argTransfer} have been written; {@code values[index]} is the
	 * first value the special read appended to {@code ParsedPacket.values}.
	 *
	 * @return true when the special tail was written, false when this packet has no special writer
	 */
	public boolean write(ByteBuffer out, List<Object> values, int index) {
		return false;
	}
}
