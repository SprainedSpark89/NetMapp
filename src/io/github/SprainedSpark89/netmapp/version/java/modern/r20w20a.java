package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w20a (protocol 716).
 * Diff table: extends {@code r20w19a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w20a extends r20w19a {

	public r20w20a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w20a";
		this.protocolNumber = 716;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int playerId, byte, int, long seed, byte maxPlayers, TODO chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 59, "int, long seed, byte, byte isDebug, byte isFlat, byte keepAllPlayerData");
	}
}
