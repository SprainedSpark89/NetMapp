package io.github.SprainedSpark89.netmapp.version.base;

import java.io.ByteArrayOutputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/**
 * Version-aware packet codec: reads packets out of byte buffers (legacy unframed id+body and
 * 1.7+ length-prefixed frames, with optional zlib compression) and writes them back.
 *
 * <p>Transport-agnostic: callers feed it whatever {@link ByteBuffer} holds received bytes. Reading
 * methods never consume a partial packet; they rewind to the starting position and return
 * {@code null} when more bytes are needed. Malformed or unknown packets throw
 * {@link IllegalArgumentException} / {@link BufferUnderflowException}.
 */
public final class PacketCodec {
	/** Upper bound accepted for a single 1.7+ packet frame before compression. */
	public static final int MAX_PACKET_SIZE = 8 * 1024 * 1024;
	/** Classic protocol strings are fixed 64-byte, NUL padded fields. */
	public static final int CLASSIC_STRING_LENGTH = 64;
	/** Classic protocol byte arrays are fixed 1024-byte fields. */
	public static final int CLASSIC_ARRAY_LENGTH = 1024;

	private PacketCodec() {
	}

	/** True when the packet belongs to a classic (pre-alpha) version, which uses fixed-width fields. */
	public static boolean isClassic(Packet packet) {
		return packet != null && packet.ownerVersion != null && "classic".equals(packet.ownerVersion.networkType);
	}

	/**
	 * True for the legacy item-stack format used from Beta 1.9 pre-releases through 1.2.5
	 * (protocols 19-29), where an item stack only includes the NBT length tail when the item is
	 * damageable (Item.isDamageable()). Beta 1.9-pre2/3 through 1.0.x (11w49) and 1.1/1.2.x use
	 * this layout; 1.3+ (protocol 30+) always includes the NBT length (-1 for null). Older beta
	 * versions use the older b12 item packets with no NBT field at all.
	 */
	public static boolean usesConditionalItemNbt(Packet packet) {
		if (packet == null || packet.isModern() || packet.ownerVersion == null) return false;
		int protocol = packet.ownerVersion.protocolNumber;
		return protocol >= 19 && protocol <= 29;
	}

	/** Item shifted-indexes whose 1.0.x item stack includes the conditional NBT length field. */
	private static final int[] MC101_DAMAGEABLE_ITEMS = {
		256, 257, 258, 259, 261, // iron tools, flint & steel, bow
		267, 268, 269, 270, 271, 272, 273, 274, 275, 276, 277, 278, 279, // swords/shovels/pickaxes/axes
		283, 284, 285, 286, // gold tools
		290, 291, 292, 293, 294, // hoes
		298, 299, 300, 301, 302, 303, 304, 305, 306, 307, 308, 309, 310, 311, 312, 313, 314, 315, 316, 317, // armor
		346, 359 // fishing rod, shears
	};

	public static boolean legacyItemHasNbt(Packet packet, int itemId) {
		if (itemId < 0) return false;
		if (usesConditionalItemNbt(packet)) {
			for (int id : MC101_DAMAGEABLE_ITEMS) if (id == itemId) return true;
			return false;
		}
		return true;
	}

	/** Reads the optional legacy item-stack NBT tail (short length + bytes, -1 for null). */
	public static byte[] readLegacyItemNbt(Packet packet, ByteBuffer buf, int itemId) {
		if (!legacyItemHasNbt(packet, itemId)) return null;
		if (buf.remaining() < Short.BYTES) throw new BufferUnderflowException();
		short length = buf.getShort();
		if (length < 0) return null;
		int len = length & 0xFFFF;
		if (buf.remaining() < len) throw new BufferUnderflowException();
		byte[] arr = new byte[len];
		buf.get(arr);
		return arr;
	}

	/**
	 * True for legacy (pre-1.7) versions from Beta 1.5 onward, whose packet strings are a short
	 * character count followed by UTF-16BE chars ({@code writeChars}/{@code readChar}) instead of
	 * Java's {@code writeUTF} short byte length + modified UTF-8. Modern 1.7+ packets use VarInt
	 * UTF-8 strings and are excluded here.
	 */
	public static boolean usesLegacyUtf16Strings(Packet packet) {
		if (packet == null || packet.isModern()) return false;
		Versions owner = packet.ownerVersion;
		if (owner == null || "classic".equals(owner.networkType)) return false;
		Versions beta15 = Utils.getVersionByName("b1.5");
		if (beta15 == null) return false;
		int index = Utils.versionList.indexOf(owner);
		int since = Utils.versionList.indexOf(beta15);
		return index >= 0 && since >= 0 && index >= since;
	}

