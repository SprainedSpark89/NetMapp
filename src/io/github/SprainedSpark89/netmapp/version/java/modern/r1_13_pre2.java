package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.13-pre2 (protocol 384).
 * Diff table: extends {@code r1_13_pre1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_13_pre2 extends r1_13_pre1 {

	public r1_13_pre2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.13-pre2";
		this.protocolNumber = 384;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 12, "long idMost, long idLeast, VarInt action, switch action { 0: [String name, float progress, VarInt color, VarInt overlay, byte b], 1: [], 2: [float progress2], 3: [String name2], 4: [VarInt color2, VarInt overlay2], 5: [byte b2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "VarInt").needsReview("NOTE(for(i < entrys.length) -> [Byte b, int[] is] NOTE(?: [VarInt] / []) NOTE(helper createBuilder() consumes stream data)); NOTE(while((!deque.isEmpty())) ->  NOTE(while((iterator.hasNext())) ->  NOTE(if((!entry.build(entrys))) -> jump)) NOTE(if((bl)) -> jump))");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "String channel, Bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int chunkX, int chunkZ, byte full, VarInt sections, VarInt dataLength, Bytes(dataLength) data, VarInt count, count * [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 47, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte b, if (!b) [] else [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String text2]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 83, "VarInt i").needsReview("NOTE(for(j < i) ->  NOTE(helper RecipeSerializerType.deserialize() consumes stream data))");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 9, "String channel, Bytes");
	}
}
