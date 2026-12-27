package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.21.6 (protocol 771).
 * Diff table: extends {@code r1_21_5} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_21_6 extends r1_21_5 {

	public r1_21_6(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.21.6";
		this.protocolNumber = 771;

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.customClickAction, 8, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.clearDialog, 17, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.showDialog, 18, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.unknownC42092314, 3, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.changeGameMode, 4, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatAck, 5, "VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 6, "String");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommandSigned, 7, "String, long, long");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 8, "String, long, long, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 9, "").needsReview("NOTE(helper Data.a() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.chunkBatchReceived, 10, "float");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 11, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientTickEnd, 12, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 13, "");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 14, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 15, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 16, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 17, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 18, "TODO containerId").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 19, "VarInt, TODO, byte").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.cookieResponse, 20, "String, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 21, "String identifier, Bytes data");
		reg("PLAY", "SERVERBOUND", PacketType.debugSampleSubscription, 22, "VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 23, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 24, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 25, "VarInt entityId, VarInt $$1, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 26, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 27, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 28, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 29, "double $$1, double $$2, double $$3, byte $$4");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 30, "double $$1, double $$2, double $$3, float $$4, float $$5, byte $$6");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 31, "float $$1, float $$2, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 32, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 33, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 34, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItemFromBlock, 35, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.pickItemFromEntity, 36, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 37, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 38, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 39, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 40, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 41, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 42, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerLoaded, 43, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 44, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 45, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 46, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 47, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 48, "long uuidMost, long uuidLeast, VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 49, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 50, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 51, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 52, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 53, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 54, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 55, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 56, "long pos, String name, String target, String pool, String finalState, String, VarInt selectionPriority, VarInt placementPriority");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 57, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.setTestBlock, 58, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 59, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 60, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 61, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.testInstanceBlockAction, 62, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 63, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 64, "VarInt hand, VarInt sequence, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.customClickAction, 65, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 10, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.trackedWaypoint, 131, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearDialog, 132, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.showDialog, 133, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginFail, 0, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// STATUS / CLIENTBOUND
		reg("STATUS", "CLIENTBOUND", PacketType.serverStatus, 0, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
	}
}
