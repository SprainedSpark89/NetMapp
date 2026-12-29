package io.github.SprainedSpark89.netmapp.version.base;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/**
 * Wire value of a modern (1.7+) item stack field ({@code PacketByteBuf.readItem()} /
 * {@code writeItem()}). The encoding changed once, so the packet's protocol number
 * decides which form is read/written:
 *
 * <p><b>Protocol 172..345 (1.7.2 .. 17w46a)</b>
 * <pre>
 *   short itemId        (-1 / negative = empty stack)
 *   if itemId &gt;= 0:
 *     byte amount
 *     short damage
 *     NBT   (protocol &lt;= 27, 1.7.x .. 14w28a: short length + gzip-compressed named
 *            tag, short -1 when absent; protocol 28+ (14w28b .. 17w46a): named tag,
 *            single 0 byte when absent)
 * </pre>
 *
 * <p><b>Protocol 346..401 (17w47a .. 1.13.1)</b>
 * <pre>
 *   short itemId        (-1 / negative = empty stack)
 *   if itemId &gt;= 0:
 *     byte amount
 *     NBT   (named tag, single 0 byte when absent) - the short damage field was removed
 * </pre>
 *
 * <p><b>Protocol 402..765 (1.13.2-pre1 .. 1.20.4)</b>
 * <pre>
 *   boolean present     (one byte, 0 = empty stack)
 *   if present:
 *     VarInt itemId
 *     byte amount
 *     NBT   (named tag, single 0 byte when absent)
 * </pre>
 *
 * <p><b>Protocol &gt;= 766 (1.20.5, snapshot 24w09a and newer)</b>
 * <pre>
 *   VarInt count        (0 = empty stack)
 *   if count &gt; 0:
 *     VarInt itemId
 *     DataComponentPatch (VarInt addedComponents, VarInt removedComponents,
 *                         addedEntries..., removedEntryComponentId...)
 * </pre>
 *
 * Component values are not modelled by NetMapp yet. Reading records the item id and count and
 * only consumes patch headers when present (plus removed ids when there are no added values);
 * this is sufficient for the packet fields NetMapp generates/parses where the stack is the last
 * field, because the frame decoder isolates each packet payload. Writing emits an empty patch.
 *
 * The damage field only exists in the oldest form (protocol &lt; 346); 346..401 still use the
 * short item id but dropped the damage short, 402+ replaced the whole layout, and 766+ replaced
 * amount/NBT with count/components.
 */
public final class ItemStackData {

	/** Shared value for an absent stack; use {@link #isEmpty()} rather than identity checks. */
	public static final ItemStackData EMPTY = new ItemStackData(-1, 0, 0, null);

	/** Protocol 346 = 17w47a, where readItem/writeItem dropped the short damage field. */
	public static final int NO_DAMAGE_PROTOCOL = 346;

	/** Protocol 402 = 1.13.2-pre1, where readItem/writeItem switched to boolean + VarInt id. */
	public static final int NEW_FORMAT_PROTOCOL = 402;

	/** Protocol 766 = 1.20.5, where ItemStack switched to count + item id + DataComponentPatch. */
	public static final int COMPONENT_PROTOCOL = 766;

	/** First snapshot (24w09a) using the 1.20.5 data-component ItemStack wire format. */
	public static final int COMPONENT_SNAPSHOT_PROTOCOL = 1_073_742_002;

	/** Item id, or a negative value when the stack is empty. */
	public final int id;
	/** Stack size (wire byte). */
	public final int amount;
	/** Damage value, only present in the old encoding (0 in the new one). */
	public final int damage;
	/** NBT tag, null when absent. */
	public final Nbt nbt;

	public ItemStackData(int id, int amount, int damage, Nbt nbt) {
		this.id = id;
		this.amount = amount;
		this.damage = damage;
		this.nbt = nbt;
	}

	public boolean isEmpty() {
		return id < 0;
	}

	/** True when the protocol's readItem() uses the boolean + VarInt id form. */
	public static boolean newFormat(int protocol) {
		return protocol >= NEW_FORMAT_PROTOCOL && !componentFormat(protocol);
	}

