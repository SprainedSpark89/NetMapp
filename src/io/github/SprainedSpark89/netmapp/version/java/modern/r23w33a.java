package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 23w33a (protocol 1073741970).
 * Diff table: extends {@code r23w03a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r23w33a extends r23w03a {

	public r23w33a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "23w33a";
		this.protocolNumber = 1073741970;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchFinished, 13, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchStart, 14, "");
		reg("PLAY", "CLIENTBOUND", PacketType.chunksBiomes, 15, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 16, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 17, "VarInt id, VarInt varInt, VarInt varInt2, VarInt varInt3, varInt3 * [String string, byte flag, if (flag) != 0 [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 18, "TODO entries, VarInt rootIndex").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 19, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 20, "byte containerId, VarInt stateId, VarInt varInt, varInt * [ItemStack item], ItemStack carriedItem");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 21, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 22, "byte containerId, VarInt stateId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "VarInt item, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 24, "VarInt varInt, VarInt varInt2, varInt2 * [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 26, "VarInt varInt, VarInt varInt2, VarInt varInt3, VarInt varInt4, byte flag, if (flag) != 0 [double d, double d2, double d3]");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 27, "").needsReview("NOTE(helper Packed.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 28, "String reason");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 29, "String");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 30, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 31, "double x, double y, double z, float power, VarInt varInt, varInt * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 32, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 33, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 34, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 35, "VarInt, float");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 36, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 37, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 38, "int chunkX, int chunkZ, NBT heightmaps, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 39, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 40, "VarInt, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 41, "VarInt x, VarInt z, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 42, "int i, byte b, VarInt varInt, varInt * [String string], VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b2, byte b3");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 43, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt varInt, varInt * [VarInt varInt2, byte b, byte b2, byte b3, byte flag2, if (flag2) != 0 [String string]]], byte b4, if (b4 > 0) [byte b5, byte b6, byte b7, byte[] bytes]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 44, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.b() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 45, "VarInt, short, short, short, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 46, "VarInt, short, short, short, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 47, "VarInt, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 48, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 49, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 50, "VarInt containerId, VarInt type, String title");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 51, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 52, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 53, "long time");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 54, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 55, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 56, "long uuidMost, long uuidLeast, VarInt, TODO, TODO").needsReview("NOTE(unmapped stream call readNullable()); NOTE(helper FilterMask.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 57, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 58, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 59, "VarInt playerId, String message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 60, "VarInt varInt, varInt * [long uuidMost, long uuidLeast]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 61, "VarInt actions, TODO entries").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 62, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 63, "double x, double y, double z, float yRot, float xRot, byte, VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 64, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 65, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 66, "VarInt entityId, VarInt effect");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 67, "String url, String hash, byte required, byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 68, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 69, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 70, "long sectionPos, VarInt varInt, varInt * [VarLong varLong]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 71, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 72, "String motd, byte flag, if (flag) != 0 [byte[] bytes], byte enforcesSecureChat");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 73, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 74, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 75, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 76, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 77, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 78, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 79, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 80, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 81, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 82, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 83, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 84, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 85, "VarInt").needsReview("NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 86, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 87, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 88, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte, ItemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 89, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 90, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 91, "String objectiveName, byte method, if ((method != 0) && (method != 2)) [] else [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 92, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 93, "String name, byte method, if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 94, "String owner, VarInt method, String").needsReview("NOTE(if((this.method != Method.b)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 95, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 96, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 97, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 98, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 99, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 100, "VarInt sound, VarInt source, VarInt id, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 101, "VarInt sound, VarInt source, int x, int y, int z, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 102, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 103, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 104, "String, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 105, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 106, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 107, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 108, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 109, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readMap()); NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 110, "VarInt entityId, VarInt varInt, varInt * [String string, double d, VarInt varInt2, varInt2 * [long uuidMost, long uuidLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 111, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags, byte flag, if (flag) != 0 [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 112, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 113, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chunkBatchReceived, 7, "float");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 8, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 9, "String, byte, VarInt, byte, byte, VarInt, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 10, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 11, "");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 12, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 13, "byte containerId, VarInt stateId, short slotNum, byte buttonNum, VarInt clickType, VarInt varInt, varInt * [short s, ItemStack item], ItemStack carriedItem");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 14, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 15, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 16, "VarInt slot, VarInt varInt, varInt * [String string], byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 17, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 18, "VarInt entityId, VarInt, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 19, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 20, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 21, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 22, "double, double, double, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 23, "double, double, double, float, float, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 24, "float, float, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 25, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 26, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 27, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 28, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 29, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 30, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 31, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 32, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 33, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 34, "float xxa, float zza, byte");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 35, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 36, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 37, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 38, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 39, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 40, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 41, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 42, "byte flag, if (flag) != 0 [VarInt varInt], byte flag2, if (flag2) != 0 [VarInt varInt2]");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 43, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 44, "long pos, String command, VarInt mode, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 45, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 46, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 47, "long pos, String name, String target, String pool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 48, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 49, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 50, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 51, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 52, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 53, "VarInt hand, VarInt sequence");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginCustomPayload, 4, "VarInt").needsReview("NOTE(helper readPayload() consumes stream data)");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.hello, 0, "String, long uuidMost, long uuidLeast");
		reg("LOGIN", "SERVERBOUND", PacketType.loginCustomPayload, 2, "VarInt");
		reg("LOGIN", "SERVERBOUND", PacketType.loginAcknowledged, 3, "");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.customPayload, 0, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.disconnect, 1, "String reason");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.finishConfiguration, 2, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.keepAlive, 3, "long id");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.pingRequest, 4, "int id");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.registryData, 5, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePack, 6, "String url, String hash, byte required, byte flag, if (flag) != 0 [String string]");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 7, "VarInt varInt, varInt * [String string]");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 8, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.customPayload, 0, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.finishConfiguration, 1, "");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.keepAlive, 2, "long id");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.pong, 3, "int id");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.resourcePack, 4, "VarInt action");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.bundleDelimiter, 5, "");

		// present in the parent, gone in this version
		unreg(PacketType.updateEnabledFeatures, "PLAY", "CLIENTBOUND");
		unreg(PacketType.bundleDelimiter, "LOGIN", "SERVERBOUND");
	}
}
