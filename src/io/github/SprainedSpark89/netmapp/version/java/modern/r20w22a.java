package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w22a (protocol 719).
 * Diff table: extends {@code r20w21a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w22a extends r20w21a {

	public r20w22a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w22a";
		this.protocolNumber = 719;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int playerId, byte, VarInt, NBT registryHolder, String, String, long seed, byte maxPlayers, VarInt chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat").needsReview("NOTE(for(var4 < var3) -> [String])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 59, "String, String, long seed, byte, byte isDebug, byte isFlat, byte keepAllPlayerData");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 15, "long pos, VarInt levels, byte keepJigsaws");
	}
}
