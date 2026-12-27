package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w14a (protocol 710).
 * Diff table: extends {@code r20w13b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w14a extends r20w13b {

	public r20w14a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w14a";
		this.protocolNumber = 710;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 89, "TODO entityId, int").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(o), Double, TODO(i)] NOTE(unmapped stream call o()) NOTE(unmapped stream call i()) NOTE(for(var10 < var9) -> [TODO(k), Double, Byte] NOTE(unmapped stream call k()))); unresolved field in args");
	}
}
