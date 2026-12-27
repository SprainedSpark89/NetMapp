package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.18.2-pre1 (protocol 1073741894).
 * Diff table: extends {@code r22w07a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_18_2_pre1 extends r22w07a {

	public r1_18_2_pre1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.18.2-pre1";
		this.protocolNumber = 1073741894;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 59, "TODO entityId, TODO").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 101, "TODO entityId, TODO effectId, byte effectAmplifier, TODO effectDurationTicks, byte flags").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
	}
}
