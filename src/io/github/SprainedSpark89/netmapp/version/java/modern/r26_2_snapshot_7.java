package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.2-snapshot-7 (protocol 1073742137).
 * Diff table: extends {@code r26_2_snapshot_6} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_2_snapshot_7 extends r26_2_snapshot_6 {

	public r26_2_snapshot_7(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.2-snapshot-7";
		this.protocolNumber = 1073742137;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.spectatorAction, 62, "TODO spectateEntityId").needsReview("NOTE(unmapped codec ByteBufCodecs.OPTIONAL_VAR_INT); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 49, "int i, byte b, VarInt varInt, varInt * [String string], VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b2, byte b3, byte b4, byte b5, byte b6");

		// present in the parent, gone in this version
		unreg(PacketType.unknownServerboundSpectateEntityPacket, "PLAY", "SERVERBOUND");
	}
}
