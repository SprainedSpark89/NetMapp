package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w32a (protocol 33).
 * Diff table: extends {@code r14w31a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w32a extends r14w31a {

	public r14w32a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w32a";
		this.protocolNumber = 33;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 1, "int gameVersion, byte i, byte dimension, byte, byte maxPlayerCount, String, byte reducedDebugInfo");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunks, 38, "byte light, VarInt i").needsReview("NOTE(for(j < i) -> [Integer chunkX[j], Integer chunkZ[j], Short]); NOTE(for(j < i) -> [Bytes])");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 39, "float x, float y, float z, float power, int count, count * [byte n, byte o, byte p], float playerVelocityX, float playerVelocityY, float playerVelocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 42, "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count").needsReview("NOTE(for(j < i) -> [VarInt parameters[j]])");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 52, "VarInt id, byte scale, VarInt decorationsCount, decorationsCount * [byte j, byte b, byte b2], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 55, "VarInt count, count * [String stat, VarInt k]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 56, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte b, if (!b) [] else [String object9]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String text]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 57, "byte i, float, float");
		reg("PLAY", "CLIENTBOUND", PacketType.entitySync, 73, "VarInt id, NBT nbt");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 2, "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3]");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 12, "float sidewaysSpeed, float forwardSpeed, byte i");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 19, "byte i, float, float");
	}
}
