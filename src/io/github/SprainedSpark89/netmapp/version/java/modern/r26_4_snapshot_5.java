package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.4-snapshot-5 (protocol 1073742167).
 * Diff table: extends {@code r26_4_snapshot_4} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_4_snapshot_5 extends r26_4_snapshot_4 {

	public r26_4_snapshot_5(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.4-snapshot-5";
		this.protocolNumber = 1073742167;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 50, "int playerId, byte hardcore, VarInt levelCount, levelCount * [String levelName], VarInt maxPlayers, VarInt chunkRadius, VarInt simulationDistance, byte reducedDebugInfo, byte showDeathScreen, byte doLimitedCrafting, VarInt dimensionType, String dimension, VarInt gameType, VarInt previousGameType, byte isFlat, byte hasLastDeath, if hasLastDeath [String deathDimension, long deathPosition], VarInt portalCooldown, VarInt seaLevel, byte onlineMode, byte enforcesSecureChat");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 133, "byte shouldReset, TODO added, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(unmapped codec ClientboundUpdateAdvancementsPacket.PositionedAdvancement.STREAM_CODEC.apply(ByteBufCod...); NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.collection(LinkedHashSet::new))); NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, AdvancementProgress.STREAM_CODEC)); unresolved field in args");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "byte[] encryptedSecretKey, byte[] encryptedChallenge");
		reg("LOGIN", "SERVERBOUND", PacketType.optionsApplied, 5, "");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "TODO gameProfile, long sessionIdMost, long sessionIdLeast, byte options").needsReview("NOTE(unmapped codec ByteBufCodecs.GAME_PROFILE); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.applyOptions, 6, "byte options");
	}
}
