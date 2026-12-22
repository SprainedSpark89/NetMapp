package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 17w17a (protocol 324).
 * Diff table: extends {@code r17w16b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r17w17a extends r17w16b {

	public r17w17a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "17w17a";
		this.protocolNumber = 324;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 49, "short f_71827875, byte guiOpen, byte filteringCraftable, VarInt count, count * [int i2], VarInt count2, count2 * [int i4]");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 23, "int f_96755148, if (f_96755148 == 1) [int recipe] else [if (f_96755148 == 2) [byte guiOpen, byte filteringCraftable]]");
	}
}
