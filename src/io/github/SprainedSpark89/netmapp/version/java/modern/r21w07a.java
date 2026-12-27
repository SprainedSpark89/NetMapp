package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 21w07a (protocol 1073741839).
 * Diff table: extends {@code r21w06a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r21w07a extends r21w06a {

	public r21w07a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "21w07a";
		this.protocolNumber = 1073741839;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 5, "TODO language, byte viewDistance, TODO chatVisibility, byte chatColors, byte modelCustomisation, TODO mainHand, byte textFilteringEnabled").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); unresolved field in args");
	}
}
