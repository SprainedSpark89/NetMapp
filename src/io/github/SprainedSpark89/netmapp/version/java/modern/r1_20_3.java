package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.20.3 (protocol 765).
 * Diff table: extends {@code r1_20_2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_20_3 extends r1_20_2 {

	public r1_20_3(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.20.3";
		this.protocolNumber = 765;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 27, "TODO reason").needsReview("NOTE(unmapped stream call readComponentTrusted()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 28, "TODO").needsReview("NOTE(unmapped stream call readComponentTrusted()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 30, "double x, double y, double z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ, VarInt blockInteraction").needsReview("NOTE(unmapped stream call readList()); NOTE(helper readParticle() consumes stream data); NOTE(helper SoundEvent.readFromNetwork() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 49, "VarInt containerId, VarInt type, TODO title").needsReview("NOTE(unmapped stream call readComponentTrusted()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 58, "VarInt playerId, TODO message").needsReview("NOTE(unmapped stream call readComponentTrusted()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 66, "String, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 67, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 68, "long uuidMost, long uuidLeast, String, String, byte, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 69, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 70, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 71, "long sectionPos, VarInt $$1, $$1 * [VarLong $$3]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 72, "TODO tab").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 73, "TODO motd, TODO iconBytes, byte enforcesSecureChat").needsReview("NOTE(unmapped stream call readComponentTrusted()); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 74, "TODO text").needsReview("NOTE(unmapped stream call readComponentTrusted()); unresolved field in args");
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
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 86, "VarInt").needsReview("NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper read() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 87, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 88, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 89, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, ItemStack $$4])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 90, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 91, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 92, "String objectiveName, byte method").needsReview("NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(readComponentTrusted) displayName, VarInt renderType, TODO(readNullable) numberFormat] NOTE(unmapped stream call readComponentTrusted()) NOTE(unmapped stream call readNullable()))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 93, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 94, "String name, byte method").needsReview("NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(readList) players] NOTE(unmapped stream call readList()))");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 95, "String, String, VarInt, TODO, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 96, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 97, "TODO text").needsReview("NOTE(unmapped stream call readComponentTrusted()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 98, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 99, "TODO text").needsReview("NOTE(unmapped stream call readComponentTrusted()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 100, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 101, "VarInt sound, VarInt source, VarInt id, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 102, "VarInt sound, VarInt source, int x, int y, int z, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 103, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 104, "byte $$1, if (($$1 & 1) > 0) [VarInt source], if (($$1 & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 105, "TODO, byte").needsReview("NOTE(unmapped stream call readComponentTrusted()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 106, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call readComponentTrusted()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 107, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 108, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 109, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 110, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 111, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 112, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readList()); NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 113, "VarInt entityId, TODO attributes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 114, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 115, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 116, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 15, "VarInt, VarInt, byte");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 16, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 17, "VarInt slot, TODO pages, TODO title").needsReview("NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 18, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 19, "VarInt entityId, VarInt $$1, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 20, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 21, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 22, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 23, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 24, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 25, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 26, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 27, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 28, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 29, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 30, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 31, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 32, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 33, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 34, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 35, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 36, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 37, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 38, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 39, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 40, "long uuidMost, long uuidLeast, VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 41, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 42, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 43, "TODO primary, TODO secondary").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 44, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 45, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 46, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 47, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 48, "long pos, String name, String target, String pool, String finalState, VarInt selectionPriority, VarInt placementPriority");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 49, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 50, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 51, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 52, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 53, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 54, "VarInt hand, VarInt sequence");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.disconnect, 1, "TODO reason").needsReview("NOTE(unmapped stream call readComponentTrusted()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPop, 6, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPush, 7, "long uuidMost, long uuidLeast, String, String, byte, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 8, "TODO").needsReview("NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 9, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.resourcePack, 5, "long uuidMost, long uuidLeast, VarInt");

		// present in the parent, gone in this version
		unreg(PacketType.resourcePack, "PLAY", "CLIENTBOUND");
		unreg(PacketType.resourcePack, "CONFIGURATION", "CLIENTBOUND");

		// also covers (same protocol and packet table): 1.20.4
		this.aliases.add("1.20.4");
	}
}
