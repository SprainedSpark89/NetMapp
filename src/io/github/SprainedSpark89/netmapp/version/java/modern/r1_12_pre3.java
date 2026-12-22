package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.12-pre3 (protocol 330).
 * Diff table: extends {@code r1_12_pre2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_12_pre3 extends r1_12_pre2 {

	public r1_12_pre3(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.12-pre3";
		this.protocolNumber = 330;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 78, "byte flag, if (flag) != 0 [String tab]");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 32, "VarInt action, if (action == 0) [String tab]");
	}
}
