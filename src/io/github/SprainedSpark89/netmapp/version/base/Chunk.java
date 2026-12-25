package io.github.SprainedSpark89.netmapp.version.base;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

/**
 * A chunk (or the whole classic world if it is treated as one chunk) with a block palette.
 *
 * <p>The block data is stored as 4-bit hex digits packed into longs: every nibble is the palette
 * entry number of one block, so one {@code long} holds 16 blocks. Use {@link #getPaletteIndex(int)}
 * and {@link #setPaletteIndex(int, int)} for nibble access.
 *
 * <p>The other chunk arrays live alongside it: decoded column heightmaps (the plain
 * {@link #heightmap} plus the named modern {@link #heightmaps}), column {@link #biomes}, and packed
 * 4-bit {@link #blockLight} / {@link #skyLight}. Their sizes follow the chunk dimensions instead of
 * being fixed, because different versions/conditions store different chunk sizes. The packed 9-bit
 * heightmap helpers mirror the Anvil heightmap decoder in MCEdit.
 */
public class Chunk {
	/** 4-bit nibbles per long. */
	public static final int BLOCKS_PER_LONG = 16;
	/** Bit width of one packed heightmap entry. */
	public static final int HEIGHTMAP_BITS = 9;

	/** Packed 4-bit palette indices; 16 blocks per long. */
	public long[] chunkData;
	public int width, height, length; // could change, a classic world is considered 1 chunk, at least i think it should be, 1024 bytes per packet would be like 2 render sections if chunks were read like that. blah blah blah rant.
	public Map<Long, Block> palette = new HashMap<Long, Block>();
	public List<TileEntity> tileEntities = new ArrayList<TileEntity>();
	// Entities are not part of chunk data; they are tracked separately via Entity (spawn/despawn packets).

	/** Column heights, indexed by {@code x + z * width}; length = width * length. */
	public int[] heightmap = new int[0];
	/** Named modern heightmaps (WORLD_SURFACE, OCEAN_FLOOR, MOTION_BLOCKING, ...), decoded like {@link #heightmap}. */
	public Map<String, int[]> heightmaps = new LinkedHashMap<String, int[]>();
	/** Biome ids for each column, indexed by {@code x + z * width}; length = width * length. */
	public byte[] biomes = new byte[0];
	/** Packed 4-bit block light, two blocks per byte (even index in the low nibble). */
	public byte[] blockLight = new byte[0];
	/** Packed 4-bit sky light, two blocks per byte (even index in the low nibble). */
	public byte[] skyLight = new byte[0];

	public Chunk() {
	}

	/** Creates a chunk with the given dimensions and column arrays sized to {@code width * length}. */
	public Chunk(int width, int height, int length) {
		this.width = width;
		this.height = height;
		this.length = length;
		int columns = columnCount();
		this.heightmap = new int[columns];
		this.biomes = new byte[columns];
	}

	/** Number of columns (width * length) used by {@link #heightmap} and {@link #biomes}. */
	public int columnCount() {
		return Math.max(0, width * length);
	}

	/** Number of blocks (width * height * length) covered by the chunk arrays. */
	public int blockCount() {
		return Math.max(0, width * height * length);
	}

	public int getPaletteIndex(int blockIndex) {
		if (blockIndex < 0) throw new IndexOutOfBoundsException("blockIndex " + blockIndex);
		int longIndex = blockIndex / BLOCKS_PER_LONG;
		if (chunkData == null || longIndex >= chunkData.length) return 0;
		int shift = (blockIndex % BLOCKS_PER_LONG) * 4;
		return (int) ((chunkData[longIndex] >>> shift) & 0xFL);
	}

	public void setPaletteIndex(int blockIndex, int paletteIndex) {
		if (blockIndex < 0) throw new IndexOutOfBoundsException("blockIndex " + blockIndex);
		if (paletteIndex < 0 || paletteIndex > 0xF) throw new IllegalArgumentException("Palette index must fit in a hex digit (0-15): " + paletteIndex);
		int longIndex = blockIndex / BLOCKS_PER_LONG;
		if (chunkData == null) chunkData = new long[longIndex + 1];
		else if (longIndex >= chunkData.length) chunkData = Arrays.copyOf(chunkData, longIndex + 1);
		int shift = (blockIndex % BLOCKS_PER_LONG) * 4;
		chunkData[longIndex] = (chunkData[longIndex] & ~(0xFL << shift)) | (((long) paletteIndex & 0xFL) << shift);
	}

	/** Block at a block index from the palette, or palette entry 0 when the index is missing. */
	public Block getBlock(int blockIndex) {
		Block block = palette.get((long) getPaletteIndex(blockIndex));
		return block != null ? block : palette.get(0L);
	}

	// ---- 4-bit nibble arrays (light and similar) ----

	/** Reads a 4-bit nibble; missing array/index reads as 0. Even indices use the low nibble. */
	public static int getNibble(byte[] data, int index) {
		if (index < 0) throw new IndexOutOfBoundsException("index " + index);
		int byteIndex = index >>> 1;
		if (data == null || byteIndex >= data.length) return 0;
		int value = data[byteIndex] & 0xFF;
		return (index & 1) == 0 ? (value & 0x0F) : (value >>> 4);
	}

