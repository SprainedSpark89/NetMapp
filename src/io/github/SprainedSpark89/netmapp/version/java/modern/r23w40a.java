package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 23w40a (protocol 1073741978).
 * Diff table: extends {@code r1_20_2_rc2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r23w40a extends r1_20_2_rc2 {

	public r23w40a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "23w40a";
		this.protocolNumber = 1073741978;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "VarInt id, VarInt varInt, VarInt varInt2, VarInt varInt3, varInt3 * [String string, byte flag, if (flag) != 0 [NBT nbt]]");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 27, "NBT reason");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 28, "NBT");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 42, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt varInt, varInt * [VarInt varInt2, byte b, byte b2, byte b3, byte flag2, if (flag2) != 0 [NBT nbt]]], byte b4, if (b4 > 0) [byte b5, byte b6, byte b7, byte[] bytes]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 49, "VarInt containerId, VarInt type, NBT title");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 58, "VarInt playerId, NBT message");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 66, "String url, String hash, byte required, byte flag, if (flag) != 0 [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 71, "NBT motd, byte flag, if (flag) != 0 [byte[] bytes], byte enforcesSecureChat");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 72, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 90, "String objectiveName, byte method, if ((method != 0) && (method != 2)) [] else [NBT displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 95, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 97, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 103, "NBT, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 104, "NBT header, NBT footer");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.disconnect, 1, "NBT reason");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePack, 6, "String url, String hash, byte required, byte flag, if (flag) != 0 [NBT nbt]");
	}
}
