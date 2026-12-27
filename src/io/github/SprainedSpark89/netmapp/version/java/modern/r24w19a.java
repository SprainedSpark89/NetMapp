package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 24w19a (protocol 1073742018).
 * Diff table: extends {@code r24w18a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r24w19a extends r24w18a {

	public r24w19a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "24w19a";
		this.protocolNumber = 1073742018;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 121, "TODO id, double accelerationPower").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
	}
}