	// ------------------------------------------------------------------ reading

	/**
	 * Reads one packet body in the unframed form: the packet id at the current position followed by
	 * its fields (legacy wire format, and the inside of a 1.7+ frame). Works for flat specs,
	 * structured {@link PacketLayout}s and packets with a {@link SpecialRead}.
	 *
	 * @return the parsed packet, or {@code null} if the buffer does not hold the whole packet yet
	 */
	public static ParsedPacket read(Packet packet, ByteBuffer buf) {
		int start = buf.position();
		ParsedPacket out = new ParsedPacket();
		out.packet = packet;
		try {
			if (buf.remaining() < 1) {
				buf.position(start);
				return null;
			}
			byte id = buf.get();
			if ((id & 0xFF) != (packet.packetID & 0xFF)) {
				buf.position(start);
				return null;
			}
			readBody(packet, buf, out);
			int endPos = buf.position();
			byte[] raw = new byte[endPos - start];
			for (int i = 0; i < raw.length; i++) raw[i] = buf.get(start + i);
			out.rawData = raw;
			buf.position(endPos);
			return out;
		} catch (BufferUnderflowException e) {
			buf.position(start);
			return null;
		}
	}

	/** Reads only the fields of a packet (no id byte) from {@code buf} into {@code out}. */
	public static void readBody(Packet packet, ByteBuffer buf, ParsedPacket out) {
		StringBuilder desc = new StringBuilder();
		desc.append("PacketID: ").append(packet.packetID).append(", Data: ");
		if (packet.layout != null) {
			packet.layout.read(packet, buf, out, desc);
		} else {
			int i = 0;
			int stop = Integer.MAX_VALUE;
			boolean special = false;
			if (packet.read != null && packet.read.hasSpecialReadSequence) {
				special = true;
				stop = packet.read.argTransfer;
			}
			for (Class<?> arg : packet.args) {
				if (i < stop) {
					readField(packet, buf, out, desc, arg);
				} else if (special) {
					packet.read(buf, out, desc, arg);
					break;
				}
				i++;
			}
		}
		if (desc.length() >= 2) desc.setLength(desc.length() - 2);
		out.textDescriptor = desc.toString();
	}

	/**
	 * Reads one complete legacy (pre-Netty, single id space) packet looked up by its id byte.
	 *
	 * @return the parsed packet, or {@code null} if not enough bytes are buffered yet
	 * @throws IllegalArgumentException when the id is not registered in the version
	 */
	public static ParsedPacket readLegacy(Versions version, ByteBuffer buf) {
		int start = buf.position();
		if (buf.remaining() < 1) return null;
		int id = buf.get(start) & 0xFF;
		Packet packet = version.getPacket(id);
		if (packet == null) {
			throw new IllegalArgumentException("Unknown legacy packet id 0x" + Integer.toHexString(id) + " for " + version.version);
		}
		return read(packet, buf);
	}

