package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 16w02a (protocol 95).
 * Diff table: extends {@code r15w51b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r16w02a extends r15w51b {

	public r16w02a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "16w02a";
		this.protocolNumber = 95;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addPainting, 4, "VarInt id, long uuidMost, long uuidLeast, String motive, long pos, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 25, "String name, VarInt category, int x, int y, int z, float volume, byte pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 71, "VarInt, VarInt category, int x, int y, int z, float volume, byte pitch");
	}
}
