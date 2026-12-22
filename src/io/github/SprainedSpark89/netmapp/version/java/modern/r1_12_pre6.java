package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.12-pre6 (protocol 333).
 * Diff table: extends {@code r1_12_pre5} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_12_pre6 extends r1_12_pre5 {

	public r1_12_pre6(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.12-pre6";
		this.protocolNumber = 333;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 48, "VarInt state, byte guiOpen, byte filteringCraftable, VarInt count, count * [VarInt varInt], if (state == 0) [VarInt count2, count2 * [VarInt varInt2]]");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 23, "VarInt purpose, if (purpose == 0) [int recipe] else [if (purpose == 1) [byte guiOpen, byte filteringCraftable]]");
	}
}
