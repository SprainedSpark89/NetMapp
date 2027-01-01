package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.3-snapshot-5 (protocol 1073742151).
 * Diff table: extends {@code r26_3_snapshot_4} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_3_snapshot_5 extends r26_3_snapshot_4 {

	public r26_3_snapshot_5(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.3-snapshot-5";
		this.protocolNumber = 1073742151;

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.postEffects, 10, "TODO postEffects").needsReview("NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 13, "TODO features").needsReview("NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.collection(HashSet::new))); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 14, "TODO tags").needsReview("NOTE(unmapped codec ByteBufCodecs.map(IdentityHashMap::new, ResourceKey.REGISTRY_STREAM_CODEC, NetworkPaylo...); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatCommandSigned, 8, "String command, long timeStamp, long salt, TODO argumentSignatures, TODO lastSeenMessages").needsReview("NOTE(unmapped codec ArgumentSignatures.STREAM_CODEC); NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 9, "String message, long timeStamp, long salt, TODO signature, TODO lastSeenMessages").needsReview("NOTE(unmapped codec MessageSignature.STREAM_CODEC.apply(ByteBufCodecs::optional)); NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 10, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.chunksBiomes, 13, "TODO chunkBiomeData").needsReview("NOTE(unmapped codec ClientboundChunksBiomesPacket.ChunkBiomeData.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 16, "");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 23, "TODO action, TODO entries").needsReview("NOTE(unmapped codec ClientboundCustomChatCompletionsPacket.Action.STREAM_CODEC); NOTE(unmapped codec ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 31, "TODO messageSignature").needsReview("NOTE(unmapped codec Packed.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 45, "int chunkX, int chunkZ, VarInt heightmapCount, heightmapCount * [VarInt heightmapType, long[] heightmapData], VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], byte[] skyYMask, byte[] blockYMask, byte[] emptySkyYMask, byte[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 48, "VarInt x, VarInt z, byte[] skyYMask, byte[] blockYMask, byte[] emptySkyYMask, byte[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 49, "int playerId, byte hardcore, VarInt levelCount, levelCount * [String levelName], VarInt maxPlayers, VarInt chunkRadius, VarInt simulationDistance, byte reducedDebugInfo, byte showDeathScreen, byte doLimitedCrafting, VarInt dimensionType, String dimension, VarInt gameType, VarInt previousGameType, byte isFlat, byte hasLastDeath, if hasLastDeath [String deathDimension, long deathPosition], VarInt portalCooldown, VarInt seaLevel, byte onlineMode, byte enforcesSecureChat");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 65, "VarInt globalIndex, long senderMost, long senderLeast, VarInt index, TODO signature, TODO body, NBT unsignedContent, TODO filterMask, TODO chatType").needsReview("NOTE(unmapped codec MessageSignature.STREAM_CODEC.apply(ByteBufCodecs::optional)); NOTE(unmapped codec Packed.STREAM_CODEC); NOTE(unmapped codec FilterMask.STREAM_CODEC); NOTE(unmapped codec Bound.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 69, "TODO profileIds").needsReview("NOTE(unmapped codec UUIDUtil.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 70, "VarInt actions").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 77, "TODO entityIds").needsReview("NOTE(unmapped codec ID_LIST_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.postEffects, 82, "TODO postEffects").needsReview("NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 83, "VarInt dimensionType, String dimension, VarInt gameType, VarInt previousGameType, byte isFlat, byte hasLastDeath, if hasLastDeath [String deathDimension, long deathPosition], VarInt portalCooldown, VarInt seaLevel, byte dataToKeep");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 110, "String name, byte method").needsReview("NOTE(if((shouldHaveParameters(this.method))) ->  NOTE(helper decode() consumes stream data)); NOTE(if((shouldHavePlayerList(this.method))) ->  NOTE(helper PLAYER_LIST_STREAM_CODEC.decode() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 131, "byte shouldReset, TODO added, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(unmapped codec AdvancementHolder.LIST_STREAM_CODEC); NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.collection(Sets::newLinkedHashSetWithExpect...); NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, AdvancementProgress.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 135, "TODO tags").needsReview("NOTE(unmapped codec ByteBufCodecs.map(IdentityHashMap::new, ResourceKey.REGISTRY_STREAM_CODEC, NetworkPaylo...); unresolved field in args");
	}
}
