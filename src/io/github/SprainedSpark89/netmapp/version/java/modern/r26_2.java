package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.2 (protocol 776).
 * Diff table: extends {@code r26_1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_2 extends r26_1 {

	public r26_2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.2";
		this.protocolNumber = 776;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.spectatorAction, 62, "TODO spectateEntityId").needsReview("NOTE(unmapped codec ByteBufCodecs.OPTIONAL_VAR_INT); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 49, "int id, byte hardcore, VarInt levelCount, levelCount * [String levelName], VarInt maxPlayerCount, VarInt viewDistance, VarInt simulationDistance, byte reducedDebugInfo, byte showDeathScreen, byte doLimitedCrafting, VarInt dimensionType, String dimension, long seed, byte gameType, byte previousGameType, byte isDebug, byte isFlat, byte hasLastDeath, if hasLastDeath [String deathDimension, long deathPosition], VarInt portalCooldown, VarInt seaLevel, byte onlineMode, byte enforcesSecureChat");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 109, "String name, byte method").needsReview("NOTE(if((shouldHaveParameters(this.method))) ->  NOTE(helper decode() consumes stream data)); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(readList) players] NOTE(unmapped stream call readList()))");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "TODO gameProfile, long sessionIdMost, long sessionIdLeast").needsReview("NOTE(unmapped codec ByteBufCodecs.GAME_PROFILE); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.unknownServerboundSpectateEntityPacket, "PLAY", "SERVERBOUND");
	}
}