	/**
	 * Reads one complete 1.7+ framed packet.
	 *
	 * @param state                protocol state (HANDSHAKE / STATUS / LOGIN / PLAY)
	 * @param flow                 CLIENTBOUND or SERVERBOUND
	 * @param compressionThreshold current compression threshold, or {@code < 0} when disabled
	 * @return the parsed packet, or {@code null} if not enough bytes are buffered yet
	 * @throws IllegalArgumentException on unknown packet id, bad frame length or bad compressed data
	 */
	public static ParsedPacket readModern(Versions version, String state, String flow, int compressionThreshold, ByteBuffer buf) {
		int start = buf.position();
		int length;
		try {
			length = Utils.readVarInt(buf);
		} catch (BufferUnderflowException e) {
			buf.position(start);
			return null;
		}
		if (length < 0 || length > MAX_PACKET_SIZE) {
			buf.position(start);
			throw new IllegalArgumentException("Bad packet frame length " + length + " in " + version.version);
		}
		if (buf.remaining() < length) {
			buf.position(start);
			return null;
		}
		int frameEnd = buf.position() + length;
		ByteBuffer frame = buf.slice();
		frame.limit(length);
		buf.position(frameEnd);

		ByteBuffer payload;
		try {
			if (compressionThreshold >= 0) {
				int dataLength = Utils.readVarInt(frame);
				int remaining = frame.remaining();
				byte[] rest = new byte[remaining];
				frame.get(rest);
				if (dataLength == 0) {
					payload = ByteBuffer.wrap(rest);
				} else {
					if (dataLength < 0 || dataLength > MAX_PACKET_SIZE) {
						throw new IllegalArgumentException("Bad uncompressed packet length " + dataLength + " in " + version.version);
					}
					payload = ByteBuffer.wrap(inflate(rest, dataLength));
				}
			} else {
				payload = frame;
			}

			int id = Utils.readVarInt(payload);
			Packet packet = version.getPacket(state, flow, id);
			if (packet == null) {
				throw new IllegalArgumentException("Unknown packet id " + id + " for " + version.version + " " + state + "/" + flow);
			}
			ParsedPacket out = new ParsedPacket();
			out.packet = packet;
			readBody(packet, payload, out);
			byte[] raw = new byte[frameEnd - start];
			for (int i = 0; i < raw.length; i++) raw[i] = buf.get(start + i);
			out.rawData = raw;
			return out;
		} catch (BufferUnderflowException e) {
			throw new IllegalArgumentException("Truncated packet frame in " + version.version + " (" + state + "/" + flow + ")", e);
		}
	}

	/** Reads a packet using the right wire form for the version. */
	public static ParsedPacket read(Versions version, String state, String flow, int compressionThreshold, ByteBuffer buf) {
		if (isModernVersion(version)) return readModern(version, state, flow, compressionThreshold, buf);
		return readLegacy(version, buf);
	}

	/** True when this version uses the 1.7+ framed/state/direction packet space. */
	public static boolean isModernVersion(Versions version) {
		return version != null && !version.byChannel.isEmpty();
	}

	// ------------------------------------------------------------------ field readers

