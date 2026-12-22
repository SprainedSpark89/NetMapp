package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 18w02a (protocol 353).
 * Diff table: extends {@code r18w01a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r18w02a extends r18w01a {

	public r18w02a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "18w02a";
		this.protocolNumber = 353;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addPainting, 4, "VarInt id, long uuidMost, long uuidLeast, VarInt motive, long pos, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 48, "VarInt from, double x, double y, double z, byte flag, if (flag) != 0 [VarInt id, VarInt to]");
	}
}
