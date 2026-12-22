package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 18w01a (protocol 352).
 * Diff table: extends {@code r17w50a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r18w01a extends r17w50a {

	public r18w01a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "18w01a";
		this.protocolNumber = 352;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 48, "byte flag, if (flag) != 0 [VarInt id] else [double x, double y, double z]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 49, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 50, "VarInt id, long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 51, "VarInt state, byte guiOpen, byte filteringCraftable, VarInt count, count * [String string], if (state == 0) [VarInt count2, count2 * [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 52, "int[] ids");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 53, "VarInt id, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 54, "String url, String hash");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 55, "int dimension, byte, byte, String");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 56, "VarInt id, byte headYaw");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 57, "byte flag, if (flag) != 0 [String tab]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 58, "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 59, "VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 60, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 61, "byte slot, String objective");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 62, "VarInt id").needsReview("NOTE(helper SyncedData.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 63, "int id, int leashHolderId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 64, "VarInt id, short velocityX, short velocityY, short velocityZ");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 65, "VarInt id, VarInt slot, ItemStack item");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 66, "float levelProgress, VarInt level, VarInt xp");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 67, "float health, VarInt hunger, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 68, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 69, "VarInt id, int[] passengerIds");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 70, "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, byte flags, String nameTagVisibility, String collisionRule, VarInt color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 71, "String owner, VarInt updateMode, String string, if (updateMode != 1) [VarInt score]");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 72, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 73, "long time, long timeOfDay");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 74, "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeIn, int duration, int fadeOut]");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 75, "byte i, if ((i & 1) > 0) [VarInt category], if ((i & 2) > 0) [String sound]");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 76, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 77, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 78, "VarInt id, VarInt collectorId, VarInt count");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 79, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 80, "byte reset, VarInt i, VarInt i, VarInt i").needsReview("NOTE(for(j < i) -> [String c_22168528] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String c_221685282]); NOTE(for(l < i) -> [String c_221685283] NOTE(helper AdvancementProgress.deserialize() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 81, "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 82, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 83, "VarInt i").needsReview("NOTE(for(j < i) ->  NOTE(helper RecipeSerializerType.deserialize() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 84, "").needsReview("NOTE(helper TagManager.deserialize() consumes stream data)");
	}
}
