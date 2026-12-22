package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.9.1 (protocol 108).
 * Diff table: extends {@code r1_9} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_9_1 extends r1_9 {

	public r1_9_1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.9.1";
		this.protocolNumber = 108;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 35, "int gameVersion, byte i, int dimension, byte, byte maxPlayerCount, String, byte reducedDebugInfo");

		// also covers (same protocol and packet table): 1.9.1-pre2, 1.9.1-pre3
		this.aliases.add("1.9.1-pre2");
		this.aliases.add("1.9.1-pre3");
	}
}
