package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 22w12a (protocol 1073741899).
 * Diff table: extends {@code r22w11a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r22w12a extends r22w11a {

	public r22w12a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "22w12a";
		this.protocolNumber = 1073741899;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 5, "TODO id, byte action").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 6, "TODO stats").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 7, "TODO").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 8, "TODO id, TODO pos, byte progress").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 9, "TODO pos, TODO type, TODO tag").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 10, "TODO pos, byte b0, byte b1, TODO block").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 11, "TODO pos, TODO blockState").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 12, "TODO id, TODO $$1").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call a()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 13, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 14, "TODO message, byte, TODO sender").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 15, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "TODO id, TODO $$1, TODO $$2, TODO $$4").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "TODO entries, TODO rootIndex").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 18, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 19, "byte containerId, TODO stateId, TODO items, TODO carriedItem").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 20, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 21, "byte containerId, TODO stateId, short slot, TODO itemStack").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 22, "TODO item, TODO duration").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 23, "TODO identifier").needsReview("NOTE(unmapped stream call q()); NOTE(if(($$1 >= 0 && $$1 <= 1048576)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 24, "TODO name, TODO source, int x, int y, int z, float volume, float pitch").needsReview("NOTE(unmapped stream call q()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 25, "TODO reason").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 26, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 27, "float x, float y, float z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 28, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 29, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 30, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 31, "double newCenterX, double newCenterZ, double oldSize, double newSize, TODO lerpTime, TODO newAbsoluteMaxSize, TODO warningBlocks, TODO warningTime").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 32, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 34, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 35, "TODO $$1, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(unmapped stream call a()); NOTE(helper readParticle() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 36, "TODO x, TODO z").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 37, "int, byte, byte, byte, TODO, TODO, TODO, long, TODO, TODO, TODO, byte, byte, byte, byte").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call q()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 38, "TODO mapId, byte scale, byte locked, byte $$1").needsReview("NOTE(unmapped stream call j()); NOTE(if(($$0.readBoolean())) -> [TODO(a) decorations] NOTE(unmapped stream call a())); NOTE(if(($$1 > 0)) -> [Byte $$2, Byte $$3, Byte $$4, TODO(b) $$5] NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 39, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call j()); NOTE(helper MerchantOffers.b() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 40, "TODO $$1, short $$2, short $$3, short $$4, byte $$5").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 41, "TODO $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 42, "TODO $$1, byte $$2, byte $$3, byte $$4").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 43, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 44, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 45, "TODO containerId, TODO type, TODO title").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 46, "TODO pos").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 47, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 48, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 49, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 50, "TODO duration, int killerId").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 51, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 52, "TODO playerId, int killerId, TODO message").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 53, "TODO action, TODO entries").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 54, "TODO fromAnchor, double x, double y, double z, byte atEntity").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.atEntity)) -> [TODO(j) entity, TODO(a) toAnchor] NOTE(unmapped stream call j()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 55, "double x, double y, double z, float yRot, float xRot, byte, TODO id, byte dismountVehicle").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 56, "TODO state, TODO recipes").needsReview("NOTE(unmapped stream call a()); NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(a) toHighlight] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 57, "TODO entityIds").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 58, "TODO entityId, TODO effect").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 59, "TODO url, TODO hash, byte required").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call e()); NOTE(if(($$0.readBoolean())) -> [TODO(i) prompt] NOTE(unmapped stream call i())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 60, "TODO dimensionType, TODO, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 61, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 62, "long, byte suppressLightUpdates, TODO $$1").needsReview("NOTE(unmapped stream call j()); NOTE(for($$2 < $$1) -> [TODO(k) $$3] NOTE(unmapped stream call k())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 63, "").needsReview("NOTE(if(($$0.readBoolean())) -> [TODO(q) tab] NOTE(unmapped stream call q()))");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 64, "TODO text").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 65, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 66, "double oldSize, double newSize, TODO lerpTime").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 67, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 68, "TODO warningDelay").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 69, "TODO warningBlocks").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 70, "TODO cameraId").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 71, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 72, "TODO x, TODO z").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 73, "TODO radius").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 74, "TODO pos, float angle").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 75, "byte slot, TODO objectiveName").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 76, "TODO id").needsReview("NOTE(unmapped stream call j()); NOTE(helper SynchedEntityData.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 77, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 78, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 79, "TODO entity").needsReview("NOTE(unmapped stream call j()); NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, TODO(o) $$4] NOTE(unmapped stream call o())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 80, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 81, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 82, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call p()); NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(i) displayName, TODO(a) renderType] NOTE(unmapped stream call i()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 83, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 84, "TODO name, byte method").needsReview("NOTE(unmapped stream call p()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 85, "TODO owner, TODO method, TODO $$1").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call a()); NOTE(if((this.method != Method.b)) -> [TODO(j) score] NOTE(unmapped stream call j())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 86, "TODO").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 87, "TODO text").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 88, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 89, "TODO text").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 90, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 91, "TODO sound, TODO source, TODO id, float volume, float pitch").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 92, "TODO sound, TODO source, int x, int y, int z, float volume, float pitch").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 93, "byte $$1").needsReview("NOTE(if((($$1 & 1) > 0)) -> [TODO(a) source] NOTE(unmapped stream call a())); NOTE(if((($$1 & 2) > 0)) -> [TODO(q) name] NOTE(unmapped stream call q()))");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 94, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 95, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 96, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 97, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 98, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 99, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 100, "TODO entityId, TODO effect, byte effectAmplifier, TODO effectDurationTicks, byte flags, byte $$1").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); NOTE(if(($$1)) -> [TODO(a) factorData] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 101, "TODO recipes").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 102, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.addVibrationSignal, "PLAY", "CLIENTBOUND");
	}
}
