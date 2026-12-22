package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.13-pre7 (protocol 389).
 * Diff table: extends {@code r1_13_pre6} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_13_pre7 extends r1_13_pre6 {

	public r1_13_pre7(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.13-pre7";
		this.protocolNumber = 389;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 29, "VarInt id, NBT nbt");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 30, "float x, float y, float z, float power, int count, count * [byte n, byte o, byte p], float playerVelocityX, float playerVelocityY, float playerVelocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 31, "int chunkX, int chunkZ");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 32, "byte event, float data");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 33, "long timeMillis");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 34, "int chunkX, int chunkZ, byte full, VarInt sections, VarInt dataLength, Bytes(dataLength) data, VarInt count, count * [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 35, "int event, long pos, int data, byte global");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 36, "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count").needsReview("NOTE(helper readOptions() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 37, "int gameVersion, byte i, int dimension, byte, byte maxPlayerCount, String, byte reducedDebugInfo");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 38, "VarInt id, byte scale, byte trackingPosition, VarInt decorationsCount, decorationsCount * [VarInt type, byte b, byte b2, byte b3, byte flag, if (flag) != 0 [String string]], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 39, "VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 40, "VarInt id, short dx, short dy, short dz, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 41, "VarInt id, short dx, short dy, short dz, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 42, "VarInt id, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 43, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 44, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 45, "byte inventoryId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 46, "byte b, float, float");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 47, "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 48, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte b, if (!b) [] else [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String text2]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 49, "VarInt from, double x, double y, double z, byte flag, if (flag) != 0 [VarInt id, VarInt to]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 50, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 51, "VarInt id, long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 52, "VarInt state, byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable, VarInt count, count * [String string], if (state == 0) [VarInt count2, count2 * [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 53, "int[] ids");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 54, "VarInt id, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 55, "String url, String hash");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 56, "int dimension, byte, byte, String");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 57, "VarInt id, byte headYaw");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 58, "byte flag, if (flag) != 0 [String tab]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 59, "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 60, "VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 61, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 62, "byte slot, String objective");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 63, "VarInt id").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 64, "int id, int leashHolderId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 65, "VarInt id, short velocityX, short velocityY, short velocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 66, "VarInt id, VarInt slot, ItemStack item");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 67, "float levelProgress, VarInt level, VarInt xp");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 68, "float health, VarInt hunger, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 69, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 70, "VarInt id, int[] passengerIds");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 71, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, byte flags, String nameTagVisibility, String collisionRule, VarInt color, String prefix, String suffix], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 72, "String owner, VarInt updateMode, String string, if (updateMode != 1) [VarInt score]");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 73, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 74, "long time, long timeOfDay");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 75, "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeIn, int duration, int fadeOut]");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 76, "byte i, if ((i & 1) > 0) [VarInt category], if ((i & 2) > 0) [String sound]");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 77, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 78, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 79, "VarInt id, VarInt collectorId, VarInt count");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 80, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 81, "byte reset, VarInt i, VarInt i, VarInt i").needsReview("NOTE(for(j < i) -> [String identifier] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String identifier2]); NOTE(for(l < i) -> [String identifier3] NOTE(helper AdvancementProgress.deserialize() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 82, "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 83, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 84, "VarInt i").needsReview("NOTE(for(j < i) ->  NOTE(helper RecipeSerializerType.deserialize() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 85, "").needsReview("NOTE(helper TagManager.deserialize() consumes stream data)");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.queryBlockEntityNbt, 1, "VarInt transactionId, long pos");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 2, "String message");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 3, "VarInt status");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 4, "String language, byte viewDistance, VarInt chatVisibility, byte chatColors, byte modelParts, VarInt mainArm");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 5, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 6, "byte menuId, short actionId, byte");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 7, "byte menuId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 8, "byte menuId, short slot, byte clickData, short interactionId, VarInt action, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 9, "byte id");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 10, "String channel, Bytes");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 11, "ItemStack book, byte sign");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 12, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 13, "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 14, "long timeMillis");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 15, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 16, "double x, double minY, double z, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 17, "double x, double minY, double z, float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 18, "float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 19, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 20, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 21, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 22, "byte menuId, String recipe, byte shift");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 23, "byte b, float, float");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 24, "VarInt action, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 25, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 26, "float sidewaysSpeed, float forwardSpeed, byte b");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 27, "VarInt purpose, if (purpose == 0) [String recipe] else [if (purpose == 1) [byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable]]");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 28, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 29, "VarInt response");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 30, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 31, "VarInt index");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 32, "VarInt primaryEffect, VarInt secondaryEffect");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 33, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 34, "long pos, String input, VarInt mode, byte i");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 35, "VarInt id, String input, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 36, "short slot, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 37, "long pos, VarInt type, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte i");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 38, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 39, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 40, "long targetUuidMost, long targetUuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 41, "long pos, VarInt face, VarInt hand, float faceX, float faceY, float faceZ");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 42, "VarInt hand");
	}
}