	/** Reads a single regular field from a packet body. Shared with legacy hand-written parsers. */
	public static void readField(Packet packet, ByteBuffer buf, ParsedPacket out, StringBuilder desc, Class<?> arg)
			throws BufferUnderflowException, IllegalStateException {
		boolean modern = packet.isModern();
		if (arg == Byte.TYPE || arg == Boolean.TYPE) {
			if (buf.remaining() < Byte.BYTES)
				throw new BufferUnderflowException();
			byte v = buf.get();
			out.values.add(v);
			desc.append("Byte: ").append(v).append(", ");

		} else if (arg == Short.TYPE) {
			if (buf.remaining() < Short.BYTES)
				throw new BufferUnderflowException();
			short v = buf.getShort();
			out.values.add(v);
			desc.append("Short: ").append(v).append(", ");

		} else if (arg == Integer.TYPE) {
			if (buf.remaining() < Integer.BYTES)
				throw new BufferUnderflowException();
			int v = buf.getInt();
			out.values.add(v);
			desc.append("Integer: ").append(v).append(", ");

		} else if (arg == Float.TYPE) {
			if (buf.remaining() < Float.BYTES)
				throw new BufferUnderflowException();
			float v = buf.getFloat();
			out.values.add(v);
			desc.append("Float: ").append(v).append(", ");

		} else if (arg == Long.TYPE) {
			if (buf.remaining() < Long.BYTES)
				throw new BufferUnderflowException();
			long v = buf.getLong();
			out.values.add(v);
			desc.append("Long: ").append(v).append(", ");

		} else if (arg == Double.TYPE) {
			if (buf.remaining() < Double.BYTES)
				throw new BufferUnderflowException();
			double v = buf.getDouble();
			out.values.add(v);
			desc.append("Double: ").append(v).append(", ");

		} else if (arg == DefinedPacket.TODO.class) {
			// 26.x loginSuccess starts with an unresolved "TODO gameProfile" field. Read the
			// known GameProfile wire shape (UUID + name + properties) and keep its raw bytes, which
			// is what PacketWriter expects back for a TODO slot.
			if (packet.packetType == PacketType.loginSuccess) {
				int startPos = buf.position();
				if (buf.remaining() < 16) throw new BufferUnderflowException();
				buf.position(buf.position() + 16);
				int nameLen = Utils.readVarInt(buf);
				if (nameLen < 0 || buf.remaining() < nameLen) throw new BufferUnderflowException();
				buf.position(buf.position() + nameLen);
				int properties = Utils.readVarInt(buf);
				if (properties < 0) throw new BufferUnderflowException();
				for (int pi = 0; pi < properties; pi++) {
					int nameLength = Utils.readVarInt(buf);
					if (nameLength < 0 || buf.remaining() < nameLength) throw new BufferUnderflowException();
					buf.position(buf.position() + nameLength);
					int valueLength = Utils.readVarInt(buf);
					if (valueLength < 0 || buf.remaining() < valueLength) throw new BufferUnderflowException();
					buf.position(buf.position() + valueLength);
					byte signed = buf.get();
					if (signed != 0) {
						int sigLength = Utils.readVarInt(buf);
						if (sigLength < 0 || buf.remaining() < sigLength) throw new BufferUnderflowException();
						buf.position(buf.position() + sigLength);
					}
				}
				int endPos = buf.position();
				byte[] raw = new byte[endPos - startPos];
				for (int ri = 0; ri < raw.length; ri++) raw[ri] = buf.get(startPos + ri);
				out.values.add(raw);
				desc.append("GameProfile: ").append(raw.length).append(" bytes, ");
			} else {
				throw new IllegalStateException("Unsupported arg type: " + arg + " in " + packet.packetType
						+ " id=" + packet.packetID + " (" + (packet.ownerVersion == null ? "?" : packet.ownerVersion.version) + ")");
			}

		} else if (arg == DefinedPacket.VarInt.class) {
			int v = Utils.readVarInt(buf);
			out.values.add(v);
			desc.append("VarInt: ").append(v).append(", ");

		} else if (arg == DefinedPacket.VarLong.class) {
			long v = Utils.readVarLong(buf);
			out.values.add(v);
			desc.append("VarLong: ").append(v).append(", ");

		} else if (arg == String.class) {
			if (isClassic(packet)) {
				// classic strings are always 64 bytes, NUL padded
				if (buf.remaining() < CLASSIC_STRING_LENGTH)
					throw new BufferUnderflowException();
				byte[] strBytes = new byte[CLASSIC_STRING_LENGTH];
				buf.get(strBytes);
				String s = new String(strBytes, StandardCharsets.UTF_8).replace("\0", "").trim();
				out.values.add(s);
				desc.append("String: \"").append(s).append("\", ");
			} else if (modern) {
				// 1.7+ strings are VarInt byte length + UTF-8
				int len = Utils.readVarInt(buf);
				if (len < 0 || buf.remaining() < len)
					throw new BufferUnderflowException();
				byte[] strBytes = new byte[len];
				buf.get(strBytes);
				String s = new String(strBytes, StandardCharsets.UTF_8);
				out.values.add(s);
				desc.append("String: \"").append(s).append("\", ");
			} else if (usesLegacyUtf16Strings(packet)) {
				// Beta 1.5 - 1.6.x strings: short character count + UTF-16BE chars
				if (buf.remaining() < 2)
					throw new BufferUnderflowException();
				int chars = buf.getShort() & 0xFFFF;
				if (buf.remaining() < (long) chars * 2L)
					throw new BufferUnderflowException();
				StringBuilder sb = new StringBuilder(chars);
				for (int i = 0; i < chars; i++) sb.append(buf.getChar());
				String s = sb.toString();
				out.values.add(s);
				desc.append("String: \"").append(s).append("\", ");
			} else {
				// pre-1.5 legacy strings are short byte length + UTF-8
				if (buf.remaining() < 2)
					throw new BufferUnderflowException();
				int len = buf.getShort() & 0xFFFF;
				if (buf.remaining() < len)
					throw new BufferUnderflowException();

				byte[] strBytes = new byte[len];
				buf.get(strBytes);

				String s = new String(strBytes, StandardCharsets.UTF_8);
				out.values.add(s);
				desc.append("String: \"").append(s).append("\", ");
			}

		} else if (arg == DefinedPacket.NBT.class) {
			int protocol = packet.ownerVersion == null ? 0 : packet.ownerVersion.protocolNumber;
			Nbt nbt = Nbt.readWire(buf, protocol);
			out.values.add(nbt);
			desc.append("NBT: ").append(nbt == null ? "null" : nbt.snbt()).append(", ");

		} else if (arg == DefinedPacket.ItemStack.class) {
			int protocol = packet.ownerVersion == null ? 0 : packet.ownerVersion.protocolNumber;
			ItemStackData item = ItemStackData.read(buf, protocol);
			out.values.add(item);
			desc.append("ItemStack: ").append(item).append(", ");

		} else if (arg == DefinedPacket.LpVec3.class) {
			if (buf.remaining() < 1) throw new BufferUnderflowException();
			int start = buf.position();
			int low = buf.get(start) & 0xFF;
			int len = 1;
			if (low != 0) {
				len = 6; // low byte + middle byte + unsigned int
				if ((low & 4) != 0) {
					int p = start + 6;
					int guard = 0;
					while (true) {
						if (p >= buf.limit()) throw new BufferUnderflowException();
						int b = buf.get(p++) & 0xFF;
						if ((b & 0x80) == 0) break;
						if (++guard > 5) throw new IllegalStateException("VarInt too long in LpVec3");
					}
					len = p - start;
				}
			}
			if (buf.remaining() < len) throw new BufferUnderflowException();
			byte[] raw = new byte[len];
			buf.get(raw);
			out.values.add(raw);
			desc.append("LpVec3[").append(len).append("], ");

		} else if (arg == DefinedPacket.Bytes.class) {
			int len = buf.remaining();
			// Legacy plugin messages (customPayload: channel, short dataLength, raw data) are
			// unframed: consume only the declared dataLength bytes so any following packet
			// already buffered in the stream stays available for the next read.
			if (!modern && packet.packetType == PacketType.customPayload && !out.values.isEmpty()
					&& out.values.get(out.values.size() - 1) instanceof Number) {
				len = ((Number) out.values.get(out.values.size() - 1)).intValue();
				if (len < 0 || buf.remaining() < len) throw new BufferUnderflowException();
			}
			byte[] arr = new byte[len];
			buf.get(arr);
			out.values.add(arr);
			desc.append("Bytes[").append(len).append("], ");

		} else if (arg == byte[].class) {
			if (isClassic(packet)) {
				// classic arrays are fixed 1024-byte fields (the count is carried separately)
				if (buf.remaining() < CLASSIC_ARRAY_LENGTH)
					throw new BufferUnderflowException();
				byte[] arr = new byte[CLASSIC_ARRAY_LENGTH];
				buf.get(arr);
				out.values.add(arr);
				desc.append("ByteArray[").append(CLASSIC_ARRAY_LENGTH).append("], ");
			} else if (modern) {
				// 1.7+ byte arrays are VarInt length + bytes
				int len = Utils.readVarInt(buf);
				if (len < 0 || buf.remaining() < len)
					throw new BufferUnderflowException();
				byte[] arr = new byte[len];
				buf.get(arr);
				out.values.add(arr);
				desc.append("ByteArray[").append(len).append("], ");
			} else if (packet.packetType == PacketType.worldChunk) {
				// Chunk payloads are raw zlib bytes whose length is the separate compressedSize field
				// (not always the field directly before them, e.g. 12w07a has 'unused' after it).
				Object len = valueByDesc(packet, out, "compressedSize", "dataLength");
				if (!(len instanceof Number)) len = out.values.get(out.values.size() - 1);
				int size = ((Number) len).intValue();
				if (size < 0 || buf.remaining() < size)
					throw new BufferUnderflowException();
				byte[] arr = new byte[size];
				buf.get(arr);
				out.values.add(arr);
				desc.append("ByteArray[").append(size).append("], ");
			} else if (!out.packet.args.contains(short[].class) && packet.packetType != PacketType.blockEntityUpdate) {
				// legacy arrays are usually short-length prefixed
				if (buf.remaining() < 2)
					throw new BufferUnderflowException();
				short len = buf.getShort();
				int size = len & 0xFFFF;
				if (buf.remaining() < size)
					throw new BufferUnderflowException();
				byte[] arr = new byte[size];
				buf.get(arr);
				out.values.add(arr);
				desc.append("ByteArray[").append(size).append("], ");
			} else {
				int size = 0;
				if (packet.packetType == PacketType.blocksUpdate) {
					size = (short) out.values.get(2);
				} else {
					Object last = out.values.get(out.values.size() - 1);
					// the length field may be a Short or an Integer depending on the packet layout
					size = last instanceof Short ? ((Short) last).shortValue() : ((Number) last).intValue();
				}
				if (size < 0 || buf.remaining() < size)
					throw new BufferUnderflowException();
				byte[] arr = new byte[size];
				buf.get(arr);
				out.values.add(arr);
				desc.append("ByteArray[").append(size).append("], ");
			}

		} else if (arg == short[].class) {
			// assumes size was already parsed and added to out.values
			int size = (int) (short) out.values.get(out.values.size() - 1);
			if (size < 0 || buf.remaining() < size * 2)
				throw new BufferUnderflowException();

			short[] arr = new short[size];
			for (int i1 = 0; i1 < size; i1++) {
				arr[i1] = buf.getShort();
			}

			out.values.add(arr);
			desc.append("ShortArray[").append(size).append("], ");

		} else if (arg == int[].class) {
			// 1.7+ int arrays: VarInt length + VarInt elements
			int len = Utils.readVarInt(buf);
			if (len < 0)
				throw new BufferUnderflowException();
			int[] arr = new int[len];
			for (int i = 0; i < len; i++) arr[i] = Utils.readVarInt(buf);
			out.values.add(arr);
			desc.append("IntArray[").append(len).append("], ");

		} else if (arg == long[].class) {
			// 1.7+ long arrays: VarInt length + longs
			int len = Utils.readVarInt(buf);
			if (len < 0 || buf.remaining() < (long) len * 8L)
				throw new BufferUnderflowException();
			long[] arr = new long[len];
			for (int i = 0; i < len; i++) arr[i] = buf.getLong();
			out.values.add(arr);
			desc.append("LongArray[").append(len).append("], ");

		} else {
			throw new IllegalStateException("Unsupported arg type: " + arg);
		}
	}

