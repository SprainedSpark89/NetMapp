package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.21.5-pre1 (protocol 1073742063).
 * Diff table: extends {@code r25w10a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_21_5_pre1 extends r25w10a {

	public r1_21_5_pre1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.21.5-pre1";
		this.protocolNumber = 1073742063;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 16, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 18, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 58, "TODO, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call n()); NOTE(unmapped stream call c()); NOTE(helper FriendlyByteBuf.readNullable() consumes stream data); NOTE(helper FilterMask.a() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
	}
}
