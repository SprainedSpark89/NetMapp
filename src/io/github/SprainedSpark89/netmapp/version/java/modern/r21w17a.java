package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 21w17a (protocol 1073741849).
 * Diff table: extends {@code r21w16a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r21w17a extends r21w16a {

	public r21w17a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "21w17a";
		this.protocolNumber = 1073741849;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.unknownClientboundRemoveEntityPacket, 57, "TODO entityId").needsReview("NOTE(unmapped stream call j()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.removeEntities, "PLAY", "CLIENTBOUND");
	}
}
