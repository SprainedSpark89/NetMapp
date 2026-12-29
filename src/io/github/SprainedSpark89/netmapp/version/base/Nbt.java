package io.github.SprainedSpark89.netmapp.version.base;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/**
 * Minimal NBT tree matching the vanilla binary format (big-endian, named root tag).
 *
 * <p>{@link #readNamed(ByteBuffer)} mirrors {@code PacketByteBuf.readNbtCompound()}:
 * a single {@code TAG_End} byte means "no tag" (null); otherwise the buffer holds a
 * named root tag (type byte, unsigned-short-prefixed name, payload). Inside payloads
 * compound children and list elements follow the same tag rules without the leading
 * presence check.
 *
 * <p>{@link #value} holds the tag payload:
 * <ul>
 *   <li>TAG_Byte/Short/Int/Long/Float/Double: the boxed number</li>
 *   <li>TAG_Byte_Array: byte[], TAG_Int_Array: int[], TAG_Long_Array: long[]</li>
 *   <li>TAG_String: String</li>
 *   <li>TAG_List: {@code List<Object>} payloads; {@link #elementType} tells their tag type</li>
 *   <li>TAG_Compound: {@code List<Nbt>} named children</li>
 * </ul>
 */
public final class Nbt {

	public static final byte TAG_END = 0;
	public static final byte TAG_BYTE = 1;
	public static final byte TAG_SHORT = 2;
	public static final byte TAG_INT = 3;
	public static final byte TAG_LONG = 4;
	public static final byte TAG_FLOAT = 5;
	public static final byte TAG_DOUBLE = 6;
	public static final byte TAG_BYTE_ARRAY = 7;
	public static final byte TAG_STRING = 8;
	public static final byte TAG_LIST = 9;
	public static final byte TAG_COMPOUND = 10;
	public static final byte TAG_INT_ARRAY = 11;
	public static final byte TAG_LONG_ARRAY = 12;

	public byte type;
	public String name = "";
	public Object value;
	/** Element tag type for {@link #TAG_LIST} payloads. */
	public byte elementType;

	public Nbt() {
	}

	public Nbt(byte type, String name, Object value) {
		this.type = type;
		this.name = name == null ? "" : name;
		this.value = value;
	}

	// ------------------------------------------------------------------ read

	/** Reads the {@code readNbtCompound()} form: returns null when the next byte is TAG_End. */
	public static Nbt readNamed(ByteBuffer buf) {
		need(buf, 1);
		byte type = buf.get();
		if (type == TAG_END) return null;
		Nbt root = new Nbt();
		root.type = type;
		root.name = readString(buf);
		root.value = readPayload(type, buf, root);
		return root;
	}

	/**
	 * Network "any tag" form introduced in the 25w07a/26.1 protocol range: the root type byte is
	 * followed directly by its payload with no root name ({@code NbtIo.readAnyTag}); TAG_End means
	 * null.
	 */
	public static Nbt readUnnamed(ByteBuffer buf) {
		need(buf, 1);
		byte type = buf.get();
		if (type == TAG_END) return null;
		Nbt root = new Nbt();
		root.type = type;
		root.name = "";
		root.value = readPayload(type, buf, root);
		return root;
	}

	/**
	 * True for protocols whose network NBT wire form is the unnamed "any tag" encoding used by
	 * {@code NbtIo.readAnyTag}/{@code writeAnyTag}: 25w07a snapshots and later plus 26.1+ releases.
	 */
	public static boolean usesUnnamedWire(int protocol) {
		return (protocol >= 775 && protocol < 1_000_000) || protocol >= 1_073_742_058;
	}

	/**
	 * Last protocol number whose network NBT uses 1.7's format (short length + gzip-compressed
	 * named tag, short {@code -1} for null). This covers 13w41a through 14w28a (protocols 0-27),
	 * including all 1.7.x releases. Starting with 14w28b (protocol 28) the network form is a raw
	 * named tag, with a single {@code TAG_End} byte for null (the 1.8+ format).
	 */
	public static final int LEGACY_GZIP_MAX_PROTOCOL = 27;

	/** True when the protocol's PacketByteBuf NBT wire form is short length + gzip-compressed tag. */
	public static boolean usesLegacyGzipWire(int protocol) {
		return protocol <= LEGACY_GZIP_MAX_PROTOCOL;
	}

