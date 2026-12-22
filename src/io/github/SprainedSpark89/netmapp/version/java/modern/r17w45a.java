package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 17w45a (protocol 343).
 * Diff table: extends {@code r17w43b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r17w45a extends r17w43b {

	public r17w45a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "17w45a";
		this.protocolNumber = 343;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 14, "String message, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 15, "int i, int i2, VarInt updatesCount, updatesCount * [short s, VarInt varInt]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 16, "");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 34, "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count").needsReview("NOTE(helper fromPacket() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 73, "byte i, if ((i & 1) > 0) [VarInt category], if ((i & 2) > 0) [String sound]");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 74, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 75, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 76, "VarInt id, VarInt collectorId, VarInt count");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 77, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 78, "byte reset, VarInt i, VarInt i, VarInt i").needsReview("NOTE(for(j < i) -> [String c_22168528] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String c_221685282]); NOTE(for(l < i) -> [String c_221685283] NOTE(helper AdvancementProgress.deserialize() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 79, "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 80, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 1, "String message");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 2, "VarInt status");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 3, "String language, byte viewDistance, VarInt chatVisibility, byte chatColors, byte modelParts, VarInt mainArm");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 4, "byte menuId, short actionId, byte");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 5, "byte menuId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 6, "byte menuId, short slot, byte clickData, short interactionId, VarInt action, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 7, "byte id");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 8, "String channel, Bytes");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 9, "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 10, "long timeMillis");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 11, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 12, "double x, double minY, double z, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 13, "double x, double minY, double z, float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 14, "float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 15, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 16, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 17, "byte menuId, VarInt, byte shift");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 18, "byte b, float, float");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 19, "VarInt action, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 20, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 21, "float sidewaysSpeed, float forwardSpeed, byte b");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 22, "VarInt purpose, if (purpose == 0) [int recipe] else [if (purpose == 1) [byte guiOpen, byte filteringCraftable]]");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 23, "VarInt response");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 24, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 25, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 26, "short slot, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 27, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 28, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 29, "long targetUuidMost, long targetUuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 30, "long pos, VarInt face, VarInt hand, float faceX, float faceY, float faceZ");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 31, "VarInt hand");

		// present in the parent, gone in this version
		unreg(PacketType.commandSuggestions, "PLAY", "CLIENTBOUND");
		unreg(PacketType.commandSuggestions, "PLAY", "SERVERBOUND");
	}
}
