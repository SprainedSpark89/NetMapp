package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.3-snapshot-4 (protocol 1073742150).
 * Diff table: extends {@code r26_3_snapshot_3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_3_snapshot_4 extends r26_3_snapshot_3 {

	public r26_3_snapshot_4(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.3-snapshot-4";
		this.protocolNumber = 1073742150;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 15, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 61, "long pos, String lines, TODO slot").needsReview("NOTE(unmapped codec SignTextSlot.STREAM_CODEC); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 60, "long pos, TODO slot").needsReview("NOTE(unmapped codec SignTextSlot.STREAM_CODEC); unresolved field in args");
	}
}
