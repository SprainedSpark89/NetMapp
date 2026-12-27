package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.18.2 (protocol 758).
 * Diff table: extends {@code r1_18} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_18_2 extends r1_18 {

	public r1_18_2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.18.2";
		this.protocolNumber = 758;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 59, "VarInt entityId, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 61, "TODO dimensionType, String, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData").needsReview("NOTE(unmapped stream call readWithCodec()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 101, "VarInt entityId, VarInt effectId, byte effectAmplifier, VarInt effectDurationTicks, byte flags");
	}
}
