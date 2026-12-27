package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w45a (protocol 1073741829).
 * Diff table: extends {@code r1_16_4_rc1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w45a extends r1_16_4_rc1 {

	public r20w45a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w45a";
		this.protocolNumber = 1073741829;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int x, int z, VarInt availableSections, NBT heightmaps, int[] biomes, VarInt varInt, Bytes(varInt) buffer, VarInt varInt2, varInt2 * [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 35, "VarInt x, VarInt z, byte trustEdges, VarLong skyYMask, VarLong blockYMask, VarLong emptySkyYMask, VarLong emptyBlockYMask").needsReview("NOTE(for(var2 < 64) ->  NOTE(if(((this.skyYMask & 1L << var2) != 0L)) -> [byte[]])); NOTE(for(var3 < 64) ->  NOTE(if(((this.blockYMask & 1L << var3) != 0L)) -> [byte[]]))");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 56, "String url, String hash, byte required");
	}
}
