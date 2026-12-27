package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 22w18a (protocol 1073741907).
 * Diff table: extends {@code r22w17a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r22w18a extends r22w17a {

	public r22w18a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "22w18a";
		this.protocolNumber = 1073741907;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 13, "VarInt id, VarInt $$1, VarInt $$2, VarInt varInt, varInt * [String $$2x, byte flag, if (flag) != 0 [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 35, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt varInt, varInt * [VarInt $$1x, byte $$2x, byte $$3x, byte $$4x, byte flag2, if (flag2) != 0 [String string]]], byte $$1, if ($$1 > 0) [byte $$2, byte $$3, byte $$4, byte[] $$5]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 47, "String, VarInt, long");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 57, "String url, String hash, byte required, byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 61, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 92, "String, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 99, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags, byte flag, if (flag) != 0 [NBT nbt]");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 3, "String, long");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 4, "String message, long");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 5, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 6, "String, byte, VarInt, byte, byte, VarInt, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 7, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 8, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 9, "byte containerId, VarInt stateId, short slotNum, byte buttonNum, VarInt clickType, VarInt varInt, varInt * [short s, ItemStack item], ItemStack carriedItem");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 10, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 11, "String identifier, Bytes bytes");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 12, "VarInt slot, VarInt varInt, varInt * [String string], byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 13, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 14, "VarInt entityId, VarInt $$1, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 15, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 16, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 17, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 18, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 19, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 20, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 21, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 22, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 23, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 24, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 25, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 26, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 27, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 28, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 29, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 30, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 31, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 32, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 33, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 34, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 35, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 36, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 37, "byte flag, if (flag) != 0 [VarInt varInt], byte flag2, if (flag2) != 0 [VarInt varInt2]");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 38, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 39, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 40, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 41, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 42, "long pos, String name, String target, String pool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 43, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 44, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 45, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 46, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 47, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 48, "VarInt hand, VarInt sequence");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.loginCustomPayload, 2, "VarInt transactionId, byte flag");
	}
}
