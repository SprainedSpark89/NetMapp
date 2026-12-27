package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 23w42a (protocol 1073741981).
 * Diff table: extends {@code r23w41a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r23w42a extends r23w41a {

	public r23w42a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "23w42a";
		this.protocolNumber = 1073741981;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 15, "VarInt, VarInt, byte");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 16, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 17, "VarInt slot, VarInt varInt, varInt * [String string], byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 18, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 19, "VarInt entityId, VarInt $$1, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 20, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 21, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 22, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 23, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 24, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 25, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 26, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 27, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 28, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 29, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 30, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 31, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 32, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 33, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 34, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 35, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 36, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 37, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 38, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 39, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 40, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 41, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 42, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 43, "byte flag, if (flag) != 0 [VarInt varInt], byte flag2, if (flag2) != 0 [VarInt varInt2]");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 44, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 45, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 46, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 47, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 48, "long pos, String name, String target, String pool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 49, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 50, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 51, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 52, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 53, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 54, "VarInt hand, VarInt sequence");
	}
}
