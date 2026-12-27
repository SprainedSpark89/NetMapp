package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 24w13a (protocol 1073742006).
 * Diff table: extends {@code r24w12a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r24w13a extends r24w12a {

	public r24w13a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "24w13a";
		this.protocolNumber = 1073742006;

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resetChat, 6, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.registryData, 7, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPop, 8, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPush, 9, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.storeCookie, 10, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.transfer, 11, "String, VarInt");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 12, "VarInt varInt, varInt * [String string]");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 13, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.selectKnownPacks, 14, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 4, "String");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommandSigned, 5, "String, long, long");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 6, "String, long, long, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 7, "").needsReview("NOTE(helper Data.a() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.chunkBatchReceived, 8, "float");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 9, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 10, "");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 11, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 12, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 13, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 14, "byte containerId, TODO stateId, short slotNum, byte buttonNum, TODO clickType").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); NOTE(helper SLOTS_STREAM_CODEC.decode() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 15, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 16, "VarInt, VarInt, byte");
		reg("PLAY", "SERVERBOUND", PacketType.cookieResponse, 17, "String, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 18, "String identifier, Bytes data");
		reg("PLAY", "SERVERBOUND", PacketType.debugSampleSubscription, 19, "VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 20, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 21, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 22, "VarInt entityId, VarInt $$1, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 23, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 24, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 25, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 26, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 27, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 28, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 29, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 30, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 31, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 32, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 33, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 34, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 35, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 36, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 37, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 38, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 39, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 40, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 41, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 42, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 43, "long uuidMost, long uuidLeast, VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 44, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 45, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 46, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 47, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 48, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 49, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 50, "short slotNum").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 51, "long pos, String name, String target, String pool, String finalState, VarInt selectionPriority, VarInt placementPriority");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 52, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 53, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 54, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 55, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 56, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 57, "VarInt hand, VarInt sequence");
	}
}
