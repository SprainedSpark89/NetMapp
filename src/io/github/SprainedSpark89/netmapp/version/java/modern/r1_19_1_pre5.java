package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.19.1-pre5 (protocol 1073741922).
 * Diff table: extends {@code r1_19_1_pre4} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_19_1_pre5 extends r1_19_1_pre4 {

	public r1_19_1_pre5(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.19.1-pre5";
		this.protocolNumber = 1073741922;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.unknownClientboundPlayerChatHeaderPacket, 50, "byte[]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 51, "");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatAck, 3, "");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 4, "String, long, long, byte");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 5, "String, long, long, byte");
		reg("PLAY", "SERVERBOUND", PacketType.unknownServerboundChatPreviewPacket, 6, "int, String");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 7, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 8, "String, byte, VarInt, byte, byte, VarInt, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 9, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 10, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 11, "byte containerId, VarInt stateId, short slotNum, byte buttonNum, VarInt clickType, VarInt varInt, varInt * [short s, ItemStack item], ItemStack carriedItem");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 12, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 13, "String identifier, Bytes bytes");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 14, "VarInt slot, VarInt varInt, varInt * [String string], byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 15, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 16, "VarInt entityId, VarInt $$1, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 17, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 18, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 19, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 20, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 21, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 22, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 23, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 24, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 25, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 26, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 27, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 28, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 29, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 30, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 31, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 32, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 33, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 34, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 35, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 36, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 37, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 38, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 39, "byte flag, if (flag) != 0 [VarInt varInt], byte flag2, if (flag2) != 0 [VarInt varInt2]");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 40, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 41, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 42, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 43, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 44, "long pos, String name, String target, String pool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 45, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 46, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 47, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 48, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 49, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 50, "VarInt hand, VarInt sequence");
	}
}
