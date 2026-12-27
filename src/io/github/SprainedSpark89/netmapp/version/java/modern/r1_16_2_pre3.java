package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.16.2-pre3 (protocol 748).
 * Diff table: extends {@code r1_16_2_pre2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_16_2_pre3 extends r1_16_2_pre2 {

	public r1_16_2_pre3(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.16.2-pre3";
		this.protocolNumber = 748;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 36, "int playerId, byte hardcore, byte, byte, TODO, TODO registryHolder, TODO, long seed, TODO maxPlayers, TODO chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(p)] NOTE(unmapped stream call p())); NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 57, "TODO, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 59, "long, byte suppressLightUpdates, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < this.positions.length) -> [TODO(j)] NOTE(unmapped stream call j())); unresolved field in args");
	}
}