	/** True when the protocol's ItemStack wire is count + item id + DataComponentPatch. */
	public static boolean componentFormat(int protocol) {
		return (protocol >= COMPONENT_PROTOCOL && protocol < 1_000_000)
				|| protocol >= COMPONENT_SNAPSHOT_PROTOCOL;
	}

	/** Reads one item stack using the encoding of the given protocol number. */
	public static ItemStackData read(ByteBuffer buf, int protocol) {
		if (componentFormat(protocol)) {
			int count = Utils.readVarInt(buf);
			if (count <= 0) return EMPTY;
			int id = Utils.readVarInt(buf);
			// DataComponentPatch: addedCount, removedCount, added entries..., removed ids...
			// If the patch is not empty, stop after the counts (or after skipping removed ids when
			// no added values exist). The stack is the last field in the inventory packets NetMapp
			// consumes/generates, so unused trailing frame bytes are harmless; non-empty added
			// component values would need per-component codecs NetMapp does not model yet.
			if (buf.remaining() > 0) {
				int added = Utils.readVarInt(buf);
				int removed = Utils.readVarInt(buf);
				if (added == 0 && removed > 0) {
					for (int i = 0; i < removed && buf.remaining() > 0; i++) Utils.readVarInt(buf);
				}
			}
			return new ItemStackData(id, count, 0, null);
		}
		if (newFormat(protocol)) {
			need(buf, 1);
			if (buf.get() == 0) return EMPTY;
			int id = Utils.readVarInt(buf);
			need(buf, 1);
			int amount = buf.get();
			Nbt nbt = Nbt.readWire(buf, protocol);
			return new ItemStackData(id, amount, 0, nbt);
		}
		need(buf, 2);
		short id = buf.getShort();
		if (id < 0) return EMPTY;
		need(buf, 1);
		int amount = buf.get();
		if (protocol >= NO_DAMAGE_PROTOCOL) {
			// 17w47a .. 1.13.1: short id + byte amount + NBT, no damage short.
			Nbt nbt = Nbt.readWire(buf, protocol);
			return new ItemStackData(id & 0xFFFF, amount, 0, nbt);
		}
		need(buf, 2);
		short damage = buf.getShort();
		Nbt nbt = Nbt.readWire(buf, protocol);
		return new ItemStackData(id & 0xFFFF, amount, damage & 0xFFFF, nbt);
	}

	/** Writes one item stack using the encoding of the given protocol number. */
	public static void write(ByteBuffer out, ItemStackData item, int protocol) {
		if (item == null) item = EMPTY;
		if (componentFormat(protocol)) {
			if (item.isEmpty() || item.amount <= 0) {
				Utils.writeVarInt(out, 0);
				return;
			}
			Utils.writeVarInt(out, item.amount);
			Utils.writeVarInt(out, item.id);
			Utils.writeVarInt(out, 0); // added components
			Utils.writeVarInt(out, 0); // removed components
			return;
		}
		if (newFormat(protocol)) {
			if (item.isEmpty()) {
				out.put((byte) 0);
				return;
			}
			out.put((byte) 1);
			Utils.writeVarInt(out, item.id);
			out.put((byte) item.amount);
			Nbt.writeWire(out, item.nbt, protocol);
		} else if (protocol >= NO_DAMAGE_PROTOCOL) {
			// 17w47a .. 1.13.1: short id + byte amount + NBT, no damage short.
			if (item.isEmpty()) {
				out.putShort((short) -1);
				return;
			}
			out.putShort((short) item.id);
			out.put((byte) item.amount);
			Nbt.writeWire(out, item.nbt, protocol);
		} else {
			if (item.isEmpty()) {
				out.putShort((short) -1);
				return;
			}
			out.putShort((short) item.id);
			out.put((byte) item.amount);
			out.putShort((short) item.damage);
			Nbt.writeWire(out, item.nbt, protocol);
		}
	}

	@Override
	public String toString() {
		if (isEmpty()) return "empty";
		StringBuilder sb = new StringBuilder();
		sb.append("id=").append(id).append(", count=").append(amount).append(", damage=").append(damage);
		sb.append(", nbt=").append(nbt == null ? "null" : nbt.snbt());
		return sb.toString();
	}

	private static void need(ByteBuffer buf, int n) {
		if (buf.remaining() < n) throw new BufferUnderflowException();
	}
}
