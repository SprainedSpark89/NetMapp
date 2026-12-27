package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w18a (protocol 714).
 * Diff table: extends {@code r20w17a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w18a extends r20w17a {

	public r20w18a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w18a";
		this.protocolNumber = 714;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 59, "int, long seed, byte, TODO, byte keepAllPlayerData").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
	}
}
