package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w19a (protocol 17).
 * Diff table: extends {@code r14w18a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w19a extends r14w18a {

	public r14w19a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w19a";
		this.protocolNumber = 17;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 42, "int, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count").needsReview("NOTE(for(i < n) -> [VarInt parameters[i]])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 56, "VarInt action, VarInt count, count * [long uUIDMost, long uUIDLeast, switch action { 0: [String string, VarInt worldSettings__GameMode, VarInt n2], 1: [VarInt worldSettings__GameMode2], 2: [VarInt n22] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 68, "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarInt lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarInt lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 24, "long targetUuidMost, long targetUuidLeast");
	}
}
