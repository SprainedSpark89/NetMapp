package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.16.5-rc1 (protocol 1073741834).
 * Diff table: extends {@code r20w51a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_16_5_rc1 extends r20w51a {

	public r1_16_5_rc1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.16.5-rc1";
		this.protocolNumber = 1073741834;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 5, "VarInt id, byte action");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 6, "VarInt").needsReview("NOTE(for(var3 < var2) ->  NOTE(helper readStat() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC36919255, 7, "long pos, VarInt, VarInt action, byte allGood");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 8, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 9, "long pos, byte type, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 10, "long pos, byte b0, byte b1, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 11, "long pos, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 12, "long idMost, long idLeast, VarInt operation, switch operation { 0: [String name, float pct, VarInt color, VarInt overlay, byte b], 1: [], default: [], 2: [float pct2], 3: [String name2], 4: [VarInt color2, VarInt overlay2], 5: [byte b2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 13, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 14, "String message, byte, long senderMost, long senderLeast");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 15, "VarInt id, VarInt varInt, VarInt varInt2, VarInt varInt3, varInt3 * [String string, byte flag, if (flag) != 0 [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 16, "VarInt").needsReview("NOTE(for(var3 < var2.length) -> [Byte, int[]] NOTE(?: [VarInt] / []) NOTE(helper createBuilder() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 17, "byte containerId, short uid, byte accepted");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 18, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 19, "byte containerId, short s, s * [ItemStack item]");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 20, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 21, "byte containerId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 22, "VarInt, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 23, "String identifier, Bytes bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 24, "String name, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 25, "String reason");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 26, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 27, "float x, float y, float z, float power, int count, count * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 28, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 29, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 30, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 31, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int chunkX, int chunkZ, byte full, VarInt sections, NBT heightmaps, if (full != 0) [int[] biomes], VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [NBT blockEntity]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 33, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 34, "int, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 35, "VarInt x, VarInt z, byte trustEdges, VarInt skyYMask, VarInt blockYMask, VarInt emptySkyYMask, VarInt emptyBlockYMask, if ((skyYMask & 1) != 0) [byte[] sky0], if ((skyYMask & 2) != 0) [byte[] sky1], if ((skyYMask & 4) != 0) [byte[] sky2], if ((skyYMask & 8) != 0) [byte[] sky3], if ((skyYMask & 16) != 0) [byte[] sky4], if ((skyYMask & 32) != 0) [byte[] sky5], if ((skyYMask & 64) != 0) [byte[] sky6], if ((skyYMask & 128) != 0) [byte[] sky7], if ((skyYMask & 256) != 0) [byte[] sky8], if ((skyYMask & 512) != 0) [byte[] sky9], if ((skyYMask & 1024) != 0) [byte[] sky10], if ((skyYMask & 2048) != 0) [byte[] sky11], if ((skyYMask & 4096) != 0) [byte[] sky12], if ((skyYMask & 8192) != 0) [byte[] sky13], if ((skyYMask & 16384) != 0) [byte[] sky14], if ((skyYMask & 32768) != 0) [byte[] sky15], if ((skyYMask & 65536) != 0) [byte[] sky16], if ((skyYMask & 131072) != 0) [byte[] sky17], if ((blockYMask & 1) != 0) [byte[] block0], if ((blockYMask & 2) != 0) [byte[] block1], if ((blockYMask & 4) != 0) [byte[] block2], if ((blockYMask & 8) != 0) [byte[] block3], if ((blockYMask & 16) != 0) [byte[] block4], if ((blockYMask & 32) != 0) [byte[] block5], if ((blockYMask & 64) != 0) [byte[] block6], if ((blockYMask & 128) != 0) [byte[] block7], if ((blockYMask & 256) != 0) [byte[] block8], if ((blockYMask & 512) != 0) [byte[] block9], if ((blockYMask & 1024) != 0) [byte[] block10], if ((blockYMask & 2048) != 0) [byte[] block11], if ((blockYMask & 4096) != 0) [byte[] block12], if ((blockYMask & 8192) != 0) [byte[] block13], if ((blockYMask & 16384) != 0) [byte[] block14], if ((blockYMask & 32768) != 0) [byte[] block15], if ((blockYMask & 65536) != 0) [byte[] block16], if ((blockYMask & 131072) != 0) [byte[] block17]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 36, "int playerId, byte hardcore, byte gameType, byte previousGameType, VarInt varInt, varInt * [String string], NBT registryHolder, NBT nbt, String string2, long seed, VarInt maxPlayers, VarInt chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 37, "VarInt mapId, byte scale, byte trackingPosition, byte locked, VarInt decorationsCount, decorationsCount * [VarInt varInt, byte b, byte b2, byte b3, byte flag, if (flag) != 0 [String string]], byte width, if (width > 0) [byte height, byte startX, byte startY, byte[] mapColors]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 38, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.b() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 39, "VarInt entityId, short xa, short ya, short za, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 40, "VarInt entityId, short xa, short ya, short za, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 41, "VarInt entityId, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 42, "VarInt entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 43, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 44, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 45, "VarInt containerId, VarInt type, String title");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 46, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 47, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 48, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 49, "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 50, "VarInt action, VarInt varInt, varInt * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt varInt2, varInt2 * [String string2, String string3, byte flag, if (flag) != 0 [String string4]], VarInt varInt3, VarInt varInt4, byte flag2, if (flag2) != 0 [String string5]], 1: [long uuidMost2, long uuidLeast2, VarInt varInt5], 2: [long uuidMost3, long uuidLeast3, VarInt varInt6], 3: [long uuidMost4, long uuidLeast4, byte flag3, if (flag3) != 0 [String string6]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 51, "VarInt fromAnchor, double x, double y, double z, byte flag, if (flag) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 52, "double x, double y, double z, float yRot, float xRot, byte, VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 53, "VarInt state, VarInt").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(for(var3 < var2) -> [String]); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [VarInt] NOTE(for(var5 < var2) -> [String]))");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 54, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 55, "VarInt entityId, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 56, "String url, String hash");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 57, "String, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 58, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 59, "long, byte suppressLightUpdates, VarInt").needsReview("NOTE(for(var3 < this.positions.length) -> [VarLong])");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 60, "byte flag, if (flag) != 0 [String tab]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 61, "VarInt type, switch type { 0: [double newSize], 1: [double oldSize, double newSize2, VarLong lerpTime], 2: [double newCenterX, double newCenterZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double newCenterX2, double newCenterZ2, double oldSize2, double newSize3, VarLong lerpTime2, VarInt newAbsoluteMaxSize, VarInt warningBlocks2, VarInt warningTime2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 62, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 63, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 64, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 65, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 66, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 67, "byte slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 68, "VarInt id").needsReview("NOTE(helper SynchedEntityData.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 69, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 70, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 71, "VarInt entity").needsReview("NOTE(do-while(((var3 & -128) != 0)) -> [Byte, ItemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 72, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 73, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 74, "String objectiveName, byte method, if ((method == 0) || (method == 2)) [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 75, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 76, "String name, byte method, if ((method == 0) || (method == 2)) [String displayName, byte options, String nametagVisibility, String collisionRule, VarInt color, String playerPrefix, String playerSuffix], if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 77, "String owner, VarInt method, String").needsReview("NOTE(if((this.method != Method.b)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 78, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 79, "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeInTime, int stayTime, int fadeOutTime]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 80, "VarInt, VarInt source, VarInt id, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 81, "VarInt, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 82, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 83, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 84, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 85, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 86, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 87, "byte reset, VarInt, VarInt, VarInt").needsReview("NOTE(for(var3 < var2) -> [String] NOTE(helper Builder.b() consumes stream data)); NOTE(for(var8 < var2) -> [String]); NOTE(for(var9 < var2) -> [String] NOTE(helper AdvancementProgress.b() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 88, "VarInt entityId, int count, count * [String string, double d, VarInt varInt, varInt * [long var11Most, long var11Least, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 89, "VarInt entityId, byte effectId, byte effectAmplifier, VarInt effectDurationTicks, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 90, "VarInt").needsReview("NOTE(for(var3 < var2) -> [String, String])");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 91, "").needsReview("NOTE(helper TagContainer.b() consumes stream data)");

		// present in the parent, gone in this version
		unreg(PacketType.addVibrationSignal, "PLAY", "CLIENTBOUND");
	}
}
