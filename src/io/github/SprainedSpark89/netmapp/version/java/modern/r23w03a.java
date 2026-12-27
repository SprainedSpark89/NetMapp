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
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 1, "TODO id, TODO uuid, TODO type, double x, double y, double z, byte xRot, byte yRot, byte yHeadRot, TODO data, short xa, short ya, short za").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addExperienceOrb, 2, "TODO id, double x, double y, double z, short value").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 3, "TODO entityId, TODO playerId, double x, double y, double z, byte yRot, byte xRot").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 4, "TODO id, byte action").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 5, "TODO stats").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 6, "TODO").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 7, "TODO id, TODO pos, byte progress").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 8, "TODO pos, TODO type, TODO tag").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call a()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 9, "TODO pos, byte b0, byte b1, TODO block").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 10, "TODO pos, TODO blockState").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 11, "TODO id, TODO $$1").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call b()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 12, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 13, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 14, "TODO id, TODO $$1, TODO $$2, TODO $$4").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 15, "TODO entries, TODO rootIndex").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 16, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 17, "byte containerId, TODO stateId, TODO items, TODO carriedItem").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 18, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 19, "byte containerId, TODO stateId, short slot, TODO itemStack").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 20, "TODO item, TODO duration").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 21, "TODO, TODO").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 22, "TODO identifier").needsReview("NOTE(unmapped stream call r()); NOTE(if(($$1 >= 0 && $$1 <= 1048576)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 23, "").needsReview("NOTE(helper Packed.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 24, "TODO reason").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 25, "TODO").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 26, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 27, "double x, double y, double z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 28, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 29, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 30, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 31, "TODO, float").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 32, "double newCenterX, double newCenterZ, double oldSize, double newSize, TODO lerpTime, TODO newAbsoluteMaxSize, TODO warningBlocks, TODO warningTime").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 33, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 34, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 35, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 36, "TODO $$1, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(unmapped stream call a()); NOTE(helper readParticle() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 37, "TODO x, TODO z").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int, byte, byte, byte, TODO, TODO, TODO, long, TODO, TODO, TODO, byte, byte, byte, byte, TODO").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call k()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 39, "TODO mapId, byte scale, byte locked, TODO decorations, byte $$1").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call c()); NOTE(if(($$1 > 0)) -> [Byte $$2, Byte $$3, Byte $$4, TODO(b) $$5] NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 40, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call k()); NOTE(helper MerchantOffers.b() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 41, "TODO $$1, short $$2, short $$3, short $$4, byte $$5").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 42, "TODO $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 43, "TODO $$1, byte $$2, byte $$3, byte $$4").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 44, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 45, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 46, "TODO containerId, TODO type, TODO title").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 47, "TODO pos").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 48, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 49, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 50, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 51, "TODO, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call k()); NOTE(unmapped stream call c()); NOTE(helper FilterMask.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 52, "TODO duration, int killerId").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 53, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 54, "TODO playerId, int killerId, TODO message").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 55, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 56, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 57, "TODO fromAnchor, double x, double y, double z, byte atEntity").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.atEntity)) -> [TODO(k) entity, TODO(b) toAnchor] NOTE(unmapped stream call k()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 58, "double x, double y, double z, float yRot, float xRot, byte, TODO id, byte dismountVehicle").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 59, "TODO state, TODO recipes").needsReview("NOTE(unmapped stream call b()); NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call a()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(a) toHighlight] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 60, "TODO entityIds").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 61, "TODO entityId, TODO effect").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 62, "TODO url, TODO hash, byte required, TODO prompt").needsReview("NOTE(unmapped stream call q()); NOTE(unmapped stream call e()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 63, "TODO dimensionType, TODO dimension, long seed, byte, byte, byte isDebug, byte isFlat, byte dataToKeep, TODO lastDeathLocation").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 64, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 65, "long, byte suppressLightUpdates, TODO $$1").needsReview("NOTE(unmapped stream call k()); NOTE(for($$2 < $$1) -> [TODO(l) $$3] NOTE(unmapped stream call l())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 66, "TODO tab").needsReview("NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 67, "TODO motd, TODO iconBase64, byte enforcesSecureChat").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 68, "TODO text").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 69, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 70, "double oldSize, double newSize, TODO lerpTime").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 71, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 72, "TODO warningDelay").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 73, "TODO warningBlocks").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 74, "TODO cameraId").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 75, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 76, "TODO x, TODO z").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 77, "TODO radius").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 78, "TODO pos, float angle").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 79, "byte slot, TODO objectiveName").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 80, "TODO").needsReview("NOTE(unmapped stream call k()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 81, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 82, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 83, "TODO entity").needsReview("NOTE(unmapped stream call k()); NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, TODO(p) $$4] NOTE(unmapped stream call p())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 84, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 85, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 86, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call q()); NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(j) displayName, TODO(b) renderType] NOTE(unmapped stream call j()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 87, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 88, "TODO name, byte method").needsReview("NOTE(unmapped stream call q()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 89, "TODO owner, TODO method, TODO $$1").needsReview("NOTE(unmapped stream call q()); NOTE(unmapped stream call b()); NOTE(if((this.method != Method.b)) -> [TODO(k) score] NOTE(unmapped stream call k())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 90, "TODO").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 91, "TODO text").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 92, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 93, "TODO text").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 94, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 95, "TODO sound, TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 96, "TODO sound, TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 97, "byte $$1").needsReview("NOTE(if((($$1 & 1) > 0)) -> [TODO(b) source] NOTE(unmapped stream call b())); NOTE(if((($$1 & 2) > 0)) -> [TODO(r) name] NOTE(unmapped stream call r()))");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 98, "TODO, byte").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 99, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 100, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 101, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 102, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 103, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 104, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateEnabledFeatures, 105, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 106, "TODO entityId, TODO effect, byte effectAmplifier, TODO effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 107, "TODO recipes").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 108, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 6, "").needsReview("NOTE(helper Data.a() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 7, "TODO action").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 8, "TODO, byte, TODO, byte, byte, TODO, byte, byte").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 9, "TODO id, TODO command").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 10, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 11, "byte containerId, TODO stateId, short slotNum, byte buttonNum, TODO clickType, TODO, TODO carriedItem").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call b()); NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 12, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 13, "TODO identifier").needsReview("NOTE(unmapped stream call r()); NOTE(if(($$1 >= 0 && $$1 <= 32767)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 14, "TODO slot, TODO pages, TODO title").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 15, "TODO transactionId, TODO entityId").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 16, "TODO entityId, TODO $$1, byte usingSecondaryAction").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call b()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 17, "TODO pos, TODO levels, byte keepJigsaws").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 18, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 19, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 20, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 21, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 22, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 23, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 24, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 25, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 26, "TODO slot").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 27, "byte containerId, TODO recipe, byte shiftDown").needsReview("NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 28, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 29, "TODO action, TODO pos, byte, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call f()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 30, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 31, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 32, "int id");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.bundleDelimiter, 3, "");
	}
}
