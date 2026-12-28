package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 22w12a (protocol 1073741899).
 * Diff table: extends {@code r22w11a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r22w12a extends r22w11a {

	public r22w12a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "22w12a";
		this.protocolNumber = 1073741899;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 5, "VarInt id, byte action");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 6, "VarInt varInt, varInt * [VarInt varInt2, VarInt varInt3]");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 7, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 8, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 9, "long pos, VarInt type, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 10, "long pos, byte b0, byte b1, VarInt block");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 11, "long pos, VarInt blockState");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 12, "long idMost, long idLeast, VarInt").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 13, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 14, "String message, byte, long senderMost, long senderLeast");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 15, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "VarInt id, VarInt varInt, VarInt varInt2, VarInt varInt3, varInt3 * [String string, byte flag, if (flag) != 0 [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "TODO entries, VarInt rootIndex").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 18, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 19, "byte containerId, VarInt stateId, VarInt varInt, varInt * [ItemStack item], ItemStack carriedItem");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 20, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 21, "byte containerId, VarInt stateId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 22, "VarInt item, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 23, "String identifier, Bytes bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 24, "String name, VarInt source, int x, int y, int z, float volume, float pitch");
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
		reg("PLAY", "CLIENTBOUND", PacketType.login, 37, "int i, byte b, byte b2, byte b3, VarInt varInt, varInt * [String string], NBT nbt, NBT nbt2, String string2, long l, VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b4, byte b5, byte b6, byte b7");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 38, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt varInt, varInt * [VarInt varInt2]], byte b, if (b > 0) [byte b2, byte b3, byte b4, byte[] bytes]");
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
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 50, "VarInt duration, int killerId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 51, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 52, "VarInt playerId, int killerId, String message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 53, "VarInt action, VarInt varInt, varInt * [byte b]");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 54, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 55, "double x, double y, double z, float yRot, float xRot, byte, VarInt id, byte dismountVehicle");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 56, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 57, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 58, "VarInt entityId, VarInt effect");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 59, "String url, String hash, byte required, byte flag, if (flag) != 0 [String prompt]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 60, "NBT dimensionType, String, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 61, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 62, "long sectionPos, byte suppressLightUpdates, VarInt varInt, varInt * [VarLong varLong]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 63, "byte flag, if (flag) != 0 [String tab]");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 64, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 65, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 66, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 67, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 68, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 69, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 70, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 71, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 72, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 73, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 74, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 75, "byte slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 76, "VarInt id").needsReview("NOTE(helper SynchedEntityData.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 77, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 78, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 79, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte, ItemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 80, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 81, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 82, "String objectiveName, byte method, if ((method != 0) && (method != 2)) [] else [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 83, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 84, "String name, byte method, if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 85, "String owner, VarInt method, String").needsReview("NOTE(if((this.method != Method.b)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 86, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 87, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 88, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 89, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 90, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 91, "VarInt sound, VarInt source, VarInt id, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 92, "VarInt sound, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 93, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 94, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 95, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 96, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 97, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 98, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readMap()); NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 99, "VarInt entityId, VarInt varInt, varInt * [String string, double d, VarInt varInt2, varInt2 * [long uuidMost, long uuidLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 100, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags, byte b, if (b) != 0 [NBT factorData]");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 101, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 102, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.addVibrationSignal, "PLAY", "CLIENTBOUND");
	}
}
