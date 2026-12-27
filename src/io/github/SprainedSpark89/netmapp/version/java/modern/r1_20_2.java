package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.20.2 (protocol 764).
 * Diff table: extends {@code r1_20} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_20_2 extends r1_20 {

	public r1_20_2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.20.2";
		this.protocolNumber = 764;

		// HANDSHAKE / SERVERBOUND
		reg("HANDSHAKE", "SERVERBOUND", PacketType.handshake, 0, "VarInt, String, short, VarInt");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 3, "VarInt id, byte action");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 4, "TODO stats").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 5, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 6, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 7, "long pos, VarInt type, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 8, "long pos, byte b0, byte b1, VarInt block");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 9, "long pos, VarInt blockState");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 10, "long idMost, long idLeast, VarInt $$1").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 11, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchFinished, 12, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchStart, 13, "");
		reg("PLAY", "CLIENTBOUND", PacketType.chunksBiomes, 14, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 15, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "VarInt id, VarInt $$1, VarInt $$2, TODO $$4").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "TODO entries, VarInt rootIndex").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 18, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 19, "byte containerId, VarInt stateId, TODO items, ItemStack carriedItem").needsReview("NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 20, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 21, "byte containerId, VarInt stateId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 22, "VarInt item, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 23, "VarInt, TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 25, "VarInt, VarInt, TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 26, "").needsReview("NOTE(helper read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 27, "TODO reason").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 28, "TODO").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 29, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 30, "double x, double y, double z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 31, "TODO").needsReview("NOTE(unmapped stream call readChunkPos()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 32, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 33, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 34, "VarInt, float");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 35, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 36, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 37, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 38, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 39, "VarInt $$1, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 40, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 41, "int, byte, TODO, VarInt, VarInt, VarInt, byte, byte, byte").needsReview("NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 42, "VarInt mapId, byte scale, byte locked, TODO decorations, byte $$1").needsReview("NOTE(unmapped stream call readNullable()); NOTE(if(($$1 > 0)) -> [Byte $$2, Byte $$3, Byte $$4, byte[] $$5]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 43, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.createFromStream() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 44, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 45, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 46, "VarInt $$1, byte $$2, byte $$3, byte $$4");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 47, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 48, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 49, "VarInt containerId, VarInt type, TODO title").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 50, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 51, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 52, "long time");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 53, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 54, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 55, "long uuidMost, long uuidLeast, VarInt, TODO, TODO").needsReview("NOTE(unmapped stream call readNullable()); NOTE(helper FilterMask.read() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 56, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 57, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 58, "VarInt playerId, TODO message").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 59, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 60, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call readEnumSet()); NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 61, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 62, "double x, double y, double z, float yRot, float xRot, byte, VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 63, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.read() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 64, "TODO entityIds").needsReview("NOTE(unmapped stream call readIntIdList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 65, "VarInt entityId, VarInt effect");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 66, "String url, String hash, byte required, TODO prompt").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 67, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 68, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 69, "long sectionPos, VarInt $$1, $$1 * [VarLong $$3]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 70, "TODO tab").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 71, "TODO motd, TODO iconBytes, byte enforcesSecureChat").needsReview("NOTE(unmapped stream call readComponent()); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 72, "TODO text").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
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
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 84, "VarInt").needsReview("NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper read() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 85, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 86, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 87, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, ItemStack $$4])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 88, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 89, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 90, "String objectiveName, byte method").needsReview("NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(readComponent) displayName, VarInt renderType] NOTE(unmapped stream call readComponent()))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 91, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 92, "String name, byte method").needsReview("NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(readList) players] NOTE(unmapped stream call readList()))");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 93, "String owner, VarInt method, String $$1").needsReview("NOTE(if((this.method != Method.REMOVE)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 94, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 95, "TODO text").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 96, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 97, "TODO text").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 98, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 99, "VarInt sound, VarInt source, VarInt id, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 100, "VarInt sound, VarInt source, int x, int y, int z, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 101, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 102, "byte $$1, if (($$1 & 1) > 0) [VarInt source], if (($$1 & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 103, "TODO, byte").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 104, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 105, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 106, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 107, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 108, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readList()); NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 109, "VarInt entityId, TODO attributes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 110, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 111, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 112, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chunkBatchReceived, 7, "float");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 8, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 9, "");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 10, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 11, "");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 12, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 13, "byte containerId, VarInt stateId, short slotNum, byte buttonNum, VarInt clickType, TODO, ItemStack carriedItem").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 14, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 15, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 16, "VarInt slot, TODO pages, TODO title").needsReview("NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 17, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 18, "VarInt entityId, VarInt $$1, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 19, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 20, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 21, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 22, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 23, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 24, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 25, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 26, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 27, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 28, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 29, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 30, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 31, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 32, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 33, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 34, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 35, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 36, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 37, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 38, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 39, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 40, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 41, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 42, "TODO primary, TODO secondary").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 43, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 44, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 45, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 46, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 47, "long pos, String name, String target, String pool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 48, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 49, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 50, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 51, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 52, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 53, "VarInt hand, VarInt sequence");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginCustomPayload, 4, "VarInt").needsReview("NOTE(helper readPayload() consumes stream data)");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.hello, 0, "String, long uuidMost, long uuidLeast");
		reg("LOGIN", "SERVERBOUND", PacketType.loginCustomPayload, 2, "VarInt $$1");
		reg("LOGIN", "SERVERBOUND", PacketType.loginAcknowledged, 3, "");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.customPayload, 0, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.disconnect, 1, "TODO reason").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.finishConfiguration, 2, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.keepAlive, 3, "long id");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.pingRequest, 4, "int id");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.registryData, 5, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePack, 6, "String url, String hash, byte required, TODO prompt").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 7, "TODO").needsReview("NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 8, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.clientSettings, 0, "");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.customPayload, 1, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.finishConfiguration, 2, "");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.keepAlive, 3, "long id");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.pong, 4, "int id");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.resourcePack, 5, "VarInt action");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.bundleDelimiter, 6, "");

		// present in the parent, gone in this version
		unreg(PacketType.addPlayer, "PLAY", "CLIENTBOUND");
		unreg(PacketType.updateEnabledFeatures, "PLAY", "CLIENTBOUND");
		unreg(PacketType.bundleDelimiter, "LOGIN", "SERVERBOUND");
	}
}
