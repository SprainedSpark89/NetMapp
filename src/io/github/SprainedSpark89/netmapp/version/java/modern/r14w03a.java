package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w03a (protocol 6).
 * Diff table: extends {@code r14w02a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w03a extends r14w02a {

	public r14w03a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w03a";
		this.protocolNumber = 6;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 5, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 10, "int id, long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 35, "long pos, VarInt, byte metadata");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 36, "long pos, byte type, byte data, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 37, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 40, "int event, long pos, int data, byte global");
		reg("PLAY", "CLIENTBOUND", PacketType.signUpdate, 51, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 53, "long pos, byte type, NBT nbt");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 54, "long pos");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 7, "byte action, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerUse, 8, "long pos, byte face, ItemStack itemInHand, byte, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 18, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 21, "String language, byte viewDistance, byte, byte chatColors, byte modelParts");

		// also covers (same protocol and packet table): 14w03b
		this.aliases.add("14w03b");
	}
}
