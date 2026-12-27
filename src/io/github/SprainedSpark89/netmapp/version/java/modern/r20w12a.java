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
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 67, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 68, "byte slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 69, "VarInt id").needsReview("NOTE(helper SynchedEntityData.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 70, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 71, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 72, "VarInt entity, VarInt slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 73, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 74, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 75, "String objectiveName, byte method, if ((method == 0) || (method == 2)) [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 76, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 77, "String name, byte method, if ((method == 0) || (method == 2)) [String displayName, byte options, String nametagVisibility, String collisionRule, VarInt color, String playerPrefix, String playerSuffix], if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 78, "String owner, VarInt method, String").needsReview("NOTE(if((this.method != Method.b)) -> [VarInt score])");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "4 * [int i], String string");
	}
}
