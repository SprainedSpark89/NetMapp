package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.17.1-rc1 (protocol 1073741863).
 * Diff table: extends {@code r1_17_1_pre3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_17_1_rc1 extends r1_17_1_pre3 {

	public r1_17_1_rc1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.17.1-rc1";
		this.protocolNumber = 1073741863;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 58, "TODO entityIds").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.unknownClientboundRemoveEntityPacket, "PLAY", "CLIENTBOUND");
	}
}
