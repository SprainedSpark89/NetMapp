package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 17w14a (protocol 320).
 * Diff table: extends {@code r17w13b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r17w14a extends r17w13b {

	public r17w14a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "17w14a";
		this.protocolNumber = 320;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 49, "byte f_33798246, byte guiOpen, byte filteringCraftable, VarInt count, count * [String c_22168528, byte bl, byte bl2]");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 1, "byte menuId, short f_16263281, byte count, count * [ItemStack c_88708284, byte b, byte c], byte count2, count2 * [ItemStack c_887082842, byte b2, byte c2]");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 23, "int f_96755148, if (f_96755148 == 1) [String recipe] else [if (f_96755148 == 2) [byte guiOpen, byte filteringCraftable]]");
	}
}
