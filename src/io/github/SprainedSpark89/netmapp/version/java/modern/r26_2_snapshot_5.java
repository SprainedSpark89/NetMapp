package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.2-snapshot-5 (protocol 1073742135).
 * Diff table: extends {@code r26_2_snapshot_4} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_2_snapshot_5 extends r26_2_snapshot_4 {

	public r26_2_snapshot_5(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.2-snapshot-5";
		this.protocolNumber = 1073742135;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.team, 109, "String name, byte method").needsReview("NOTE(if((shouldHaveParameters(this.method))) ->  NOTE(helper decode() consumes stream data)); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(readList) players] NOTE(unmapped stream call readList()))");
	}
}
