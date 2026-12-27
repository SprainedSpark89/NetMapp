package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 24w44a (protocol 1073742044).
 * Diff table: extends {@code r1_21_2_rc2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r24w44a extends r1_21_2_rc2 {

	public r24w44a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "24w44a";
		this.protocolNumber = 1073742044;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.pickItemFromBlock, 34, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.pickItemFromEntity, 35, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 36, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 37, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 38, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 39, "TODO action, TODO pos, byte, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 40, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 41, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 42, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 43, "TODO bookType, byte isOpen, byte isFiltering").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 44, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 45, "TODO name").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 46, "TODO, TODO").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 47, "TODO action").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(q) tab] NOTE(unmapped stream call q())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 48, "TODO item").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 49, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 50, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 51, "TODO pos, TODO command, TODO mode, byte $$1").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call p()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 52, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 53, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 54, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState, TODO, TODO selectionPriority, TODO placementPriority").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call q()); NOTE(unmapped stream call p()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 55, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte $$3").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call b()); NOTE(unmapped stream call p()); NOTE(unmapped stream call d()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 56, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); NOTE(for($$1 < 4) -> [TODO(d) lines[$$1]] NOTE(unmapped stream call d())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 57, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 58, "TODO uuid").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 59, "TODO hand, TODO blockHit, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call v()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 60, "TODO hand, TODO sequence, float yRot, float xRot").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call l()); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 42, "byte overrideLimiter, byte alwaysShow, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 99, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.pickItem, "PLAY", "SERVERBOUND");
	}
}
