package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.19-pre1 (protocol 1073741909).
 * Diff table: extends {@code r22w19a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_19_pre1 extends r22w19a {

	public r1_19_pre1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.19-pre1";
		this.protocolNumber = 1073741909;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.unknownClientboundSetDisplayChatPreviewPacket, 75, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 76, "byte slot, TODO objectiveName").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 77, "TODO id").needsReview("NOTE(unmapped stream call k()); NOTE(helper SynchedEntityData.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 78, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 79, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 80, "TODO entity").needsReview("NOTE(unmapped stream call k()); NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, TODO(p) $$4] NOTE(unmapped stream call p())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 81, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 82, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 83, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call q()); NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(j) displayName, TODO(a) renderType] NOTE(unmapped stream call j()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 84, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 85, "TODO name, byte method").needsReview("NOTE(unmapped stream call q()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 86, "TODO owner, TODO method, TODO $$1").needsReview("NOTE(unmapped stream call q()); NOTE(unmapped stream call a()); NOTE(if((this.method != Method.b)) -> [TODO(k) score] NOTE(unmapped stream call k())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 87, "TODO").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 88, "TODO text").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 89, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 90, "TODO text").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 91, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 92, "TODO sound, TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 93, "TODO sound, TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 94, "byte $$1").needsReview("NOTE(if((($$1 & 1) > 0)) -> [TODO(a) source] NOTE(unmapped stream call a())); NOTE(if((($$1 & 2) > 0)) -> [TODO(r) name] NOTE(unmapped stream call r()))");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 95, "TODO, TODO").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 96, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 97, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 98, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 99, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 100, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 101, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 102, "TODO entityId, TODO effect, byte effectAmplifier, TODO effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 103, "TODO recipes").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 104, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 3, "TODO, TODO, byte").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call t()); unresolved field in args");
	}
}
