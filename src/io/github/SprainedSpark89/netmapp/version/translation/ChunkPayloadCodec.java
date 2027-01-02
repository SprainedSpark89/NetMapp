package io.github.SprainedSpark89.netmapp.version.translation;

import java.io.ByteArrayOutputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/** Stateless byte-level conversions for legacy 1.7 chunk payloads. */
final class ChunkPayloadCodec {

	private ChunkPayloadCodec() {
	}

	/** Inflates a raw zlib stream to exactly {@code expectedLength} bytes. */
	static byte[] inflateZlib(byte[] compressed, int expectedLength) {
		if (compressed == null || expectedLength < 0) return null;
		byte[] out = new byte[expectedLength];
		Inflater inflater = new Inflater();
		int total = 0;
		try {
			inflater.setInput(compressed);
			while (total < expectedLength) {
				int n = inflater.inflate(out, total, expectedLength - total);
				if (n == 0) {
					if (inflater.finished() || inflater.needsInput() || inflater.needsDictionary()) break;
				}
				total += n;
			}
		} catch (DataFormatException e) {
			return null;
		} finally {
			inflater.end();
		}
		if (total < expectedLength) return null;
		return out;
	}

	static int nibbleAt(byte[] data, int offset, int index) {
		int b = data[offset + (index >> 1)] & 0xFF;
		return (index & 1) == 0 ? (b & 0xF) : ((b >> 4) & 0xF);
	}

	/** Inflated byte length of one 1.7 chunk's grouped section payload. */
	static int size17Chunk(int lowMask, int upperMask, boolean light, boolean full) {
		int lc = Integer.bitCount(lowMask);
		int uc = Integer.bitCount(upperMask);
		return lc * (4096 + 2048 + 2048) + (light ? lc * 2048 : 0) + uc * 2048 + (full ? 256 : 0);
	}

	/** Converts one inflated 1.7 chunk payload to the 1.8 section data layout. */
	static byte[] convert17ChunkTo18(byte[] inflated, int offset, int lowMask, int upperMask,
			boolean light, boolean full) {
		int lc = Integer.bitCount(lowMask);
		int uc = Integer.bitCount(upperMask);
		int lowerBase = offset;
		int metaBase = lowerBase + lc * 4096;
		int blockLightBase = metaBase + lc * 2048;
		int skyLightBase = blockLightBase + lc * 2048;
		int upperBase = skyLightBase + (light ? lc * 2048 : 0);
		int biomeBase = upperBase + uc * 2048;
		int end = biomeBase + (full ? 256 : 0);
		if (inflated == null || end > inflated.length) return null;
		ByteArrayOutputStream out = new ByteArrayOutputStream(
				lc * 8192 + lc * 2048 + (light ? lc * 2048 : 0) + (full ? 256 : 0));
		int sectionIndex = 0;
		int upperIndex = 0;
		byte[] states = new byte[8192];
		for (int section = 0; section < 16; section++) {
			if ((lowMask & (1 << section)) == 0) continue;
			int lowOff = lowerBase + sectionIndex * 4096;
			int metaOff = metaBase + sectionIndex * 2048;
			boolean hasUpper = (upperMask & (1 << section)) != 0;
			int upOff = hasUpper ? upperBase + upperIndex * 2048 : -1;
			if (hasUpper) upperIndex++;
			for (int i = 0; i < 4096; i++) {
				int id = inflated[lowOff + i] & 0xFF;
				if (hasUpper) id |= nibbleAt(inflated, upOff, i) << 8;
				int meta = nibbleAt(inflated, metaOff, i);
				int state = (id << 4) | meta;
				states[i << 1] = (byte) (state & 0xFF);
				states[(i << 1) + 1] = (byte) ((state >> 8) & 0xFF);
			}
			out.write(states, 0, 8192);
			sectionIndex++;
		}
		out.write(inflated, blockLightBase, lc * 2048);
		if (light) out.write(inflated, skyLightBase, lc * 2048);
		if (full) out.write(inflated, biomeBase, 256);
		return out.toByteArray();
	}

