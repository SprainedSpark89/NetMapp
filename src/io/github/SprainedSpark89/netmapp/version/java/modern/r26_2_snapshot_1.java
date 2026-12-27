package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.2-snapshot-1 (protocol 1073742130).
 * Diff table: extends {@code r26w14a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_2_snapshot_1 extends r26w14a {

	public r26_2_snapshot_1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.2-snapshot-1";
		this.protocolNumber = 1073742130;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.pickItemFromBlock, 36, "long pos, byte includeData");
	}
}
