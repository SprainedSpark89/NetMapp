package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.20.2-pre2 (protocol 1073741973).
 * Diff table: extends {@code r1_20_2_pre1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_20_2_pre2 extends r1_20_2_pre1 {

	public r1_20_2_pre2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.20.2-pre2";
		this.protocolNumber = 1073741973;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 3, "VarInt id, byte action");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 4, "VarInt varInt, varInt * [VarInt varInt2, VarInt varInt3]");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 5, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 6, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 7, "long pos, VarInt type, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 8, "long pos, byte b0, byte b1, VarInt block");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 9, "long pos, VarInt blockState");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 10, "long idMost, long idLeast, VarInt").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 11, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchFinished, 12, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchStart, 13, "");
		reg("PLAY", "CLIENTBOUND", PacketType.chunksBiomes, 14, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 15, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "VarInt id, VarInt varInt, VarInt varInt2, VarInt varInt3, varInt3 * [String string, byte flag, if (flag) != 0 [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "TODO entries, VarInt rootIndex").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 18, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 19, "byte containerId, VarInt stateId, VarInt varInt, varInt * [ItemStack item], ItemStack carriedItem");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 20, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 21, "byte containerId, VarInt stateId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 22, "VarInt item, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 23, "VarInt varInt, VarInt varInt2, varInt2 * [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 25, "VarInt varInt, VarInt varInt2, VarInt varInt3, VarInt varInt4, byte flag, if (flag) != 0 [double d, double d2, double d3]");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 26, "").needsReview("NOTE(helper Packed.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 27, "String reason");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 28, "String");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 29, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 30, "double x, double y, double z, float power, VarInt varInt, varInt * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 31, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 32, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 33, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 34, "VarInt, float");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 35, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 36, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 37, "int chunkX, int chunkZ, NBT heightmaps, VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 38, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 39, "VarInt, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 40, "VarInt x, VarInt z, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 41, "int i, byte b, VarInt varInt, varInt * [String string], VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b2, byte b3, byte b4");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 42, "VarInt mapId, byte scale, byte locked, byte flag, if (flag) != 0 [VarInt varInt, varInt * [VarInt varInt2, byte b, byte b2, byte b3, byte flag2, if (flag2) != 0 [String string]]], byte b4, if (b4 > 0) [byte b5, byte b6, byte b7, byte[] bytes]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 43, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.b() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 44, "VarInt, short, short, short, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 45, "VarInt, short, short, short, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 46, "VarInt, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 47, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 48, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 49, "VarInt containerId, VarInt type, String title");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 50, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 51, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 52, "long time");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 53, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 54, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 55, "long uuidMost, long uuidLeast, VarInt, TODO, TODO").needsReview("NOTE(unmapped stream call readNullable()); NOTE(helper FilterMask.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 56, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 57, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 58, "VarInt playerId, String message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 59, "VarInt varInt, varInt * [long uuidMost, long uuidLeast]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 60, "VarInt actions, TODO entries").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 61, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 62, "double x, double y, double z, float yRot, float xRot, byte, VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 63, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 64, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 65, "VarInt entityId, VarInt effect");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 66, "String url, String hash, byte required, byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 67, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 68, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 69, "long sectionPos, VarInt varInt, varInt * [VarLong varLong]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 70, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 71, "String motd, byte flag, if (flag) != 0 [byte[] bytes], byte enforcesSecureChat");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 72, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 73, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 74, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 75, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 76, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 77, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 78, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 79, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 80, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 81, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 82, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 83, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 84, "VarInt").needsReview("NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 85, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 86, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 87, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte, ItemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 88, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 89, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 90, "String objectiveName, byte method, if ((method != 0) && (method != 2)) [] else [String displayName, VarInt renderType]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 91, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 92, "String name, byte method, if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 93, "String owner, VarInt method, String").needsReview("NOTE(if((this.method != Method.b)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 94, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 95, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 96, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 97, "String text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 98, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 99, "VarInt sound, VarInt source, VarInt id, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 100, "VarInt sound, VarInt source, int x, int y, int z, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 101, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 102, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 103, "String, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 104, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 105, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 106, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 107, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 108, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readList()); NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 109, "VarInt entityId, VarInt varInt, varInt * [String string, double d, VarInt varInt2, varInt2 * [long uuidMost, long uuidLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 110, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags, byte flag, if (flag) != 0 [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 111, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 112, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.addPlayer, "PLAY", "CLIENTBOUND");
	}
}
