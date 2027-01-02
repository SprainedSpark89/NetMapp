package io.github.SprainedSpark89.netmapp.version.translation;

import java.util.Arrays;

/** Focused regression checks for the extracted stateless chunk payload codecs. */
public final class ChunkPayloadCodecTest {
	public static void main(String[] args) {
		testLegacy17To18RoundTrip();
		testZlibRoundTripAndMalformedInput();
		System.out.println("Chunk payload codec checks passed");
	}

	private static void testLegacy17To18RoundTrip() {
		int lowMask = 0x5;
		int upperMask = 0x4;
		boolean light = true;
		boolean full = true;
		byte[] source = new byte[ChunkPayloadCodec.size17Chunk(lowMask, upperMask, light, full)];
		int sectionCount = Integer.bitCount(lowMask);
		int lowBase = 0;
		int metaBase = sectionCount * 4096;
		int blockLightBase = metaBase + sectionCount * 2048;
		int skyLightBase = blockLightBase + sectionCount * 2048;
		int upperBase = skyLightBase + sectionCount * 2048;
		int upperIndex = 0;
		for (int section = 0; section < 16; section++) {
			if ((lowMask & (1 << section)) == 0) continue;
			int sectionIndex = Integer.bitCount(lowMask & ((1 << section) - 1));
			int blockBase = lowBase + sectionIndex * 4096;
			int metadataOffset = metaBase + sectionIndex * 2048;
			boolean hasUpper = (upperMask & (1 << section)) != 0;
			int upperOffset = upperBase + upperIndex * 2048;
			if (hasUpper) upperIndex++;
			for (int i = 0; i < 4096; i++) {
				source[blockBase + i] = (byte) ((i * 31 + section) & 0xFF);
				ChunkPayloadCodec.putNibble(source, metadataOffset, i, (i + section) & 0xF);
				if (hasUpper) ChunkPayloadCodec.putNibble(source, upperOffset, i, (i * 7 + section) & 0xF);
			}
		}
		for (int i = blockLightBase; i < upperBase; i++) source[i] = (byte) (i * 13);
		int biomeBase = upperBase + Integer.bitCount(upperMask) * 2048;
		for (int i = biomeBase; i < source.length; i++) source[i] = (byte) (i ^ 0xA5);

		byte[] as18 = ChunkPayloadCodec.convert17ChunkTo18(source, 0, lowMask, upperMask, light, full);
		require(as18 != null, "1.7 to 1.8 conversion rejected valid payload");
		int[] convertedUpperMask = new int[1];
		byte[] roundTrip = ChunkPayloadCodec.convert18ChunkTo17(as18, lowMask, full, light, convertedUpperMask);
		require(roundTrip != null, "1.8 to 1.7 conversion rejected valid payload");
		require(convertedUpperMask[0] == upperMask, "upper section mask changed");
		require(Arrays.equals(source, roundTrip), "round-trip changed chunk payload bytes");
		require(ChunkPayloadCodec.convert17ChunkTo18(Arrays.copyOf(source, source.length - 1), 0,
				lowMask, upperMask, light, full) == null,
				"invalid conversion input was unexpectedly accepted");
	}

	private static void testZlibRoundTripAndMalformedInput() {
		byte[] raw = new byte[4096];
		for (int i = 0; i < raw.length; i++) raw[i] = (byte) (i * 17);
		byte[] compressed = ChunkPayloadCodec.deflateZlib(raw);
		require(Arrays.equals(raw, ChunkPayloadCodec.inflateZlib(compressed, raw.length)), "zlib round-trip failed");
		require(ChunkPayloadCodec.inflateZlib(new byte[] { 1, 2, 3 }, raw.length) == null,
				"malformed zlib input should return null");
	}

	private static void require(boolean condition, String message) {
		if (!condition) throw new AssertionError(message);
	}
}
