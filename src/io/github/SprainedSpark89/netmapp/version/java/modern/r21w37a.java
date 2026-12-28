package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 21w37a (protocol 1073741865).
 * Diff table: extends {@code r1_17_1_rc2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r21w37a extends r1_17_1_rc2 {

	public r21w37a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "21w37a";
		this.protocolNumber = 1073741865;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC36919255, 8, "long, VarInt, VarInt, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 10, "long pos, VarInt, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 34, "int chunkX, int chunkZ, NBT heightmaps, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 37, "VarInt x, VarInt z, byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int i, byte b, byte b2, byte b3, VarInt varInt, varInt * [String string], NBT nbt, NBT nbt2, String string2, long l, VarInt varInt2, VarInt varInt3, byte b4, byte b5, byte b6, byte b7");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 41, "VarInt, short, short, short, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 42, "VarInt, short, short, short, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 43, "VarInt, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 80, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte, ItemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 85, "String name, byte method, if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 99, "VarInt entityId, VarInt varInt, varInt * [String string, double d, VarInt varInt2, varInt2 * [long uuidMost, long uuidLeast, double d2, byte b]]");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 17, "double, double, double, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 18, "double, double, double, float, float, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 19, "float, float, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 20, "byte");
	}
}
