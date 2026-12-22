package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w27a (protocol 26).
 * Diff table: extends {@code r14w26c} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w27a extends r14w26c {

	public r14w27a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w27a";
		this.protocolNumber = 26;

		// also covers (same protocol and packet table): 14w27b
		this.aliases.add("14w27b");
	}
}
