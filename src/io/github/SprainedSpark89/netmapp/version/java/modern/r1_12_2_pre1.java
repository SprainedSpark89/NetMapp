package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.12.2-pre1 (protocol 339).
 * Diff table: extends {@code r1_12_1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_12_2_pre1 extends r1_12_1 {

	public r1_12_2_pre1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.12.2-pre1";
		this.protocolNumber = 339;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 31, "long timeMillis");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 11, "long timeMillis");

		// also covers (same protocol and packet table): 1.12.2-pre2
		this.aliases.add("1.12.2-pre2");
	}
}
