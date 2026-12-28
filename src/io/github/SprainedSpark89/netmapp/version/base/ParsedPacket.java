package io.github.SprainedSpark89.netmapp.version.base;

import java.util.*;

public class ParsedPacket {
	public Packet packet;
	public List<Object> values = new ArrayList<Object>();
	public String textDescriptor;
	public byte[] rawData;
	/** Extra packets produced by one source packet (e.g. 1.8 bulk worldChunks split into 1.9+ worldChunk packets). */
	public List<ParsedPacket> followUps;
	/**
	 * True when the source packet was intentionally handled without a 1:1 target packet (for example a
	 * local proxy command or a classic level packet buffered for the world bridge). The proxy pumps skip
	 * the "no target packet" warning for these results.
	 */
	public boolean consumed;

	/** Creates a translation result marker for a packet that was consumed locally. */
	public static ParsedPacket consumed() {
		ParsedPacket out = new ParsedPacket();
		out.consumed = true;
		return out;
	}
}
