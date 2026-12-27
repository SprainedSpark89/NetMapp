package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 21w19a (protocol 1073741851).
 * Diff table: extends {@code r21w18a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r21w19a extends r21w18a {

	public r21w19a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "21w19a";
		this.protocolNumber = 1073741851;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 48, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 49, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 50, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 51, "VarInt duration, int killerId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 52, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 53, "VarInt playerId, int killerId, String message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 54, "VarInt action, VarInt varInt, varInt * [byte b]");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 55, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 56, "double x, double y, double z, float yRot, float xRot, byte, VarInt id, byte dismountVehicle");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 57, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownClientboundRemoveEntityPacket, 58, "VarInt entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 59, "VarInt entityId, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 60, "String url, String hash, byte required, byte flag, if (flag) != 0 [String prompt]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 61, "String, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 62, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 63, "long sectionPos, byte suppressLightUpdates, VarInt varInt, varInt * [VarLong varLong]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 64, "byte flag, if (flag) != 0 [String tab]");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 65, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 66, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 67, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 68, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 69, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 70, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 71, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 72, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 73, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 74, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 75, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 76, "byte slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 77, "VarInt id").needsReview("NOTE(helper SynchedEntityData.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 78, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 79, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 80, "VarInt entity").needsReview("NOTE(do-while(((var3 & -128) != 0)) -> [Byte, ItemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 81, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 82, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 83, "String objectiveName, byte method, if ((method != 0) && (method != 2)) [] else [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 84, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 85, "String name, byte method").needsReview("NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(readList) players] NOTE(unmapped stream call readList()))");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 86, "String owner, VarInt method, String").needsReview("NOTE(if((this.method != Method.b)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 87, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 88, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 89, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 90, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 91, "VarInt, VarInt source, VarInt id, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 92, "VarInt, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 93, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 94, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 95, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 96, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 97, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 98, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readMap()); NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 99, "VarInt entityId, TODO attributes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 100, "VarInt entityId, byte effectId, byte effectAmplifier, VarInt effectDurationTicks, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 101, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 102, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.pong, 29, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 30, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 31, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 32, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 33, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 34, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 35, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 36, "VarInt primary, VarInt secondary");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 37, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 38, "long pos, String command, VarInt mode, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 39, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 40, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 41, "long pos, String name, String target, String pool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 42, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 43, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 44, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 45, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 46, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 47, "VarInt hand");
	}
}
