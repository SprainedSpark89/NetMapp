package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.19.1-pre5 (protocol 1073741922).
 * Diff table: extends {@code r1_19_1_pre4} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_19_1_pre5 extends r1_19_1_pre4 {

	public r1_19_1_pre5(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.19.1-pre5";
		this.protocolNumber = 1073741922;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.unknownClientboundPlayerChatHeaderPacket, 50, "TODO").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 51, "");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatAck, 3, "");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 4, "TODO, TODO, long, byte").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call t()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 5, "TODO, TODO, long, byte").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call t()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownServerboundChatPreviewPacket, 6, "int, TODO").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 7, "TODO action").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 8, "TODO, byte, TODO, byte, byte, TODO, byte, byte").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 9, "TODO id, TODO command").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 10, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 11, "byte containerId, TODO stateId, short slotNum, byte buttonNum, TODO clickType, TODO, TODO carriedItem").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 12, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 13, "TODO identifier").needsReview("NOTE(unmapped stream call r()); NOTE(if(($$1 >= 0 && $$1 <= 32767)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 14, "TODO slot, TODO pages, TODO title").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 15, "TODO transactionId, TODO entityId").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 16, "TODO entityId, TODO $$1, byte usingSecondaryAction").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 17, "TODO pos, TODO levels, byte keepJigsaws").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 18, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 19, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 20, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 21, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 22, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 23, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 24, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 25, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 26, "TODO slot").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 27, "byte containerId, TODO recipe, byte shiftDown").needsReview("NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 28, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 29, "TODO action, TODO pos, byte, TODO sequence").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call f()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 30, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 31, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 32, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 33, "TODO bookType, byte isOpen, byte isFiltering").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 34, "TODO recipe").needsReview("NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 35, "TODO name").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 36, "TODO action").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 37, "TODO action").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(r) tab] NOTE(unmapped stream call r())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 38, "TODO item").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 39, "TODO primary, TODO secondary").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 40, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 41, "TODO pos, TODO command, TODO mode, byte $$1").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call q()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 42, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 43, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 44, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call r()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 45, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte $$3").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call a()); NOTE(unmapped stream call q()); NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 46, "TODO pos").needsReview("NOTE(unmapped stream call f()); NOTE(for($$1 < 4) -> [TODO(e) lines[$$1]] NOTE(unmapped stream call e())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 47, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 48, "TODO uuid").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 49, "TODO hand, TODO blockHit, TODO sequence").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call v()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 50, "TODO hand, TODO sequence").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call k()); unresolved field in args");
	}
}
