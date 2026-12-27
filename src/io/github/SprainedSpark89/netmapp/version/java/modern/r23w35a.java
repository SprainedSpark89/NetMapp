package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 23w35a (protocol 1073741971).
 * Diff table: extends {@code r23w33a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r23w35a extends r23w33a {

	public r23w35a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "23w35a";
		this.protocolNumber = 1073741971;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 109, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readList()); NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readMap()); unresolved field in args");
	}
}
