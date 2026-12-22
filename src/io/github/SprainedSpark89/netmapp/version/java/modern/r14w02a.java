package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w02a (protocol 5).
 * Diff table: extends {@code r1_7_6} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w02a extends r1_7_6 {

	public r14w02a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w02a";
		this.protocolNumber = 5;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 2, "String, byte type");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 5, "int i, int j, int k");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 8, "double x, double y, double z, float yaw, float pitch, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 10, "int id, int i, byte j, int k");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 12, "VarInt id, String, String, int x, int y, int z, byte yaw, byte pitch, short itemInHand").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 35, "int i, byte j, int k, VarInt, byte metadata");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 36, "int i, short j, int k, byte type, byte data, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 37, "VarInt id, int i, int j, int k, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 40, "int event, int i, byte, int k, int data, byte global");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 45, "byte menuId, String type, String displayName, byte size, if (type == \"EntityHorse\") [int ownerId]");
		reg("PLAY", "CLIENTBOUND", PacketType.signUpdate, 51, "int i, short j, int k, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 53, "int i, short j, int k, byte type, NBT nbt");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 54, "int i, int j, int k");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 65, "byte");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 7, "byte action, int i, byte j, int k, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerUse, 8, "int i, byte j, int k, byte face, ItemStack itemInHand, byte, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 18, "int i, short j, int k, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 21, "String language, byte viewDistance, byte, byte chatColors, byte showCape");

		// also covers (same protocol and packet table): 14w02b, 14w02c
		this.aliases.add("14w02b");
		this.aliases.add("14w02c");
	}
}
