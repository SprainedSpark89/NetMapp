package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.19 (protocol 759).
 * Diff table: extends {@code r1_18_2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_19 extends r1_18_2 {

	public r1_19(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.19";
		this.protocolNumber = 759;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 0, "VarInt id, long uuidMost, long uuidLeast, VarInt type, double x, double y, double z, byte xRot, byte yRot, byte yHeadRot, VarInt data, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 2, "VarInt entityId, long playerIdMost, long playerIdLeast, double x, double y, double z, byte yRot, byte xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 3, "VarInt id, byte action");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 4, "TODO stats").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 5, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 6, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 7, "long pos, VarInt type, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 8, "long pos, byte b0, byte b1, VarInt block");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 9, "long pos, VarInt blockState");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 10, "long idMost, long idLeast, VarInt $$1").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 11, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownClientboundChatPreviewPacket, 12, "int, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 13, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 14, "VarInt id, VarInt $$1, VarInt $$2, TODO $$4").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 15, "TODO entries, VarInt rootIndex").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 16, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 17, "byte containerId, VarInt stateId, TODO items, ItemStack carriedItem").needsReview("NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 18, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 19, "byte containerId, VarInt stateId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 20, "VarInt item, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 21, "String identifier, Bytes bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 22, "String name, VarInt source, int x, int y, int z, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 23, "TODO reason").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 24, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 25, "float x, float y, float z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 26, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 27, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 28, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 29, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 30, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 31, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 32, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 33, "VarInt $$1, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 34, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 35, "int, byte, byte, byte, TODO, String, String, long, VarInt, VarInt, VarInt, byte, byte, byte, byte, TODO").needsReview("NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 36, "VarInt mapId, byte scale, byte locked, TODO decorations, byte $$1").needsReview("NOTE(unmapped stream call readNullable()); NOTE(if(($$1 > 0)) -> [Byte $$2, Byte $$3, Byte $$4, byte[] $$5]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 37, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.createFromStream() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 38, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 39, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 40, "VarInt $$1, byte $$2, byte $$3, byte $$4");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 41, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 42, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 43, "VarInt containerId, VarInt type, TODO title").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 44, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 45, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 46, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 47, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 48, "TODO, TODO, VarInt, TODO").needsReview("NOTE(unmapped stream call readComponent()); NOTE(unmapped stream call readOptional()); NOTE(unmapped stream call readInstant()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 49, "VarInt duration, int killerId");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 50, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 51, "VarInt playerId, int killerId, TODO message").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 52, "VarInt action, TODO entries").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 53, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 54, "double x, double y, double z, float yRot, float xRot, byte, VarInt id, byte dismountVehicle");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 55, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.read() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 56, "TODO entityIds").needsReview("NOTE(unmapped stream call readIntIdList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 57, "VarInt entityId, VarInt effect");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 58, "String url, String hash, byte required, TODO prompt").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 59, "String dimensionType, String dimension, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData, TODO lastDeathLocation").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 60, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 61, "long sectionPos, byte suppressLightUpdates, VarInt $$1, $$1 * [VarLong $$3]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 62, "TODO tab").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 63, "TODO motd, TODO iconBase64, byte previewsChat").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 64, "TODO text").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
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
		reg("PLAY", "CLIENTBOUND", PacketType.unknownClientboundSetDisplayChatPreviewPacket, 75, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 92, "VarInt sound, VarInt source, VarInt id, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 93, "VarInt sound, VarInt source, int x, int y, int z, float volume, float pitch, long seed");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 95, "TODO, VarInt").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 96, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 97, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 98, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 99, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 100, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call readMap()); NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 101, "VarInt entityId, TODO attributes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 102, "VarInt entityId, VarInt effect, byte effectAmplifier, VarInt effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 103, "TODO recipes").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 104, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 3, "String, TODO, byte").needsReview("NOTE(unmapped stream call readInstant()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 4, "String message, TODO timeStamp, byte signedPreview").needsReview("NOTE(unmapped stream call readInstant()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownServerboundChatPreviewPacket, 5, "int, String");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 6, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 7, "String, byte, VarInt, byte, byte, VarInt, byte, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 8, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 9, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 10, "byte containerId, VarInt stateId, short slotNum, byte buttonNum, VarInt clickType, TODO, ItemStack carriedItem").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 11, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 12, "String identifier, Bytes bytes");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 13, "VarInt slot, TODO pages, TODO title").needsReview("NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 14, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 15, "VarInt entityId, VarInt $$1, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 16, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 17, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 18, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 19, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 20, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 21, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 22, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 23, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 24, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 25, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 26, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 27, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 28, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 29, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 30, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 31, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 32, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 33, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 34, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 35, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 36, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 37, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 38, "TODO primary, TODO secondary").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 39, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 40, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 41, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 42, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 43, "long pos, String name, String target, String pool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 44, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 45, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 46, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 47, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 48, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 49, "VarInt hand, VarInt sequence");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "TODO gameProfile").needsReview("NOTE(unmapped stream call readGameProfile()); unresolved field in args");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.hello, 0, "String, TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "byte[] keybytes, TODO nonceOrSaltSignature").needsReview("NOTE(unmapped stream call readEither()); unresolved field in args");
		reg("LOGIN", "SERVERBOUND", PacketType.loginCustomPayload, 2, "VarInt transactionId, TODO data").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.addMob, "PLAY", "CLIENTBOUND");
		unreg(PacketType.addPainting, "PLAY", "CLIENTBOUND");
		unreg(PacketType.addVibrationSignal, "PLAY", "CLIENTBOUND");
		unreg(PacketType.unknownC36919255, "PLAY", "CLIENTBOUND");
		unreg(PacketType.chatMessage, "PLAY", "CLIENTBOUND");
	}
}
