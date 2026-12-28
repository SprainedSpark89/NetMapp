package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.19.3 (protocol 761).
 * Diff table: extends {@code r1_19_1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_19_3 extends r1_19_1 {

	public r1_19_3(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.19.3";
		this.protocolNumber = 761;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 12, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 13, "VarInt id, VarInt varInt, VarInt varInt2, VarInt varInt3, varInt3 * [String string, byte flag, if (flag) != 0 [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 14, "TODO entries, VarInt rootIndex").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 15, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 16, "byte containerId, VarInt stateId, VarInt varInt, varInt * [ItemStack item], ItemStack carriedItem");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 17, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 18, "byte containerId, VarInt stateId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 19, "VarInt item, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 20, "VarInt varInt, VarInt varInt2, varInt2 * [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 21, "String identifier, Bytes bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 22, "").needsReview("NOTE(helper Packed.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 23, "String reason");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 24, "String");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 25, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 26, "double x, double y, double z, float power, VarInt varInt, varInt * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 27, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 28, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 29, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 30, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 31, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int chunkX, int chunkZ, NBT heightmaps, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 33, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 34, "VarInt, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 35, "VarInt x, VarInt z, byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 36, "int i, byte b, byte b2, byte b3, VarInt varInt, varInt * [String string], NBT nbt, String string2, String string3, long l, VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b4, byte b5, byte b6, byte b7, byte flag, if (flag) != 0 [String string4, long l2]");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 37, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt varInt, varInt * [VarInt varInt2, byte b, byte b2, byte b3, byte flag2, if (flag2) != 0 [String string]]], byte b4, if (b4 > 0) [byte b5, byte b6, byte b7, byte[] bytes]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 38, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.b() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 39, "VarInt, short, short, short, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 40, "VarInt, short, short, short, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 41, "VarInt, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 42, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 43, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 44, "VarInt containerId, VarInt type, String title");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 45, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 46, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 47, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 48, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 49, "long uuidMost, long uuidLeast, VarInt, TODO, TODO").needsReview("NOTE(unmapped stream call readNullable()); NOTE(helper FilterMask.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 50, "VarInt duration, int killerId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 51, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 52, "VarInt playerId, int killerId, String message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 53, "VarInt varInt, varInt * [long uuidMost, long uuidLeast]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 54, "VarInt actions, TODO entries").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 55, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 56, "double x, double y, double z, float yRot, float xRot, byte, VarInt id, byte dismountVehicle");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 57, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 58, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 59, "VarInt entityId, VarInt effect");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 60, "String url, String hash, byte required, byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 61, "String dimensionType, String dimension, long seed, byte playerGameType, byte previousPlayerGameType, byte isDebug, byte isFlat, byte dataToKeep, byte flag, if (flag) != 0 [String string, long l]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 62, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 63, "long sectionPos, byte suppressLightUpdates, VarInt varInt, varInt * [VarLong varLong]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 64, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 65, "byte flag, if (flag) != 0 [String string], byte flag2, if (flag2) != 0 [String string2], byte enforcesSecureChat");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 66, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 67, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 68, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 69, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 70, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 71, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 72, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 73, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 74, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 75, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 76, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 77, "byte slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 78, "VarInt").needsReview("NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 79, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 80, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 81, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte, ItemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 82, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 83, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 84, "String objectiveName, byte method, if ((method != 0) && (method != 2)) [] else [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 85, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 86, "String name, byte method, if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 87, "String owner, VarInt method, String").needsReview("NOTE(if((this.method != Method.b)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 88, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 89, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 90, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 91, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 92, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 93, "VarInt sound, VarInt source, VarInt id, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 94, "VarInt sound, VarInt source, int x, int y, int z, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 95, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 96, "String, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 97, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 98, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 99, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 100, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 101, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readMap()); NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 102, "VarInt entityId, VarInt varInt, varInt * [String string, double d, VarInt varInt2, varInt2 * [long uuidMost, long uuidLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.updateEnabledFeatures, 103, "VarInt varInt, varInt * [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 104, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags, byte flag, if (flag) != 0 [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 105, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 106, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatAck, 3, "VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 4, "String, long, long");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 5, "String, long, long, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 6, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 7, "String, byte, VarInt, byte, byte, VarInt, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 8, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 9, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 10, "byte containerId, VarInt stateId, short slotNum, byte buttonNum, VarInt clickType, VarInt varInt, varInt * [short s, ItemStack item], ItemStack carriedItem");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 11, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 12, "String identifier, Bytes bytes");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 13, "VarInt slot, VarInt varInt, varInt * [String string], byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 14, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 15, "VarInt entityId, VarInt, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 16, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 17, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 18, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 19, "double, double, double, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 20, "double, double, double, float, float, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 21, "float, float, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 22, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 23, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 24, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 25, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 26, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 27, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 28, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 29, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 30, "float xxa, float zza, byte");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 31, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 32, "").needsReview("NOTE(helper Data.a() consumes stream data)");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "String serverId, byte[] publicKey, byte[] challenge");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.hello, 0, "String string, byte flag, if (flag) != 0 [long uuidMost, long uuidLeast]");
		reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "byte[] keybytes, byte[] encryptedChallenge");

		// present in the parent, gone in this version
		unreg(PacketType.unknownClientboundChatPreviewPacket, "PLAY", "CLIENTBOUND");
		unreg(PacketType.customSoundEvent, "PLAY", "CLIENTBOUND");
		unreg(PacketType.unknownClientboundPlayerChatHeaderPacket, "PLAY", "CLIENTBOUND");
		unreg(PacketType.playerInfo, "PLAY", "CLIENTBOUND");
		unreg(PacketType.unknownClientboundSetDisplayChatPreviewPacket, "PLAY", "CLIENTBOUND");
		unreg(PacketType.unknownServerboundChatPreviewPacket, "PLAY", "SERVERBOUND");
	}
}
