package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 23w46a (protocol 1073741987).
 * Diff table: extends {@code r23w45a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r23w46a extends r23w45a {

	public r23w46a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "23w46a";
		this.protocolNumber = 1073741987;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 66, "TODO, TODO").needsReview("NOTE(unmapped stream call s()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 67, "TODO url, TODO hash, byte required, TODO prompt").needsReview("NOTE(unmapped stream call s()); NOTE(unmapped stream call d()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 68, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 69, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 70, "long, TODO $$1").needsReview("NOTE(unmapped stream call n()); NOTE(for($$2 < $$1) -> [TODO(o) $$3] NOTE(unmapped stream call o())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 71, "TODO tab").needsReview("NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 72, "TODO motd, TODO iconBytes, byte enforcesSecureChat").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 73, "TODO text").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 74, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 75, "double oldSize, double newSize, TODO lerpTime").needsReview("NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 76, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 77, "TODO warningDelay").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 78, "TODO warningBlocks").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 79, "TODO cameraId").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 80, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 81, "TODO x, TODO z").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 82, "TODO radius").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 83, "TODO pos, float angle").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 84, "TODO slot, TODO objectiveName").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 85, "TODO").needsReview("NOTE(unmapped stream call n()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 86, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 87, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 88, "TODO entity").needsReview("NOTE(unmapped stream call n()); NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, TODO(r) $$4] NOTE(unmapped stream call r())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 89, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 90, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 91, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call s()); NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(m) displayName, TODO(b) renderType, TODO(c) numberFormat] NOTE(unmapped stream call m()) NOTE(unmapped stream call b()) NOTE(unmapped stream call c())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 92, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 93, "TODO name, byte method").needsReview("NOTE(unmapped stream call s()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 94, "TODO, TODO, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call s()); NOTE(unmapped stream call n()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 95, "TODO").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 96, "TODO text").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 97, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 98, "TODO text").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 99, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 100, "TODO sound, TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 101, "TODO sound, TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 102, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 103, "byte $$1").needsReview("NOTE(if((($$1 & 1) > 0)) -> [TODO(b) source] NOTE(unmapped stream call b())); NOTE(if((($$1 & 2) > 0)) -> [TODO(t) name] NOTE(unmapped stream call t()))");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 104, "TODO, byte").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 105, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 106, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 107, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 108, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 109, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 110, "TODO").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 111, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 112, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 113, "TODO entityId, TODO effect, byte effectAmplifier, TODO effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 114, "TODO recipes").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 115, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
	}
}
