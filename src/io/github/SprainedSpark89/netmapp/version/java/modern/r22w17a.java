package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 22w17a (protocol 1073741906).
 * Diff table: extends {@code r22w16b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r22w17a extends r22w16b {

	public r22w17a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "22w17a";
		this.protocolNumber = 1073741906;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 12, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 13, "TODO id, TODO $$1, TODO $$2, TODO $$4").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 14, "TODO entries, TODO rootIndex").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 15, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 16, "byte containerId, TODO stateId, TODO items, TODO carriedItem").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 17, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 18, "byte containerId, TODO stateId, short slot, TODO itemStack").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 19, "TODO item, TODO duration").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 20, "TODO identifier").needsReview("NOTE(unmapped stream call q()); NOTE(if(($$1 >= 0 && $$1 <= 1048576)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 21, "TODO name, TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call q()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 22, "TODO reason").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 23, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 24, "float x, float y, float z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 25, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 26, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 27, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 28, "double newCenterX, double newCenterZ, double oldSize, double newSize, TODO lerpTime, TODO newAbsoluteMaxSize, TODO warningBlocks, TODO warningTime").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 29, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 30, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 31, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 32, "TODO $$1, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(unmapped stream call a()); NOTE(helper readParticle() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 33, "TODO x, TODO z").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 34, "int, byte, byte, byte, TODO, TODO, TODO, long, TODO, TODO, TODO, byte, byte, byte, byte").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call q()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 35, "TODO mapId, byte scale, byte locked, byte $$1").needsReview("NOTE(unmapped stream call j()); NOTE(if(($$0.readBoolean())) -> [TODO(a) decorations] NOTE(unmapped stream call a())); NOTE(if(($$1 > 0)) -> [Byte $$2, Byte $$3, Byte $$4, TODO(b) $$5] NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 36, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call j()); NOTE(helper MerchantOffers.b() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 37, "TODO $$1, short $$2, short $$3, short $$4, byte $$5").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 38, "TODO $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 39, "TODO $$1, byte $$2, byte $$3, byte $$4").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 40, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 41, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 42, "TODO containerId, TODO type, TODO title").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 43, "TODO pos").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 44, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 45, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 46, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 47, "TODO, byte, long").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 92, "TODO, byte").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 93, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 94, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 95, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 96, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 97, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 98, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 99, "TODO entityId, TODO effect, byte effectAmplifier, TODO effectDurationTicks, byte flags, byte $$1").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); NOTE(if(($$1)) -> [TODO(a) factorData] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 100, "TODO recipes").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 101, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 3, "long, TODO message").needsReview("NOTE(unmapped stream call e()); unresolved field in args");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "TODO gameProfile").needsReview("NOTE(unmapped stream call u()); unresolved field in args");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.hello, 0, "TODO, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "TODO keybytes, TODO nonceOrSaltSignature").needsReview("NOTE(unmapped stream call b()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.chatMessage, "PLAY", "CLIENTBOUND");
	}
}
