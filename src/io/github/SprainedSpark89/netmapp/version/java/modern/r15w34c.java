package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 15w34c (protocol 60).
 * Diff table: extends {@code r15w34b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r15w34c extends r15w34b {

	public r15w34c(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "15w34c";
		this.protocolNumber = 60;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int chunkX, int chunkZ, byte full, int sections, VarInt i, Bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunks, 38, "byte light, TODO chunkX, TODO chunkZ, TODO sections, VarInt i, Bytes").needsReview("NOTE(unmapped stream call m_57595490()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 74, "VarInt, VarInt cooldown");
	}
}
