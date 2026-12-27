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
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPop, 8, "TODO").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPush, 9, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.storeCookie, 10, "TODO").needsReview("NOTE(unmapped stream call q()); NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.transfer, 11, "TODO, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 12, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 13, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.selectKnownPacks, 14, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 4, "TODO").needsReview("NOTE(unmapped stream call d()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommandSigned, 5, "TODO, TODO, long").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call t()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 6, "TODO, TODO, long, TODO").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call t()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 7, "").needsReview("NOTE(helper Data.a() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.chunkBatchReceived, 8, "float");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 9, "TODO action").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 10, "");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 11, "TODO id, TODO command").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call d()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 12, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 13, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 14, "byte containerId, TODO stateId, short slotNum, byte buttonNum, TODO clickType").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); NOTE(helper SLOTS_STREAM_CODEC.decode() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 15, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 16, "TODO, TODO, byte").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.cookieResponse, 17, "TODO, TODO").needsReview("NOTE(unmapped stream call q()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 18, "String identifier, Bytes data");
		reg("PLAY", "SERVERBOUND", PacketType.debugSampleSubscription, 19, "TODO").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 20, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 21, "TODO transactionId, TODO entityId").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 22, "TODO entityId, TODO $$1, byte usingSecondaryAction").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 23, "TODO pos, TODO levels, byte keepJigsaws").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 24, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 25, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 26, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 27, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 28, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 29, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 30, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 31, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 32, "TODO slot").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 33, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 34, "byte containerId, TODO recipe, byte shiftDown").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 35, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 36, "TODO action, TODO pos, byte, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 37, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 38, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 39, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 40, "TODO bookType, byte isOpen, byte isFiltering").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 41, "TODO recipe").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 42, "TODO name").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 43, "TODO, TODO").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 44, "TODO action").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(q) tab] NOTE(unmapped stream call q())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 45, "TODO item").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 46, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 47, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 48, "TODO pos, TODO command, TODO mode, byte $$1").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call p()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 49, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 50, "short slotNum").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 51, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState, TODO selectionPriority, TODO placementPriority").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call q()); NOTE(unmapped stream call p()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 52, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte $$3").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call b()); NOTE(unmapped stream call p()); NOTE(unmapped stream call d()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 53, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); NOTE(for($$1 < 4) -> [TODO(d) lines[$$1]] NOTE(unmapped stream call d())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 54, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 55, "TODO uuid").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 56, "TODO hand, TODO blockHit, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call v()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 57, "TODO hand, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call l()); unresolved field in args");
	}
}
