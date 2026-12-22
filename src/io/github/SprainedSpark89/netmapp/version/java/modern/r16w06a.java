package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 16w06a (protocol 100).
 * Diff table: extends {@code r16w05b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r16w06a extends r16w05b {

	public r16w06a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "16w06a";
		this.protocolNumber = 100;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 0, "VarInt id, long uuidMost, long uuidLeast, byte type, double x, double y, double z, byte pitch, byte yaw, int data, short velocityX, short velocityY, short velocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.addExperienceOrb, 1, "VarInt id, double x, double y, double z, short xp");
		reg("PLAY", "CLIENTBOUND", PacketType.addGlobalEntity, 2, "VarInt id, byte type, double x, double y, double z");
		reg("PLAY", "CLIENTBOUND", PacketType.addMob, 3, "VarInt id, long uuidMost, long uuidLeast, byte, double x, double y, double z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 5, "VarInt id, long uuidMost, long uuidLeast, double x, double y, double z, byte yaw, byte pitch").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 37, "VarInt id, short dx, short dy, short dz, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 38, "VarInt id, short dx, short dy, short dz, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 74, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
	}
}