	/**
	 * Reads a network NBT field in the given protocol's wire form: for protocols up to 14w28a
	 * (see {@link #LEGACY_GZIP_MAX_PROTOCOL}) that is {@code short length} followed by a
	 * gzip-compressed named tag ({@code -1} for null); newer protocols use {@link #readNamed}.
	 */
	public static Nbt readWire(ByteBuffer buf, int protocol) {
		if (usesLegacyGzipWire(protocol)) {
			need(buf, 2);
			short length = buf.getShort();
			if (length < 0) return null;
			int len = length & 0xFFFF;
			need(buf, len);
			byte[] compressed = new byte[len];
			buf.get(compressed);
			return readGzip(compressed);
		}
		if (usesUnnamedWire(protocol)) return readUnnamed(buf);
		return readNamed(buf);
	}

	/** Writes a network NBT field in the given protocol's wire form (see {@link #readWire}). */
	public static void writeWire(ByteBuffer out, Nbt nbt, int protocol) {
		if (usesLegacyGzipWire(protocol)) {
			if (nbt == null) {
				out.putShort((short) -1);
				return;
			}
			byte[] compressed = writeGzip(nbt);
			if (compressed.length > 0xFFFF) {
				throw new IllegalArgumentException("Compressed NBT tag too large for 1.7 wire form: " + compressed.length);
			}
			out.putShort((short) compressed.length);
			out.put(compressed);
			return;
		}
		if (usesUnnamedWire(protocol)) {
			writeUnnamed(out, nbt);
			return;
		}
		writeNamed(out, nbt);
	}

	/** Writes the unnamed "any tag" network form: TAG_End for null, otherwise type + payload. */
	public static void writeUnnamed(ByteBuffer out, Nbt nbt) {
		if (nbt == null) {
			out.put(TAG_END);
			return;
		}
		out.put(nbt.type);
		writePayload(out, nbt.type, nbt.value, nbt);
	}

	/** Uncompresses a 1.7-style gzip NBT byte array and parses its named root tag. */
	public static Nbt readGzip(byte[] compressed) {
		try (GZIPInputStream gzip = new GZIPInputStream(new ByteArrayInputStream(compressed))) {
			ByteArrayOutputStream raw = new ByteArrayOutputStream();
			byte[] tmp = new byte[1024];
			int n;
			while ((n = gzip.read(tmp)) > 0) raw.write(tmp, 0, n);
			return readNamed(ByteBuffer.wrap(raw.toByteArray()));
		} catch (IOException e) {
			throw new IllegalStateException("Bad compressed NBT: " + e.getMessage(), e);
		}
	}

	/** Serializes a non-null named root tag as the gzip-compressed 1.7 NBT byte array. */
	public static byte[] writeGzip(Nbt nbt) {
		if (nbt == null) throw new IllegalArgumentException("null NBT has no gzip form");
		int nameBytes = nbt.name == null ? 0 : nbt.name.getBytes(StandardCharsets.UTF_8).length;
		int size = 1 + 2 + nameBytes + payloadSize(nbt.type, nbt.value, nbt);
		ByteBuffer raw = ByteBuffer.allocate(size);
		writeNamed(raw, nbt);
		raw.flip();
		byte[] bytes = new byte[raw.remaining()];
		raw.get(bytes);
		try {
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			try (GZIPOutputStream gzip = new GZIPOutputStream(bos)) {
				gzip.write(bytes);
			}
			return bos.toByteArray();
		} catch (IOException e) {
			throw new IllegalStateException("Could not compress NBT: " + e.getMessage(), e);
		}
	}

