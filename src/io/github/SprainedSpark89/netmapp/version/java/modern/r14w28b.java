package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w28b (protocol 28).
 * Diff table: extends {@code r14w28a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w28b extends r14w28a {

	public r14w28b(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w28b";
		this.protocolNumber = 28;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunks, 38, "byte light, VarInt n2").needsReview("NOTE(for(n < n2) -> [Integer chunkX[n], Integer chunkZ[n], Short]); NOTE(for(n < n2) -> [Bytes])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 56, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt count2, count2 * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt worldSettings__GameMode, VarInt n2, byte b, if (!b) [] else [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt worldSettings__GameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt n22], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String text2]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 71, "String header, String footer");
	}
}
