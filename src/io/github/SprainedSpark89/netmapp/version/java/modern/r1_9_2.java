package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.9.2 (protocol 109).
 * Diff table: extends {@code r1_9_1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_9_2 extends r1_9_1 {

	public r1_9_2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.9.2";
		this.protocolNumber = 109;

		// also covers (same protocol and packet table): 1.9.3-pre1, 1.RV-Pre1, 16w14a, 16w15a, 16w15b
		this.aliases.add("1.9.3-pre1");
		this.aliases.add("1.RV-Pre1");
		this.aliases.add("16w14a");
		this.aliases.add("16w15a");
		this.aliases.add("16w15b");
	}
}
