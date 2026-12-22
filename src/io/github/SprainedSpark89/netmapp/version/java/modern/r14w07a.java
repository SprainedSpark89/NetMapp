package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w07a (protocol 11).
 * Diff table: extends {@code r14w06a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w07a extends r14w06a {

	public r14w07a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w07a";
		this.protocolNumber = 11;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 1, "int gameVersion, byte n, byte dimension, byte, byte maxPlayerCount, String");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 12, "VarInt id, String, String, VarInt n, int x, int y, int z, byte yaw, byte pitch, short itemInHand").needsReview("NOTE(for(i < n) -> [String string, String string2, String string3]); NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunks, 38, "short count, int size, byte light, Bytes(size) bytes, count * [int i, int i2, short s, short s2]");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 39, "float x, float y, float z, float power, int count, count * [byte n5, byte n6, byte n7], float playerVelocityX, float playerVelocityY, float playerVelocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 55, "VarInt count, count * [String stat, VarInt n2]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 57, "byte by, float, float");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 62, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags, String nameTagVisibility, byte color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 12, "float sidewaysSpeed, float forwardSpeed, byte by");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 19, "byte by, float, float");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "String key, short s, Bytes(s) byArray, short s2, Bytes(s2) byArray2");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "short s, Bytes(s) byArray, short s2, Bytes(s2) byArray2");
	}
}
