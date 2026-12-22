package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 15w43a (protocol 80).
 * Diff table: extends {@code r15w42a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r15w43a extends r15w42a {

	public r15w43a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "15w43a";
		this.protocolNumber = 80;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 25, "String name, int x, int y, int z, float volume, byte pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 26, "String reason");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 27, "int id, byte event");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 28, "float x, float y, float z, float power, int count, count * [byte n, byte o, byte p], float playerVelocityX, float playerVelocityY, float playerVelocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 29, "int chunkX, int chunkZ");
		reg("PLAY", "CLIENTBOUND", PacketType.compressionThreshold, 30, "VarInt compressionThreshold");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 31, "byte event, float data");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 32, "VarInt timeMillis");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int chunkX, int chunkZ, byte full, VarInt sections, VarInt dataLength, if (dataLength > 2097152) [] else [Bytes(dataLength) data]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 34, "int event, long pos, int data, byte global");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 35, "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count").needsReview("NOTE(for(j < i) -> [VarInt parameters[j]])");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 42, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 43, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 44, "byte b, float, float");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 45, "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 46, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte flag2, if (flag2) != 0 [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte flag3, if (flag3) != 0 [String text2]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 47, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 48, "VarInt id, long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 49, "int[] ids");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 50, "VarInt id, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 51, "String url, String hash");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 52, "int dimension, byte, byte, String");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 53, "VarInt id, byte headYaw");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 54, "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 55, "VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 56, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 57, "byte slot, String objective");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 58, "VarInt id").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 65, "VarInt id, int[] passengerIds");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 66, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags, String nameTagVisibility, String collisionRule, byte color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 67, "String owner, VarInt updateMode, String objective, if (updateMode != 1) [VarInt score]");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 68, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 69, "long time, long timeOfDay");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 70, "VarInt type, if ((type == 0) || (type == 1)) [String text], if (type == 2) [int fadeIn, int duration, int fadeOut]");
		reg("PLAY", "CLIENTBOUND", PacketType.signUpdate, 71, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 72, "");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 73, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 74, "VarInt id, VarInt collectorId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 75, "VarInt id, int x, int y, int z, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 76, "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 77, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.acceptTeleport, 0, "VarInt id");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 1, "String command, byte requireLeadingSlash, byte bl, if (bl) != 0 [long pos]");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 2, "String message");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 3, "VarInt status");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 4, "String language, byte viewDistance, VarInt chatVisibility, byte chatColors, byte modelParts, VarInt mainArm");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 5, "byte menuId, short actionId, byte");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 6, "byte menuId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 7, "byte menuId, short slot, byte clickData, short interactionId, byte action, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 8, "byte id");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 9, "String channel, Bytes bytes");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 10, "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 11, "VarInt timeMillis");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 16, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 17, "float left, float right");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 18, "byte b, float, float");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 19, "VarInt action, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 20, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 21, "float sidewaysSpeed, float forwardSpeed, byte b");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 22, "String hash, VarInt response");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 23, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 24, "short slot, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 25, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 26, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 27, "long targetUuidMost, long targetUuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 28, "long pos, VarInt face, VarInt hand, byte, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 29, "VarInt hand");
	}
}
