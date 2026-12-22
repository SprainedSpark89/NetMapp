package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 14w21a (protocol 19).
 * Diff table: extends {@code r14w20a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r14w21a extends r14w20a {

	public r14w21a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "14w21a";
		this.protocolNumber = 19;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 12, "VarInt id, long uuidMost, long uuidLeast, int x, int y, int z, byte yaw, byte pitch, short itemInHand").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 56, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt count2, count2 * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt worldSettings__GameMode, VarInt n2], 1: [long uuidMost2, long uuidLeast2, VarInt worldSettings__GameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt n22], 3: [long uuidMost4, long uuidLeast4] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 60, "String owner, VarInt updateMode, if (updateMode != 1) [String objective, VarInt score]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 66, "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 69, "VarInt type, if ((type == 0) || (type == 1)) [String text], if (type == 2) [int fadeIn, int duration, int fadeOut]");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 2, "VarInt targetId, VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 7, "VarInt action, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 11, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 22, "VarInt status");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "String key, byte[], byte[] nonce");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "byte[] reply, byte[] nonce");
	}
}
