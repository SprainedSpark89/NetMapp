package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.19-pre2 (protocol 1073741910).
 * Diff table: extends {@code r1_19_pre1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_19_pre2 extends r1_19_pre1 {

	public r1_19_pre2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.19-pre2";
		this.protocolNumber = 1073741910;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 35, "int i, byte b, byte b2, byte b3, VarInt varInt, varInt * [String string], NBT nbt, String string2, String string3, long l, VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b4, byte b5, byte b6, byte b7, byte flag, if (flag) != 0 [String string4, long l2]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 59, "String dimensionType, String dimension, long seed, byte playerGameType, byte previousPlayerGameType, byte isDebug, byte isFlat, byte keepAllPlayerData, byte flag, if (flag) != 0 [String string, long l]");
	}
}
