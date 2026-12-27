package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 24w20a (protocol 1073742020).
 * Diff table: extends {@code r24w19b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r24w20a extends r24w19b {

	public r24w20a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "24w20a";
		this.protocolNumber = 1073742020;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 57, "TODO hand, TODO sequence, float yRot, float xRot").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call l()); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 26, "TODO, TODO").needsReview("NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); unresolved field in args");
	}
}
