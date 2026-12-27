package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w46a (protocol 1073741830).
 * Diff table: extends {@code r20w45a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w46a extends r20w45a {

	public r20w46a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w46a";
		this.protocolNumber = 1073741830;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 37, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt decorationsCount, decorationsCount * [VarInt varInt, byte b, byte b2, byte b3, byte flag2, if (flag2) != 0 [String string]]], byte b4, if (b4 > 0) [byte b5, byte b6, byte b7, byte[] bytes]");
	}
}
