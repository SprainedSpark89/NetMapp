package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.4-snapshot-1 (protocol 1073742163).
 * Diff table: extends {@code r26_3_rc_3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_4_snapshot_1 extends r26_3_rc_3 {

	public r26_4_snapshot_1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.4-snapshot-1";
		this.protocolNumber = 1073742163;

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.transfer, 12, "String host, VarInt port, TODO properties").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, ByteBufCodecs.STRING_UTF8, ByteBufCodecs.STRING_UTF8)); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 8, "long getPos, TODO getBlockState").needsReview("NOTE(unmapped codec Block.BLOCK_STATE_REGISTRY_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addTransientBlock, 37, "long pos").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 132, "String host, VarInt port, TODO properties").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, ByteBufCodecs.STRING_UTF8, ByteBufCodecs.STRING_UTF8)); unresolved field in args");

		// HANDSHAKE / SERVERBOUND
		reg("HANDSHAKE", "SERVERBOUND", PacketType.handshake, 0, "VarInt protocolVersion, String hostName, short port, TODO intention").needsReview("NOTE(unmapped codec ClientIntent.STREAM_CODEC); unresolved field in args");
	}
}
