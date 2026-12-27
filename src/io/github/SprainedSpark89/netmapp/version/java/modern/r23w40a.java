package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 23w40a (protocol 1073741978).
 * Diff table: extends {@code r1_20_2_rc2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r23w40a extends r1_20_2_rc2 {

	public r23w40a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "23w40a";
		this.protocolNumber = 1073741978;

		// HANDSHAKE / SERVERBOUND
		reg("HANDSHAKE", "SERVERBOUND", PacketType.handshake, 0, "TODO, TODO, short, TODO").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call d()); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 1, "TODO id, TODO uuid, TODO type, double x, double y, double z, byte xRot, byte yRot, byte yHeadRot, TODO data, short xa, short ya, short za").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call p()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addExperienceOrb, 2, "TODO id, double x, double y, double z, short value").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 3, "TODO id, byte action").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 5, "TODO").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 6, "TODO id, TODO pos, byte progress").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 7, "TODO pos, TODO type, TODO tag").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 10, "TODO id, TODO $$1").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call b()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchFinished, 12, "TODO").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "TODO id, TODO $$1, TODO $$2, TODO $$4").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "TODO entries, TODO rootIndex").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 19, "byte containerId, TODO stateId, TODO items, TODO carriedItem").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 21, "byte containerId, TODO stateId, short slot, TODO itemStack").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 22, "TODO item, TODO duration").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 25, "TODO, TODO, TODO").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 27, "TODO reason").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 28, "TODO").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 33, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 34, "TODO, float").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 35, "double newCenterX, double newCenterZ, double oldSize, double newSize, TODO lerpTime, TODO newAbsoluteMaxSize, TODO warningBlocks, TODO warningTime").needsReview("NOTE(unmapped stream call o()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 40, "TODO x, TODO z").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 41, "int, byte, TODO, TODO, TODO, TODO, byte, byte, byte").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 42, "TODO mapId, byte scale, byte locked, TODO decorations, byte $$1").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call c()); NOTE(if(($$1 > 0)) -> [Byte $$2, Byte $$3, Byte $$4, TODO(b) $$5] NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 43, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call n()); NOTE(helper MerchantOffers.b() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 44, "TODO $$1, short $$2, short $$3, short $$4, byte $$5").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 45, "TODO $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 46, "TODO $$1, byte $$2, byte $$3, byte $$4").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 49, "TODO containerId, TODO type, TODO title").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 53, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call t()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 55, "TODO, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call n()); NOTE(unmapped stream call c()); NOTE(helper FilterMask.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 56, "TODO duration").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 58, "TODO playerId, TODO message").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 61, "TODO fromAnchor, double x, double y, double z, byte atEntity").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.atEntity)) -> [TODO(n) entity, TODO(b) toAnchor] NOTE(unmapped stream call n()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 62, "double x, double y, double z, float yRot, float xRot, byte, TODO id").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 65, "TODO entityId, TODO effect").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 66, "TODO url, TODO hash, byte required, TODO prompt").needsReview("NOTE(unmapped stream call s()); NOTE(unmapped stream call d()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 68, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 69, "long, TODO $$1").needsReview("NOTE(unmapped stream call n()); NOTE(for($$2 < $$1) -> [TODO(o) $$3] NOTE(unmapped stream call o())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 71, "TODO motd, TODO iconBytes, byte enforcesSecureChat").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 72, "TODO text").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 74, "double oldSize, double newSize, TODO lerpTime").needsReview("NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 76, "TODO warningDelay").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 77, "TODO warningBlocks").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 78, "TODO cameraId").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 80, "TODO x, TODO z").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 81, "TODO radius").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 83, "TODO slot, TODO objectiveName").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 84, "TODO").needsReview("NOTE(unmapped stream call n()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 86, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 87, "TODO entity").needsReview("NOTE(unmapped stream call n()); NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, TODO(r) $$4] NOTE(unmapped stream call r())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 88, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 89, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 90, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call s()); NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(m) displayName, TODO(b) renderType] NOTE(unmapped stream call m()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 91, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 92, "TODO name, byte method").needsReview("NOTE(unmapped stream call s()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 93, "TODO owner, TODO method, TODO $$1").needsReview("NOTE(unmapped stream call s()); NOTE(unmapped stream call b()); NOTE(if((this.method != Method.b)) -> [TODO(n) score] NOTE(unmapped stream call n())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 94, "TODO").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 95, "TODO text").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 97, "TODO text").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 99, "TODO sound, TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 102, "byte $$1").needsReview("NOTE(if((($$1 & 1) > 0)) -> [TODO(b) source] NOTE(unmapped stream call b())); NOTE(if((($$1 & 2) > 0)) -> [TODO(t) name] NOTE(unmapped stream call t()))");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 103, "TODO, byte").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 104, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 105, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 106, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 107, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 109, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 110, "TODO entityId, TODO effect, byte effectAmplifier, TODO effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); NOTE(unmapped stream call c()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.acceptTeleport, 0, "TODO id").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryBlockEntityNbt, 1, "TODO transactionId, TODO pos").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatAck, 3, "TODO").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 4, "TODO, TODO, long").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call w()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 5, "TODO, TODO, long, TODO").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call w()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 10, "TODO id, TODO command").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call d()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 13, "byte containerId, TODO stateId, short slotNum, byte buttonNum, TODO clickType, TODO, TODO carriedItem").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); NOTE(unmapped stream call a()); NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 16, "TODO slot, TODO pages, TODO title").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 17, "TODO transactionId, TODO entityId").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 18, "TODO entityId, TODO $$1, byte usingSecondaryAction").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 19, "TODO pos, TODO levels, byte keepJigsaws").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 28, "TODO slot").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 30, "byte containerId, TODO recipe, byte shiftDown").needsReview("NOTE(unmapped stream call t()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 32, "TODO action, TODO pos, byte, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call e()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 33, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 37, "TODO recipe").needsReview("NOTE(unmapped stream call t()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 38, "TODO name").needsReview("NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 40, "TODO action").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(t) tab] NOTE(unmapped stream call t())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 41, "TODO item").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 44, "TODO pos, TODO command, TODO mode, byte $$1").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call s()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 45, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 46, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 47, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call t()); NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 48, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte $$3").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call b()); NOTE(unmapped stream call s()); NOTE(unmapped stream call d()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 51, "TODO uuid").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 52, "TODO hand, TODO blockHit, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call y()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 53, "TODO hand, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call n()); unresolved field in args");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "TODO gameProfile").needsReview("NOTE(unmapped stream call A()); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.compressionThreshold, 3, "TODO compressionThreshold").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.loginCustomPayload, 4, "TODO").needsReview("NOTE(unmapped stream call n()); NOTE(helper readPayload() consumes stream data); unresolved field in args");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.hello, 0, "TODO, TODO").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("LOGIN", "SERVERBOUND", PacketType.loginCustomPayload, 2, "TODO $$1").needsReview("NOTE(unmapped stream call n()); unresolved field in args");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.disconnect, 1, "TODO reason").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePack, 6, "TODO url, TODO hash, byte required, TODO prompt").needsReview("NOTE(unmapped stream call s()); NOTE(unmapped stream call d()); NOTE(unmapped stream call c()); unresolved field in args");
	}
}
