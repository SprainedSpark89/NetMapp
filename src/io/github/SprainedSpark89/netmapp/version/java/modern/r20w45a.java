package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w45a (protocol 1073741829).
 * Diff table: extends {@code r1_16_4_rc1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w45a extends r1_16_4_rc1 {

	public r20w45a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w45a";
		this.protocolNumber = 1073741829;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int chunkX, int chunkZ, VarInt sections, NBT heightmaps, int[] biomes, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [NBT blockEntity]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 35, "VarInt x, VarInt z, byte trustEdges, VarLong skyYMask, VarLong blockYMask, VarLong emptySkyYMask, VarLong emptyBlockYMask, if ((skyYMask & 1) != 0) [byte[] sky0], if ((skyYMask & 2) != 0) [byte[] sky1], if ((skyYMask & 4) != 0) [byte[] sky2], if ((skyYMask & 8) != 0) [byte[] sky3], if ((skyYMask & 16) != 0) [byte[] sky4], if ((skyYMask & 32) != 0) [byte[] sky5], if ((skyYMask & 64) != 0) [byte[] sky6], if ((skyYMask & 128) != 0) [byte[] sky7], if ((skyYMask & 256) != 0) [byte[] sky8], if ((skyYMask & 512) != 0) [byte[] sky9], if ((skyYMask & 1024) != 0) [byte[] sky10], if ((skyYMask & 2048) != 0) [byte[] sky11], if ((skyYMask & 4096) != 0) [byte[] sky12], if ((skyYMask & 8192) != 0) [byte[] sky13], if ((skyYMask & 16384) != 0) [byte[] sky14], if ((skyYMask & 32768) != 0) [byte[] sky15], if ((skyYMask & 65536) != 0) [byte[] sky16], if ((skyYMask & 131072) != 0) [byte[] sky17], if ((blockYMask & 1) != 0) [byte[] block0], if ((blockYMask & 2) != 0) [byte[] block1], if ((blockYMask & 4) != 0) [byte[] block2], if ((blockYMask & 8) != 0) [byte[] block3], if ((blockYMask & 16) != 0) [byte[] block4], if ((blockYMask & 32) != 0) [byte[] block5], if ((blockYMask & 64) != 0) [byte[] block6], if ((blockYMask & 128) != 0) [byte[] block7], if ((blockYMask & 256) != 0) [byte[] block8], if ((blockYMask & 512) != 0) [byte[] block9], if ((blockYMask & 1024) != 0) [byte[] block10], if ((blockYMask & 2048) != 0) [byte[] block11], if ((blockYMask & 4096) != 0) [byte[] block12], if ((blockYMask & 8192) != 0) [byte[] block13], if ((blockYMask & 16384) != 0) [byte[] block14], if ((blockYMask & 32768) != 0) [byte[] block15], if ((blockYMask & 65536) != 0) [byte[] block16], if ((blockYMask & 131072) != 0) [byte[] block17]");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 56, "String url, String hash, byte required");
	}
}
