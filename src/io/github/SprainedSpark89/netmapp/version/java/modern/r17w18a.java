package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 17w18a (protocol 326).
 * Diff table: extends {@code r17w17b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r17w18a extends r17w17b {

	public r17w18a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "17w18a";
		this.protocolNumber = 326;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 72, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
	}
}
