package io.github.SprainedSpark89.netmapp.version.base;

/**
 * Generic reference that can point at either a block or an item (drops, effective tools, equipment
 * slots, ...).
 *
 * <p>Numeric id convention (Bedrock-style): items use positive {@link #numID} values; blocks are
 * referenced with a negative id equal to {@code -Block.internalId}. Chunk palettes keep
 * {@link Block#internalId} positive - only inventory / item style references flip the sign.
 */
public class IDable {
	public long numID;
	public String stringID;

	public IDable() {
	}

	public IDable(long numID, String stringID) {
		this.numID = numID;
		this.stringID = stringID;
	}

	/** Negative reference for a block used in inventory / item data. */
	public static IDable ofBlock(Block block) {
		return new IDable(block.inventoryId(), block.blockIdString);
	}

	/** Positive reference for an item. */
	public static IDable ofItem(Item item) {
		return new IDable(item.internalId, item.itemIdString);
	}

	/** True when this reference points at a block (negative internal id). */
	public boolean isBlock() {
		return numID < 0;
	}

	/** True when this reference points at an item (positive internal id). */
	public boolean isItem() {
		return numID > 0;
	}

	public String getOrigin() {
		if (stringID == null) return "";
		int colon = stringID.indexOf(':');
		return colon < 0 ? "minecraft" : stringID.substring(0, colon);
	}

	public String getName() {
		if (stringID == null) return "";
		int colon = stringID.indexOf(':');
		return colon < 0 ? stringID : stringID.substring(colon + 1);
	}
}
