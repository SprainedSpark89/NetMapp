package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.16-pre5 (protocol 729).
 * Diff table: extends {@code r1_16_pre4} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_16_pre5 extends r1_16_pre4 {

	public r1_16_pre5(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.16-pre5";
		this.protocolNumber = 729;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 14, "TODO entityId, TODO action, byte usingSecondaryAction").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); NOTE(if((this.action == ServerboundInteractPacket.Action.INTERACT_AT)) -> [Float, Float, Float]); NOTE(if((this.action == ServerboundInteractPacket.Action.INTERACT || this.action == ServerboundInteractPacket.Action.INTERACT_AT)) -> [TODO(a) hand] NOTE(unmapped stream call a())); unresolved field in args");
	}
}
