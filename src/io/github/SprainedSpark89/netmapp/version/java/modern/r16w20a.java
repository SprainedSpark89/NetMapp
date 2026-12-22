package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 16w20a (protocol 201).
 * Diff table: extends {@code r1_9_3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r16w20a extends r1_9_3 {

	public r16w20a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "16w20a";
		this.protocolNumber = 201;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt count, count * [String c_62649600, VarInt k]");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 25, "String name, VarInt category, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 45, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt c_36868821, VarInt k, byte b, if (!b) [] else [String c_95231345]], 1: [long uuidMost2, long uuidLeast2, VarInt c_368688212], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String c_952313452]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 70, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
	}
}