	/** Writes a 4-bit nibble (0-15), growing (and returning) the array when needed. */
	public static byte[] setNibble(byte[] data, int index, int value) {
		if (index < 0) throw new IndexOutOfBoundsException("index " + index);
		if (value < 0 || value > 0x0F) throw new IllegalArgumentException("Nibble value must be 0-15: " + value);
		int byteIndex = index >>> 1;
		if (data == null) data = new byte[byteIndex + 1];
		else if (byteIndex >= data.length) data = Arrays.copyOf(data, byteIndex + 1);
		int old = data[byteIndex] & 0xFF;
		if ((index & 1) == 0) data[byteIndex] = (byte) ((old & 0xF0) | value);
		else data[byteIndex] = (byte) ((old & 0x0F) | (value << 4));
		return data;
	}

	public int getBlockLight(int blockIndex) {
		return getNibble(blockLight, blockIndex);
	}

	public void setBlockLight(int blockIndex, int level) {
		blockLight = setNibble(blockLight, blockIndex, level);
	}

	public int getSkyLight(int blockIndex) {
		return getNibble(skyLight, blockIndex);
	}

	public void setSkyLight(int blockIndex, int level) {
		skyLight = setNibble(skyLight, blockIndex, level);
	}

	// ---- packed 9-bit heightmaps ----

	/**
	 * Decodes packed 9-bit heightmap values, the same way MCEdit reads {@code Heightmaps}.
	 * Entries may span two longs (pre-1.16 layout, as in MCEdit).
	 */
	public static int[] unpackHeightmap(long[] packed, int count) {
		return unpackHeightmap(packed, count, false);
	}

	/**
	 * Decodes {@code count} packed 9-bit heightmap values. {@code padded} selects the 1.16+ per-long
	 * layout (7 entries per long) instead of the contiguous layout where entries may span longs.
	 */
	public static int[] unpackHeightmap(long[] packed, int count, boolean padded) {
		int[] values = new int[Math.max(0, count)];
		if (packed == null) return values;
		long mask = (1L << HEIGHTMAP_BITS) - 1L;
		if (padded) {
			int entriesPerLong = 64 / HEIGHTMAP_BITS; // 7
			for (int i = 0; i < values.length; i++) {
				int longIndex = i / entriesPerLong;
				if (longIndex >= packed.length) break;
				int shift = (i % entriesPerLong) * HEIGHTMAP_BITS;
				values[i] = (int) ((packed[longIndex] >>> shift) & mask);
			}
		} else {
			for (int i = 0; i < values.length; i++) {
				long bitIndex = (long) i * HEIGHTMAP_BITS;
				int longIndex = (int) (bitIndex >>> 6);
				if (longIndex >= packed.length) break;
				int shift = (int) (bitIndex & 63L);
				long value = packed[longIndex] >>> shift;
				if (shift + HEIGHTMAP_BITS > 64 && longIndex + 1 < packed.length) {
					value |= packed[longIndex + 1] << (64 - shift);
				}
				values[i] = (int) (value & mask);
			}
		}
		return values;
	}

	/** Packs 9-bit heightmap values into longs using the contiguous (pre-1.16) layout. */
	public static long[] packHeightmap(int[] values) {
		return packHeightmap(values, false);
	}

	/** Packs 9-bit heightmap values into longs, optionally using the padded (1.16+) layout. */
	public static long[] packHeightmap(int[] values, boolean padded) {
		int count = values == null ? 0 : values.length;
		long mask = (1L << HEIGHTMAP_BITS) - 1L;
		int entriesPerLong = 64 / HEIGHTMAP_BITS; // 7
		int length = padded
				? (count + entriesPerLong - 1) / entriesPerLong
				: (int) (((long) count * HEIGHTMAP_BITS + 63L) >>> 6);
		long[] packed = new long[Math.max(0, length)];
		if (values == null) return packed;
		for (int i = 0; i < count; i++) {
			int value = values[i];
			if (value < 0 || (value & ~mask) != 0) {
				throw new IllegalArgumentException("Heightmap value " + value + " at index " + i + " does not fit in " + HEIGHTMAP_BITS + " bits");
			}
			if (padded) {
				int longIndex = i / entriesPerLong;
				int shift = (i % entriesPerLong) * HEIGHTMAP_BITS;
				packed[longIndex] |= ((long) value & mask) << shift;
			} else {
				long bitIndex = (long) i * HEIGHTMAP_BITS;
				int longIndex = (int) (bitIndex >>> 6);
				int shift = (int) (bitIndex & 63L);
				if (shift + HEIGHTMAP_BITS <= 64) {
					packed[longIndex] |= ((long) value & mask) << shift;
				} else {
					int lowBits = 64 - shift;
					packed[longIndex] |= ((long) value & ((1L << lowBits) - 1L)) << shift;
					packed[longIndex + 1] |= ((long) value >>> lowBits) & ((1L << (HEIGHTMAP_BITS - lowBits)) - 1L);
				}
			}
		}
		return packed;
	}
}
