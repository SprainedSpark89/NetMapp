package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w12a (protocol 707).
 * Diff table: extends {@code r20w11a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w12a extends r20w11a {

	public r20w12a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w12a";
		this.protocolNumber = 707;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 67, "TODO pos").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 68, "byte slot, TODO objectiveName").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 69, "TODO id").needsReview("NOTE(unmapped stream call i()); NOTE(helper SynchedEntityData.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 70, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 71, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 72, "TODO entity, TODO slot, TODO itemStack").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 73, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 74, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 75, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call e()); NOTE(if((this.method == 0 || this.method == 2)) -> [TODO(h) displayName, TODO(a) renderType] NOTE(unmapped stream call h()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 76, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 77, "TODO name, byte method").needsReview("NOTE(unmapped stream call e()); NOTE(if((this.method == 0 || this.method == 2)) -> [TODO(h) displayName, Byte options, TODO(e) nametagVisibility, TODO(e) collisionRule, TODO(a) color, TODO(h) playerPrefix, TODO(h) playerSuffix] NOTE(unmapped stream call h()) NOTE(unmapped stream call e()) NOTE(unmapped stream call a())); NOTE(if((this.method == 0 || this.method == 3 || this.method == 4)) -> [TODO(i)] NOTE(unmapped stream call i()) NOTE(for(var3 < var2) -> [TODO(e)] NOTE(unmapped stream call e()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 78, "TODO owner, TODO method, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); NOTE(if((this.method != Method.b)) -> [TODO(i) score] NOTE(unmapped stream call i())); unresolved field in args");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "TODO").needsReview("NOTE(for(var3 < var2.length) -> [Integer var2[var3]]); NOTE(unmapped stream call e()); unresolved field in args");
	}
}
