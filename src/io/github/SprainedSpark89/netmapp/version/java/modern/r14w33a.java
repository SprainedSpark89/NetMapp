package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w33a (protocol 37).
 * Diff table: extends {@code r14w32d} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w33a extends r14w32d {

	public r14w33a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w33a";
		this.protocolNumber = 37;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 20, "String command, byte bl, if (bl) != 0 [long pos]");
	}
}