	// ------------------------------------------------------- special-read helpers

	/** Reads an already-parsed flat field value by any of the given canonical argument names. */
	private static Object valueByDesc(Packet packet, ParsedPacket out, String... names) {
		for (String name : names) {
			int idx = packet.argsDesc == null ? -1 : packet.argsDesc.indexOf(name);
			if (idx >= 0 && idx < out.values.size()) return out.values.get(idx);
		}
		return null;
	}

	/** Reads one field for a legacy hand-written {@link SpecialRead} sequence. */
	public static Object readSpecialField(Packet packet, ByteBuffer buf, Class<?> arg, short length)
			throws BufferUnderflowException, IllegalStateException {
		if (arg == Byte.TYPE || arg == Boolean.TYPE) {
			if (buf.remaining() < Byte.BYTES)
				throw new BufferUnderflowException();
			byte v = buf.get();
			// special readers cast booleans to Boolean, normal args keep storing the raw byte
			return arg == Boolean.TYPE ? Boolean.valueOf(v != 0) : v;

		} else if (arg == Short.TYPE) {
			if (buf.remaining() < Short.BYTES)
				throw new BufferUnderflowException();
			return buf.getShort();

		} else if (arg == Integer.TYPE) {
			if (buf.remaining() < Integer.BYTES)
				throw new BufferUnderflowException();
			return buf.getInt();

		} else if (arg == Float.TYPE) {
			if (buf.remaining() < Float.BYTES)
				throw new BufferUnderflowException();
			return buf.getFloat();

		} else if (arg == Long.TYPE) {
			if (buf.remaining() < Long.BYTES)
				throw new BufferUnderflowException();
			return buf.getLong();

		} else if (arg == Double.TYPE) {
			if (buf.remaining() < Double.BYTES)
				throw new BufferUnderflowException();
			return buf.getDouble();

		} else if (arg == String.class) {
			if (buf.remaining() < 2)
				throw new BufferUnderflowException();
			short len = buf.getShort();
			if (usesLegacyUtf16Strings(packet)) {
				// Beta 1.5 - 1.6.x strings: short character count + UTF-16BE chars
				int chars = len & 0xFFFF;
				if (buf.remaining() < (long) chars * 2L)
					throw new BufferUnderflowException();
				StringBuilder sb = new StringBuilder(chars);
				for (int i = 0; i < chars; i++) sb.append(buf.getChar());
				return sb.toString();
			}
			// Alpha/pre-1.5 strings: short byte length + UTF-8 bytes
			int byteLen = len & 0xFFFF;
			if (buf.remaining() < byteLen)
				throw new BufferUnderflowException();
			byte[] strBytes = new byte[byteLen];
			buf.get(strBytes);
			return new String(strBytes, StandardCharsets.UTF_8);

		} else if (arg == byte[].class) {
			// Alpha arrays are usually short-length prefixed
			if (buf.remaining() < 2)
				throw new BufferUnderflowException();
			short len = buf.getShort();
			if (buf.remaining() < len)
				throw new BufferUnderflowException();

			byte[] arr = new byte[len & 0xFFFF];
			buf.get(arr);
			return arr;

		} else if (arg == short[].class) {
			// assumes size was already parsed and added to out.values
			int size = (int) (short) length;
			if (buf.remaining() < size * 2)
				throw new BufferUnderflowException();
			short[] arr = new short[size];
			for (int i1 = 0; i1 < size; i1++) {
				arr[i1] = buf.getShort();
			}
			return arr;

		} else {
			throw new IllegalStateException("Unsupported arg type: " + arg);
		}
	}

