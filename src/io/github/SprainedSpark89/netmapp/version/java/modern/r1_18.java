package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.18 (protocol 757).
 * Diff table: extends {@code r1_17_1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_18 extends r1_17_1 {

	public r1_18(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.18";
		this.protocolNumber = 757;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC36919255, 8, "long, VarInt, VarInt, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 10, "long pos, VarInt, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 13, "long idMost, long idLeast, VarInt $$1").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 17, "VarInt id, VarInt $$1, VarInt $$2, TODO $$4").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 18, "TODO $$1, VarInt $$2").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 34, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 37, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int, byte, byte, byte, TODO, TODO, String, long, VarInt, VarInt, VarInt, byte, byte, byte, byte").needsReview("NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readWithCodec()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 39, "VarInt mapId, byte scale, byte locked, byte $$1").needsReview("NOTE(if(($$0.readBoolean())) -> [TODO(readList) decorations] NOTE(unmapped stream call readList())); NOTE(if(($$1 > 0)) -> [Byte $$2, Byte $$3, Byte $$4, byte[] $$5])");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 41, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 42, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 43, "VarInt $$1, byte $$2, byte $$3, byte $$4");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 50, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 60, "String url, String hash, byte required").needsReview("NOTE(if(($$0.readBoolean())) -> [TODO(readComponent) prompt] NOTE(unmapped stream call readComponent()))");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 63, "long sectionPos, byte suppressLightUpdates, VarInt $$1, $$1 * [VarLong $$3]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 80, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, ItemStack $$4])");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 86, "String owner, VarInt method, String $$1").needsReview("NOTE(if((this.method != Method.REMOVE)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 87, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 88, "TODO text").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 89, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 90, "TODO text").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 91, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 92, "VarInt, VarInt source, VarInt id, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 93, "VarInt, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 94, "byte $$1, if (($$1 & 1) > 0) [VarInt source], if (($$1 & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 95, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 96, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 97, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 98, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 99, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readMap()); NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 100, "VarInt entityId, TODO attributes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 101, "VarInt entityId, byte effectId, byte effectAmplifier, VarInt effectDurationTicks, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 102, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 103, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 5, "String, byte, VarInt, byte, byte, VarInt, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 13, "VarInt entityId, VarInt $$1, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 17, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 18, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 19, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 20, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 25, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 28, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 38, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 42, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "4 * [int i], String $$4");

		// also covers (same protocol and packet table): 1.18.1
		this.aliases.add("1.18.1");
	}
}
