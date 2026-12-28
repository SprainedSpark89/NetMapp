package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 23w51b (protocol 1073741994).
 * Diff table: extends {@code r1_20_4_rc1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r23w51b extends r1_20_4_rc1 {

	public r23w51b(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "23w51b";
		this.protocolNumber = 1073741994;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 65, "VarInt, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 113, "VarInt entityId, VarInt varInt, varInt * [VarInt varInt2, double d, VarInt varInt3, varInt3 * [long uuidMost, long uuidLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 114, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags");
	}
}