	// ------------------------------------------------------------------ writing

	/** Encodes a packet in its unframed form (id + fields); this is the complete legacy wire packet. */
	public static byte[] encodeBody(Packet packet, List<?> values) {
		return PacketWriter.writePacket(packet, values);
	}

	/**
	 * Encodes a packet ready to put on the wire: legacy packets are written as-is, 1.7+ packets get
	 * the VarInt length prefix and, when {@code compressionThreshold >= 0}, the compression wrapper.
	 */
	public static byte[] frame(Packet packet, List<?> values, int compressionThreshold) {
		byte[] body = PacketWriter.writePacket(packet, values);
		if (!packet.isModern()) return body;
		return frameModern(body, compressionThreshold);
	}

	/** Convenience overload for a parsed packet (re-encodes its packet + values). */
	public static byte[] frame(ParsedPacket parsed, int compressionThreshold) {
		return frame(parsed.packet, parsed.values, compressionThreshold);
	}

	/** Frames an already encoded 1.7+ packet (VarInt id + body) with length and optional compression. */
	public static byte[] frameModern(byte[] packetIdAndBody, int compressionThreshold) {
		boolean compressionEnabled = compressionThreshold >= 0;
		byte[] payloadData = packetIdAndBody;
		int dataLength = 0;
		if (compressionEnabled) {
			if (packetIdAndBody.length >= compressionThreshold) {
				payloadData = deflate(packetIdAndBody);
				dataLength = packetIdAndBody.length;
			}
		}
		ByteArrayOutputStream payload = new ByteArrayOutputStream(payloadData.length + 5);
		if (compressionEnabled) writeVarInt(payload, dataLength);
		payload.write(payloadData, 0, payloadData.length);
		byte[] payloadBytes = payload.toByteArray();
		ByteArrayOutputStream frame = new ByteArrayOutputStream(payloadBytes.length + 5);
		writeVarInt(frame, payloadBytes.length);
		frame.write(payloadBytes, 0, payloadBytes.length);
		return frame.toByteArray();
	}

