package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.16-pre7 (protocol 732).
 * Diff table: extends {@code r1_16_pre6} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_16_pre7 extends r1_16_pre6 {

	public r1_16_pre7(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.16-pre7";
		this.protocolNumber = 732;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int chunkX, int chunkZ, byte full, byte forgetOldData, VarInt sections, NBT heightmaps, if (full != 0) [Bytes(4096) biomes], VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [NBT blockEntity]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 71, "VarInt entity").needsReview("NOTE(do-while(((var3 & -128) != 0)) -> [Byte, ItemStack])");
	}
}
