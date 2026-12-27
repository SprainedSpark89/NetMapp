package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 23w33a (protocol 1073741970).
 * Diff table: extends {@code r23w03a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r23w33a extends r23w03a {

	public r23w33a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "23w33a";
		this.protocolNumber = 1073741970;

		// HANDSHAKE / SERVERBOUND
		reg("HANDSHAKE", "SERVERBOUND", PacketType.handshake, 0, "TODO, TODO, short, TODO").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call d()); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 1, "TODO id, TODO uuid, TODO type, double x, double y, double z, byte xRot, byte yRot, byte yHeadRot, TODO data, short xa, short ya, short za").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call o()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addExperienceOrb, 2, "TODO id, double x, double y, double z, short value").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 3, "TODO entityId, TODO playerId, double x, double y, double z, byte yRot, byte xRot").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 4, "TODO id, byte action").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 6, "TODO").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 7, "TODO id, TODO pos, byte progress").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 8, "TODO pos, TODO type, TODO tag").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 9, "TODO pos, byte b0, byte b1, TODO block").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 10, "TODO pos, TODO blockState").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 11, "TODO id, TODO $$1").needsReview("NOTE(unmapped stream call o()); NOTE(unmapped stream call b()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchFinished, 13, "TODO").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchStart, 14, "");
		reg("PLAY", "CLIENTBOUND", PacketType.chunksBiomes, 15, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 16, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 17, "TODO id, TODO $$1, TODO $$2, TODO $$4").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 18, "TODO entries, TODO rootIndex").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 19, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 20, "byte containerId, TODO stateId, TODO items, TODO carriedItem").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 21, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 22, "byte containerId, TODO stateId, short slot, TODO itemStack").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "TODO item, TODO duration").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 24, "TODO, TODO").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 26, "TODO, TODO, TODO").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 27, "").needsReview("NOTE(helper Packed.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 28, "TODO reason").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 29, "TODO").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 30, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 31, "double x, double y, double z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 32, "TODO").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 33, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 34, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 35, "TODO, float").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 36, "double newCenterX, double newCenterZ, double oldSize, double newSize, TODO lerpTime, TODO newAbsoluteMaxSize, TODO warningBlocks, TODO warningTime").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 37, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 38, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 39, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 40, "TODO $$1, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(unmapped stream call a()); NOTE(helper readParticle() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 41, "TODO x, TODO z").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 42, "int, byte, TODO, TODO, TODO, TODO, byte, byte").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 43, "TODO mapId, byte scale, byte locked, TODO decorations, byte $$1").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call c()); NOTE(if(($$1 > 0)) -> [Byte $$2, Byte $$3, Byte $$4, TODO(b) $$5] NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 44, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call m()); NOTE(helper MerchantOffers.b() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 45, "TODO $$1, short $$2, short $$3, short $$4, byte $$5").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 46, "TODO $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 47, "TODO $$1, byte $$2, byte $$3, byte $$4").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 48, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 49, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 50, "TODO containerId, TODO type, TODO title").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 51, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 52, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 53, "long time");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 54, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 55, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 56, "TODO, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call o()); NOTE(unmapped stream call m()); NOTE(unmapped stream call c()); NOTE(helper FilterMask.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 57, "TODO duration").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 58, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 59, "TODO playerId, TODO message").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 60, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 61, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 62, "TODO fromAnchor, double x, double y, double z, byte atEntity").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.atEntity)) -> [TODO(m) entity, TODO(b) toAnchor] NOTE(unmapped stream call m()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 63, "double x, double y, double z, float yRot, float xRot, byte, TODO id").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 64, "TODO state, TODO recipes").needsReview("NOTE(unmapped stream call b()); NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call a()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(a) toHighlight] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 65, "TODO entityIds").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 66, "TODO entityId, TODO effect").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 67, "TODO url, TODO hash, byte required, TODO prompt").needsReview("NOTE(unmapped stream call r()); NOTE(unmapped stream call d()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 68, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 69, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 70, "long, TODO $$1").needsReview("NOTE(unmapped stream call m()); NOTE(for($$2 < $$1) -> [TODO(n) $$3] NOTE(unmapped stream call n())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 71, "TODO tab").needsReview("NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 72, "TODO motd, TODO iconBytes, byte enforcesSecureChat").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 73, "TODO text").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 74, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 75, "double oldSize, double newSize, TODO lerpTime").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 76, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 77, "TODO warningDelay").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 78, "TODO warningBlocks").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 79, "TODO cameraId").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 80, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 81, "TODO x, TODO z").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 82, "TODO radius").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 83, "TODO pos, float angle").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 84, "TODO slot, TODO objectiveName").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 85, "TODO").needsReview("NOTE(unmapped stream call m()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 86, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 87, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 88, "TODO entity").needsReview("NOTE(unmapped stream call m()); NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, TODO(q) $$4] NOTE(unmapped stream call q())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 89, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 90, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 91, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call r()); NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(l) displayName, TODO(b) renderType] NOTE(unmapped stream call l()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 92, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 93, "TODO name, byte method").needsReview("NOTE(unmapped stream call r()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 94, "TODO owner, TODO method, TODO $$1").needsReview("NOTE(unmapped stream call r()); NOTE(unmapped stream call b()); NOTE(if((this.method != Method.b)) -> [TODO(m) score] NOTE(unmapped stream call m())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 95, "TODO").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 96, "TODO text").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 97, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 98, "TODO text").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 99, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 100, "TODO sound, TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 101, "TODO sound, TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 102, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 103, "byte $$1").needsReview("NOTE(if((($$1 & 1) > 0)) -> [TODO(b) source] NOTE(unmapped stream call b())); NOTE(if((($$1 & 2) > 0)) -> [TODO(s) name] NOTE(unmapped stream call s()))");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 104, "TODO, byte").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 105, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 106, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 107, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 108, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 109, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 110, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 111, "TODO entityId, TODO effect, byte effectAmplifier, TODO effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 112, "TODO recipes").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 113, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.acceptTeleport, 0, "TODO id").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryBlockEntityNbt, 1, "TODO transactionId, TODO pos").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatAck, 3, "TODO").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 4, "TODO, TODO, long").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call v()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 5, "TODO, TODO, long, TODO").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call v()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chunkBatchReceived, 7, "float");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 8, "TODO action").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 9, "TODO, byte, TODO, byte, byte, TODO, byte, byte").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 10, "TODO id, TODO command").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call d()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 11, "");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 12, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 13, "byte containerId, TODO stateId, short slotNum, byte buttonNum, TODO clickType, TODO, TODO carriedItem").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call b()); NOTE(unmapped stream call a()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 14, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 15, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 16, "TODO slot, TODO pages, TODO title").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 17, "TODO transactionId, TODO entityId").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 18, "TODO entityId, TODO $$1, byte usingSecondaryAction").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call b()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 19, "TODO pos, TODO levels, byte keepJigsaws").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 20, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 21, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 22, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 23, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 24, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 25, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 26, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 27, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 28, "TODO slot").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 29, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 30, "byte containerId, TODO recipe, byte shiftDown").needsReview("NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 31, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 32, "TODO action, TODO pos, byte, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call e()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 33, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 34, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 35, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 36, "TODO bookType, byte isOpen, byte isFiltering").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 37, "TODO recipe").needsReview("NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 38, "TODO name").needsReview("NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 39, "TODO action").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 40, "TODO action").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(s) tab] NOTE(unmapped stream call s())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 41, "TODO item").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 42, "TODO primary, TODO secondary").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 43, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 44, "TODO pos, TODO command, TODO mode, byte $$1").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call r()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 45, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 46, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 47, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call s()); NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 48, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte $$3").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call b()); NOTE(unmapped stream call r()); NOTE(unmapped stream call d()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 49, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); NOTE(for($$1 < 4) -> [TODO(d) lines[$$1]] NOTE(unmapped stream call d())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 50, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 51, "TODO uuid").needsReview("NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 52, "TODO hand, TODO blockHit, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call x()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 53, "TODO hand, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call m()); unresolved field in args");

		// STATUS / CLIENTBOUND
		reg("STATUS", "CLIENTBOUND", PacketType.serverStatus, 0, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginFail, 0, "TODO").needsReview("NOTE(unmapped stream call d()); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "TODO serverId, TODO publicKey, TODO challenge").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "TODO gameProfile").needsReview("NOTE(unmapped stream call z()); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.compressionThreshold, 3, "TODO compressionThreshold").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.loginCustomPayload, 4, "TODO").needsReview("NOTE(unmapped stream call m()); NOTE(helper readPayload() consumes stream data); unresolved field in args");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.hello, 0, "TODO, TODO").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("LOGIN", "SERVERBOUND", PacketType.loginCustomPayload, 2, "TODO $$1").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("LOGIN", "SERVERBOUND", PacketType.loginAcknowledged, 3, "");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.customPayload, 0, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.disconnect, 1, "TODO reason").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.finishConfiguration, 2, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.keepAlive, 3, "long id");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.pingRequest, 4, "int id");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.registryData, 5, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePack, 6, "TODO url, TODO hash, byte required, TODO prompt").needsReview("NOTE(unmapped stream call r()); NOTE(unmapped stream call d()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 7, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 8, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.customPayload, 0, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.finishConfiguration, 1, "");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.keepAlive, 2, "long id");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.pong, 3, "int id");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.resourcePack, 4, "TODO action").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.bundleDelimiter, 5, "");

		// present in the parent, gone in this version
		unreg(PacketType.updateEnabledFeatures, "PLAY", "CLIENTBOUND");
		unreg(PacketType.bundleDelimiter, "LOGIN", "SERVERBOUND");
	}
}
