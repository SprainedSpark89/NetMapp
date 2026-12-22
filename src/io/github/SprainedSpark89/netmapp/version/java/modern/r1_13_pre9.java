package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.13-pre9 (protocol 391).
 * Diff table: extends {@code r1_13_pre8} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_13_pre9 extends r1_13_pre8 {

	public r1_13_pre9(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.13-pre9";
		this.protocolNumber = 391;

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginFail, 0, "String");
		reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "String key, byte[], byte[] nonce");
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "String string, String string2");
		reg("LOGIN", "CLIENTBOUND", PacketType.compressionThreshold, 3, "VarInt compressionThreshold");
		reg("LOGIN", "CLIENTBOUND", PacketType.loginCustomPayload, 4, "VarInt id, String channel, Bytes");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.hello, 0, "String");
		reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "byte[] reply, byte[] nonce");
		reg("LOGIN", "SERVERBOUND", PacketType.loginCustomPayload, 2, "VarInt id, byte flag, if (flag) != 0 [Bytes bytes]");
	}
}
