package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 21w10a (protocol 1073741842).
 * Diff table: extends {@code r21w08b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r21w10a extends r21w08b {

	public r21w10a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "21w10a";
		this.protocolNumber = 1073741842;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 19, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 20, "byte containerId, short").needsReview("NOTE(for(var3 < var2) -> [TODO(o)] NOTE(unmapped stream call o()))");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 21, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 22, "byte containerId, short slot, TODO itemStack").needsReview("NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "TODO, TODO duration").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "TODO identifier").needsReview("NOTE(unmapped stream call q()); NOTE(if((var2 >= 0 && var2 <= 1048576)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 25, "TODO name, TODO source, int x, int y, int z, float volume, float pitch").needsReview("NOTE(unmapped stream call q()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 26, "TODO reason").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 27, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 28, "float x, float y, float z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 29, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 30, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 31, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 32, "double newCenterX, double newCenterZ, double oldSize, double newSize, TODO lerpTime, TODO newAbsoluteMaxSize, TODO warningBlocks, TODO warningTime").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 33, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 34, "int x, int z, TODO availableSections, TODO heightmaps, TODO biomes, TODO, Bytes, TODO blockEntitiesTags").needsReview("NOTE(unmapped stream call t()); NOTE(unmapped stream call m()); NOTE(unmapped stream call c()); NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 35, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 36, "int, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 37, "TODO x, TODO z, byte trustEdges, TODO skyYMask, TODO blockYMask, TODO emptySkyYMask, TODO emptyBlockYMask, TODO skyUpdates, TODO blockUpdates").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call t()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int playerId, byte hardcore, byte, byte, TODO levels, TODO registryHolder, TODO, long seed, TODO maxPlayers, TODO chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call q()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 39, "TODO mapId, byte scale, byte locked, byte").needsReview("NOTE(unmapped stream call j()); NOTE(if((var1.readBoolean())) -> [TODO(a) decorations] NOTE(unmapped stream call a())); NOTE(if((var2 > 0)) -> [Byte, Byte, Byte, TODO(b)] NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 40, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call j()); NOTE(helper MerchantOffers.b() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 41, "");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 42, "");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 43, "");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 44, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 45, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 46, "TODO containerId, TODO type, TODO title").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 47, "TODO pos").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 48, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 49, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 50, "TODO duration, int killerId").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 51, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 52, "TODO playerId, int killerId, TODO message").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 53, "TODO action, TODO entries").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 54, "TODO fromAnchor, double x, double y, double z, byte atEntity").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.atEntity)) -> [TODO(j) entity, TODO(a) toAnchor] NOTE(unmapped stream call j()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 55, "double x, double y, double z, float yRot, float xRot, byte, TODO id, byte dismountVehicle").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 56, "TODO state, TODO recipes").needsReview("NOTE(unmapped stream call a()); NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(a) toHighlight] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 57, "TODO entityIds").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 58, "TODO entityId, byte").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 59, "TODO url, TODO hash, byte required").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 60, "TODO, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 61, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 62, "long, byte suppressLightUpdates, TODO").needsReview("NOTE(unmapped stream call j()); NOTE(for(var3 < var2) -> [TODO(k)] NOTE(unmapped stream call k())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 63, "").needsReview("NOTE(if((var1.readBoolean())) -> [TODO(q) tab] NOTE(unmapped stream call q()))");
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
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 75, "byte slot, TODO objectiveName").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 76, "TODO id").needsReview("NOTE(unmapped stream call j()); NOTE(helper SynchedEntityData.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 77, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 78, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 79, "TODO entity").needsReview("NOTE(unmapped stream call j()); NOTE(do-while(((var3 & -128) != 0)) -> [Byte, TODO(o)] NOTE(unmapped stream call o())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 80, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 81, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 82, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call e()); NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(i) displayName, TODO(a) renderType] NOTE(unmapped stream call i()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 83, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 84, "TODO name, byte method").needsReview("NOTE(unmapped stream call e()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 85, "TODO owner, TODO method, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); NOTE(if((this.method != Method.b)) -> [TODO(j) score] NOTE(unmapped stream call j())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 86, "TODO text").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 87, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 88, "TODO text").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 89, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 90, "TODO, TODO source, TODO id, float volume, float pitch").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 91, "TODO, TODO source, int x, int y, int z, float volume, float pitch").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 92, "byte").needsReview("NOTE(if(((var2 & 1) > 0)) -> [TODO(a) source] NOTE(unmapped stream call a())); NOTE(if(((var2 & 2) > 0)) -> [TODO(q) name] NOTE(unmapped stream call q()))");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 93, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 94, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 95, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 96, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 97, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 98, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 99, "TODO entityId, byte effectId, byte effectAmplifier, TODO effectDurationTicks, byte flags").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 100, "TODO recipes").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 101, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 7, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 8, "byte containerId, short slotNum, byte buttonNum, TODO clickType, TODO, TODO carriedItem").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 9, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 10, "TODO identifier").needsReview("NOTE(unmapped stream call q()); NOTE(if((var2 >= 0 && var2 <= 32767)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 11, "TODO book, byte signing, TODO slot").needsReview("NOTE(unmapped stream call o()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 12, "TODO transactionId, TODO entityId").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 13, "TODO entityId, TODO, byte usingSecondaryAction").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 14, "TODO pos, TODO levels, byte keepJigsaws").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 15, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 16, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 17, "");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 18, "");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 19, "");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 20, "");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 21, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 22, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 23, "TODO slot").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 24, "byte containerId, TODO recipe, byte shiftDown").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 25, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 26, "TODO action, TODO pos, byte").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 27, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 28, "float xxa, float zza, byte");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 29, "TODO bookType, byte isOpen, byte isFiltering").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 30, "TODO recipe").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 31, "TODO name").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 32, "TODO action").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 33, "TODO action").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(q) tab] NOTE(unmapped stream call q())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 34, "TODO item").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 35, "TODO primary, TODO secondary").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 36, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 37, "TODO pos, TODO command, TODO mode, byte").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call p()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 38, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 39, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 40, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call q()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 41, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); NOTE(unmapped stream call e()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 42, "TODO pos").needsReview("NOTE(unmapped stream call f()); NOTE(for(var2 < 4) -> [TODO(e) lines[var2]] NOTE(unmapped stream call e())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 43, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 44, "TODO uuid").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 45, "TODO hand, TODO blockHit").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 46, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.inventoryMenuConfirm, "PLAY", "CLIENTBOUND");
		unreg(PacketType.inventoryMenuConfirm, "PLAY", "SERVERBOUND");
	}
}
