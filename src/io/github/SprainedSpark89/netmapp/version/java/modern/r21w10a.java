package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 21w10a (protocol 1073741842).
 * Diff table: extends {@code r21w08b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r21w10a extends r21w08b {

	public r21w10a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "21w10a";
		this.protocolNumber = 1073741842;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 19, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 20, "byte containerId, short s, s * [ItemStack item]");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 21, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 22, "byte containerId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "VarInt, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "String identifier, Bytes bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 25, "String name, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 26, "String reason");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 27, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 28, "float x, float y, float z, float power, VarInt varInt, varInt * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 29, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 30, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 31, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 32, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 33, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 34, "int chunkX, int chunkZ, long[] sections, NBT heightmaps, int[] biomes, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [NBT blockEntity]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 35, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 36, "int, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 37, "VarInt x, VarInt z, byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int playerId, byte hardcore, byte gameType, byte previousGameType, VarInt varInt, varInt * [String string], NBT registryHolder, NBT nbt, String string2, long seed, VarInt maxPlayers, VarInt chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 39, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt varInt, varInt * [VarInt varInt2]], byte b, if (b > 0) [byte b2, byte b3, byte b4, byte[] bytes]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 40, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.b() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 41, "");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 42, "");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 43, "");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 44, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 45, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 46, "VarInt containerId, VarInt type, String title");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 47, "long pos");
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
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 58, "VarInt entityId, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 59, "String url, String hash, byte required");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 60, "String, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData");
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
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 79, "VarInt entity").needsReview("NOTE(do-while(((var3 & -128) != 0)) -> [Byte, ItemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 80, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 81, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 82, "String objectiveName, byte method, if ((method != 0) && (method != 2)) [] else [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 83, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 84, "String name, byte method").needsReview("NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(readList) players] NOTE(unmapped stream call readList()))");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 85, "String owner, VarInt method, String").needsReview("NOTE(if((this.method != Method.b)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 86, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 87, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 88, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 89, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 90, "VarInt, VarInt source, VarInt id, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 91, "VarInt, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 92, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 93, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 94, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 95, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 96, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 97, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readMap()); NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 98, "VarInt entityId, TODO attributes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 99, "VarInt entityId, byte effectId, byte effectAmplifier, VarInt effectDurationTicks, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 100, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 101, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 7, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 8, "byte containerId, short slotNum, byte buttonNum, VarInt clickType, VarInt varInt, varInt * [short s, ItemStack item], ItemStack carriedItem");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 9, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 10, "String identifier, Bytes bytes");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 11, "ItemStack book, byte signing, VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 12, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 13, "VarInt entityId, VarInt, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 14, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 15, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 16, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 17, "");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 18, "");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 19, "");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 20, "");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 21, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 22, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 23, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 24, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 25, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 26, "VarInt action, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 27, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 28, "float xxa, float zza, byte");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 29, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 30, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 31, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 32, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 33, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 34, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 35, "VarInt primary, VarInt secondary");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 36, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 37, "long pos, String command, VarInt mode, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 38, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 39, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 40, "long pos, String name, String target, String pool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 41, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 42, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 43, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 44, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 45, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 46, "VarInt hand");

		// present in the parent, gone in this version
		unreg(PacketType.inventoryMenuConfirm, "PLAY", "CLIENTBOUND");
		unreg(PacketType.inventoryMenuConfirm, "PLAY", "SERVERBOUND");
	}
}
