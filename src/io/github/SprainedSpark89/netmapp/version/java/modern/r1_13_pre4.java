package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.13-pre4 (protocol 386).
 * Diff table: extends {@code r1_13_pre3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_13_pre4 extends r1_13_pre3 {

	public r1_13_pre4(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.13-pre4";
		this.protocolNumber = 386;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "VarInt id, VarInt i, VarInt j, VarInt count, count * [String string, byte flag, if (flag) != 0 [String text]]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "VarInt").needsReview("NOTE(for(i < entrys.length) -> [Byte b, int[] is] NOTE(?: [VarInt] / []) NOTE(helper createBuilder() consumes stream data)); NOTE(while((!deque.isEmpty())) ->  NOTE(while((iterator.hasNext())) ->  NOTE(if((!entry.build(entrys))) -> jump)) NOTE(if((bl)) -> jump))");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 37, "VarInt id, byte scale, byte trackingPosition, VarInt decorationsCount, decorationsCount * [VarInt type, byte b, byte b2, byte b3, byte flag, if (flag) != 0 [String string]], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 47, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte b, if (!b) [] else [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String text2]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 80, "byte reset, VarInt i, VarInt i, VarInt i").needsReview("NOTE(for(j < i) -> [String identifier] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String identifier2]); NOTE(for(l < i) -> [String identifier3] NOTE(helper AdvancementProgress.deserialize() consumes stream data))");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 10, "ItemStack book, byte sign");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 11, "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 12, "long timeMillis");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 13, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 14, "double x, double minY, double z, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 15, "double x, double minY, double z, float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 16, "float yaw, float pitch, byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 17, "double x, double y, double z, float yaw, float pitch");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 18, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 19, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 20, "byte menuId, String recipe, byte shift");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 21, "byte b, float, float");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 22, "VarInt action, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 23, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 24, "float sidewaysSpeed, float forwardSpeed, byte b");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 25, "VarInt purpose, if (purpose == 0) [String recipe] else [if (purpose == 1) [byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable]]");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 26, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 27, "VarInt response");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 28, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 29, "VarInt index");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 30, "VarInt primaryEffect, VarInt secondaryEffect");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 31, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 32, "long pos, String input, VarInt mode, byte i");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 33, "VarInt id, String input, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 34, "short slot, ItemStack item");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 35, "long pos, VarInt type, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte i");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 36, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 37, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 38, "long targetUuidMost, long targetUuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 39, "long pos, VarInt face, VarInt hand, float faceX, float faceY, float faceZ");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 40, "VarInt hand");
	}
}
