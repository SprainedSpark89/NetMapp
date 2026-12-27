package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 25w15a (protocol 1073742069).
 * Diff table: extends {@code r25w14craftmine} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r25w15a extends r25w14craftmine {

	public r25w15a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "25w15a";
		this.protocolNumber = 1073742069;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 12, "");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 13, "TODO id, TODO command").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call d()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 14, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 15, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 16, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 17, "TODO containerId").needsReview("NOTE(unmapped stream call x()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 18, "TODO, TODO, byte").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call x()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.cookieResponse, 19, "TODO, TODO").needsReview("NOTE(unmapped stream call q()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 20, "String identifier, Bytes data");
		reg("PLAY", "SERVERBOUND", PacketType.debugSampleSubscription, 21, "TODO").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 22, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 23, "TODO transactionId, TODO entityId").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 24, "TODO entityId, TODO $$1, byte usingSecondaryAction").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 25, "TODO pos, TODO levels, byte keepJigsaws").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 26, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 27, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 28, "double $$1, double $$2, double $$3, byte $$4");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 29, "double $$1, double $$2, double $$3, float $$4, float $$5, byte $$6");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 30, "float $$1, float $$2, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 31, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 32, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 33, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItemFromBlock, 34, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.pickItemFromEntity, 35, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 36, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 37, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 38, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 39, "TODO action, TODO pos, byte, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 40, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 41, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerLoaded, 42, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 43, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 44, "TODO bookType, byte isOpen, byte isFiltering").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 45, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 46, "TODO name").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 47, "TODO, TODO").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 48, "TODO action").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(q) tab] NOTE(unmapped stream call q())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 49, "TODO item").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 50, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 51, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 52, "TODO pos, TODO command, TODO mode, byte $$1").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call p()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 53, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 54, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 55, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState, TODO, TODO selectionPriority, TODO placementPriority").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call q()); NOTE(unmapped stream call p()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 56, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte $$3").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call b()); NOTE(unmapped stream call p()); NOTE(unmapped stream call d()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.setTestBlock, 57, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 58, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); NOTE(for($$1 < 4) -> [TODO(d) lines[$$1]] NOTE(unmapped stream call d())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 59, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 60, "TODO uuid").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.testInstanceBlockAction, 61, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 62, "TODO hand, TODO blockHit, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call v()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 63, "TODO hand, TODO sequence, float yRot, float xRot").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call l()); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 52, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 53, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 54, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 55, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 56, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 57, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 58, "TODO, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call n()); NOTE(unmapped stream call c()); NOTE(helper FriendlyByteBuf.a() consumes stream data); NOTE(helper FilterMask.a() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 59, "TODO duration").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 60, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 61, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 62, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 63, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 64, "TODO fromAnchor, double x, double y, double z, byte atEntity").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.atEntity)) -> [TODO(l) entity, TODO(b) toAnchor] NOTE(unmapped stream call l()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 65, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRotation, 66, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookAdd, 67, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookRemove, 68, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookSettings, 69, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 70, "TODO entityIds").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 71, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 72, "TODO, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 73, "TODO").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 74, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 75, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 76, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 77, "long, TODO $$1").needsReview("NOTE(unmapped stream call l()); NOTE(for($$2 < $$1) -> [TODO(m) $$3] NOTE(unmapped stream call m())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 78, "TODO tab").needsReview("NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 79, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 80, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 81, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 82, "double oldSize, double newSize, TODO lerpTime").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 83, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 84, "TODO warningDelay").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 85, "TODO warningBlocks").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 86, "TODO cameraId").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 87, "TODO x, TODO z").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 88, "TODO radius").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setCursorItem, 89, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 90, "TODO pos, float angle").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 91, "TODO slot, TODO objectiveName").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 92, "TODO").needsReview("NOTE(unmapped stream call l()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 93, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 94, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 95, "TODO entity").needsReview("NOTE(unmapped stream call l()); NOTE(do-while((($$1 & -128) != 0)) -> [Byte $$1] NOTE(helper decode() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 96, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 97, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 98, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 99, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call p()); NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, TODO(b) renderType] NOTE(unmapped stream call b()) NOTE(helper decode() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 100, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setPlayerInventory, 101, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 102, "TODO name, byte method").needsReview("NOTE(unmapped stream call p()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 103, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 104, "TODO").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 105, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 106, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 107, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 108, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 109, "TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 110, "TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 111, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 112, "byte $$1").needsReview("NOTE(if((($$1 & 1) > 0)) -> [TODO(b) source] NOTE(unmapped stream call b())); NOTE(if((($$1 & 2) > 0)) -> [TODO(q) name] NOTE(unmapped stream call q()))");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 113, "TODO").needsReview("NOTE(unmapped stream call q()); NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 114, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 115, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 116, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 117, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 118, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.testInstanceBlockStatus, 119, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 120, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 121, "TODO").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 122, "TODO, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 123, "byte reset, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 124, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 125, "TODO entityId, TODO effectAmplifier, TODO effectDurationTicks, byte flags").needsReview("NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 126, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 127, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 128, "TODO id, double accelerationPower").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customReportDetails, 129, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverLinks, 130, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.trackedWaypoint, 131, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.unknownServerboundPlayerDonateExperiencePacket, "PLAY", "SERVERBOUND");
		unreg(PacketType.unknownServerboundPlayerBuyUnlockPacket, "PLAY", "SERVERBOUND");
		unreg(PacketType.unknownServerboundPlayerReactivateUnlockPacket, "PLAY", "SERVERBOUND");
		unreg(PacketType.unknownClientboundOpenWindowPacket, "PLAY", "CLIENTBOUND");
		unreg(PacketType.unknownClientboundUpdateScreenPacket, "PLAY", "CLIENTBOUND");
		unreg(PacketType.unknownClientboundUpdateUnlockedEffectsPacket, "PLAY", "CLIENTBOUND");
		unreg(PacketType.unknownClientboundOpenDoorPacket, "PLAY", "CLIENTBOUND");
		unreg(PacketType.unknownClientboundChangeDimensionTypePacket, "PLAY", "CLIENTBOUND");
		unreg(PacketType.unknownClientboundUpdatePlayerUnlocksPacket, "PLAY", "CLIENTBOUND");
	}
}
