package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 15w42a (protocol 79).
 * Diff table: extends {@code r15w41b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r15w42a extends r15w41b {

	public r15w42a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "15w42a";
		this.protocolNumber = 79;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt count, count * [String stat, VarInt k]");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 12, "long idMost, long idLeast, VarInt action, switch action { 0: [String name, float progress, VarInt color, VarInt overlay, byte b], 1: [], default: [], 2: [float progress2], 3: [String name2], 4: [VarInt color2, VarInt overlay2], 5: [byte b2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "String channel, Bytes bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int chunkX, int chunkZ, byte full, VarInt sections, VarInt dataLength, if (dataLength > 2097152) [] else [Bytes(dataLength) data]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 45, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte flag2, if (flag2) != 0 [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte flag3, if (flag3) != 0 [String text2]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 46, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 8, "String channel, Bytes bytes");
		reg("PLAY", "SERVERBOUND", PacketType.acceptTeleport, 29, "VarInt id");
	}
}
