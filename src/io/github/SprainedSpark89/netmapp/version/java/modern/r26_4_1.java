package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.4.1 (protocol 779).
 * Diff table: extends {@code r26_4} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_4_1 extends r26_4 {

	public r26_4_1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.4.1";
		this.protocolNumber = 779;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.setGameRule, 58, "TODO entries").needsReview("NOTE(unmapped codec ServerboundSetGameRulePacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list(256))); unresolved field in args");
	}
}
