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
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 15, "TODO pos, TODO levels").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 16, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 17, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 18, "double x, double y, double z");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 19, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 20, "float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 21, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 22, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 23, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 24, "TODO slot").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 25, "byte containerId, TODO recipe, byte shiftDown").needsReview("NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 26, "byte, float, float");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 27, "TODO action, TODO pos, byte").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 28, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 29, "float xxa, float zza, byte");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 30, "TODO purpose").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.purpose == ServerboundRecipeBookUpdatePacket.Purpose.SHOWN)) -> [TODO(o) recipe] NOTE(unmapped stream call o()) else[] NOTE(if((this.purpose == ServerboundRecipeBookUpdatePacket.Purpose.SETTINGS)) -> [Byte guiOpen, Byte filteringCraftable, Byte furnaceGuiOpen, Byte furnaceFilteringCraftable, Byte blastFurnaceGuiOpen, Byte blastFurnaceFilteringCraftable, Byte smokerGuiOpen, Byte smokerFilteringCraftable])); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 31, "TODO name").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 32, "TODO action").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 33, "TODO action").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(o) tab] NOTE(unmapped stream call o())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 34, "TODO item").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 35, "TODO primary, TODO secondary").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 36, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 37, "TODO pos, TODO command, TODO mode, byte").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 38, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 39, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 40, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 41, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 42, "TODO pos").needsReview("NOTE(unmapped stream call e()); NOTE(for(var2 < 4) -> [TODO(e) lines[var2]] NOTE(unmapped stream call e())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 43, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 44, "TODO uuid").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 45, "TODO hand, TODO blockHit").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 46, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
	}
}
