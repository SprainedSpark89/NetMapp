package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.4.1-rc-4 (protocol 1073742181).
 * Diff table: extends {@code r26_4_1_rc_3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_4_1_rc_4 extends r26_4_1_rc_3 {

	public r26_4_1_rc_4(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.4.1-rc-4";
		this.protocolNumber = 1073742181;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.setGameRule, 58, "TODO entries").needsReview("NOTE(unmapped codec ServerboundSetGameRulePacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list(256))); unresolved field in args");
	}
}
