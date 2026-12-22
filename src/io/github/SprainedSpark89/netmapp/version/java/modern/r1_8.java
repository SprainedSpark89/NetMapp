package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.8 (protocol 47).
 * Diff table: extends {@code r1_8_pre3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_8 extends r1_8_pre3 {

	public r1_8(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.8";
		this.protocolNumber = 47;

		// also covers (same protocol and packet table): 1.8.1, 1.8.1-pre1, 1.8.1-pre2, 1.8.1-pre3, 1.8.1-pre4, 1.8.1-pre5, 1.8.2, 1.8.2-pre1, 1.8.2-pre2, 1.8.2-pre3, 1.8.2-pre4, 1.8.2-pre5, 1.8.2-pre6, 1.8.2-pre7, 1.8.3, 1.8.4, 1.8.5, 1.8.6, 1.8.7, 1.8.8, 1.8.9
		this.aliases.add("1.8.1");
		this.aliases.add("1.8.1-pre1");
		this.aliases.add("1.8.1-pre2");
		this.aliases.add("1.8.1-pre3");
		this.aliases.add("1.8.1-pre4");
		this.aliases.add("1.8.1-pre5");
		this.aliases.add("1.8.2");
		this.aliases.add("1.8.2-pre1");
		this.aliases.add("1.8.2-pre2");
		this.aliases.add("1.8.2-pre3");
		this.aliases.add("1.8.2-pre4");
		this.aliases.add("1.8.2-pre5");
		this.aliases.add("1.8.2-pre6");
		this.aliases.add("1.8.2-pre7");
		this.aliases.add("1.8.3");
		this.aliases.add("1.8.4");
		this.aliases.add("1.8.5");
		this.aliases.add("1.8.6");
		this.aliases.add("1.8.7");
		this.aliases.add("1.8.8");
		this.aliases.add("1.8.9");
	}
}
