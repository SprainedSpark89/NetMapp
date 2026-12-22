package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.14.4-pre4 (protocol 494).
 * Diff table: extends {@code r1_14_4_pre3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_14_4_pre4 extends r1_14_4_pre3 {

	public r1_14_4_pre4(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.14.4-pre4";
		this.protocolNumber = 494;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC36919255, 92, "long f_49717554, VarInt, VarInt f_06635149, byte f_81934182");
	}
}
