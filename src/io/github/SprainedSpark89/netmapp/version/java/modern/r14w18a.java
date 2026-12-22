package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w18a (protocol 16).
 * Diff table: extends {@code r14w17a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w18a extends r14w17a {

	public r14w18a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w18a";
		this.protocolNumber = 16;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 68, "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarInt lerpTime], 2: [double centerX, double centerZ], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarInt lerpTime2, VarInt maxSize] }");

		// also covers (same protocol and packet table): 14w18b
		this.aliases.add("14w18b");
	}
}
