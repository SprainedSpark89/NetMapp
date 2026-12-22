package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.11.1 (protocol 316).
 * Diff table: extends {@code r1_11} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_11_1 extends r1_11 {

	public r1_11_1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.11.1";
		this.protocolNumber = 316;

		// also covers (same protocol and packet table): 1.11.1-pre, 1.11.2, 16w50a
		this.aliases.add("1.11.1-pre");
		this.aliases.add("1.11.2");
		this.aliases.add("16w50a");
	}
}
