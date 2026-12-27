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
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int x, int z, TODO availableSections, TODO heightmaps, TODO biomes, TODO, Bytes, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call l()); NOTE(unmapped stream call c()); NOTE(for(var4 < var3) -> [TODO(l)] NOTE(unmapped stream call l())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 35, "TODO x, TODO z, byte trustEdges, TODO skyYMask, TODO blockYMask, TODO emptySkyYMask, TODO emptyBlockYMask").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call j()); NOTE(for(var2 < 64) ->  NOTE(if(((this.skyYMask & 1L << var2) != 0L)) -> [TODO(b)] NOTE(unmapped stream call b()))); NOTE(for(var3 < 64) ->  NOTE(if(((this.blockYMask & 1L << var3) != 0L)) -> [TODO(b)] NOTE(unmapped stream call b()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 56, "TODO url, TODO hash, byte required").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
	}
}
