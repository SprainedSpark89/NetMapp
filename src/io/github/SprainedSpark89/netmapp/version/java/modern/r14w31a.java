package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w31a (protocol 32).
 * Diff table: extends {@code r14w30c} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w31a extends r14w30c {

	public r14w31a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w31a";
		this.protocolNumber = 32;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 0, "VarInt timeMillis");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 63, "String channel, Bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 68, "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 72, "String url, String hash");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 23, "String channel, Bytes");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 25, "String hash, VarInt response");
	}
}
