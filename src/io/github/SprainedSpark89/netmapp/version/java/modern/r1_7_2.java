package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.7.2 (protocol 4).
 * Diff table: extends {@code r1_7} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_7_2 extends r1_7 {

	public r1_7_2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.7.2";
		this.protocolNumber = 4;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 34, "int i, int i2, short blockChangeCount, int updatesLength, if (updatesLength > 0) [Bytes(updatesLength) updates]");

		// also covers (same protocol and packet table): 1.7.4, 1.7.4-pre, 1.7.5, 13w47a, 13w47b, 13w47c, 13w47d, 13w47e, 13w48a, 13w48b, 13w49a
		this.aliases.add("1.7.4");
		this.aliases.add("1.7.4-pre");
		this.aliases.add("1.7.5");
		this.aliases.add("13w47a");
		this.aliases.add("13w47b");
		this.aliases.add("13w47c");
		this.aliases.add("13w47d");
		this.aliases.add("13w47e");
		this.aliases.add("13w48a");
		this.aliases.add("13w48b");
		this.aliases.add("13w49a");
	}
}
