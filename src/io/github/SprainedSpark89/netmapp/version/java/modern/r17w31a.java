package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 17w31a (protocol 336).
 * Diff table: extends {@code r1_12_pre7} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r17w31a extends r1_12_pre7 {

	public r17w31a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "17w31a";
		this.protocolNumber = 336;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt count, count * [String c_62649600, VarInt k]");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 43, "byte inventoryId, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 44, "byte b, float, float");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 45, "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 46, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt c_36868821, VarInt k, byte b, if (!b) [] else [String c_95231345]], 1: [long uuidMost2, long uuidLeast2, VarInt c_368688212], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String c_952313452]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 47, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 48, "VarInt id, long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 49, "VarInt state, byte guiOpen, byte filteringCraftable, VarInt count, count * [VarInt varInt], if (state == 0) [VarInt count2, count2 * [VarInt varInt2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 50, "int[] ids");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 51, "VarInt id, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 52, "String url, String hash");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 53, "int dimension, byte, byte, String");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 54, "VarInt id, byte headYaw");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 55, "byte flag, if (flag) != 0 [String tab]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 56, "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 57, "VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 58, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 59, "byte slot, String objective");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 60, "VarInt id").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 61, "int id, int leashHolderId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 62, "VarInt id, short velocityX, short velocityY, short velocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 63, "VarInt id, VarInt slot, ItemStack item");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 64, "float levelProgress, VarInt level, VarInt xp");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 65, "float health, VarInt hunger, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 66, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 67, "VarInt id, int[] passengerIds");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 68, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags, String nameTagVisibility, String collisionRule, byte color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 69, "String owner, VarInt updateMode, String objective, if (updateMode != 1) [VarInt score]");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 70, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 71, "long time, long timeOfDay");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 72, "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeIn, int duration, int fadeOut]");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 73, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 74, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 75, "VarInt id, VarInt collectorId, VarInt count");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 76, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 77, "byte reset, VarInt i, VarInt i, VarInt i").needsReview("NOTE(for(j < i) -> [String c_22168528] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String c_221685282]); NOTE(for(l < i) -> [String c_221685283] NOTE(helper AdvancementProgress.deserialize() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 78, "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 79, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 1, "String command, byte requireLeadingSlash, byte bl, if (bl) != 0 [long pos]");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 2, "String message");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 3, "VarInt status");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 4, "String language, byte viewDistance, VarInt chatVisibility, byte chatColors, byte modelParts, VarInt mainArm");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 5, "byte menuId, short actionId, byte");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 6, "byte menuId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 7, "byte menuId, short slot, byte clickData, short interactionId, VarInt action, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 8, "byte id");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 9, "String channel, Bytes");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 10, "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 11, "VarInt timeMillis");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 12, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 13, "double x, double minY, double z, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 14, "double x, double minY, double z, float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 15, "float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 16, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 17, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 18, "byte menuId, VarInt, byte shift");
	}
}
