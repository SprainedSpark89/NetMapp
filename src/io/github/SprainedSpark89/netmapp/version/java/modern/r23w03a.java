package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 23w03a (protocol 1073741939).
 * Diff table: extends {@code r1_19_3_rc3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r23w03a extends r1_19_3_rc3 {

	public r23w03a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "23w03a";
		this.protocolNumber = 1073741939;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.bundleDelimiter, 0, "");
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 1, "VarInt id, long uuidMost, long uuidLeast, VarInt type, double x, double y, double z, byte xRot, byte yRot, byte yHeadRot, VarInt data, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.addExperienceOrb, 2, "VarInt id, double x, double y, double z, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 3, "VarInt entityId, long playerIdMost, long playerIdLeast, double x, double y, double z, byte yRot, byte xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 4, "VarInt id, byte action");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 5, "VarInt varInt, varInt * [VarInt varInt2, VarInt varInt3]");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 6, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 7, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 8, "long pos, VarInt type, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 9, "long pos, byte b0, byte b1, VarInt block");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 10, "long pos, VarInt blockState");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 11, "long idMost, long idLeast, VarInt").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 12, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 13, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 14, "VarInt id, VarInt varInt, VarInt varInt2, VarInt varInt3, varInt3 * [String string, byte flag, if (flag) != 0 [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 15, "TODO entries, VarInt rootIndex").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 16, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 17, "byte containerId, VarInt stateId, VarInt varInt, varInt * [ItemStack item], ItemStack carriedItem");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 18, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 19, "byte containerId, VarInt stateId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 20, "VarInt item, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 21, "VarInt varInt, VarInt varInt2, varInt2 * [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 22, "String identifier, Bytes bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 23, "").needsReview("NOTE(helper Packed.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 24, "String reason");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 25, "String");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 26, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 27, "double x, double y, double z, float power, VarInt varInt, varInt * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 28, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 29, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 30, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 31, "VarInt, float");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 32, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 33, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 34, "int chunkX, int chunkZ, NBT heightmaps, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 35, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 36, "VarInt, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 37, "VarInt x, VarInt z, byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int i, byte b, byte b2, byte b3, VarInt varInt, varInt * [String string], NBT nbt, String string2, String string3, long l, VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b4, byte b5, byte b6, byte b7, byte flag, if (flag) != 0 [String string4, long l2]");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 39, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt varInt, varInt * [VarInt varInt2, byte b, byte b2, byte b3, byte flag2, if (flag2) != 0 [String string]]], byte b4, if (b4 > 0) [byte b5, byte b6, byte b7, byte[] bytes]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 40, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.b() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 41, "VarInt, short, short, short, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 42, "VarInt, short, short, short, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 43, "VarInt, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 44, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 45, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 46, "VarInt containerId, VarInt type, String title");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 47, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 48, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 49, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 50, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 51, "long uuidMost, long uuidLeast, VarInt, TODO, TODO").needsReview("NOTE(unmapped stream call readNullable()); NOTE(helper FilterMask.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 52, "VarInt duration, int killerId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 53, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 54, "VarInt playerId, int killerId, String message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 55, "VarInt varInt, varInt * [long uuidMost, long uuidLeast]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 56, "VarInt actions, TODO entries").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 57, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 58, "double x, double y, double z, float yRot, float xRot, byte, VarInt id, byte dismountVehicle");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 59, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 60, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 61, "VarInt entityId, VarInt effect");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 62, "String url, String hash, byte required, byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 63, "String dimensionType, String dimension, long seed, byte playerGameType, byte previousPlayerGameType, byte isDebug, byte isFlat, byte dataToKeep, byte flag, if (flag) != 0 [String string, long l]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 64, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 65, "long sectionPos, byte suppressLightUpdates, VarInt varInt, varInt * [VarLong varLong]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 66, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 67, "byte flag, if (flag) != 0 [String string], byte flag2, if (flag2) != 0 [String string2], byte enforcesSecureChat");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 68, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 69, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 70, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 71, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 72, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 73, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 74, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 75, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 76, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 77, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 78, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 79, "byte slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 80, "VarInt").needsReview("NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data))");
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
		reg("PLAY", "CLIENTBOUND", PacketType.updateEnabledFeatures, 105, "VarInt varInt, varInt * [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 106, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags, byte flag, if (flag) != 0 [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 107, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 108, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 6, "").needsReview("NOTE(helper Data.a() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 7, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 8, "String, byte, VarInt, byte, byte, VarInt, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 9, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 10, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 11, "byte containerId, VarInt stateId, short slotNum, byte buttonNum, VarInt clickType, VarInt varInt, varInt * [short s, ItemStack item], ItemStack carriedItem");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 12, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 13, "String identifier, Bytes bytes");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 14, "VarInt slot, VarInt varInt, varInt * [String string], byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 15, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 16, "VarInt entityId, VarInt, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 17, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 18, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 19, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 20, "double, double, double, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 21, "double, double, double, float, float, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 22, "float, float, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 23, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 24, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 25, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 26, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 27, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 28, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 29, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 30, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 31, "float xxa, float zza, byte");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 32, "int id");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.bundleDelimiter, 3, "");
	}
}
