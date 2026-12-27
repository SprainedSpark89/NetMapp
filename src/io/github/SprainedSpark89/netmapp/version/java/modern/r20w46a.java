package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w46a (protocol 1073741830).
 * Diff table: extends {@code r20w45a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w46a extends r20w45a {

	public r20w46a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w46a";
		this.protocolNumber = 1073741830;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 37, "TODO mapId, byte scale, byte locked, byte").needsReview("NOTE(unmapped stream call i()); NOTE(if((var1.readBoolean())) -> [TODO(i)] NOTE(unmapped stream call i()) NOTE(for(var2 < this.decorations.length) -> [TODO(a), Byte, Byte, Byte] NOTE(unmapped stream call a()) NOTE(?: [TODO(h)] / []))); NOTE(if((var7 > 0)) -> [Byte, Byte, Byte, TODO(a)] NOTE(unmapped stream call a())); unresolved field in args");
	}
}
