package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 17w15a (protocol 321).
 * Diff table: extends {@code r17w14a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r17w15a extends r17w14a {

	public r17w15a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "17w15a";
		this.protocolNumber = 321;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 72, "VarInt category, VarInt i, String string, int x, int y, int z, float volume, float pitch");
	}
}