	public static Object readPayload(byte type, ByteBuffer buf, Nbt owner) {
		switch (type) {
		case TAG_BYTE:
			need(buf, 1);
			return buf.get();
		case TAG_SHORT:
			need(buf, 2);
			return buf.getShort();
		case TAG_INT:
			need(buf, 4);
			return buf.getInt();
		case TAG_LONG:
			need(buf, 8);
			return buf.getLong();
		case TAG_FLOAT:
			need(buf, 4);
			return buf.getFloat();
		case TAG_DOUBLE:
			need(buf, 8);
			return buf.getDouble();
		case TAG_BYTE_ARRAY: {
			int len = readLength(buf);
			need(buf, len);
			byte[] arr = new byte[len];
			buf.get(arr);
			return arr;
		}
		case TAG_STRING:
			return readString(buf);
		case TAG_LIST: {
			need(buf, 1);
			byte et = buf.get();
			if (owner != null) owner.elementType = et;
			int len = readLength(buf);
			List<Object> list = new ArrayList<Object>(Math.min(len, 1024));
			for (int i = 0; i < len; i++) {
				list.add(readPayload(et, buf, null));
			}
			return list;
		}
		case TAG_COMPOUND: {
			List<Nbt> kids = new ArrayList<Nbt>();
			while (true) {
				need(buf, 1);
				byte t = buf.get();
				if (t == TAG_END) break;
				Nbt child = new Nbt();
				child.type = t;
				child.name = readString(buf);
				child.value = readPayload(t, buf, child);
				kids.add(child);
			}
			return kids;
		}
		case TAG_INT_ARRAY: {
			int len = readLength(buf);
			need(buf, (long) len * 4L);
			int[] arr = new int[len];
			for (int i = 0; i < len; i++) arr[i] = buf.getInt();
			return arr;
		}
		case TAG_LONG_ARRAY: {
			int len = readLength(buf);
			need(buf, (long) len * 8L);
			long[] arr = new long[len];
			for (int i = 0; i < len; i++) arr[i] = buf.getLong();
			return arr;
		}
		default:
			throw new IllegalStateException("Unknown NBT tag type " + type);
		}
	}

	// ----------------------------------------------------------------- write

	/** Writes the {@code writeNbtCompound()} form: a single TAG_End byte for null. */
	public static void writeNamed(ByteBuffer out, Nbt nbt) {
		if (nbt == null) {
			out.put(TAG_END);
			return;
		}
		out.put(nbt.type);
		writeString(out, nbt.name == null ? "" : nbt.name);
		writePayload(out, nbt.type, nbt.value, nbt);
	}

	public static void writePayload(ByteBuffer out, byte type, Object value, Nbt owner) {
		if (type == TAG_END) {
			return;
		}
		if (value == null) throw new IllegalArgumentException("null value for NBT tag type " + type);
		switch (type) {
		case TAG_BYTE:
			out.put(((Number) value).byteValue());
			break;
		case TAG_SHORT:
			out.putShort(((Number) value).shortValue());
			break;
		case TAG_INT:
			out.putInt(((Number) value).intValue());
			break;
		case TAG_LONG:
			out.putLong(((Number) value).longValue());
			break;
		case TAG_FLOAT:
			out.putFloat(((Number) value).floatValue());
			break;
		case TAG_DOUBLE:
			out.putDouble(((Number) value).doubleValue());
			break;
		case TAG_BYTE_ARRAY: {
			byte[] arr = (byte[]) value;
			out.putInt(arr.length);
			out.put(arr);
			break;
		}
		case TAG_STRING:
			writeString(out, (String) value);
			break;
		case TAG_LIST: {
			byte et = owner == null ? TAG_END : owner.elementType;
			out.put(et);
			@SuppressWarnings("unchecked")
			List<Object> list = (List<Object>) value;
			out.putInt(list.size());
			for (Object item : list) writePayload(out, et, item, null);
			break;
		}
		case TAG_COMPOUND: {
			@SuppressWarnings("unchecked")
			List<Nbt> kids = (List<Nbt>) value;
			for (Nbt child : kids) {
				out.put(child.type);
				writeString(out, child.name == null ? "" : child.name);
				writePayload(out, child.type, child.value, child);
			}
			out.put(TAG_END);
			break;
		}
		case TAG_INT_ARRAY: {
			int[] arr = (int[]) value;
			out.putInt(arr.length);
			for (int v : arr) out.putInt(v);
			break;
		}
		case TAG_LONG_ARRAY: {
			long[] arr = (long[]) value;
			out.putInt(arr.length);
			for (long v : arr) out.putLong(v);
			break;
		}
		default:
			throw new IllegalStateException("Unknown NBT tag type " + type);
		}
	}

