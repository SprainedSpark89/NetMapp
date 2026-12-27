package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 21w40a (protocol 1073741868).
 * Diff table: extends {@code r21w39a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r21w40a extends r21w39a {

	public r21w40a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "21w40a";
		this.protocolNumber = 1073741868;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int i, byte b, byte b2, byte b3, VarInt varInt, varInt * [String string], NBT nbt, NBT nbt2, String string2, long l, VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b4, byte b5, byte b6, byte b7");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 87, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 88, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 89, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 90, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 91, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 92, "VarInt, VarInt source, VarInt id, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 93, "VarInt, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 94, "byte $$1, if (($$1 & 1) > 0) [VarInt source], if (($$1 & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 95, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 96, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 97, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 98, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 99, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readMap()); NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 100, "VarInt entityId, VarInt varInt, varInt * [String $$1, double $$3, VarInt varInt2, varInt2 * [long uuidMost, long uuidLeast, double d, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 101, "VarInt entityId, byte effectId, byte effectAmplifier, VarInt effectDurationTicks, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 102, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 103, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
	}
}
