package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w51a (protocol 1073741833).
 * Diff table: extends {@code r20w49a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w51a extends r20w49a {

	public r20w51a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w51a";
		this.protocolNumber = 1073741833;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 92, "TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(p)] NOTE(unmapped stream call p()) NOTE(helper NetworkPayload.b() consumes stream data)); unresolved field in args");
	}
}
