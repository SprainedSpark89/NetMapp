package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.19-pre2 (protocol 1073741910).
 * Diff table: extends {@code r1_19_pre1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_19_pre2 extends r1_19_pre1 {

	public r1_19_pre2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.19-pre2";
		this.protocolNumber = 1073741910;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 35, "int, byte, byte, byte, TODO, TODO, TODO, long, TODO, TODO, TODO, byte, byte, byte, byte, TODO").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call k()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 59, "TODO dimensionType, TODO dimension, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData, TODO lastDeathLocation").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
	}
}
