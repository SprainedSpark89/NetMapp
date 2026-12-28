package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 21w08a (protocol 1073741840).
 * Diff table: extends {@code r21w07a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r21w08a extends r21w07a {

	public r21w08a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "21w08a";
		this.protocolNumber = 1073741840;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt varInt, varInt * [VarInt varInt2, VarInt varInt3, VarInt varInt4]");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 13, "long idMost, long idLeast, VarInt").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 16, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 17, "VarInt id, VarInt varInt, VarInt varInt2, VarInt varInt3, varInt3 * [String string, byte flag, if (flag) != 0 [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 18, "TODO, VarInt").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 19, "byte containerId, short uid, byte accepted");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 20, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 21, "byte containerId, short s, s * [ItemStack item]");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 22, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 23, "byte containerId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 24, "VarInt, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "String identifier, Bytes bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 26, "String name, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 27, "String reason");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 28, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 29, "float x, float y, float z, float power, VarInt varInt, varInt * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 30, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 31, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 32, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 33, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 34, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 35, "int chunkX, int chunkZ, long[] sections, NBT heightmaps, int[] biomes, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [NBT blockEntity]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 36, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 37, "int, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 38, "VarInt x, VarInt z, byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 39, "int playerId, byte hardcore, byte gameType, byte previousGameType, VarInt varInt, varInt * [String string], NBT registryHolder, NBT nbt, String string2, long seed, VarInt maxPlayers, VarInt chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 40, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt varInt, varInt * [VarInt varInt2]], byte b, if (b > 0) [byte b2, byte b3, byte b4, byte[] bytes]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 41, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.b() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 42, "");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 43, "");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 44, "");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 45, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 46, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 47, "VarInt containerId, VarInt type, String title");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 48, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 49, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 50, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 51, "VarInt duration, int killerId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 52, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 53, "VarInt playerId, int killerId, String message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 54, "VarInt action, VarInt varInt, varInt * [byte b]");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 55, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 56, "double x, double y, double z, float yRot, float xRot, byte, VarInt id, byte dismountVehicle");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 57, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 58, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 59, "VarInt entityId, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 60, "String url, String hash, byte required");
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
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 14, "VarInt entityId, VarInt, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 18, "");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 19, "");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 20, "");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 21, "");

		// present in the parent, gone in this version
		unreg(PacketType.entityMove, "PLAY", "CLIENTBOUND");
		unreg(PacketType.playerCombat, "PLAY", "CLIENTBOUND");
		unreg(PacketType.worldBorder, "PLAY", "CLIENTBOUND");
		unreg(PacketType.titles, "PLAY", "CLIENTBOUND");
	}
}
