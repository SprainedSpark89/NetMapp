package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26w14a (protocol 1073742129).
 * Diff table: extends {@code r26_1_1_rc_1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26w14a extends r26_1_1_rc_1 {

	public r26w14a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26w14a";
		this.protocolNumber = 1073742129;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.pickItemFromBlock, 36, "long pos, VarInt direction, float offsetX, float offsetY, float offsetZ, byte inside, byte");
	}
}
