package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.20.5-pre2 (protocol 1073742010).
 * Diff table: extends {@code r1_20_5_pre1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_20_5_pre2 extends r1_20_5_pre1 {

	public r1_20_5_pre2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.20.5-pre2";
		this.protocolNumber = 1073742010;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 4, "TODO").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommandSigned, 5, "TODO, TODO, long").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call t()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 13, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
	}
}
