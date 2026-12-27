package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.21.9-pre1 (protocol 1073742093).
 * Diff table: extends {@code r25w37a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_21_9_pre1 extends r25w37a {

	public r1_21_9_pre1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.21.9-pre1";
		this.protocolNumber = 1073742093;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 95, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
	}
}
