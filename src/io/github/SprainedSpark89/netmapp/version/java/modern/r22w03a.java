package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 22w03a (protocol 1073741889).
 * Diff table: extends {@code r1_18_1_rc3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r22w03a extends r1_18_1_rc3 {

	public r22w03a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "22w03a";
		this.protocolNumber = 1073741889;
	}
}
