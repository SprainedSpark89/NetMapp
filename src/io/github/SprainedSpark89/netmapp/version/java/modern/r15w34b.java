package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 15w34b (protocol 59).
 * Diff table: extends {@code r15w34a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r15w34b extends r15w34a {

	public r15w34b(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "15w34b";
		this.protocolNumber = 59;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 21, "String command, byte requireLeadingSlash, byte bl, if (bl) != 0 [long pos]");
	}
}
