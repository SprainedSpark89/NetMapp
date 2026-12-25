package io.github.SprainedSpark89.netmapp.version.base;

/**
 * A single item instance (item type + stack data) for making new instances and for inventory stacks.
 */
public class Item {
	/** Numeric item id for the source version. */
	public long itemId;
	public String itemIdString;
	public String itemName;
	/** Internal remap id; positive (blocks referenced as items use {@link Block#inventoryId()}). */
	public long internalId;
	public int amount = 1;
	public int damage;
	public Nbt nbt; // TODO make more general term as Components exist in later versions, replacing NBT
	public ItemProperties props; // Good to have for remapping
	public ItemTexture textureInfo; // Not really the best, but its a "if it comes down to it" kind of thing

	public IDable toReference() {
		return IDable.ofItem(this);
	}

	public static class ItemProperties {
		public boolean hasDurability;
		public int maxDurability;
		public boolean canBeBroken;
		public Object specialProps; // like Fishing Rods, hoes, shears, bows, etc.
		public String sourceVersion; // behavior of certain things can change between versions
		public String sourceEdition; // behavior of certain things can change between editions
	}

	public static class ItemTexture {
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
