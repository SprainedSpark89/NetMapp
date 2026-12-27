package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 22w15a (protocol 1073741903).
 * Diff table: extends {@code r22w14a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r22w15a extends r22w14a {

	public r22w15a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "22w15a";
		this.protocolNumber = 1073741903;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 36, "TODO primary, TODO secondary").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
	}
}
