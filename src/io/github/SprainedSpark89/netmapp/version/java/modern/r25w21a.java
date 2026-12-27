package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 25w21a (protocol 1073742075).
 * Diff table: extends {@code r25w20a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r25w21a extends r25w20a {

	public r25w21a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "25w21a";
		this.protocolNumber = 1073742075;

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.customClickAction, 8, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
	}
}
