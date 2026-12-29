package io.github.SprainedSpark89.netmapp.version.base;

import java.util.ArrayList;

/**
 * A packet whose field layout is declared by a compact string, used by the generated
 * 1.7+ version tables so each packet takes one readable line:
 *
 * <pre>
 *   reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 0x0F, "String message, byte position");
 * </pre>
 *
 * Spec entries are comma separated {@code type name} pairs. Supported type tokens:
 * byte, short, int, long, float, double, boolean, char, String, byte[], short[], int[],
 * long[], NBT, ItemStack, TODO.
 *
 * <p>Specs that need repeats, optionals or switches use the structured syntax parsed by
 * {@link PacketLayout}, e.g.
 * {@code "VarInt count, count * [String name, VarInt value]"} or
 * {@code "byte flags, if flags != 0 [ String extra ]"}.
 * {@link #specText} always keeps the original spec string.
 */
public class DefinedPacket extends Packet {

	/** Marker arg type: variable length NBT payload, read/written by {@link Nbt}. */
	public static final class NBT {}
	/** Marker arg type: ItemStack payload, read/written by {@link ItemStackData} (format depends on protocol). */
	public static final class ItemStack {}
	/** Marker arg type: field the source extractor could not resolve yet. */
	public static final class TODO {}
	/** Marker arg type: VarInt (1.7+ packets; stored as Integer). */
	public static final class VarInt {}
	/** Marker arg type: VarLong (1.7+ packets; stored as Long). */
	public static final class VarLong {}
	/** Marker arg type: raw bytes filling the rest of the buffer (no length prefix). */
	public static final class Bytes {}
	/** Marker arg type: LpVec3 compact vector (1 byte zero, or 6 bytes + optional VarInt scale). */
	public static final class LpVec3 {}

	/**
	 * Writer-side marker carrying an already-encoded packet body. Used for version-specific
	 * hand-built packets (configuration sync data, 26.x chunk payloads, 26.x teleport packets)
	 * whose wire format cannot yet be expressed by the generic field layout. Never stored in a
	 * generated packet's arg list.
	 */
	public static final class RawBody {
		public final byte[] data;

		public RawBody(byte[] data) {
			this.data = data == null ? new byte[0] : data;
		}
	}

	public DefinedPacket(PacketType type, int id, String spec) {
		super(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.packetType = type;
		this.packetID = id;
		// Normalize field names (and expression references) to canonical names shared by every version.
		this.specText = PacketFieldNames.canonicalizeSpec(type, spec == null ? "" : spec);
		if (isStructuredSpec(specText)) {
			this.layout = PacketLayout.parse(specText);
			return;
		}
		this.layout = null;
		if (!specText.trim().isEmpty()) {
			for (String part : specText.split(",")) {
				String s = part.trim();
				if (s.isEmpty()) continue;
				int sp = s.indexOf(' ');
				String typeName = sp < 0 ? s : s.substring(0, sp).trim();
				String name = sp < 0 ? "" : s.substring(sp + 1).trim();
				args.add(resolveType(typeName));
				argsDesc.add(name.isEmpty() ? typeName : name);
			}
		}
	}

	/** True when the spec uses the structured layout syntax (repeat / if / switch / Bytes(n)) from {@link PacketLayout}. */
	private static boolean isStructuredSpec(String spec) {
		if (spec == null) return false;
		if (spec.contains("*") || spec.contains("Bytes(")) return true;
		return spec.matches("(?s).*\\b(if|else|switch)\\b.*");
	}

	public static Class<?> resolveType(String t) {
		if (t.equals("byte")) return Byte.TYPE;
		if (t.equals("short")) return Short.TYPE;
		if (t.equals("int")) return Integer.TYPE;
		if (t.equals("long")) return Long.TYPE;
		if (t.equals("float")) return Float.TYPE;
		if (t.equals("double")) return Double.TYPE;
		if (t.equals("boolean")) return Boolean.TYPE;
		if (t.equals("char")) return Character.TYPE;
		if (t.equals("String")) return String.class;
		if (t.equals("byte[]")) return byte[].class;
		if (t.equals("short[]")) return short[].class;
		if (t.equals("int[]")) return int[].class;
		if (t.equals("long[]")) return long[].class;
		if (t.equals("NBT")) return NBT.class;
		if (t.equals("ItemStack")) return ItemStack.class;
		if (t.equals("VarInt")) return VarInt.class;
		if (t.equals("VarLong")) return VarLong.class;
		if (t.equals("Bytes")) return Bytes.class;
		if (t.equals("LpVec3")) return LpVec3.class;
		if (t.startsWith("TODO")) return TODO.class;
		throw new IllegalArgumentException("Unknown packet field type: " + t);
	}
}
