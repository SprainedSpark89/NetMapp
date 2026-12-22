package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w28a (protocol 27).
 * Diff table: extends {@code r14w27a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w28a extends r14w27a {

	public r14w28a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w28a";
		this.protocolNumber = 27;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int chunkX, int chunkZ, byte full, short sections, byte[] bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunks, 38, "byte light, VarInt n2").needsReview("NOTE(for(n < n2) -> [Integer chunkX[n], Integer chunkZ[n], Short sections]); NOTE(for(n < n2) -> [Bytes])");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 52, "VarInt id, byte scale, VarInt decorationsCount, decorationsCount * [byte s, byte b, byte b2], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]");
		reg("PLAY", "CLIENTBOUND", PacketType.compressionThreshold, 70, "VarInt compressionThreshold");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.compressionThreshold, 3, "VarInt compressionThreshold");
	}
}
