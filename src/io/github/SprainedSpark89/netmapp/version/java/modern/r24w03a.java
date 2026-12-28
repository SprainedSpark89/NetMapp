package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 24w03a (protocol 1073741995).
 * Diff table: extends {@code r23w51b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r24w03a extends r23w51b {

	public r24w03a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "24w03a";
		this.protocolNumber = 1073741995;

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.cookieResponse, 1, "String string, byte flag, if (flag) != 0 [byte[] bytes]");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.customPayload, 2, "String identifier, Bytes data");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.finishConfiguration, 3, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.keepAlive, 4, "long id");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.pong, 5, "int id");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.resourcePack, 6, "long uuidMost, long uuidLeast, VarInt");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.cookieRequest, 0, "String");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.customPayload, 1, "String identifier, Bytes data");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.disconnect, 2, "NBT reason");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.finishConfiguration, 3, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.keepAlive, 4, "long id");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.pingRequest, 5, "int id");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.registryData, 6, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPop, 7, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPush, 8, "long uuidMost, long uuidLeast, String string, String string2, byte b, byte flag, if (flag) != 0 [NBT nbt]");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.storeCookie, 9, "String, byte[]");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.transfer, 10, "String, VarInt");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 11, "VarInt varInt, varInt * [String string]");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 12, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 11, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 13, "byte containerId, TODO stateId, short slotNum, byte buttonNum, TODO clickType").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); NOTE(helper SLOTS_STREAM_CODEC.decode() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.cookieResponse, 16, "String string, byte flag, if (flag) != 0 [byte[] bytes]");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 17, "String identifier, Bytes data");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 18, "VarInt slot, VarInt varInt, varInt * [String string], byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 19, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 20, "VarInt entityId, VarInt, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 21, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 22, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 23, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 24, "double, double, double, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 25, "double, double, double, float, float, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 26, "float, float, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 27, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 28, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 29, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 30, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 31, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 32, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 33, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 34, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 35, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 36, "float xxa, float zza, byte");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 37, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 38, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 39, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 40, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 41, "long uuidMost, long uuidLeast, VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 42, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 43, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 44, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 45, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 46, "long pos, String command, VarInt mode, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 47, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 48, "short slotNum").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 49, "long pos, String name, String target, String pool, String finalState, VarInt selectionPriority, VarInt placementPriority");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 50, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 51, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 52, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 53, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 54, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 55, "VarInt hand, VarInt sequence");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 1, "TODO id, TODO uuid, double x, double y, double z, byte xRot, byte yRot, byte yHeadRot, TODO data, short xa, short ya, short za").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call p()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 4, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 7, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 8, "TODO pos, byte b0, byte b1").needsReview("NOTE(unmapped stream call e()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 9, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchStart, 13, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 19, "byte containerId, TODO stateId").needsReview("NOTE(unmapped stream call n()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 21, "byte containerId, TODO stateId, short slot").needsReview("NOTE(unmapped stream call n()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.cookieRequest, 22, "String");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 24, "VarInt varInt, VarInt varInt2, varInt2 * [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "String identifier, Bytes data");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 26, "VarInt varInt, VarInt varInt2, VarInt varInt3, VarInt varInt4, byte flag, if (flag) != 0 [double d, double d2, double d3]");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 27, "").needsReview("NOTE(helper Packed.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 28, "NBT reason");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 29, "NBT");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 30, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 31, "double x, double y, double z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ, TODO blockInteraction").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 32, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 33, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 34, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 35, "VarInt, float");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 36, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 37, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 38, "int chunkX, int chunkZ, NBT heightmaps, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 39, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 40, "byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 41, "VarInt x, VarInt z, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 42, "int i, byte b, VarInt varInt, varInt * [String string], VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b2, byte b3, byte b4, byte b5");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 43, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt varInt, varInt * [VarInt varInt2, byte b, byte b2, byte b3, byte flag2, if (flag2) != 0 [NBT nbt]]], byte b4, if (b4 > 0) [byte b5, byte b6, byte b7, byte[] bytes]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 44, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call n()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 45, "VarInt, short, short, short, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 46, "VarInt, short, short, short, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 47, "VarInt, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 48, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 49, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 50, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 51, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 52, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 53, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 54, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 55, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 56, "long uuidMost, long uuidLeast, VarInt, TODO, TODO").needsReview("NOTE(unmapped stream call readNullable()); NOTE(helper FilterMask.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 57, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 58, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 59, "VarInt playerId, NBT message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 60, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 61, "VarInt actions, TODO entries").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 62, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 63, "double x, double y, double z, float yRot, float xRot, byte, VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 64, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 65, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 66, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 67, "String string, byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 68, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 69, "long uuidMost, long uuidLeast, String string, String string2, byte b, byte flag, if (flag) != 0 [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 70, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 71, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 72, "long sectionPos, VarInt varInt, varInt * [VarLong varLong]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 73, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 74, "NBT motd, byte flag, if (flag) != 0 [byte[] bytes]");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 75, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 76, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 77, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 78, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 79, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 80, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 81, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 82, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 83, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 84, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 85, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 86, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 87, "TODO").needsReview("NOTE(unmapped stream call n()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 88, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 89, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 90, "TODO entity").needsReview("NOTE(unmapped stream call n()); NOTE(do-while((($$2 & -128) != 0)) -> [Byte] NOTE(helper decode() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 91, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 92, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 93, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call r()); NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(m) displayName, TODO(b) renderType] NOTE(unmapped stream call m()) NOTE(unmapped stream call b()) NOTE(helper decode() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 94, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 95, "String name, byte method, if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 96, "TODO, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call r()); NOTE(unmapped stream call n()); NOTE(unmapped stream call c()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 97, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 98, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 99, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 100, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 101, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 102, "TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 103, "TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 104, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 105, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 106, "String, byte[]");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 107, "NBT, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 108, "NBT header, NBT footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 109, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 110, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 111, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 112, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 113, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 114, "String, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 115, "byte reset, TODO removed, TODO progress").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 116, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 117, "TODO entityId, byte effectAmplifier, TODO effectDurationTicks, byte flags").needsReview("NOTE(unmapped stream call n()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 118, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 119, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.loginAcknowledged, 3, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("LOGIN", "SERVERBOUND", PacketType.cookieResponse, 4, "String string, byte flag, if (flag) != 0 [byte[] bytes]");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "String serverId, byte[] publicKey, byte[] challenge, byte shouldAuthenticate");
		reg("LOGIN", "CLIENTBOUND", PacketType.cookieRequest, 5, "String");

		// STATUS / SERVERBOUND
		reg("STATUS", "SERVERBOUND", PacketType.serverStatus, 0, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// STATUS / CLIENTBOUND
		reg("STATUS", "CLIENTBOUND", PacketType.ping, 1, "long");

		// present in the parent, gone in this version
		unreg(PacketType.bundleDelimiter, "CONFIGURATION", "SERVERBOUND");
	}
}
