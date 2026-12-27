package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 24w45a (protocol 1073742045).
 * Diff table: extends {@code r24w44a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r24w45a extends r24w44a {

	public r24w45a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "24w45a";
		this.protocolNumber = 1073742045;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 32, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerLoaded, 42, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 43, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 44, "TODO bookType, byte isOpen, byte isFiltering").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 45, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 46, "TODO name").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 47, "TODO, TODO").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 48, "TODO action").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(q) tab] NOTE(unmapped stream call q())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 49, "TODO item").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 50, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 51, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 52, "TODO pos, TODO command, TODO mode, byte $$1").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call p()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 53, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 54, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 55, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState, TODO, TODO selectionPriority, TODO placementPriority").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call q()); NOTE(unmapped stream call p()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 56, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte $$3").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call b()); NOTE(unmapped stream call p()); NOTE(unmapped stream call d()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 57, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); NOTE(for($$1 < 4) -> [TODO(d) lines[$$1]] NOTE(unmapped stream call d())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 58, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 59, "TODO uuid").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 60, "TODO hand, TODO blockHit, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call v()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 61, "TODO hand, TODO sequence, float yRot, float xRot").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call l()); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 51, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
	}
}
