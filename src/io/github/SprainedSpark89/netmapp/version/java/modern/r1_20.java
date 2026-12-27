package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.20 (protocol 763).
 * Diff table: extends {@code r1_19_4} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_20 extends r1_19_4 {

	public r1_20(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.20";
		this.protocolNumber = 763;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 40, "int, byte, byte, byte, TODO, String, String, long, VarInt, VarInt, VarInt, byte, byte, byte, byte, TODO, VarInt").needsReview("NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 49, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 54, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 56, "VarInt playerId, TODO message").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 65, "String dimensionType, String dimension, long seed, byte, byte, byte isDebug, byte isFlat, byte dataToKeep, TODO lastDeathLocation, VarInt portalCooldown").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 67, "long sectionPos, VarInt $$1, $$1 * [VarLong $$3]");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 46, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");

		// also covers (same protocol and packet table): 1.20.1
		this.aliases.add("1.20.1");
	}
}
