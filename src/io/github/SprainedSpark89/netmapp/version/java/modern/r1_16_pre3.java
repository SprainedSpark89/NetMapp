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
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 36, "VarInt x, VarInt z, byte trustEdges, VarInt skyYMask, VarInt blockYMask, VarInt emptySkyYMask, VarInt emptyBlockYMask").needsReview("NOTE(for(var2 < 18) ->  NOTE(if(((this.skyYMask & 1 << var2) != 0)) -> [byte[]])); NOTE(for(var3 < 18) ->  NOTE(if(((this.blockYMask & 1 << var3) != 0)) -> [byte[]]))");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 14, "VarInt entityId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand, byte usingSecondaryAction]");
	}
}
