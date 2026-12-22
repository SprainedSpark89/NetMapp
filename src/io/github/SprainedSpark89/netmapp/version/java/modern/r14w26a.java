package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w26a (protocol 23).
 * Diff table: extends {@code r14w25b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w26a extends r14w25b {

	public r14w26a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w26a";
		this.protocolNumber = 23;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int chunkX, int chunkZ, byte full, short sectionsWithData, int compressedSize, Bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunks, 38, "short count, int size, byte light, Bytes(size) bytes, count * [int i, int i2, short s]");
	}
}
