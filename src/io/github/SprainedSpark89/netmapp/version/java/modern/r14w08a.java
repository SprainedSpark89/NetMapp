package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w08a (protocol 12).
 * Diff table: extends {@code r14w07a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w08a extends r14w07a {

	public r14w08a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w08a";
		this.protocolNumber = 12;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 59, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String renderType]");
	}
}
