package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 17w47a (protocol 346).
 * Diff table: extends {@code r17w46a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r17w47a extends r17w46a {

	public r17w47a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "17w47a";
		this.protocolNumber = 346;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt count, count * [VarInt varInt, VarInt i2, VarInt j]");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 10, "long pos, VarInt, byte type, byte data");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "VarInt id, VarInt i, VarInt j, VarInt count, count * [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 67, "String name, byte action, if (action == 0) [String displayName]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 70, "String owner, VarInt updateMode, String string, if (updateMode != 1) [VarInt score]");
	}
}
