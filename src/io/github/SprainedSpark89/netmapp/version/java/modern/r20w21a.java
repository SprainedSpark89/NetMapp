package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w21a (protocol 718).
 * Diff table: extends {@code r20w20b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w21a extends r20w20b {

	public r20w21a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w21a";
		this.protocolNumber = 718;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 15, "String message, byte, long senderMost, long senderLeast");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int playerId, byte, NBT registryHolder, String dimension, long seed, byte maxPlayers, VarInt chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 59, "String dimension, long seed, byte, byte isDebug, byte isFlat, byte keepAllPlayerData");
	}
}
