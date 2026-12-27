package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.20.2-pre1 (protocol 1073741972).
 * Diff table: extends {@code r23w35a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_20_2_pre1 extends r23w35a {

	public r1_20_2_pre1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.20.2-pre1";
		this.protocolNumber = 1073741972;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 42, "int, byte, TODO, TODO, TODO, TODO, byte, byte, byte").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 9, "");

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.clientSettings, 0, "");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.customPayload, 1, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.finishConfiguration, 2, "");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.keepAlive, 3, "long id");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.pong, 4, "int id");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.resourcePack, 5, "TODO action").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.bundleDelimiter, 6, "");
	}
}
