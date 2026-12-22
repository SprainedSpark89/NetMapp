package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 19w11a (protocol 464).
 * Diff table: extends {@code r19w09a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r19w11a extends r19w09a {

	public r19w11a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "19w11a";
		this.protocolNumber = 464;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 13, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 37, "int gameVersion, byte i, int, byte maxPlayerCount, String, byte reducedDebugInfo");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 56, "int, byte, String");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 89, "VarInt f_20294831, VarInt f_10859103, VarInt f_89271531, byte f_60493121").needsReview("NOTE(helper TradeOffers.deserialize() consumes stream data)");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.unknownC42092314, 2, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 3, "String message");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 4, "VarInt status");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 5, "String language, byte viewDistance, VarInt chatVisibility, byte chatColors, byte modelParts, VarInt mainArm");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 6, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 7, "byte menuId, short actionId, byte");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 8, "byte menuId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 9, "byte menuId, short slot, byte clickData, short interactionId, VarInt action, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 10, "byte id");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 11, "String channel, Bytes");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 12, "ItemStack book, byte sign, VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 13, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 14, "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 15, "byte f_60785129");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 16, "long timeMillis");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 17, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 18, "double x, double minY, double z, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 19, "double x, double minY, double z, float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 20, "float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 21, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 22, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 23, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 24, "byte menuId, String recipe, byte shift");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 25, "byte b, float, float");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 26, "VarInt action, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 27, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 28, "float sidewaysSpeed, float forwardSpeed, byte b");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 29, "VarInt purpose, if (purpose == 0) [String recipe] else [if (purpose == 1) [byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable, byte f_82630921, byte f_50136713, byte f_63920509, byte f_58606786]]");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 30, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 31, "VarInt response");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 32, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 33, "VarInt index");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 34, "VarInt primaryEffect, VarInt secondaryEffect");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 35, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 36, "long pos, String input, VarInt mode, byte i");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 37, "VarInt id, String input, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 38, "short slot, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 39, "long pos, VarInt type, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte i");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 40, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 41, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 42, "long targetUuidMost, long targetUuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 43, "VarInt hand, long f_65176246_pos, VarInt f_65176246_direction, float f_65176246_offsetX, float f_65176246_offsetY, float f_65176246_offsetZ, byte f_65176246_inside");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 44, "VarInt hand");
	}
}
