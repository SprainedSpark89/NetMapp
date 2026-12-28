package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w16a (protocol 712).
 * Diff table: extends {@code r20w15a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w16a extends r20w15a {

	public r20w16a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w16a";
		this.protocolNumber = 712;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 15, "long pos, VarInt levels");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 16, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 17, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 18, "double x, double y, double z, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 19, "double x, double y, double z, float yRot, float xRot, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 20, "float yRot, float xRot, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 21, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 22, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 23, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 24, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 25, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 26, "byte, float, float");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 27, "VarInt action, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 28, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 29, "float xxa, float zza, byte");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 30, "VarInt purpose, if (purpose == 0) [String recipe] else [if (purpose == 1) [byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable, byte blastFurnaceGuiOpen, byte blastFurnaceFilteringCraftable, byte smokerGuiOpen, byte smokerFilteringCraftable]]");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 31, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 32, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 33, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 34, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 35, "VarInt primary, VarInt secondary");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 36, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 37, "long pos, String command, VarInt mode, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 38, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 39, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 40, "long pos, String name, String target, String pool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 41, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 42, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 43, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 44, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 45, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 46, "VarInt hand");
	}
}
