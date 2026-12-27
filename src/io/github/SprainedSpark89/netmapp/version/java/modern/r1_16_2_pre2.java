package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.16.2-pre2 (protocol 746).
 * Diff table: extends {@code r1_16_2_pre1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_16_2_pre2 extends r1_16_2_pre1 {

	public r1_16_2_pre2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.16.2-pre2";
		this.protocolNumber = 746;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int x, int z, byte fullChunk, TODO availableSections, TODO heightmaps, TODO, Bytes, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call l()); NOTE(if((this.fullChunk)) -> [TODO(c) biomes] NOTE(unmapped stream call c())); NOTE(for(var4 < var3) -> [TODO(l)] NOTE(unmapped stream call l())); unresolved field in args");
	}
}
