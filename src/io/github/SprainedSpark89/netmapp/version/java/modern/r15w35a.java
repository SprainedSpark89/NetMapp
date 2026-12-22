package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 15w35a (protocol 62).
 * Diff table: extends {@code r15w34d} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r15w35a extends r15w34d {

	public r15w35a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "15w35a";
		this.protocolNumber = 62;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 34, "int chunkX, int chunkZ");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 35, "int i, int i2, VarInt updatesCount, updatesCount * [short s, VarInt varInt]");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 36, "long pos, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 37, "long pos, byte type, byte data, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 38, "VarInt id, long pos, byte progress");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 19, "long pos, String lines0, String lines1, String lines2, String lines3");

		// present in the parent, gone in this version
		unreg(PacketType.worldChunks, "PLAY", "CLIENTBOUND");
	}
}
