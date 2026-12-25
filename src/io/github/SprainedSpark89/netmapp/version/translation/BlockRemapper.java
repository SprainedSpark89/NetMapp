package io.github.SprainedSpark89.netmapp.version.translation;

import java.io.ByteArrayOutputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Utils;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

/**
 * Block-id compatibility mapping for older targets, intended for the full translation path
 * (NOT the direct proxy, which must leave block ids untouched). Kept here for when that path
 * exists.
 *
 * <p>Alpha 1.2.0 added blocks 86..91 (pumpkin, bloodStone/netherrack, slowSand/soul sand,
 * lightStone/glowstone, portal, pumpkinLantern/jack-o-lantern). Older clients have {@code null} in
 * those {@code Block.blocksList} slots, so receiving one crashes them when a neighboring block
 * update or fluid tick looks up its material. For those older targets the ids are mapped to the
 * closest block that target already knows.
 */
public final class BlockRemapper {

	private BlockRemapper() {
	}

	/** Block ids introduced in Alpha 1.2.0, in order. */
	private static final int[] A120_ADDED = { 86, 87, 88, 89, 90, 91 };
	/** Safe substitutes that exist in every earlier client version. */
	private static final int[] A120_SUBSTITUTES = { 41, 1, 12, 41, 0, 41 };

	/**
	 * True when {@code targetVersion} predates Alpha 1.2.0 in registration/chronological order and
	 * therefore does not have the blocks added in that version.
	 */
	public static boolean lacksA120Blocks(Versions targetVersion) {
		if (targetVersion == null) return false;
		Versions a120 = Utils.getVersionByName("a1.2.0");
		if (a120 == null) return false;
		int targetIndex = Utils.versionList.indexOf(targetVersion);
		int sinceIndex = Utils.versionList.indexOf(a120);
		return targetIndex >= 0 && sinceIndex >= 0 && targetIndex < sinceIndex;
	}

	/** Remaps a single legacy block id for {@code targetVersion}; returns it unchanged if supported. */
	public static int remapId(int blockId, Versions targetVersion) {
		if (!lacksA120Blocks(targetVersion)) return blockId;
		for (int i = 0; i < A120_ADDED.length; i++) {
			if (A120_ADDED[i] == blockId) return A120_SUBSTITUTES[i];
		}
		return blockId;
	}

	/**
	 * Remaps block ids inside a legacy flat worldChunk payload (zlib-compressed blocks + metadata +
	 * light arrays, {@code x*y*z*5/2} bytes uncompressed; the first {@code x*y*z} bytes are the
	 * block ids). Sizes are the wire values (already minus one), as stored in the packet.
	 *
	 * @return the original array when nothing needed remapping (or the payload could not be
	 *         decoded), otherwise a newly compressed payload with updated sizes
	 */
	public static byte[] remapChunkData(byte[] compressedData, int sizeX, int sizeY, int sizeZ,
			Versions targetVersion) {
		if (compressedData == null || compressedData.length == 0 || !lacksA120Blocks(targetVersion)) {
			return compressedData;
		}
		long blocksX = (long) sizeX + 1L;
		long blocksY = (long) sizeY + 1L;
		long blocksZ = (long) sizeZ + 1L;
		if (blocksX <= 0 || blocksY <= 0 || blocksZ <= 0 || blocksX > 256 || blocksY > 256 || blocksZ > 256) {
			return compressedData;
		}
		long blockCountLong = blocksX * blocksY * blocksZ;
		long expectedLong = blockCountLong * 5L / 2L;
		if (blockCountLong > Integer.MAX_VALUE || expectedLong <= 0 || expectedLong > Integer.MAX_VALUE) {
			return compressedData;
		}
		byte[] raw = inflate(compressedData, (int) expectedLong);
		if (raw == null) return compressedData;
		boolean changed = false;
		int blockCount = (int) blockCountLong;
		for (int i = 0; i < blockCount; i++) {
			int id = raw[i] & 0xFF;
			int mapped = remapId(id, targetVersion);
			if (mapped != id) {
				raw[i] = (byte) mapped;
				changed = true;
			}
		}
		return changed ? deflate(raw) : compressedData;
	}

	/**
	 * Remaps an array of legacy block ids (e.g. the {@code blockIds} byte array of a
	 * {@link PacketType#blocksUpdate} packet).
	 *
	 * @return the original array when nothing needed remapping, otherwise a remapped copy
	 */
	public static byte[] remapBlockIds(byte[] blockIds, Versions targetVersion) {
		if (blockIds == null || blockIds.length == 0 || !lacksA120Blocks(targetVersion)) return blockIds;
		byte[] copy = null;
		for (int i = 0; i < blockIds.length; i++) {
			int id = blockIds[i] & 0xFF;
			int mapped = remapId(id, targetVersion);
			if (mapped != id) {
				if (copy == null) copy = blockIds.clone();
				copy[i] = (byte) mapped;
			}
		}
		return copy != null ? copy : blockIds;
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
			return total == expectedLength ? out : null;
		} catch (DataFormatException e) {
			return null;
		} finally {
			inflater.end();
		}
	}

	private static byte[] deflate(byte[] raw) {
		Deflater deflater = new Deflater();
		try {
			deflater.setInput(raw);
			deflater.finish();
			ByteArrayOutputStream out = new ByteArrayOutputStream(Math.max(64, raw.length / 2));
			byte[] buf = new byte[8192];
			while (!deflater.finished()) {
				int n = deflater.deflate(buf);
				if (n == 0) break;
				out.write(buf, 0, n);
			}
			return out.toByteArray();
		} finally {
			deflater.end();
		}
	}
}