	private static void writeVarInt(ByteArrayOutputStream out, int value) {
		while ((value & ~0x7F) != 0) {
			out.write((value & 0x7F) | 0x80);
			value >>>= 7;
		}
		out.write(value);
	}

	private static byte[] deflate(byte[] data) {
		Deflater deflater = new Deflater();
		try {
			deflater.setInput(data);
			deflater.finish();
			ByteArrayOutputStream out = new ByteArrayOutputStream(Math.max(64, data.length / 2));
			byte[] chunk = new byte[8192];
			while (!deflater.finished()) {
				int n = deflater.deflate(chunk);
				if (n == 0) break;
				out.write(chunk, 0, n);
			}
			return out.toByteArray();
		} finally {
			deflater.end();
		}
	}

	private static byte[] inflate(byte[] compressed, int expectedLength) {
		Inflater inflater = new Inflater();
		try {
			inflater.setInput(compressed);
			byte[] out = new byte[expectedLength];
			int total = 0;
			while (total < expectedLength) {
				int n = inflater.inflate(out, total, expectedLength - total);
				if (n == 0) {
					if (inflater.finished() || inflater.needsInput() || inflater.needsDictionary()) break;
				}
				total += n;
			}
			if (total != expectedLength) {
				throw new IllegalArgumentException("Compressed packet inflated to " + total + " bytes, expected " + expectedLength);
			}
			return out;
		} catch (DataFormatException e) {
			throw new IllegalArgumentException("Bad compressed packet data", e);
		} finally {
			inflater.end();
		}
	}
}
