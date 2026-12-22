package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 18w44a (protocol 443).
 * Diff table: extends {@code r18w43c} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r18w44a extends r18w43c {

	public r18w44a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "18w44a";
		this.protocolNumber = 443;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 34, "int chunkX, int chunkZ, byte full, VarInt sections, NBT f_40641193, VarInt dataLength, Bytes(dataLength) data, VarInt count, count * [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 87, "VarInt f_96034083, VarInt f_15802942, VarInt f_96146383, VarInt f_35274636, VarInt f_27327841, VarInt f_19631066").needsReview("NOTE(for(i < 18) -> [byte[]] NOTE(if(((this.f_96146383 & 1 << i) == 0)) -> jump)); NOTE(for(j < 18) -> [byte[]] NOTE(if(((this.f_35274636 & 1 << j) == 0)) -> jump))");
	}
}
