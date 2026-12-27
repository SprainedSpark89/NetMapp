package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 23w43a (protocol 1073741983).
 * Diff table: extends {@code r23w42a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r23w43a extends r23w42a {

	public r23w43a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "23w43a";
		this.protocolNumber = 1073741983;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 108, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 109, "TODO").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 110, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 111, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 112, "TODO entityId, TODO effect, byte effectAmplifier, TODO effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 113, "TODO recipes").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 114, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 48, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState, TODO selectionPriority, TODO placementPriority").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call t()); NOTE(unmapped stream call s()); NOTE(unmapped stream call n()); unresolved field in args");
	}
}
