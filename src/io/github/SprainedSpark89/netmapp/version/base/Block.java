package io.github.SprainedSpark89.netmapp.version.base;

/**
 * A single block instance (block type + state data) as it appears in a chunk palette or in an
 * inventory/item reference.
 */
public class Block {
	/** Numeric block id for the source version. */
	public long blockId;
	public String blockIdString;
	public String blockName;
	/**
	 * Internal remap id. Positive while stored in chunk palettes; inventory/item references use the
	 * negated value (see {@link #inventoryId()} and {@link IDable#ofBlock(Block)}).
	 */
	public long internalId;
	public long damageValue;
	public Nbt nbt; // TODO make more general term as Components exist in later versions, replacing NBT
	public BlockProperties props; // Good to have for remapping
	public BlockTexture textureInfo; // Not really the best, but its a "if it comes down to it" kind of thing

	/** Negative internal id used when this block is referenced from inventory / item data. */
	public long inventoryId() {
		return -internalId;
	}

	public IDable toReference() {
		return IDable.ofBlock(this);
	}

	public static class BlockProperties {
		public int lightValue;
		public boolean breakable;
		public int opacity;
		public boolean hasTransparency;
		public IDable dropped;
		public float hardness;
		public boolean hasBlockEntity;
		public float blastResistance;
		public boolean canBeBroken;
		public IDable[] effectiveTools; // likely needed
		public Object specialProps; // like older tnt, infested blocks, signs (wax, unwax, blah)
		public String sourceVersion; // behavior of certain things can change between versions
		public String sourceEdition; // behavior of certain things can change between editions
	}

	public static class BlockTexture {
		public int averageColor;
		public int colorRange;
		public int innerquartileColorRange;
		public int outerQuartileColorRange;
		public int upperQuartileColorRange;
		public int lowerQuartileColorRange;
		public int mostUsedColor;
		public int leastUsedColor;
		public boolean animated; // TODO make the int -> int[] for animated textures if needed.
		public boolean hasTransparency;
	}
}
