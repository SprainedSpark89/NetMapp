package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w26c (protocol 25).
 * Diff table: extends {@code r14w26b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w26c extends r14w26b {

	public r14w26c(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w26c";
		this.protocolNumber = 25;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 34, "int i, int i2, VarInt updatesCount, updatesCount * [short s, VarInt varInt]");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 35, "long pos, VarInt");
	}
}
