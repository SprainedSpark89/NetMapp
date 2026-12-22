package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 19w13a (protocol 468).
 * Diff table: extends {@code r19w12b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r19w13a extends r19w12b {

	public r19w13a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "19w13a";
		this.protocolNumber = 468;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 37, "int gameVersion, byte i, int, byte maxPlayerCount, String, VarInt f_18641261, byte reducedDebugInfo");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 90, "VarInt f_04994066");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 39, "long f_08726941, String f_93343992, String f_36705452, String f_31461528");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 40, "long pos, VarInt type, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte i");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 41, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 42, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 43, "long targetUuidMost, long targetUuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 44, "VarInt hand, long f_65176246_pos, VarInt f_65176246_direction, float f_65176246_offsetX, float f_65176246_offsetY, float f_65176246_offsetZ, byte f_65176246_inside");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 45, "VarInt hand");
	}
}
