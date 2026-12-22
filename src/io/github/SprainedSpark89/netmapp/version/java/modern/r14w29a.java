package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w29a (protocol 29).
 * Diff table: extends {@code r14w28b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w29a extends r14w28b {

	public r14w29a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w29a";
		this.protocolNumber = 29;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 1, "int gameVersion, byte n, byte dimension, byte, byte maxPlayerCount, String, byte reducedDebugInfo");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 42, "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count").needsReview("NOTE(for(i < n) -> [VarInt parameters[i]])");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 63, "String channel, VarInt n, Bytes");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 23, "String channel, VarInt n, Bytes");

		// also covers (same protocol and packet table): 14w29b
		this.aliases.add("14w29b");
	}
}
