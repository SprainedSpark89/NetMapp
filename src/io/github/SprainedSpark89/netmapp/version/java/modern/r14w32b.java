package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w32b (protocol 34).
 * Diff table: extends {@code r14w32a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w32b extends r14w32a {

	public r14w32b(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w32b";
		this.protocolNumber = 34;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 1, "int gameVersion, byte n, byte dimension, byte, byte maxPlayerCount, String, byte reducedDebugInfo");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunks, 38, "byte light, VarInt n2").needsReview("NOTE(for(n < n2) -> [Integer chunkX[n], Integer chunkZ[n], Short]); NOTE(for(n < n2) -> [Bytes])");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 39, "float x, float y, float z, float power, int count, count * [byte n5, byte n6, byte n7], float playerVelocityX, float playerVelocityY, float playerVelocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 42, "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count").needsReview("NOTE(for(i < n) -> [VarInt parameters[i]])");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 52, "VarInt id, byte scale, VarInt decorationsCount, decorationsCount * [byte s, byte b, byte b2], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 55, "VarInt count, count * [String stat, VarInt n2]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 56, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt count2, count2 * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt worldSettings__GameMode, VarInt n2, byte b, if (!b) [] else [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt worldSettings__GameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt n22], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String text2]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 57, "byte by, float, float");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 12, "float sidewaysSpeed, float forwardSpeed, byte by");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 19, "byte by, float, float");
	}
}
