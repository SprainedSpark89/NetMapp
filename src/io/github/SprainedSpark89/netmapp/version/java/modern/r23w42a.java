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
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 15, "TODO, TODO, byte").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 16, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 17, "TODO slot, TODO pages, TODO title").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 18, "TODO transactionId, TODO entityId").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 19, "TODO entityId, TODO $$1, byte usingSecondaryAction").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 20, "TODO pos, TODO levels, byte keepJigsaws").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 21, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 22, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 23, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 24, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 25, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 26, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 27, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 28, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 29, "TODO slot").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 30, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 31, "byte containerId, TODO recipe, byte shiftDown").needsReview("NOTE(unmapped stream call t()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 32, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 33, "TODO action, TODO pos, byte, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call e()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 34, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 35, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 36, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 37, "TODO bookType, byte isOpen, byte isFiltering").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 38, "TODO recipe").needsReview("NOTE(unmapped stream call t()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 39, "TODO name").needsReview("NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 40, "TODO action").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 41, "TODO action").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(t) tab] NOTE(unmapped stream call t())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 42, "TODO item").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 43, "TODO primary, TODO secondary").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 44, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 45, "TODO pos, TODO command, TODO mode, byte $$1").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call s()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 46, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 47, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 48, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call t()); NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 49, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte $$3").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call b()); NOTE(unmapped stream call s()); NOTE(unmapped stream call d()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 50, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); NOTE(for($$1 < 4) -> [TODO(d) lines[$$1]] NOTE(unmapped stream call d())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 51, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 52, "TODO uuid").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 53, "TODO hand, TODO blockHit, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call y()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 54, "TODO hand, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call n()); unresolved field in args");
	}
}