	/** Compresses bytes into the standard zlib stream used by 1.7 chunk packets. */
	static byte[] deflateZlib(byte[] raw) {
		Deflater deflater = new Deflater();
		try {
			deflater.setInput(raw);
			deflater.finish();
			ByteArrayOutputStream out = new ByteArrayOutputStream(Math.max(64, raw.length / 4));
			byte[] buf = new byte[8192];
			while (!deflater.finished()) {
				int n = deflater.deflate(buf);
				if (n <= 0) break;
				out.write(buf, 0, n);
			}
			return out.toByteArray();
		} finally {
			deflater.end();
		}
	}

	/** Converts an 1.8-layout chunk payload to a 1.7 inflated chunk payload. */
	static byte[] convert18ChunkTo17(byte[] data18, int lowMask, boolean full, boolean hasSky,
			int[] outUpperMask) {
		int lc = Integer.bitCount(lowMask);
		int per = 8192 + 2048 + (hasSky ? 2048 : 0);
		if (data18 == null || data18.length != lc * per + (full ? 256 : 0)) return null;
		int[] states = new int[lc * 4096];
		int stateBase = 0;
		int upperMask = 0;
		int sectionIndex = 0;
		for (int section = 0; section < 16; section++) {
			if ((lowMask & (1 << section)) == 0) continue;
			boolean upper = false;
			for (int k = 0; k < 4096; k++) {
				int state = (data18[stateBase + (k << 1)] & 0xFF)
						| ((data18[stateBase + (k << 1) + 1] & 0xFF) << 8);
				states[sectionIndex * 4096 + k] = state;
				if ((state >> 12) != 0) upper = true;
			}
			if (upper) upperMask |= 1 << section;
			stateBase += 8192;
			sectionIndex++;
		}
		int blockLightBase = lc * 8192;
		int skyLightBase = blockLightBase + lc * 2048;
		int upperCount = Integer.bitCount(upperMask);
		int outLen = lc * (4096 + 2048 + 2048) + (hasSky ? lc * 2048 : 0) + upperCount * 2048
				+ (full ? 256 : 0);
		byte[] out = new byte[outLen];
		int pos = 0;
		for (int s = 0; s < lc; s++) {
			for (int k = 0; k < 4096; k++) out[pos++] = (byte) ((states[s * 4096 + k] >> 4) & 0xFF);
		}
		for (int s = 0; s < lc; s++) {
			int off = pos;
			for (int k = 0; k < 4096; k++) putNibble(out, off, k, states[s * 4096 + k] & 0xF);
			pos += 2048;
		}
		System.arraycopy(data18, blockLightBase, out, pos, lc * 2048);
		pos += lc * 2048;
		if (hasSky) {
			System.arraycopy(data18, skyLightBase, out, pos, lc * 2048);
			pos += lc * 2048;
		}
		int sIndex = 0;
		for (int section = 0; section < 16; section++) {
			if ((lowMask & (1 << section)) == 0) continue;
			if ((upperMask & (1 << section)) != 0) {
				int off = pos;
				for (int k = 0; k < 4096; k++) {
					putNibble(out, off, k, (states[sIndex * 4096 + k] >> 12) & 0xF);
				}
				pos += 2048;
			}
			sIndex++;
		}
		if (full) {
			System.arraycopy(data18, lc * per, out, pos, 256);
			pos += 256;
		}
		if (outUpperMask != null) outUpperMask[0] = upperMask;
		return pos == outLen ? out : null;
	}

	static int nibble(byte[] data, int offset, int index) {
		int b = data[offset + (index >> 1)] & 0xFF;
		return (index & 1) == 0 ? (b & 0xF) : ((b >> 4) & 0xF);
	}

	static void putNibble(byte[] data, int offset, int index, int value) {
		int p = offset + (index >> 1);
		int cur = data[p] & 0xFF;
		if ((index & 1) == 0) cur = (cur & 0xF0) | (value & 0xF);
		else cur = (cur & 0x0F) | ((value & 0xF) << 4);
		data[p] = (byte) cur;
	}
}
