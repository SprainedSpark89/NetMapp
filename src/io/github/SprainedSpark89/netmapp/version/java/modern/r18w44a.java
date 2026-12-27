package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 18w44a (protocol 443).
 * Diff table: extends {@code r18w43c} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r18w44a extends r18w43c {

	public r18w44a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "18w44a";
		this.protocolNumber = 443;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 34, "int chunkX, int chunkZ, byte full, VarInt sections, NBT f_40641193, VarInt dataLength, Bytes(dataLength) data, VarInt count, count * [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 87, "VarInt f_96034083, VarInt f_15802942, VarInt f_96146383, VarInt f_35274636, VarInt f_27327841, VarInt f_19631066").needsReview("NOTE(for(i < 18) -> [byte[]] NOTE(if(((this.f_96146383 & 1 << i) == 0)) -> jump)); NOTE(for(j < 18) -> [byte[]] NOTE(if(((this.f_35274636 & 1 << j) == 0)) -> jump))");

		// Full 1.14 layouts (replace truncated PacketGen approximations for direct structural translation)
		this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 87, "VarInt x, VarInt z, VarInt skyMask, VarInt blockMask, VarInt emptySkyMask, VarInt emptyBlockMask, if ((skyMask & 1) != 0) [byte[] sky0], if ((skyMask & 2) != 0) [byte[] sky1], if ((skyMask & 4) != 0) [byte[] sky2], if ((skyMask & 8) != 0) [byte[] sky3], if ((skyMask & 16) != 0) [byte[] sky4], if ((skyMask & 32) != 0) [byte[] sky5], if ((skyMask & 64) != 0) [byte[] sky6], if ((skyMask & 128) != 0) [byte[] sky7], if ((skyMask & 256) != 0) [byte[] sky8], if ((skyMask & 512) != 0) [byte[] sky9], if ((skyMask & 1024) != 0) [byte[] sky10], if ((skyMask & 2048) != 0) [byte[] sky11], if ((skyMask & 4096) != 0) [byte[] sky12], if ((skyMask & 8192) != 0) [byte[] sky13], if ((skyMask & 16384) != 0) [byte[] sky14], if ((skyMask & 32768) != 0) [byte[] sky15], if ((skyMask & 65536) != 0) [byte[] sky16], if ((skyMask & 131072) != 0) [byte[] sky17], if ((blockMask & 1) != 0) [byte[] block0], if ((blockMask & 2) != 0) [byte[] block1], if ((blockMask & 4) != 0) [byte[] block2], if ((blockMask & 8) != 0) [byte[] block3], if ((blockMask & 16) != 0) [byte[] block4], if ((blockMask & 32) != 0) [byte[] block5], if ((blockMask & 64) != 0) [byte[] block6], if ((blockMask & 128) != 0) [byte[] block7], if ((blockMask & 256) != 0) [byte[] block8], if ((blockMask & 512) != 0) [byte[] block9], if ((blockMask & 1024) != 0) [byte[] block10], if ((blockMask & 2048) != 0) [byte[] block11], if ((blockMask & 4096) != 0) [byte[] block12], if ((blockMask & 8192) != 0) [byte[] block13], if ((blockMask & 16384) != 0) [byte[] block14], if ((blockMask & 32768) != 0) [byte[] block15], if ((blockMask & 65536) != 0) [byte[] block16], if ((blockMask & 131072) != 0) [byte[] block17]");
	}
}
