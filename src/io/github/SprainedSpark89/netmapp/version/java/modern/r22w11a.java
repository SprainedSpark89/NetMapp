package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 22w11a (protocol 1073741898).
 * Diff table: extends {@code r1_18_2_rc1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r22w11a extends r1_18_2_rc1 {

	public r22w11a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "22w11a";
		this.protocolNumber = 1073741898;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 0, "VarInt id, long uuidMost, long uuidLeast, VarInt type, double x, double y, double z, byte xRot, byte yRot, int data, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt varInt, varInt * [VarInt $$2, VarInt varInt2]");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 8, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 10, "long pos, VarInt type, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 11, "long pos, byte b0, byte b1, VarInt block");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 12, "long pos, VarInt blockState");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 18, "TODO entries, VarInt rootIndex").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "VarInt item, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 36, "VarInt $$1, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 59, "VarInt entityId, VarInt effect");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 92, "VarInt sound, VarInt source, VarInt id, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 93, "VarInt sound, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 101, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 26, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 46, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 47, "VarInt hand, VarInt sequence");

		// present in the parent, gone in this version
		unreg(PacketType.unknownC36919255, "PLAY", "CLIENTBOUND");
	}
}
