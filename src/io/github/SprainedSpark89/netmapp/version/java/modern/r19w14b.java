package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 19w14b (protocol 471).
 * Diff table: extends {@code r19w14a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r19w14b extends r19w14a {

	public r19w14b(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "19w14b";
		this.protocolNumber = 471;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 20, "byte menuId, short count, count * [ItemStack item]");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 21, "byte menuId, short dataId, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 22, "byte menuId, short slot, ItemStack item");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "VarInt, VarInt cooldown");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "String channel, Bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 25, "String name, VarInt category, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 26, "String reason");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 27, "int id, byte event");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 28, "float x, float y, float z, float power, int count, count * [byte n, byte o, byte p], float playerVelocityX, float playerVelocityY, float playerVelocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 29, "int chunkX, int chunkZ");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 30, "byte event, float data");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 31, "byte menuId, VarInt size, int ownerId");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 32, "long timeMillis");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int chunkX, int chunkZ, byte full, VarInt sections, NBT f_40641193, VarInt dataLength, Bytes(dataLength) data, VarInt count, count * [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 34, "int event, long pos, int data, byte global");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 35, "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count").needsReview("NOTE(helper readOptions() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 36, "VarInt f_96034083, VarInt f_15802942, VarInt f_96146383, VarInt f_35274636, VarInt f_27327841, VarInt f_19631066").needsReview("NOTE(for(i < 18) -> [byte[]] NOTE(if(((this.f_96146383 & 1 << i) == 0)) -> jump)); NOTE(for(j < 18) -> [byte[]] NOTE(if(((this.f_35274636 & 1 << j) == 0)) -> jump))");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 39, "VarInt f_20294831, VarInt f_10859103, VarInt f_89271531, byte f_60493121").needsReview("NOTE(helper TradeOffers.deserialize() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 43, "VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 44, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 45, "VarInt f_61198948");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 46, "VarInt f_71567314, VarInt f_78582239, String f_35567027");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 47, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 48, "byte inventoryId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 49, "byte b, float, float");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 50, "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 51, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt c_36868821, VarInt k, byte b, if (!b) [] else [String c_95231345]], 1: [long uuidMost2, long uuidLeast2, VarInt c_368688212], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String c_952313452]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 52, "VarInt from, double x, double y, double z, byte flag, if (flag) != 0 [VarInt id, VarInt to]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 53, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 54, "VarInt state, byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable, VarInt count, count * [String string], if (state == 0) [VarInt count2, count2 * [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 55, "int[] ids");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 56, "VarInt id, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 57, "String url, String hash");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 58, "int, byte, String");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 59, "VarInt id, byte headYaw");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 60, "byte flag, if (flag) != 0 [String tab]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 61, "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 62, "VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 63, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 64, "VarInt f_56063566, VarInt f_32598306");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 65, "VarInt f_04994066");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 66, "byte slot, String objective");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 67, "VarInt id").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 68, "int id, int leashHolderId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 69, "VarInt id, short velocityX, short velocityY, short velocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 70, "VarInt id, VarInt slot, ItemStack item");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 71, "float levelProgress, VarInt level, VarInt xp");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 72, "float health, VarInt hunger, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 73, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 74, "VarInt id, int[] passengerIds");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 75, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, byte flags, String nameTagVisibility, String collisionRule, VarInt color, String prefix, String suffix], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 76, "String owner, VarInt updateMode, String string, if (updateMode != 1) [VarInt score]");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 77, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 78, "long time, long timeOfDay");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 79, "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeIn, int duration, int fadeOut]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 80, "VarInt, VarInt f_65340315, VarInt f_69835840, float f_68796671, float f_52642823");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 81, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 82, "byte i, if ((i & 1) > 0) [VarInt category], if ((i & 2) > 0) [String sound]");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 83, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 84, "VarInt id, NBT nbt");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 85, "VarInt id, VarInt collectorId, VarInt count");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 86, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 87, "byte reset, VarInt i, VarInt i, VarInt i").needsReview("NOTE(for(j < i) -> [String c_22168528] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String c_221685282]); NOTE(for(l < i) -> [String c_221685283] NOTE(helper AdvancementProgress.deserialize() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 88, "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 89, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 90, "VarInt i").needsReview("NOTE(for(j < i) ->  NOTE(helper RecipesS2CPacket.m_99963744() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 91, "").needsReview("NOTE(helper TagManager.deserialize() consumes stream data)");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 15, "long timeMillis");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 16, "byte f_60785129");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 17, "double x, double minY, double z, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 18, "double x, double minY, double z, float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 19, "float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 20, "byte");
	}
}
