package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.14-pre1 (protocol 472).
 * Diff table: extends {@code r19w14b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_14_pre1 extends r19w14b {

	public r1_14_pre1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.14-pre1";
		this.protocolNumber = 472;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "VarInt id, VarInt i, VarInt j, VarInt count, count * [String string, byte flag, if (flag) != 0 [String text]]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "VarInt").needsReview("NOTE(for(i < entrys.length) -> [Byte b, int[] is] NOTE(?: [VarInt] / []) NOTE(helper createBuilder() consumes stream data)); NOTE(while((!deque.isEmpty())) ->  NOTE(while((iterator.hasNext())) ->  NOTE(if((!entry.build(entrys))) -> jump)) NOTE(if((bl)) -> jump))");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 38, "VarInt id, byte scale, byte trackingPosition, byte f_77956460, VarInt decorationsCount, decorationsCount * [VarInt type, byte b, byte b2, byte b3, byte flag, if (flag) != 0 [String string]], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 51, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte b, if (!b) [] else [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String text2]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 87, "byte reset, VarInt i, VarInt i, VarInt i").needsReview("NOTE(for(j < i) -> [String identifier] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String identifier2]); NOTE(for(l < i) -> [String identifier3] NOTE(helper AdvancementProgress.deserialize() consumes stream data))");
	}
}
