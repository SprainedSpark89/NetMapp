package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 25w20a (protocol 1073742074).
 * Diff table: extends {@code r25w19a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r25w20a extends r25w19a {

	public r25w20a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "25w20a";
		this.protocolNumber = 1073742074;

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.clearDialog, 17, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.showDialog, 18, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.unknownC42092314, 3, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.changeGameMode, 4, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatAck, 5, "TODO").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 6, "TODO").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommandSigned, 7, "TODO, TODO, long").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call t()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 8, "TODO, TODO, long, TODO").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call t()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 9, "").needsReview("NOTE(helper Data.a() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.chunkBatchReceived, 10, "float");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 11, "TODO action").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.clientTickEnd, 12, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 13, "");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 14, "TODO id, TODO command").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call d()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 15, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 16, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 17, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 18, "TODO containerId").needsReview("NOTE(unmapped stream call x()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 19, "TODO, TODO, byte").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call x()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.cookieResponse, 20, "TODO, TODO").needsReview("NOTE(unmapped stream call q()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 21, "String identifier, Bytes data");
		reg("PLAY", "SERVERBOUND", PacketType.debugSampleSubscription, 22, "TODO").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 23, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 24, "TODO transactionId, TODO entityId").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 25, "TODO entityId, TODO $$1, byte usingSecondaryAction").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 26, "TODO pos, TODO levels, byte keepJigsaws").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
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
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 40, "TODO action, TODO pos, byte, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 41, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 42, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerLoaded, 43, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 44, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 45, "TODO bookType, byte isOpen, byte isFiltering").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 46, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 47, "TODO name").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 48, "TODO, TODO").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 49, "TODO action").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(q) tab] NOTE(unmapped stream call q())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 50, "TODO item").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 51, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 52, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 53, "TODO pos, TODO command, TODO mode, byte $$1").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call p()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 54, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 55, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 56, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState, TODO, TODO selectionPriority, TODO placementPriority").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call q()); NOTE(unmapped stream call p()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 57, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte $$3").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call b()); NOTE(unmapped stream call p()); NOTE(unmapped stream call d()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.setTestBlock, 58, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 59, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); NOTE(for($$1 < 4) -> [TODO(d) lines[$$1]] NOTE(unmapped stream call d())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 60, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 61, "TODO uuid").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.testInstanceBlockAction, 62, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 63, "TODO hand, TODO blockHit, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call v()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 64, "TODO hand, TODO sequence, float yRot, float xRot").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customClickAction, 65, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 10, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearDialog, 132, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.showDialog, 133, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
	}
}
