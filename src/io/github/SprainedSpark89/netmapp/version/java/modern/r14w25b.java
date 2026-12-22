package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w25b (protocol 22).
 * Diff table: extends {@code r14w25a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w25b extends r14w25a {

	public r14w25b(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w25b";
		this.protocolNumber = 22;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 21, "VarInt id, byte dx, byte dy, byte dz, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 22, "VarInt id, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 23, "VarInt id, byte dx, byte dy, byte dz, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 24, "VarInt id, int x, int y, int z, byte yaw, byte pitch, byte onGround");
	}
}
