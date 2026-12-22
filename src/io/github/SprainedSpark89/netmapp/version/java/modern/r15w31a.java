package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 15w31a (protocol 49).
 * Diff table: extends {@code r15w14a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r15w31a extends r15w14a {

	public r15w31a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "15w31a";
		this.protocolNumber = 49;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 4, "VarInt id, VarInt slot, ItemStack item");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 12, "VarInt id, long uuidMost, long uuidLeast, int x, int y, int z, byte yaw, byte pitch").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 14, "VarInt id, long uuidMost, long uuidLeast, byte type, int x, int y, int z, byte pitch, byte yaw, int data, short velocityX, short velocityY, short velocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.addMob, 15, "VarInt id, long uuidMost, long uuidLeast, byte, int x, int y, int z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 30, "VarInt id, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 55, "VarInt count, count * [String stat, VarInt k]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 56, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte flag2, if (flag2) != 0 [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte flag3, if (flag3) != 0 [String text2]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 63, "String channel, Bytes bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 73, "long idMost, long idLeast, VarInt action, switch action { 0: [String name, float progress, VarInt color, VarInt overlay, byte b], 1: [], default: [], 2: [float progress2], 3: [String name2], 4: [VarInt color2, VarInt overlay2], 5: [byte b2] }");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 2, "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 8, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 9, "long pos, VarInt face, VarInt hand, byte, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 10, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 11, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 12, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 13, "float sidewaysSpeed, float forwardSpeed, byte b");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 14, "byte id");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 15, "byte menuId, short slot, byte clickData, short interactionId, byte action, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 16, "byte menuId, short actionId, byte");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 17, "short slot, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 18, "byte menuId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 19, "long pos, String string0, String string1, String string2, String string3");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 20, "byte b, float, float");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 21, "String command, byte bl, if (bl) != 0 [long pos]");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 22, "String language, byte viewDistance, VarInt chatVisibility, byte chatColors, byte modelParts, VarInt mainArm");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 23, "VarInt status");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 24, "String channel, Bytes bytes");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 25, "long targetUuidMost, long targetUuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 26, "String hash, VarInt response");

		// present in the parent, gone in this version
		unreg(PacketType.entitySync, "PLAY", "CLIENTBOUND");
		unreg(PacketType.unknownC58315662, "PLAY", "CLIENTBOUND");
		unreg(PacketType.playerUse, "PLAY", "SERVERBOUND");
	}
}
