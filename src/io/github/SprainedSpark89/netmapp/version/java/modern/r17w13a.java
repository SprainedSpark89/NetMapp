package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 17w13a (protocol 318).
 * Diff table: extends {@code r17w06a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r17w13a extends r17w06a {

	public r17w13a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "17w13a";
		this.protocolNumber = 318;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 8, "byte reset, VarInt i, VarInt i, VarInt i").needsReview("NOTE(for(j < i) -> [String c_22168528] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String c_221685282]); NOTE(for(l < i) -> [String c_221685283] NOTE(helper AdvancementProgress.deserialize() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 9, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 10, "long pos, byte type, NBT nbt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 11, "long pos, byte type, byte data, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 12, "long pos, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 13, "long idMost, long idLeast, VarInt action, switch action { 0: [String name, float progress, VarInt color, VarInt overlay, byte b], 1: [], 2: [float progress2], 3: [String name2], 4: [VarInt color2, VarInt overlay2], 5: [byte b2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 14, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 15, "VarInt suggestionsCount, suggestionsCount * [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 16, "String message, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 17, "int i, int i2, VarInt updatesCount, updatesCount * [short s, VarInt varInt]");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 18, "byte menuId, short interactionId, byte accepted");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 19, "byte id");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 20, "byte menuId, String type, String displayName, byte size, if (type == \"EntityHorse\") [int ownerId]");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 21, "byte menuId, short count, count * [ItemStack item]");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 22, "byte menuId, short dataId, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 23, "byte menuId, short slot, ItemStack item");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 24, "VarInt, VarInt cooldown");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "String channel, Bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 26, "String name, VarInt category, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 27, "String reason");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 28, "int id, byte event");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 29, "float x, float y, float z, float power, int count, count * [byte n, byte o, byte p], float playerVelocityX, float playerVelocityY, float playerVelocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 30, "int chunkX, int chunkZ");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 31, "byte event, float data");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 32, "VarInt timeMillis");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int chunkX, int chunkZ, byte full, VarInt sections, VarInt dataLength, Bytes(dataLength) data, VarInt count, count * [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 34, "int event, long pos, int data, byte global");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 35, "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count").needsReview("NOTE(for(j < i) -> [VarInt parameters[j]])");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 36, "int gameVersion, byte i, int dimension, byte, byte maxPlayerCount, String, byte reducedDebugInfo");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 37, "VarInt id, byte scale, byte trackingPosition, VarInt decorationsCount, decorationsCount * [byte s, byte b, byte b2], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 38, "VarInt id, short dx, short dy, short dz, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 39, "VarInt id, short dx, short dy, short dz, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 40, "VarInt id, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 41, "VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 42, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 43, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 44, "byte b, float, float");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 45, "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 46, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt c_36868821, VarInt k, byte b, if (!b) [] else [String c_95231345]], 1: [long uuidMost2, long uuidLeast2, VarInt c_368688212], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String c_952313452]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 47, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 48, "VarInt id, long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 49, "VarInt count, count * [String c_22168528, byte bl, byte bl2]");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 50, "int[] ids");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 51, "VarInt id, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 52, "String url, String hash");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 53, "int dimension, byte, byte, String");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 54, "VarInt id, byte headYaw");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 55, "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 56, "VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 57, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 58, "byte slot, String objective");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 59, "VarInt id").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 60, "int id, int leashHolderId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 61, "VarInt id, short velocityX, short velocityY, short velocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 62, "VarInt id, VarInt slot, ItemStack item");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 63, "float levelProgress, VarInt level, VarInt xp");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 64, "float health, VarInt hunger, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 65, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 66, "VarInt id, int[] passengerIds");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 67, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags, String nameTagVisibility, String collisionRule, byte color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 68, "String owner, VarInt updateMode, String objective, if (updateMode != 1) [VarInt score]");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 69, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 70, "long time, long timeOfDay");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 71, "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeIn, int duration, int fadeOut]");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 72, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 73, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 74, "VarInt id, VarInt collectorId, VarInt count");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 75, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 76, "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 77, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 1, "byte menuId, short f_16263281, byte f_56117078, byte count, count * [String string, if (string == \"empty\") [short s] else [short s2], byte b, byte c]");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 2, "String command, byte requireLeadingSlash, byte bl, if (bl) != 0 [long pos]");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 3, "String message");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 4, "VarInt status");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 5, "String language, byte viewDistance, VarInt chatVisibility, byte chatColors, byte modelParts, VarInt mainArm");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 6, "byte menuId, short actionId, byte");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 7, "byte menuId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 8, "byte menuId, short slot, byte clickData, short interactionId, VarInt action, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 9, "byte id");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 10, "String channel, Bytes");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 11, "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 12, "VarInt timeMillis");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 13, "double x, double minY, double z, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 14, "double x, double minY, double z, float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 15, "float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 16, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 17, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 18, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 19, "byte b, float, float");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 20, "VarInt action, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 21, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 22, "float sidewaysSpeed, float forwardSpeed, byte b");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 23, "String recipe, int f_24929466");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 24, "VarInt response");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 25, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 26, "short slot, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 27, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 28, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 29, "long targetUuidMost, long targetUuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 30, "long pos, VarInt face, VarInt hand, float faceX, float faceY, float faceZ");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 31, "VarInt hand");
	}
}
