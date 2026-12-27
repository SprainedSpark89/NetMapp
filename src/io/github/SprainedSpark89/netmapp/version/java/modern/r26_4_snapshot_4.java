package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.4-snapshot-4 (protocol 1073742166).
 * Diff table: extends {@code r26_4_snapshot_3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_4_snapshot_4 extends r26_4_snapshot_3 {

	public r26_4_snapshot_4(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.4-snapshot-4";
		this.protocolNumber = 1073742166;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 36, "double centerX, double centerY, double centerZ, float radius, int blockCount, double playerKnockbackX, double playerKnockbackY, double playerKnockbackZ, TODO explosionParticle, TODO explosionSound, TODO blockParticles").needsReview("NOTE(unmapped codec ParticleTypes.STREAM_CODEC.apply(ByteBufCodecs::optional)); NOTE(unmapped codec SoundEvent.STREAM_CODEC.apply(ByteBufCodecs::optional)); NOTE(unmapped codec WeightedList.streamCodec(ExplosionParticleInfo.STREAM_CODEC)); unresolved field in args");
	}
}
