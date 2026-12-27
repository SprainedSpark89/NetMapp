package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 22w06a (protocol 1073741891).
 * Diff table: extends {@code r22w05a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r22w06a extends r22w05a {

	public r22w06a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "22w06a";
		this.protocolNumber = 1073741891;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 61, "TODO dimensionType, TODO, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call q()); unresolved field in args");
	}
}
