package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 16w39c (protocol 309).
 * Diff table: extends {@code r16w39b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r16w39c extends r16w39b {

	public r16w39c(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "16w39c";
		this.protocolNumber = 309;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 28, "long pos, VarInt face, VarInt hand, float faceX, float faceY, float faceZ");
	}
}
