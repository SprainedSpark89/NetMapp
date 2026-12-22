package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w04a (protocol 7).
 * Diff table: extends {@code r14w03a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w04a extends r14w03a {

	public r14w04a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w04a";
		this.protocolNumber = 7;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 4, "VarInt id, short slot, ItemStack item");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 6, "float health, VarInt hunger, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 10, "VarInt id, long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 12, "VarInt id, String, String, VarInt i, int x, int y, int z, byte yaw, byte pitch, short itemInHand").needsReview("NOTE(for(j < i) -> [String string, String string2, String string3]); NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 13, "VarInt id, VarInt collectorId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 18, "VarInt id, short velocityX, short velocityY, short velocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 19, "int[] ids");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 20, "VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 21, "VarInt id, byte dx, byte dy, byte dz");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 22, "VarInt id, byte yaw, byte pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 23, "VarInt id, byte dx, byte dy, byte dz, byte yaw, byte pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 24, "VarInt id, int x, int y, int z, byte yaw, byte pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 25, "VarInt id, byte headYaw");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 28, "VarInt id").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 29, "VarInt id, byte effect, byte amplifier, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 30, "VarInt id, byte effect");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 31, "float levelProgress, VarInt level, VarInt xp");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 32, "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 56, "String playerName, byte online, VarInt ping");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 60, "String owner, byte updateMode, if (updateMode != 1) [String objective, VarInt score]");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 62, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 66, "byte event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 0, "VarInt timeMillis");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 2, "VarInt targetId, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 7, "byte, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 10, "");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 11, "VarInt id, byte, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 12, "float sidewaysSpeed, float forwardSpeed, byte i");
	}
}
