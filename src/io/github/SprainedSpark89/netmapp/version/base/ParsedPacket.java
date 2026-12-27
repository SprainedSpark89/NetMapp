package io.github.SprainedSpark89.netmapp.version.base;

import java.util.*;

public class ParsedPacket {
	public Packet packet;
	public List<Object> values = new ArrayList<Object>();
	public String textDescriptor;
	public byte[] rawData;
	/** Extra packets produced by one source packet (e.g. 1.8 bulk worldChunks split into 1.9+ worldChunk packets). */
	public List<ParsedPacket> followUps;
}
