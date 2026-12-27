package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.19.1 (protocol 760).
 * Diff table: extends {@code r1_19} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_19_1 extends r1_19 {

	public r1_19_1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.19.1";
		this.protocolNumber = 760;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 21, "VarInt, TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 22, "String identifier, Bytes bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 23, "String name, VarInt source, int x, int y, int z, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 24, "");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 25, "TODO reason").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 26, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 27, "float x, float y, float z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 28, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 29, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 30, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 31, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 32, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 34, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 35, "VarInt $$1, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 36, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 37, "int, byte, byte, byte, TODO, String, String, long, VarInt, VarInt, VarInt, byte, byte, byte, byte, TODO").needsReview("NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 38, "VarInt mapId, byte scale, byte locked, TODO decorations, byte $$1").needsReview("NOTE(unmapped stream call readNullable()); NOTE(if(($$1 > 0)) -> [Byte $$2, Byte $$3, Byte $$4, byte[] $$5]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 39, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.createFromStream() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 40, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 41, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 42, "VarInt $$1, byte $$2, byte $$3, byte $$4");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 43, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 44, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 45, "VarInt containerId, VarInt type, TODO title").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 46, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 47, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 48, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 49, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownClientboundPlayerChatHeaderPacket, 50, "byte[]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 51, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 52, "VarInt duration, int killerId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 53, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 54, "VarInt playerId, int killerId, TODO message").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 55, "VarInt action, TODO entries").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 56, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 57, "double x, double y, double z, float yRot, float xRot, byte, VarInt id, byte dismountVehicle");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 58, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.read() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 59, "TODO entityIds").needsReview("NOTE(unmapped stream call readIntIdList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 60, "VarInt entityId, VarInt effect");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 61, "String url, String hash, byte required, TODO prompt").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 62, "String dimensionType, String dimension, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData, TODO lastDeathLocation").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 63, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 64, "long sectionPos, byte suppressLightUpdates, VarInt $$1, $$1 * [VarLong $$3]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 65, "TODO tab").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 66, "TODO motd, TODO iconBase64, byte previewsChat, byte enforcesSecureChat").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 67, "TODO text").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 68, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 69, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 70, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 71, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 72, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 73, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 74, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 75, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 76, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 77, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownClientboundSetDisplayChatPreviewPacket, 78, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 79, "byte slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 80, "VarInt id").needsReview("NOTE(helper SynchedEntityData.unpack() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 81, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 82, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 83, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, ItemStack $$4])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 84, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 85, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 86, "String objectiveName, byte method").needsReview("NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(readComponent) displayName, VarInt renderType] NOTE(unmapped stream call readComponent()))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 87, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 88, "String name, byte method").needsReview("NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(readList) players] NOTE(unmapped stream call readList()))");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 89, "String owner, VarInt method, String $$1").needsReview("NOTE(if((this.method != Method.REMOVE)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 90, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 91, "TODO text").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 92, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 93, "TODO text").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 94, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 95, "VarInt sound, VarInt source, VarInt id, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 96, "VarInt sound, VarInt source, int x, int y, int z, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 97, "byte $$1, if (($$1 & 1) > 0) [VarInt source], if (($$1 & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 98, "TODO, byte").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 99, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 100, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 101, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 102, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 103, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readMap()); NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 104, "VarInt entityId, TODO attributes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 105, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 106, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 107, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatAck, 3, "");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 4, "String, TODO, long, byte").needsReview("NOTE(unmapped stream call readInstant()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 5, "String, TODO, long, byte").needsReview("NOTE(unmapped stream call readInstant()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownServerboundChatPreviewPacket, 6, "int, String");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 7, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 8, "String, byte, VarInt, byte, byte, VarInt, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 9, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 10, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 11, "byte containerId, VarInt stateId, short slotNum, byte buttonNum, VarInt clickType, TODO, ItemStack carriedItem").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 12, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 13, "String identifier, Bytes bytes");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 14, "VarInt slot, TODO pages, TODO title").needsReview("NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 15, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 16, "VarInt entityId, VarInt $$1, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 17, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 18, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 19, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 20, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 21, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 22, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 23, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 24, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 25, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 26, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 27, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 28, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 29, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 30, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 31, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 32, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 33, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 34, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 35, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 36, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 37, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 38, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 39, "TODO primary, TODO secondary").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 40, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 41, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 42, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 43, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 44, "long pos, String name, String target, String pool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 45, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 46, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 47, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 48, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 49, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 50, "VarInt hand, VarInt sequence");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.hello, 0, "String, TODO, TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");

		// also covers (same protocol and packet table): 1.19.2
		this.aliases.add("1.19.2");
	}
}
