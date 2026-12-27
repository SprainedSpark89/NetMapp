package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.21 (protocol 767).
 * Diff table: extends {@code r1_20_5} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_21 extends r1_20_5 {

	public r1_21(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.21";
		this.protocolNumber = 767;

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.customReportDetails, 15, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.serverLinks, 16, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 57, "VarInt hand, VarInt sequence, float yRot, float xRot");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 26, "TODO, TODO").needsReview("NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 35, "byte containerId, VarInt inventoryColumns, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 121, "VarInt id, double accelerationPower");
		reg("PLAY", "CLIENTBOUND", PacketType.customReportDetails, 122, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverLinks, 123, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
	
		// also covers (same protocol and packet table): 1.21.1
		this.aliases.add("1.21.1");
}
}
