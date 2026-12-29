package io.github.SprainedSpark89.netmapp.version.base;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Serialises packet ids and field values back to bytes, mirroring what
 * {@code NetMapp.parseArgs} reads (and what PacketGen's specs describe).
 *
 * <p>Wire conventions:
 * <ul>
 *   <li>Packet id: one byte for legacy versions, VarInt for 1.7+ ({@link Packet#isModern()}).</li>
 *   <li>String: VarInt length + UTF-8 for modern packets, short length + UTF-8 for legacy.</li>
 *   <li>byte[]: VarInt length + bytes for modern packets; legacy follows NetMapp's read
 *       rules (short length prefix, unless the packet also has a short[] arg or is
 *       tileEntityData, in which case the bytes are raw; worldChunk payloads are raw bytes
 *       sized by their compressedSize field).</li>
 *   <li>{@link DefinedPacket.Bytes}: raw bytes, no length prefix (rest of the buffer).</li>
 *   <li>int[]: VarInt count + VarInt elements. long[]: VarInt count + longs.</li>
 *   <li>{@link DefinedPacket.NBT}: {@link Nbt#writeWire(ByteBuffer, Nbt, int)} (1.7.x uses
 *       short length + gzip, 14w28b+ uses a raw named tag / single TAG_End).</li>
 *   <li>{@link DefinedPacket.ItemStack}: {@link ItemStackData#write(ByteBuffer, ItemStackData, int)}
 *       using the packet's owning version protocol number.</li>
 * </ul>
 *
 * Fields typed {@link DefinedPacket.TODO} have no reader or writer yet and throw
 * {@link UnsupportedOperationException}.
 */
public final class PacketWriter {

	private PacketWriter() {
	}

	/** Writes id + args into a fresh buffer, growing it on overflow for large packets (e.g. 1.8+ chunk bulk). */
	public static byte[] writePacket(Packet packet, List<?> values) {
		int capacity = 65536;
		while (true) {
			ByteBuffer out = ByteBuffer.allocate(capacity);
			try {
				writePacket(out, packet, values);
				byte[] arr = new byte[out.position()];
				out.flip();
				out.get(arr);
				return arr;
			} catch (java.nio.BufferOverflowException e) {
				if (capacity >= 256 * 1024 * 1024) throw e;
				capacity *= 2;
			}
		}
	}

	/** Convenience: writes id + args from a parsed packet (the values a previous read produced). */
	public static byte[] writePacket(Packet packet, ParsedPacket parsed) {
		return writePacket(packet, parsed.values);
	}

	/** Convenience: writes id + args from a parsed packet into {@code out}. */
	public static void writePacket(ByteBuffer out, Packet packet, ParsedPacket parsed) {
		writePacket(out, packet, parsed.values);
	}

	/** Writes the packet id followed by its args (values in {@link Packet#args} order). */
	public static void writePacket(ByteBuffer out, Packet packet, List<?> values) {
		if (packet.isModern()) Utils.writeVarInt(out, packet.packetID);
		else out.put((byte) packet.packetID);
		writeArgs(out, packet, values);
	}

	/** Writes only the packet body (no id byte). Handles packets with a {@link SpecialRead} sequence. */
	@SuppressWarnings("unchecked")
	public static void writeArgs(ByteBuffer out, Packet packet, List<?> values) {
		if (values == null) {
			throw new IllegalArgumentException("Packet " + packet.getClass().getSimpleName() + " ("
					+ packet.packetType + ") has no values");
		}
		if (values.size() == 1 && values.get(0) instanceof DefinedPacket.RawBody) {
			out.put(((DefinedPacket.RawBody) values.get(0)).data);
			return;
		}
		if (packet.layout != null) {
			packet.layout.write(out, packet, values);
			return;
		}
		boolean special = packet.read != null && packet.read.hasSpecialReadSequence;
		if (!special && values.size() != packet.args.size()) {
			throw new IllegalArgumentException("Packet " + packet.getClass().getSimpleName() + " ("
					+ packet.packetType + ") expects " + packet.args.size() + " values, got " + values.size());
		}
		boolean modern = packet.isModern();
		int regular = special ? Math.min(packet.read.argTransfer, packet.args.size()) : packet.args.size();
		if (special && values.size() < regular) {
			throw new IllegalArgumentException("Packet " + packet.getClass().getSimpleName() + " ("
					+ packet.packetType + ") expects at least " + regular + " leading values, got " + values.size());
		}
		for (int i = 0; i < regular; i++) {
			writeValue(out, packet, packet.args.get(i), values.get(i), modern);
		}
		if (special) {
			if (!packet.write(out, (List<Object>) values, regular)) {
				throw new UnsupportedOperationException("Packet " + packet.getClass().getSimpleName() + " ("
						+ packet.packetType + ") has a special read but no special write");
			}
		}
	}

	// ------------------------------------------------------- special-read helpers

	/**
	 * Writes one legacy-encoded value: primitives, boolean, String (short length + UTF-8, or
	 * UTF-16BE chars for Beta 1.5+) or byte[] (short length + bytes).
	 */
	public static void writeSimple(ByteBuffer out, Class<?> type, Object value) {
		writeSimple(out, type, value, false);
	}

	/** Version-aware {@link #writeSimple(ByteBuffer, Class, Object)} using the packet's string encoding. */
	public static void writeSimple(ByteBuffer out, Class<?> type, Object value, Packet packet) {
		writeSimple(out, type, value, PacketCodec.usesLegacyUtf16Strings(packet));
	}

	private static void writeSimple(ByteBuffer out, Class<?> type, Object value, boolean utf16Strings) {
		if (value == null) throw new IllegalArgumentException("null value for field type " + type);
		if (type == Byte.TYPE) {
			out.put(((Number) value).byteValue());
		} else if (type == Boolean.TYPE) {
			boolean b = value instanceof Boolean ? ((Boolean) value).booleanValue() : ((Number) value).byteValue() != 0;
			out.put((byte) (b ? 1 : 0));
		} else if (type == Short.TYPE) {
			out.putShort(((Number) value).shortValue());
		} else if (type == Integer.TYPE) {
			out.putInt(((Number) value).intValue());
		} else if (type == Long.TYPE) {
			out.putLong(((Number) value).longValue());
		} else if (type == Float.TYPE) {
			out.putFloat(((Number) value).floatValue());
		} else if (type == Double.TYPE) {
			out.putDouble(((Number) value).doubleValue());
		} else if (type == Character.TYPE) {
			out.putChar(((Character) value).charValue());
		} else if (type == String.class) {
			String s = (String) value;
			if (utf16Strings) {
				// Beta 1.5 - 1.6.x: short character count + UTF-16BE chars
				out.putShort((short) s.length());
				for (int i = 0; i < s.length(); i++) out.putChar(s.charAt(i));
			} else {
				byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
				out.putShort((short) bytes.length);
				out.put(bytes);
			}
		} else if (type == byte[].class) {
			byte[] bytes = (byte[]) value;
			out.putShort((short) bytes.length);
			out.put(bytes);
		} else {
			throw new IllegalArgumentException("No simple writer for field type " + type);
		}
	}

	/** Metadata entries (header byte = type<<5 | id, 0x7F terminator) used by AddEntity / EntityDataSync / spawn packets. */
	public static void writeMetadataEntries(ByteBuffer out, Object[] entries) {
		writeMetadataEntries(out, entries, null, false);
	}

	/** Version-aware {@link #writeMetadataEntries(ByteBuffer, Object[])} using the packet's string encoding. */
	public static void writeMetadataEntries(ByteBuffer out, Object[] entries, Packet packet) {
		writeMetadataEntries(out, entries, packet, PacketCodec.usesLegacyUtf16Strings(packet));
	}

	private static void writeMetadataEntries(ByteBuffer out, Object[] entries, Packet packet, boolean utf16Strings) {
		if (entries != null) {
			for (Object o : entries) {
				Object[] entry = (Object[]) o;
				int type = ((Number) entry[0]).intValue();
				int id = ((Number) entry[1]).intValue();
				out.put((byte) (((type & 7) << 5) | (id & 31)));
				Object v = entry[2];
				switch (type) {
				case 0: out.put(((Number) v).byteValue()); break;
				case 1: out.putShort(((Number) v).shortValue()); break;
				case 2: out.putInt(((Number) v).intValue()); break;
				case 3: out.putFloat(((Number) v).floatValue()); break;
				case 4: writeSimple(out, String.class, v, utf16Strings); break;
				case 5: {
					Object[] item = (Object[]) v;
					short itemId = ((Number) item[0]).shortValue();
					out.putShort(itemId);
					if (itemId >= 0) {
						out.put(((Number) item[1]).byteValue());
						out.putShort(((Number) item[2]).shortValue());
						// 1.0+ (protocol 19+) metadata slot items carry the short NBT length
						// (-1 when absent); beta 1.8 metadata items end after damage.
						if (packet != null && packet.ownerVersion != null
								&& packet.ownerVersion.protocolNumber >= 19) {
							writeLegacyItemNbt(out, packet, itemId, null);
						}
					}
					break;
				}
				case 6: {
					int[] vec = (int[]) v;
					out.putInt(vec[0]);
					out.putInt(vec[1]);
					out.putInt(vec[2]);
					break;
				}
				default:
					throw new IllegalArgumentException("Unknown metadata type " + type);
				}
			}
		}
		out.put((byte) 127);
	}

	/** Inventory item arrays: (short itemId, [byte amount, short damage]) per slot. */
	public static void writeItemArray(ByteBuffer out, short[] itemIDs, byte[] amount, short[] damage) {
		for (int i = 0; i < itemIDs.length; i++) {
			out.putShort(itemIDs[i]);
			if (itemIDs[i] >= 0) {
				out.put(amount[i]);
				out.putShort(damage[i]);
			}
		}
	}

	/** Inventory item arrays with optional trailing NBT per item (short nbtLength + bytes when nbt[i] != null). */
	public static void writeItemNbtArray(ByteBuffer out, short[] itemIDs, byte[] amount, short[] damage,
			short[] nbtSize, byte[][] nbt) {
		for (int i = 0; i < itemIDs.length; i++) {
			out.putShort(itemIDs[i]);
			if (itemIDs[i] >= 0) {
				out.put(amount[i]);
				out.putShort(damage[i]);
				if (nbt != null && nbt[i] != null) {
					out.putShort((short) nbt[i].length);
					out.put(nbt[i]);
				} else {
					// Unconditional NBT item stacks (protocol 30+) use short -1 for "no tag".
					out.putShort((short) -1);
				}
			}
		}
	}

	/** One item stack tail (written only when the item id was >= 0): amount, damage, optional short-prefixed NBT. */
	public static void writeItemStackTail(ByteBuffer out, byte amount, Number damage, boolean shortDamage, byte[] nbt) {
		out.put(amount);
		if (shortDamage) out.putShort(damage.shortValue());
		else out.put(damage.byteValue());
		if (nbt != null) {
			out.putShort((short) nbt.length);
			out.put(nbt);
		}
	}

	/** Writes an item stack's optional NBT tail (short length + bytes, -1 for null) when the version/item includes it. */
	public static void writeLegacyItemNbt(ByteBuffer out, Packet packet, int itemId, byte[] nbt) {
		if (!PacketCodec.legacyItemHasNbt(packet, itemId)) return;
		if (nbt == null) {
			out.putShort((short) -1);
			return;
		}
		out.putShort((short) nbt.length);
		out.put(nbt);
	}

	/**
	 * Writes amount + damage + NBT tail. Uses {@link #writeLegacyItemNbt(ByteBuffer, Packet, int, byte[])}
	 * so conditional-NBT versions only write NBT for damageable items, while protocol 30+ writes
	 * the short length for every item (short -1 for null).
	 */
	public static void writeLegacyItemStackTail(ByteBuffer out, Packet packet, int itemId, byte amount, Number damage,
			boolean shortDamage, byte[] nbt) {
		out.put(amount);
		if (shortDamage) out.putShort(damage.shortValue());
		else out.put(damage.byteValue());
		writeLegacyItemNbt(out, packet, itemId, nbt);
	}

	/** Writes a single field value using the conventions of the given packet's protocol family. */
	public static void writeValue(ByteBuffer out, Packet packet, Class<?> type, Object value, boolean modern) {
		if (value == null) {
			if (type == DefinedPacket.NBT.class) {
				int protocol = packet.ownerVersion == null ? 0 : packet.ownerVersion.protocolNumber;
				Nbt.writeWire(out, null, protocol); // 1.7: short -1; 1.8+: single TAG_End byte
				return;
			}
			throw new IllegalArgumentException("null value for field type " + type);
		}
		boolean classic = packet.ownerVersion != null && "classic".equals(packet.ownerVersion.networkType);
		if (type == Byte.TYPE) {
			out.put(((Number) value).byteValue());
		} else if (type == Boolean.TYPE) {
			boolean b = value instanceof Boolean ? ((Boolean) value).booleanValue() : ((Number) value).byteValue() != 0;
			out.put((byte) (b ? 1 : 0));
		} else if (type == Short.TYPE) {
			out.putShort(((Number) value).shortValue());
		} else if (type == Integer.TYPE) {
			out.putInt(((Number) value).intValue());
		} else if (type == Long.TYPE) {
			out.putLong(((Number) value).longValue());
		} else if (type == Float.TYPE) {
			out.putFloat(((Number) value).floatValue());
		} else if (type == Double.TYPE) {
			out.putDouble(((Number) value).doubleValue());
		} else if (type == Character.TYPE) {
			out.putChar(((Character) value).charValue());
		} else if (type == DefinedPacket.VarInt.class) {
			Utils.writeVarInt(out, ((Number) value).intValue());
		} else if (type == DefinedPacket.VarLong.class) {
			Utils.writeVarLong(out, ((Number) value).longValue());
		} else if (type == String.class) {
			String s = (String) value;
			if (classic) {
				// classic strings are fixed 64-byte, NUL padded fields
				byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
				byte[] fixed = new byte[PacketCodec.CLASSIC_STRING_LENGTH];
				System.arraycopy(bytes, 0, fixed, 0, Math.min(bytes.length, fixed.length));
				out.put(fixed);
			} else if (modern) {
				byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
				Utils.writeVarInt(out, bytes.length);
				out.put(bytes);
			} else if (PacketCodec.usesLegacyUtf16Strings(packet)) {
				// Beta 1.5 - 1.6.x: short character count + UTF-16BE chars
				out.putShort((short) s.length());
				for (int i = 0; i < s.length(); i++) out.putChar(s.charAt(i));
			} else {
				// pre-1.5 legacy: short byte length + UTF-8
				byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
				out.putShort((short) bytes.length);
				out.put(bytes);
			}
		} else if (type == byte[].class) {
			byte[] bytes = value == null ? new byte[0] : (byte[]) value;
			if (classic) {
				// classic arrays are fixed 1024-byte fields
				byte[] fixed = new byte[PacketCodec.CLASSIC_ARRAY_LENGTH];
				System.arraycopy(bytes, 0, fixed, 0, Math.min(bytes.length, fixed.length));
				out.put(fixed);
			} else if (modern) {
				Utils.writeVarInt(out, bytes.length);
				out.put(bytes);
			} else if (packet.packetType == PacketType.worldChunk) {
				// Raw compressed chunk payload: its length is the compressedSize field written just before.
				out.put(bytes);
			} else {
				if (!packet.args.contains(short[].class) && packet.packetType != PacketType.blockEntityUpdate) {
					out.putShort((short) bytes.length);
				}
				out.put(bytes);
			}
		} else if (type == DefinedPacket.Bytes.class) {
			out.put((byte[]) value);
		} else if (type == DefinedPacket.LpVec3.class) {
			out.put(value instanceof byte[] ? (byte[]) value : new byte[] { 0 });
		} else if (type == DefinedPacket.TODO.class) {
			// Some 26.x tables still describe unresolved fields as TODO. Synthetic packets may
			// provide their already-encoded wire bytes for such a slot (e.g. the GameProfile in
			// 26.1/26.2 loginSuccess).
			if (value instanceof byte[]) out.put((byte[]) value);
			else if (value instanceof DefinedPacket.RawBody) out.put(((DefinedPacket.RawBody) value).data);
			else throw new UnsupportedOperationException("No writer for unresolved TODO field in "
					+ packet.packetType + " (" + packet.ownerVersion + ")");
		} else if (type == short[].class) {
			for (short s : (short[]) value) out.putShort(s);
		} else if (type == int[].class) {
			int[] arr = (int[]) value;
			Utils.writeVarInt(out, arr.length);
			for (int v : arr) Utils.writeVarInt(out, v);
		} else if (type == long[].class) {
			long[] arr = (long[]) value;
			Utils.writeVarInt(out, arr.length);
			for (long v : arr) out.putLong(v);
		} else if (type == DefinedPacket.NBT.class) {
			int protocol = packet.ownerVersion == null ? 0 : packet.ownerVersion.protocolNumber;
			Nbt.writeWire(out, (Nbt) value, protocol);
		} else if (type == DefinedPacket.ItemStack.class) {
			int protocol = packet.ownerVersion == null ? 0 : packet.ownerVersion.protocolNumber;
			ItemStackData.write(out, (ItemStackData) value, protocol);
		} else {
			throw new UnsupportedOperationException("No writer for field type " + type.getName());
		}
	}
}
