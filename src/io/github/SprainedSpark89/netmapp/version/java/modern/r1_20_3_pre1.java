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
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 67, "byte flag, if (flag) != 0 [long uuidMost, long uuidLeast]");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 68, "long uuidMost, long uuidLeast, String string, String string2, byte b, byte flag, if (flag) != 0 [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 69, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 70, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 71, "long sectionPos, VarInt $$1, $$1 * [VarLong $$3]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 72, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 73, "NBT motd, byte flag, if (flag) != 0 [byte[] bytes], byte enforcesSecureChat");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 74, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 75, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 76, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 77, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 78, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 79, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 80, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 81, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 82, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 83, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 84, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 85, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 86, "VarInt").needsReview("NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 87, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 88, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 89, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, ItemStack $$4])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 90, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 91, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 92, "String objectiveName, byte method").needsReview("NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, VarInt renderType, TODO(readNullable) numberFormat] NOTE(unmapped stream call readNullable()))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 93, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 94, "String name, byte method, if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 95, "String, String, VarInt, TODO, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 96, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 97, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 98, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 99, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 100, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 101, "VarInt sound, VarInt source, VarInt id, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 102, "VarInt sound, VarInt source, int x, int y, int z, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 103, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 104, "byte $$1, if (($$1 & 1) > 0) [VarInt source], if (($$1 & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 105, "NBT, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 106, "NBT header, NBT footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 107, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 108, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 109, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 110, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 111, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 112, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readList()); NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 113, "VarInt entityId, VarInt varInt, varInt * [String $$1, double $$3, VarInt varInt2, varInt2 * [long uuidMost, long uuidLeast, double d, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 114, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags, byte flag, if (flag) != 0 [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 115, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 116, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 40, "long uuidMost, long uuidLeast, VarInt");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPop, 6, "byte flag, if (flag) != 0 [long uuidMost, long uuidLeast]");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPush, 7, "long uuidMost, long uuidLeast, String string, String string2, byte b, byte flag, if (flag) != 0 [NBT nbt]");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 8, "VarInt varInt, varInt * [String string]");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 9, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.resourcePack, 5, "long uuidMost, long uuidLeast, VarInt");

		// present in the parent, gone in this version
		unreg(PacketType.resourcePack, "PLAY", "CLIENTBOUND");
		unreg(PacketType.resourcePack, "CONFIGURATION", "CLIENTBOUND");
	}
}
