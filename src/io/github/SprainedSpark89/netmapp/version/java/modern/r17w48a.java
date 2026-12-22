package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 17w48a (protocol 348).
 * Diff table: extends {@code r17w47b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r17w48a extends r17w47b {

	public r17w48a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "17w48a";
		this.protocolNumber = 348;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 10, "long pos, byte type, byte data, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 44, "byte inventoryId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 50, "VarInt state, byte guiOpen, byte filteringCraftable, VarInt count, count * [String string], if (state == 0) [VarInt count2, count2 * [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 82, "VarInt i").needsReview("NOTE(for(j < i) ->  NOTE(helper RecipeSerializerType.deserialize() consumes stream data))");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 18, "byte menuId, String recipe, byte shift");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 23, "VarInt purpose, if (purpose == 0) [String recipe] else [if (purpose == 1) [byte guiOpen, byte filteringCraftable]]");
	}
}
