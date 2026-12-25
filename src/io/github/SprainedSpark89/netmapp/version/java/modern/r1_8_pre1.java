package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.8-pre1 (protocol 44).
 * Diff table: extends {@code r14w34d} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_8_pre1 extends r14w34d {

	public r1_8_pre1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.8-pre1";
		this.protocolNumber = 44;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 1, "int gameVersion, byte i, byte dimension, byte, byte maxPlayerCount, String, byte reducedDebugInfo");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 12, "VarInt id, long uuidMost, long uuidLeast, int x, int y, int z, byte yaw, byte pitch, short itemInHand, Bytes metadata").needsReview("NOTE(trailing SyncedData metadata preserved as raw Bytes)");
		reg("PLAY", "CLIENTBOUND", PacketType.addMob, 15, "VarInt id, byte type, int x, int y, int z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ, Bytes metadata").needsReview("NOTE(trailing SyncedData metadata preserved as raw Bytes)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 28, "VarInt id, Bytes metadata").needsReview("NOTE(SyncedData metadata preserved as raw Bytes)");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunks, 38, "byte light, VarInt count, count * [int chunkX, int chunkZ, short sections], Bytes data").needsReview("NOTE(raw combined chunk data preserved as Bytes)");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 39, "float x, float y, float z, float power, int count, count * [byte n, byte o, byte p], float playerVelocityX, float playerVelocityY, float playerVelocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 42, "int type, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count, Bytes parameters").needsReview("NOTE(registry-dependent VarInt parameters preserved as raw Bytes)");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 52, "VarInt id, byte scale, VarInt decorationsCount, decorationsCount * [byte j, byte b, byte b2], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 55, "VarInt count, count * [String stat, VarInt k]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 56, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte b, if (!b) [] else [String object9]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String text]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 57, "byte i, float, float");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 12, "float sidewaysSpeed, float forwardSpeed, byte i");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 19, "byte i, float, float");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 20, "String command, byte i, if (i) != 0 [long pos]");
	}
}
