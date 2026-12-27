package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.16.4 (protocol 754).
 * Diff table: extends {@code r1_16_3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_16_4 extends r1_16_3 {

	public r1_16_4(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.16.4";
		this.protocolNumber = 754;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 12, "ItemStack book, byte signing, VarInt slot");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "String serverId, byte[] publicKey, byte[] nonce");
	
		// also covers (same protocol and packet table): 1.16.5
		this.aliases.add("1.16.5");
}
}
