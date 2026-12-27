package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.19.3-rc3 (protocol 1073741938).
 * Diff table: extends {@code r1_19_3_rc2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_19_3_rc3 extends r1_19_3_rc2 {

	public r1_19_3_rc3(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.19.3-rc3";
		this.protocolNumber = 1073741938;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 61, "String dimensionType, String dimension, long seed, byte playerGameType, byte previousPlayerGameType, byte isDebug, byte isFlat, byte dataToKeep, byte flag, if (flag) != 0 [String string, long l]");
	}
}
