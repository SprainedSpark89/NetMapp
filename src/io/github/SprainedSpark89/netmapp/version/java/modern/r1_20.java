package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.20 (protocol 763).
 * Diff table: extends {@code r1_19_4} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_20 extends r1_19_4 {

	public r1_20(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.20";
		this.protocolNumber = 763;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 40, "int i, byte b, byte b2, byte b3, VarInt varInt, varInt * [String string], NBT nbt, String string2, String string3, long l, VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b4, byte b5, byte b6, byte b7, byte flag, if (flag) != 0 [String string4, long l2], VarInt varInt5");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 49, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 54, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 56, "VarInt playerId, String message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 65, "String dimensionType, String dimension, long seed, byte playerGameType, byte previousPlayerGameType, byte isDebug, byte isFlat, byte dataToKeep, byte flag, if (flag) != 0 [String string, long l], VarInt portalCooldown");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 67, "long sectionPos, VarInt varInt, varInt * [VarLong varLong]");

		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 36, "int chunkX, int chunkZ, NBT heightmaps, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 39, "VarInt x, VarInt z, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 46, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");
	
		// also covers (same protocol and packet table): 1.20.1
		this.aliases.add("1.20.1");
}
}
