package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 13w42a (protocol 1).
 * Diff table: extends {@code r13w41b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r13w42a extends r13w41b {

	public r13w42a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "13w42a";
		this.protocolNumber = 1;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 1, "int gameVersion, byte i, byte dimension, byte, byte maxPlayerCount, String");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 7, "int dimension, byte, byte, String");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 41, "String name, int x, int y, int z, float volume, byte pitch");

		// also covers (same protocol and packet table): 13w42b
		this.aliases.add("13w42b");
	}
}
