package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 15w41a (protocol 77).
 * Diff table: extends {@code r15w40b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r15w41a extends r15w40b {

	public r15w41a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "15w41a";
		this.protocolNumber = 77;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 58, "VarInt id, int[] passengerIds");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 59, "int id, int leashHolderId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 60, "VarInt id, short velocityX, short velocityY, short velocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 61, "VarInt id, VarInt slot, ItemStack item");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 62, "float levelProgress, VarInt level, VarInt xp");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 63, "float health, VarInt hunger, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 64, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 65, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags, String nameTagVisibility, String collisionRule, byte color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 66, "String owner, VarInt updateMode, String objective, if (updateMode != 1) [VarInt score]");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 67, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 68, "long time, long timeOfDay");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 69, "VarInt type, if ((type == 0) || (type == 1)) [String text], if (type == 2) [int fadeIn, int duration, int fadeOut]");
		reg("PLAY", "CLIENTBOUND", PacketType.signUpdate, 70, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 71, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 72, "VarInt id, VarInt collectorId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 73, "VarInt id, int x, int y, int z, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 74, "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 75, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 76, "double x, double y, double z, float yaw, float pitch");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 11, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 12, "double x, double minY, double z, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 13, "double x, double minY, double z, float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 14, "float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 15, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 16, "byte b, float, float");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 17, "VarInt action, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 18, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 19, "float sidewaysSpeed, float forwardSpeed, byte b");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 20, "String hash, VarInt response");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 21, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 22, "short slot, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 23, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 24, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 25, "long targetUuidMost, long targetUuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 26, "long pos, VarInt face, VarInt hand, byte, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 27, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 28, "float left, float right");
	}
}
