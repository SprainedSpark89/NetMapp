package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.19.1-pre4 (protocol 1073741921).
 * Diff table: extends {@code r1_19_1_pre3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_19_1_pre4 extends r1_19_1_pre3 {

	public r1_19_1_pre4(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.19.1-pre4";
		this.protocolNumber = 1073741921;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 24, "");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 25, "String reason");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 26, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 27, "float x, float y, float z, float power, VarInt varInt, varInt * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 28, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 29, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 30, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 31, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 32, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int chunkX, int chunkZ, NBT heightmaps, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 34, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 35, "VarInt, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 36, "VarInt x, VarInt z, byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 37, "int i, byte b, byte b2, byte b3, VarInt varInt, varInt * [String string], NBT nbt, String string2, String string3, long l, VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b4, byte b5, byte b6, byte b7, byte flag, if (flag) != 0 [String string4, long l2]");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 38, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt varInt, varInt * [VarInt varInt2, byte b, byte b2, byte b3, byte flag2, if (flag2) != 0 [String string]]], byte b4, if (b4 > 0) [byte b5, byte b6, byte b7, byte[] bytes]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 39, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.b() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 40, "VarInt, short, short, short, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 41, "VarInt, short, short, short, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 42, "VarInt, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 43, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 44, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 45, "VarInt containerId, VarInt type, String title");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 46, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 47, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 48, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 49, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 50, "");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownClientboundPlayerChatHeaderPacket, 51, "byte[]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 52, "VarInt duration, int killerId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 53, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 54, "VarInt playerId, int killerId, String message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 55, "VarInt action, VarInt varInt, varInt * [byte b]");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 56, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 57, "double x, double y, double z, float yRot, float xRot, byte, VarInt id, byte dismountVehicle");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 58, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 59, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 60, "VarInt entityId, VarInt effect");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 61, "String url, String hash, byte required, byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 62, "String dimensionType, String dimension, long seed, byte playerGameType, byte previousPlayerGameType, byte isDebug, byte isFlat, byte keepAllPlayerData, byte flag, if (flag) != 0 [String string, long l]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 63, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 64, "long sectionPos, byte suppressLightUpdates, VarInt varInt, varInt * [VarLong varLong]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 65, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 66, "byte flag, if (flag) != 0 [String string], byte flag2, if (flag2) != 0 [String string2], byte previewsChat");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 67, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 68, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 69, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 70, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 71, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 72, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 73, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 74, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 75, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 76, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 77, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownClientboundSetDisplayChatPreviewPacket, 78, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 79, "byte slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 80, "VarInt id").needsReview("NOTE(helper SynchedEntityData.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 81, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 82, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 83, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte, ItemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 84, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 85, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 86, "String objectiveName, byte method, if ((method != 0) && (method != 2)) [] else [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 87, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 88, "String name, byte method, if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 89, "String owner, VarInt method, String").needsReview("NOTE(if((this.method != Method.b)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 90, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 91, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 92, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 93, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 94, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 95, "VarInt sound, VarInt source, VarInt id, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 96, "VarInt sound, VarInt source, int x, int y, int z, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 97, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 98, "String, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 99, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 100, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 101, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 102, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 103, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readMap()); NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 104, "VarInt entityId, VarInt varInt, varInt * [String string, double d, VarInt varInt2, varInt2 * [long uuidMost, long uuidLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 105, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags, byte flag, if (flag) != 0 [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 106, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 107, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 3, "String, long, long, byte");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 4, "String, long, long, byte");
	}
}
