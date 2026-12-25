package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 13w41b (protocol 0).
 * Diff table: extends {@code r13w41a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r13w41b extends r13w41a {

	public r13w41b(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "13w41b";
		this.protocolNumber = 0;

		// HANDSHAKE / SERVERBOUND
		reg("HANDSHAKE", "SERVERBOUND", PacketType.handshake, 0, "VarInt version, String address, short port, VarInt");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 1, "int gameVersion, byte i, byte dimension, byte, byte maxPlayerCount");
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 2, "String");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 7, "int dimension, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 8, "double x, double y, double z, float yaw, float pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 9, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 10, "int id, int x, byte y, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 11, "VarInt id, byte action");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 12, "VarInt id, String uuid, String name, int x, int y, int z, byte yaw, byte pitch, short itemInHand, Bytes metadata").needsReview("NOTE(properties repeat added in 1.7.6; trailing SyncedData metadata preserved as raw Bytes)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 13, "int id, int collectorId");
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 14, "VarInt id, byte type, int x, int y, int z, byte pitch, byte yaw, int data, if (data > 0) [short velocityX, short velocityY, short velocityZ]");
		reg("PLAY", "CLIENTBOUND", PacketType.addMob, 15, "VarInt id, byte type, int x, int y, int z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ, Bytes metadata").needsReview("NOTE(trailing SyncedData metadata preserved as raw Bytes)");
		reg("PLAY", "CLIENTBOUND", PacketType.addPainting, 16, "VarInt id, String motive, int x, int y, int z, int facing");
		reg("PLAY", "CLIENTBOUND", PacketType.addExperienceOrb, 17, "VarInt id, int x, int y, int z, short xp");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 18, "int id, short velocityX, short velocityY, short velocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 19, "byte idsCount, idsCount * [int i]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 20, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 21, "int id, byte dx, byte dy, byte dz");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 22, "int id, byte yaw, byte pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 23, "int id, byte dx, byte dy, byte dz, byte yaw, byte pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 24, "int id, int x, int y, int z, byte yaw, byte pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 25, "int id, byte headYaw");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 26, "int id, byte event");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 27, "int id, int attachedId, byte type");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 28, "int id, Bytes metadata").needsReview("NOTE(SyncedData metadata preserved as raw Bytes)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 29, "int id, byte effect, byte amplifier, short duration");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 30, "int id, byte effect");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 31, "float levelProgress, short level, short xp");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 32, "int id, int count, count * [String string, double d, short count2, count2 * [long l, long l2, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int chunkX, int chunkZ, byte full, short sectionsWithData, short sectionsWithBlockIdsUpper, int compressedSize, Bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 34, "VarInt varInt, VarInt varInt2, short blockChangeCount, int updatesLength, if (updatesLength > 0) [Bytes(updatesLength) updates]");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 35, "int x, byte y, int z, VarInt, byte metadata");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 36, "int x, short y, int z, byte type, byte data, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 37, "VarInt id, int x, int y, int z, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunks, 38, "short count, int size, byte light, Bytes(size) bytes, count * [int i2, int i3, short s, short s2]");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 39, "float x, float y, float z, float power, int count, count * [byte n, byte o, byte p], float playerVelocityX, float playerVelocityY, float playerVelocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 40, "int event, int x, byte, int z, int data, byte global");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 41, "String name, int x, int y, int z, float volume, byte pitch, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 42, "String type, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 43, "byte event, float data");
		reg("PLAY", "CLIENTBOUND", PacketType.addGlobalEntity, 44, "VarInt id, byte type, int x, int y, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 45, "byte menuId, byte type, String displayName, byte size, byte hasCustomName, if (type == 11) [int ownerId]");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 46, "byte id");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 47, "byte menuId, short slot, ItemStack item");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 48, "byte menuId, short count, count * [ItemStack item]");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 49, "byte menuId, short dataId, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 50, "byte menuId, short interactionId, byte accepted");
		reg("PLAY", "CLIENTBOUND", PacketType.signUpdate, 51, "int x, short y, int z, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 52, "VarInt id, short, Bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 53, "int x, short y, int z, byte type, NBT nbt");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 54, "int x, int y, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 55, "VarInt count, count * [String stat, VarInt k]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 56, "String playerName, byte online, short ping");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 57, "byte i, float, float");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 58, "VarInt suggestionsCount, suggestionsCount * [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 59, "String name, String displayName, byte action");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 60, "String owner, byte updateMode, if (updateMode != 1) [String objective, int score]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 61, "byte slot, String objective");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 62, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags], if (((action == 0) || (action == 3)) || (action == 4)) [short count, count * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 63, "String channel, short, Bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 64, "String");

		// present in the parent, gone in this version
		unreg(PacketType.playerMovePosition, "PLAY", "CLIENTBOUND");
		unreg(PacketType.playerMoveAngles, "PLAY", "CLIENTBOUND");
		unreg(PacketType.playerMovePositionAndAngles, "PLAY", "CLIENTBOUND");
	}
}
