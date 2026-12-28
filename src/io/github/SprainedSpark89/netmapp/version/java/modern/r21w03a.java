package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 21w03a (protocol 1073741835).
 * Diff table: extends {@code r1_16_5_rc1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r21w03a extends r1_16_5_rc1 {

	public r21w03a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "21w03a";
		this.protocolNumber = 1073741835;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addVibrationSignal, 5, "").needsReview("NOTE(helper VibrationPath.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 6, "VarInt id, byte action");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt").needsReview("NOTE(for(var3 < var2) ->  NOTE(helper readStat() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC36919255, 8, "long pos, VarInt, VarInt action, byte allGood");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 9, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 10, "long pos, byte type, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 11, "long pos, byte b0, byte b1, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 12, "long pos, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 13, "long idMost, long idLeast, VarInt operation, switch operation { 0: [String name, float pct, VarInt color, VarInt overlay, byte b], 1: [], default: [], 2: [float pct2], 3: [String name2], 4: [VarInt color2, VarInt overlay2], 5: [byte b2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 14, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 15, "String message, byte, long senderMost, long senderLeast");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "VarInt id, VarInt varInt, VarInt varInt2, VarInt varInt3, varInt3 * [String string, byte flag, if (flag) != 0 [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "VarInt").needsReview("NOTE(for(var3 < var2.length) -> [Byte, int[]] NOTE(?: [VarInt] / []) NOTE(helper createBuilder() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 18, "byte containerId, short uid, byte accepted");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 19, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 20, "byte containerId, short s, s * [ItemStack item]");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 21, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 22, "byte containerId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "VarInt, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "String identifier, Bytes bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 25, "String name, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 26, "String reason");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 27, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 28, "float x, float y, float z, float power, int count, count * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 29, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 30, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 31, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 32, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int chunkX, int chunkZ, long[] sections, NBT heightmaps, int[] biomes, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [NBT blockEntity]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 34, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 35, "int, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 36, "VarInt x, VarInt z, byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 37, "int playerId, byte hardcore, byte gameType, byte previousGameType, VarInt varInt, varInt * [String string], NBT registryHolder, NBT nbt, String string2, long seed, VarInt maxPlayers, VarInt chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 38, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt decorationsCount, decorationsCount * [VarInt varInt, byte b, byte b2, byte b3, byte flag2, if (flag2) != 0 [String string]]], byte b4, if (b4 > 0) [byte b5, byte b6, byte b7, byte[] bytes]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 39, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.b() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 40, "VarInt entityId, short xa, short ya, short za, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 41, "VarInt entityId, short xa, short ya, short za, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 42, "VarInt entityId, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 43, "VarInt entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 44, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 45, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 46, "VarInt containerId, VarInt type, String title");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 47, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 48, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 49, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 50, "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 51, "VarInt action, VarInt varInt, varInt * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt varInt2, varInt2 * [String string2, String string3, byte flag, if (flag) != 0 [String string4]], VarInt varInt3, VarInt varInt4, byte flag2, if (flag2) != 0 [String string5]], 1: [long uuidMost2, long uuidLeast2, VarInt varInt5], 2: [long uuidMost3, long uuidLeast3, VarInt varInt6], 3: [long uuidMost4, long uuidLeast4, byte flag3, if (flag3) != 0 [String string6]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 52, "VarInt fromAnchor, double x, double y, double z, byte flag, if (flag) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 53, "double x, double y, double z, float yRot, float xRot, byte, VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 54, "VarInt state, VarInt").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(for(var3 < var2) -> [String]); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [VarInt] NOTE(for(var5 < var2) -> [String]))");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 55, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 56, "VarInt entityId, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 57, "String url, String hash, byte required");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 58, "String, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 59, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 60, "long, byte suppressLightUpdates, VarInt").needsReview("NOTE(for(var3 < this.positions.length) -> [VarLong])");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 61, "byte flag, if (flag) != 0 [String tab]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 62, "VarInt type, switch type { 0: [double newSize], 1: [double oldSize, double newSize2, VarLong lerpTime], 2: [double newCenterX, double newCenterZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double newCenterX2, double newCenterZ2, double oldSize2, double newSize3, VarLong lerpTime2, VarInt newAbsoluteMaxSize, VarInt warningBlocks2, VarInt warningTime2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 63, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 64, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 65, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 66, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 67, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 68, "byte slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 69, "VarInt id").needsReview("NOTE(helper SynchedEntityData.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 70, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 71, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 72, "VarInt entity").needsReview("NOTE(do-while(((var3 & -128) != 0)) -> [Byte, ItemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 73, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 74, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 75, "String objectiveName, byte method, if ((method == 0) || (method == 2)) [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 76, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 77, "String name, byte method, if ((method == 0) || (method == 2)) [String displayName, byte options, String nametagVisibility, String collisionRule, VarInt color, String playerPrefix, String playerSuffix], if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 78, "String owner, VarInt method, String").needsReview("NOTE(if((this.method != Method.b)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 79, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 80, "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeInTime, int stayTime, int fadeOutTime]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 81, "VarInt, VarInt source, VarInt id, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 82, "VarInt, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 83, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 84, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 85, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 86, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 87, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 88, "byte reset, VarInt, VarInt, VarInt").needsReview("NOTE(for(var3 < var2) -> [String] NOTE(helper Builder.b() consumes stream data)); NOTE(for(var8 < var2) -> [String]); NOTE(for(var9 < var2) -> [String] NOTE(helper AdvancementProgress.b() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 89, "VarInt entityId, int count, count * [String string, double d, VarInt varInt, varInt * [long var11Most, long var11Least, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 90, "VarInt entityId, byte effectId, byte effectAmplifier, VarInt effectDurationTicks, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 91, "VarInt").needsReview("NOTE(for(var3 < var2) -> [String, String])");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 92, "VarInt").needsReview("NOTE(for(var3 < var2) -> [String] NOTE(helper NetworkPayload.b() consumes stream data))");
	}
}
