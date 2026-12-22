package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.9.3 (protocol 110).
 * Diff table: extends {@code r1_9_2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_9_3 extends r1_9_2 {

	public r1_9_3(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.9.3";
		this.protocolNumber = 110;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int chunkX, int chunkZ, byte full, VarInt sections, VarInt dataLength, Bytes(dataLength) data, VarInt count, count * [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 70, "VarInt, VarInt category, int x, int y, int z, float volume, byte pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 71, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 72, "VarInt id, VarInt collectorId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 73, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 74, "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 75, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");

		// present in the parent, gone in this version
		unreg(PacketType.signUpdate, "PLAY", "CLIENTBOUND");

		// also covers (same protocol and packet table): 1.9.3-pre2, 1.9.3-pre3, 1.9.4
		this.aliases.add("1.9.3-pre2");
		this.aliases.add("1.9.3-pre3");
		this.aliases.add("1.9.4");
	}
}
