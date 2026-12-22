package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.12-pre5 (protocol 332).
 * Diff table: extends {@code r1_12_pre4} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_12_pre5 extends r1_12_pre4 {

	public r1_12_pre5(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.12-pre5";
		this.protocolNumber = 332;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 8, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 9, "long pos, byte type, NBT nbt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 10, "long pos, byte type, byte data, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 11, "long pos, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 12, "long idMost, long idLeast, VarInt action, switch action { 0: [String name, float progress, VarInt color, VarInt overlay, byte b], 1: [], 2: [float progress2], 3: [String name2], 4: [VarInt color2, VarInt overlay2], 5: [byte b2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 13, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 14, "VarInt suggestionsCount, suggestionsCount * [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 15, "String message, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 16, "int i, int i2, VarInt updatesCount, updatesCount * [short s, VarInt varInt]");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 17, "byte menuId, short interactionId, byte accepted");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 18, "byte id");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 19, "byte menuId, String type, String displayName, byte size, if (type == \"EntityHorse\") [int ownerId]");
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
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 31, "VarInt timeMillis");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int chunkX, int chunkZ, byte full, VarInt sections, VarInt dataLength, Bytes(dataLength) data, VarInt count, count * [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 33, "int event, long pos, int data, byte global");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 34, "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count").needsReview("NOTE(for(j < i) -> [VarInt parameters[j]])");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 35, "int gameVersion, byte i, int dimension, byte, byte maxPlayerCount, String, byte reducedDebugInfo");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 36, "VarInt id, byte scale, byte trackingPosition, VarInt decorationsCount, decorationsCount * [byte s, byte b, byte b2], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 37, "VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 41, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 42, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 43, "byte b, float, float");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 44, "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 45, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte b, if (!b) [] else [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String text2]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 46, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 47, "VarInt id, long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 48, "short f_71827875, byte guiOpen, byte filteringCraftable, VarInt count, count * [int i2], VarInt count2, count2 * [int i4]");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 49, "int[] ids");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 50, "VarInt id, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 51, "String url, String hash");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 52, "int dimension, byte, byte, String");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 53, "VarInt id, byte headYaw");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 54, "byte flag, if (flag) != 0 [String tab]");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 76, "byte reset, VarInt i, VarInt i, VarInt i").needsReview("NOTE(for(j < i) -> [String identifier] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String identifier2]); NOTE(for(l < i) -> [String identifier3] NOTE(helper AdvancementProgress.deserialize() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 77, "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 78, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 13, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 14, "double x, double minY, double z, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 15, "double x, double minY, double z, float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 16, "float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 25, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 26, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 27, "short slot, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 28, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 29, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 30, "long targetUuidMost, long targetUuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 31, "long pos, VarInt face, VarInt hand, float faceX, float faceY, float faceZ");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 32, "VarInt hand");
	}
}
