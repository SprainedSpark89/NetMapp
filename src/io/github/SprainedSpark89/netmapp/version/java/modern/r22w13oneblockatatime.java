package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 22w13oneblockatatime (protocol 1073741901).
 * Diff table: extends {@code r22w13a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r22w13oneblockatatime extends r22w13a {

	public r22w13oneblockatatime(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "22w13oneblockatatime";
		this.protocolNumber = 1073741901;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 0, "VarInt id, long uuidMost, long uuidLeast, VarInt, double x, double y, double z, byte xRot, byte yRot, int data, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.addVibrationSignal, 5, "").needsReview("NOTE(helper VibrationPath.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 6, "VarInt id, byte action");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt varInt, varInt * [VarInt varInt2, VarInt varInt3, VarInt varInt4]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC36919255, 8, "long, VarInt, VarInt, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 9, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 10, "long pos, VarInt, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 11, "long pos, byte b0, byte b1, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 12, "long pos, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 13, "long idMost, long idLeast, VarInt").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 14, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 15, "String message, byte, long senderMost, long senderLeast");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 16, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 17, "VarInt id, VarInt varInt, VarInt varInt2, VarInt varInt3, varInt3 * [String string, byte flag, if (flag) != 0 [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 18, "TODO, VarInt").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 19, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 20, "byte containerId, VarInt stateId, VarInt varInt, varInt * [ItemStack item], ItemStack carriedItem");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 21, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 22, "byte containerId, VarInt stateId, short slot, ItemStack itemStack");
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
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 34, "int chunkX, int chunkZ, NBT heightmaps, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 35, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 36, "int, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 37, "VarInt x, VarInt z, byte trustEdges, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int i, byte b, byte b2, byte b3, VarInt varInt, varInt * [String string], NBT nbt, NBT nbt2, String string2, long l, VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b4, byte b5, byte b6, byte b7");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 39, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt varInt, varInt * [VarInt varInt2]], byte b, if (b > 0) [byte b2, byte b3, byte b4, byte[] bytes]");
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
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 51, "VarInt duration, int killerId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 52, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 53, "VarInt playerId, int killerId, String message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 54, "VarInt action, VarInt varInt, varInt * [byte b]");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 55, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 56, "double x, double y, double z, float yRot, float xRot, byte, VarInt id, byte dismountVehicle");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 57, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 58, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 59, "VarInt entityId, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 60, "String url, String hash, byte required, byte flag, if (flag) != 0 [String prompt]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 61, "NBT dimensionType, String, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData");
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
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 80, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte, ItemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 81, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 82, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 83, "String objectiveName, byte method, if ((method != 0) && (method != 2)) [] else [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 84, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 85, "String name, byte method, if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 86, "String owner, VarInt method, String").needsReview("NOTE(if((this.method != Method.b)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 87, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 88, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 89, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 90, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 91, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 92, "VarInt, VarInt source, VarInt id, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 93, "VarInt, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 94, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 95, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 96, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 97, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 98, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 99, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readMap()); NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 100, "VarInt entityId, VarInt varInt, varInt * [String string, double d, VarInt varInt2, varInt2 * [long uuidMost, long uuidLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 101, "VarInt entityId, VarInt effectId, byte effectAmplifier, VarInt effectDurationTicks, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 102, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 103, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 26, "VarInt action, long pos, byte");
		reg("PLAY", "SERVERBOUND", PacketType.unknownServerboundThrowPacket, 45, "double, double, double");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 46, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 47, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 48, "VarInt hand");

		// present in the parent, gone in this version
		unreg(PacketType.blockChangedAck, "PLAY", "CLIENTBOUND");
	}
}
