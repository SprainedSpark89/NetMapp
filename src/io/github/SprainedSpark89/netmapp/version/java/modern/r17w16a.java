package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 17w16a (protocol 322).
 * Diff table: extends {@code r17w15a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r17w16a extends r17w15a {

	public r17w16a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "17w16a";
		this.protocolNumber = 322;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 1, "byte menuId, short f_16263281, short count, count * [ItemStack c_88708284, byte b, byte c], short count2, count2 * [ItemStack c_887082842, byte b2, byte c2]");
	}
}
