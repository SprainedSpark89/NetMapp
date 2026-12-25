package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.7.6 (protocol 5).
 * Diff table: extends {@code r1_7_2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_7_6 extends r1_7_2 {

	public r1_7_6(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.7.6";
		this.protocolNumber = 5;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 12, "VarInt id, String uuid, String name, VarInt data, int x, int y, int z, byte yaw, byte pitch, short itemInHand, Bytes metadata").needsReview("NOTE(properties repeat and SyncedData metadata handled by Proxy; trailing metadata preserved as raw Bytes)");
		reg("PLAY", "CLIENTBOUND", PacketType.addMob, 15, "VarInt id, byte type, int x, int y, int z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ, Bytes metadata").needsReview("NOTE(trailing SyncedData metadata preserved as raw Bytes)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 28, "int id, Bytes metadata").needsReview("NOTE(SyncedData metadata preserved as raw Bytes)");

		// also covers (same protocol and packet table): 1.7.6-pre1, 1.7.6-pre2, 1.7.7, 1.7.8, 1.7.9, 1.7.10, 1.7.10-pre1, 1.7.10-pre2, 1.7.10-pre3, 1.7.10-pre4
		this.aliases.add("1.7.6-pre1");
		this.aliases.add("1.7.6-pre2");
		this.aliases.add("1.7.7");
		this.aliases.add("1.7.8");
		this.aliases.add("1.7.9");
		this.aliases.add("1.7.10");
		this.aliases.add("1.7.10-pre1");
		this.aliases.add("1.7.10-pre2");
		this.aliases.add("1.7.10-pre3");
		this.aliases.add("1.7.10-pre4");
	}
}
