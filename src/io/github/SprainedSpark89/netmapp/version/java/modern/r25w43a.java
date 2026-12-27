package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 25w43a (protocol 1073742099).
 * Diff table: extends {@code r1_21_10_rc1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r25w43a extends r1_21_10_rc1 {

	public r25w43a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "25w43a";
		this.protocolNumber = 1073742099;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 20, "TODO containerId, TODO stateId, short slot").needsReview("NOTE(unmapped stream call w()); NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 50, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call w()); NOTE(helper decode() consumes stream data); NOTE(unmapped stream call l()); unresolved field in args");
	}
}
