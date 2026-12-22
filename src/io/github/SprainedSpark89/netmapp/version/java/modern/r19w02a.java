package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 19w02a (protocol 452).
 * Diff table: extends {@code r18w50a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r19w02a extends r18w50a {

	public r19w02a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "19w02a";
		this.protocolNumber = 452;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 20, "byte menuId, VarInt size, int ownerId");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 38, "VarInt id, byte scale, byte trackingPosition, byte f_77956460, VarInt decorationsCount, decorationsCount * [VarInt c_07660422, byte b, byte b2, byte b3, byte flag, if (flag) != 0 [String string]], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 89, "VarInt f_71567314, VarInt f_78582239, String f_35567027");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 90, "VarInt f_20294831").needsReview("NOTE(helper TradeOffers.deserialize() consumes stream data)");
	}
}
