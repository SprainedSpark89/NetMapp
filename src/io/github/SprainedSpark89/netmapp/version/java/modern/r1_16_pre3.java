package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.16-pre3 (protocol 725).
 * Diff table: extends {@code r1_16_pre2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_16_pre3 extends r1_16_pre2 {

	public r1_16_pre3(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.16-pre3";
		this.protocolNumber = 725;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 30, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 36, "TODO x, TODO z, byte trustEdges, TODO skyYMask, TODO blockYMask, TODO emptySkyYMask, TODO emptyBlockYMask").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < 18) ->  NOTE(if(((this.skyYMask & 1 << var2) != 0)) -> [TODO(b)] NOTE(unmapped stream call b()))); NOTE(for(var3 < 18) ->  NOTE(if(((this.blockYMask & 1 << var3) != 0)) -> [TODO(b)] NOTE(unmapped stream call b()))); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 14, "TODO entityId, TODO action").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); NOTE(if((this.action == ServerboundInteractPacket.Action.INTERACT_AT)) -> [Float, Float, Float]); NOTE(if((this.action == ServerboundInteractPacket.Action.INTERACT || this.action == ServerboundInteractPacket.Action.INTERACT_AT)) -> [TODO(a) hand, Byte usingSecondaryAction] NOTE(unmapped stream call a())); unresolved field in args");
	}
}
