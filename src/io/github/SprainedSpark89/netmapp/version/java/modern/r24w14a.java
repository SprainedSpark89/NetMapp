package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 24w14a (protocol 1073742008).
 * Diff table: extends {@code r24w14potato} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r24w14a extends r24w14potato {

	public r24w14a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "24w14a";
		this.protocolNumber = 1073742008;

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resetChat, 6, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.registryData, 7, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPop, 8, "TODO").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPush, 9, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.storeCookie, 10, "TODO").needsReview("NOTE(unmapped stream call q()); NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.transfer, 11, "TODO, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 12, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 13, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.selectKnownPacks, 14, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 4, "TODO").needsReview("NOTE(unmapped stream call d()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommandSigned, 5, "TODO, TODO, long").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call t()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 6, "TODO, TODO, long, TODO").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call t()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 7, "").needsReview("NOTE(helper Data.a() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.chunkBatchReceived, 8, "float");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 9, "TODO action").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 10, "");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 11, "TODO id, TODO command").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call d()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 12, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 13, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 14, "byte containerId, TODO stateId, short slotNum, byte buttonNum, TODO clickType").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); NOTE(helper SLOTS_STREAM_CODEC.decode() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 15, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 16, "TODO, TODO, byte").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.cookieResponse, 17, "TODO, TODO").needsReview("NOTE(unmapped stream call q()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 18, "String identifier, Bytes data");
		reg("PLAY", "SERVERBOUND", PacketType.debugSampleSubscription, 19, "TODO").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 20, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 21, "TODO transactionId, TODO entityId").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 22, "TODO entityId, TODO $$1, byte usingSecondaryAction").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 23, "TODO pos, TODO levels, byte keepJigsaws").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 24, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 25, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 26, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 27, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 28, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 29, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 30, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 31, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 32, "TODO slot").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 33, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 34, "byte containerId, TODO recipe, byte shiftDown").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 35, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 36, "TODO action, TODO pos, byte, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 37, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 38, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 39, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 40, "TODO bookType, byte isOpen, byte isFiltering").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 41, "TODO recipe").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 42, "TODO name").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 43, "TODO, TODO").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 44, "TODO action").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(q) tab] NOTE(unmapped stream call q())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 45, "TODO item").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 46, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 47, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 48, "TODO pos, TODO command, TODO mode, byte $$1").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call p()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 49, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 50, "short slotNum").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 51, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState, TODO selectionPriority, TODO placementPriority").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call q()); NOTE(unmapped stream call p()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 52, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte $$3").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call b()); NOTE(unmapped stream call p()); NOTE(unmapped stream call d()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 53, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); NOTE(for($$1 < 4) -> [TODO(d) lines[$$1]] NOTE(unmapped stream call d())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 54, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 55, "TODO uuid").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 56, "TODO hand, TODO blockHit, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call v()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 57, "TODO hand, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call l()); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 3, "TODO id, byte action").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 4, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 5, "TODO").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 6, "TODO id, TODO pos, byte progress").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 7, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 8, "TODO pos, byte b0, byte b1").needsReview("NOTE(unmapped stream call e()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 9, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 10, "TODO id, TODO $$1").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 11, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchFinished, 12, "TODO").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchStart, 13, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.chunksBiomes, 14, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 15, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "TODO entries, TODO rootIndex").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 18, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 19, "byte containerId, TODO stateId").needsReview("NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 20, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 21, "byte containerId, TODO stateId, short slot").needsReview("NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.cookieRequest, 22, "TODO").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 24, "TODO, TODO").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "String identifier, Bytes data");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 26, "TODO, TODO").needsReview("NOTE(unmapped stream call l()); NOTE(helper DAMAGE_TYPE_ID_STREAM_CODEC.decode() consumes stream data); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugSample, 27, "TODO, TODO").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 28, "").needsReview("NOTE(helper Packed.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 29, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 30, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 31, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 32, "double x, double y, double z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ, TODO blockInteraction").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 33, "TODO").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 34, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 35, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 36, "TODO, float").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 37, "double newCenterX, double newCenterZ, double oldSize, double newSize, TODO lerpTime, TODO newAbsoluteMaxSize, TODO warningBlocks, TODO warningTime").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 38, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 39, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 40, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 41, "byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 42, "TODO x, TODO z").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 43, "int, byte, TODO, TODO, TODO, TODO, byte, byte, byte, byte").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 44, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 45, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 46, "TODO $$1, short $$2, short $$3, short $$4, byte $$5").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 47, "TODO $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 48, "TODO $$1, byte $$2, byte $$3, byte $$4").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 49, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 50, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 51, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 52, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 53, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 54, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 55, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 56, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 57, "TODO, TODO, TODO").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call l()); NOTE(unmapped stream call c()); NOTE(helper FriendlyByteBuf.a() consumes stream data); NOTE(helper FilterMask.a() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 58, "TODO duration").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 59, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 60, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 61, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 62, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 63, "TODO fromAnchor, double x, double y, double z, byte atEntity").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.atEntity)) -> [TODO(l) entity, TODO(b) toAnchor] NOTE(unmapped stream call l()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 64, "double x, double y, double z, float yRot, float xRot, byte, TODO id").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 65, "TODO state, TODO recipes").needsReview("NOTE(unmapped stream call b()); NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call a()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(a) toHighlight] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 66, "TODO entityIds").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 67, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 68, "TODO, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 69, "TODO").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 70, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 71, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 72, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 73, "long, TODO $$1").needsReview("NOTE(unmapped stream call l()); NOTE(for($$2 < $$1) -> [TODO(m) $$3] NOTE(unmapped stream call m())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 74, "TODO tab").needsReview("NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 75, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 76, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 77, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 78, "double oldSize, double newSize, TODO lerpTime").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 79, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 80, "TODO warningDelay").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 81, "TODO warningBlocks").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 82, "TODO cameraId").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 83, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 84, "TODO x, TODO z").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 85, "TODO radius").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 86, "TODO pos, float angle").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 87, "TODO slot, TODO objectiveName").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 88, "TODO").needsReview("NOTE(unmapped stream call l()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 89, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 90, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 91, "TODO entity").needsReview("NOTE(unmapped stream call l()); NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2] NOTE(helper decode() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 92, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 93, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 94, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call p()); NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, TODO(b) renderType] NOTE(unmapped stream call b()) NOTE(helper decode() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 95, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 96, "TODO name, byte method").needsReview("NOTE(unmapped stream call p()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 97, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 98, "TODO").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 99, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 100, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 101, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 102, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 103, "TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 104, "TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 105, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 106, "byte $$1").needsReview("NOTE(if((($$1 & 1) > 0)) -> [TODO(b) source] NOTE(unmapped stream call b())); NOTE(if((($$1 & 2) > 0)) -> [TODO(q) name] NOTE(unmapped stream call q()))");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 107, "TODO").needsReview("NOTE(unmapped stream call q()); NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 108, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 109, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 110, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 111, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 112, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 113, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 114, "TODO").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 115, "TODO, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 116, "byte reset, TODO removed, TODO progress").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 117, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 118, "TODO entityId, TODO effectAmplifier, TODO effectDurationTicks, byte flags").needsReview("NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 119, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 120, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 121, "TODO id, double xPower, double yPower, double zPower").needsReview("NOTE(unmapped stream call l()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.unknownClientboundAddSubGridPacket, "PLAY", "CLIENTBOUND");
		unreg(PacketType.unknownClientboundSoundSequencePacket, "PLAY", "CLIENTBOUND");
	}
}
