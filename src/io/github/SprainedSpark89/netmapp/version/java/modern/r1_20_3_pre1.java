package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.20.3-pre1 (protocol 1073741988).
 * Diff table: extends {@code r23w46a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_20_3_pre1 extends r23w46a {

	public r1_20_3_pre1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.20.3-pre1";
		this.protocolNumber = 1073741988;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 67, "TODO").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 68, "TODO, TODO, TODO, byte, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call s()); NOTE(unmapped stream call d()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 69, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 70, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 71, "long, TODO $$1").needsReview("NOTE(unmapped stream call n()); NOTE(for($$2 < $$1) -> [TODO(o) $$3] NOTE(unmapped stream call o())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 72, "TODO tab").needsReview("NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 73, "TODO motd, TODO iconBytes, byte enforcesSecureChat").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 74, "TODO text").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 75, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 76, "double oldSize, double newSize, TODO lerpTime").needsReview("NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 77, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 78, "TODO warningDelay").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 79, "TODO warningBlocks").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 80, "TODO cameraId").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 81, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 82, "TODO x, TODO z").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 83, "TODO radius").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 84, "TODO pos, float angle").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 85, "TODO slot, TODO objectiveName").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 86, "TODO").needsReview("NOTE(unmapped stream call n()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 87, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 88, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 89, "TODO entity").needsReview("NOTE(unmapped stream call n()); NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, TODO(r) $$4] NOTE(unmapped stream call r())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 90, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 91, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 92, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call s()); NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(m) displayName, TODO(b) renderType, TODO(c) numberFormat] NOTE(unmapped stream call m()) NOTE(unmapped stream call b()) NOTE(unmapped stream call c())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 93, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 94, "TODO name, byte method").needsReview("NOTE(unmapped stream call s()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 95, "TODO, TODO, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call s()); NOTE(unmapped stream call n()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 96, "TODO").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 97, "TODO text").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 98, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 99, "TODO text").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 100, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 101, "TODO sound, TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 102, "TODO sound, TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 103, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 104, "byte $$1").needsReview("NOTE(if((($$1 & 1) > 0)) -> [TODO(b) source] NOTE(unmapped stream call b())); NOTE(if((($$1 & 2) > 0)) -> [TODO(t) name] NOTE(unmapped stream call t()))");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 105, "TODO, byte").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 106, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 107, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 108, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 109, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 110, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 111, "TODO").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 112, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 113, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 114, "TODO entityId, TODO effect, byte effectAmplifier, TODO effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 115, "TODO recipes").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 116, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 40, "TODO, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call b()); unresolved field in args");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPop, 6, "TODO").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPush, 7, "TODO, TODO, TODO, byte, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call s()); NOTE(unmapped stream call d()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 8, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 9, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.resourcePack, 5, "TODO, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call b()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.resourcePack, "PLAY", "CLIENTBOUND");
		unreg(PacketType.resourcePack, "CONFIGURATION", "CLIENTBOUND");
	}
}