	/** Number of bytes the payload (not the root type/name) would occupy. */
	public static int payloadSize(byte type, Object value, Nbt owner) {
		if (type == TAG_END) return 0;
		switch (type) {
		case TAG_BYTE: return 1;
		case TAG_SHORT: return 2;
		case TAG_INT: case TAG_FLOAT: return 4;
		case TAG_LONG: case TAG_DOUBLE: return 8;
		case TAG_BYTE_ARRAY: return 4 + ((byte[]) value).length;
		case TAG_STRING: return 2 + ((String) value).getBytes(StandardCharsets.UTF_8).length;
		case TAG_LIST: {
			byte et = owner == null ? TAG_END : owner.elementType;
			int size = 5;
			@SuppressWarnings("unchecked")
			List<Object> list = (List<Object>) value;
			for (Object item : list) size += payloadSize(et, item, null);
			return size;
		}
		case TAG_COMPOUND: {
			int size = 1;
			@SuppressWarnings("unchecked")
			List<Nbt> kids = (List<Nbt>) value;
			for (Nbt child : kids) {
				size += 1 + 2 + (child.name == null ? 0 : child.name.getBytes(StandardCharsets.UTF_8).length);
				size += payloadSize(child.type, child.value, child);
			}
			return size;
		}
		case TAG_INT_ARRAY: return 4 + ((int[]) value).length * 4;
		case TAG_LONG_ARRAY: return 4 + ((long[]) value).length * 8;
		default: throw new IllegalStateException("Unknown NBT tag type " + type);
		}
	}

	// ------------------------------------------------------------- utilities

	/** Compound children of a TAG_Compound, or null for other tags. */
	@SuppressWarnings("unchecked")
	public List<Nbt> children() {
		return type == TAG_COMPOUND ? (List<Nbt>) value : null;
	}

	/** First compound child with the given name, or null. */
	public Nbt child(String childName) {
		List<Nbt> kids = children();
		if (kids == null) return null;
		for (Nbt c : kids) if (childName.equals(c.name)) return c;
		return null;
	}

	private static void need(ByteBuffer buf, long n) {
		if (n < 0 || n > Integer.MAX_VALUE || buf.remaining() < n) throw new BufferUnderflowException();
	}

	private static int readLength(ByteBuffer buf) {
		need(buf, 4);
		int len = buf.getInt();
		if (len < 0) throw new IllegalStateException("Negative NBT length " + len);
		return len;
	}

	private static String readString(ByteBuffer buf) {
		need(buf, 2);
		int len = buf.getShort() & 0xFFFF;
		need(buf, len);
		byte[] bytes = new byte[len];
		buf.get(bytes);
		return new String(bytes, StandardCharsets.UTF_8);
	}

	private static void writeString(ByteBuffer out, String s) {
		byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
		if (bytes.length > 65535) throw new IllegalArgumentException("NBT string too long: " + bytes.length);
		out.putShort((short) bytes.length);
		out.put(bytes);
	}

	/** Compact SNBT-like rendering, handy for packet descriptors/logs. */
	public String snbt() {
		StringBuilder sb = new StringBuilder();
		appendSnbt(sb, type, value, this);
		return sb.toString();
	}

	private static void appendSnbt(StringBuilder sb, byte type, Object v, Nbt owner) {
		switch (type) {
		case TAG_END: sb.append("end"); break;
		case TAG_BYTE: sb.append(((Number) v).byteValue()).append('b'); break;
		case TAG_SHORT: sb.append(((Number) v).shortValue()).append('s'); break;
		case TAG_INT: sb.append(((Number) v).intValue()); break;
		case TAG_LONG: sb.append(((Number) v).longValue()).append('L'); break;
		case TAG_FLOAT: sb.append(((Number) v).floatValue()).append('f'); break;
		case TAG_DOUBLE: sb.append(((Number) v).doubleValue()).append('d'); break;
		case TAG_BYTE_ARRAY: sb.append("[B;").append(((byte[]) v).length).append(" bytes]"); break;
		case TAG_STRING: sb.append('"').append(v).append('"'); break;
		case TAG_LIST: {
			sb.append('[');
			@SuppressWarnings("unchecked")
			List<Object> list = (List<Object>) v;
			byte et = owner == null ? TAG_END : owner.elementType;
			for (int i = 0; i < list.size(); i++) {
				if (i > 0) sb.append(", ");
				appendSnbt(sb, et, list.get(i), null);
			}
			sb.append(']');
			break;
		}
		case TAG_COMPOUND: {
			sb.append('{');
			@SuppressWarnings("unchecked")
			List<Nbt> kids = (List<Nbt>) v;
			for (int i = 0; i < kids.size(); i++) {
				if (i > 0) sb.append(", ");
				Nbt c = kids.get(i);
				sb.append(c.name).append(": ");
				appendSnbt(sb, c.type, c.value, c);
			}
			sb.append('}');
			break;
		}
		case TAG_INT_ARRAY: sb.append("[I;").append(((int[]) v).length).append(" ints]"); break;
		case TAG_LONG_ARRAY: sb.append("[L;").append(((long[]) v).length).append(" longs]"); break;
		default: sb.append("?").append(type);
		}
	}
}
