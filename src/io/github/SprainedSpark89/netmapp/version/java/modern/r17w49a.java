package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 17w49a (protocol 349).
 * Diff table: extends {@code r17w48a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r17w49a extends r17w48a {

	public r17w49a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "17w49a";
		this.protocolNumber = 349;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 35, "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count").needsReview("NOTE(helper readOptions() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 67, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 83, "").needsReview("NOTE(helper TagManager.deserialize() consumes stream data)");
	}
}
