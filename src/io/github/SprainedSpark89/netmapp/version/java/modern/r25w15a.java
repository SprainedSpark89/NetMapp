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
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 13, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 14, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 15, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 16, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 17, "TODO containerId").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 18, "VarInt, TODO, byte").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.cookieResponse, 19, "String, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 20, "String identifier, Bytes data");
		reg("PLAY", "SERVERBOUND", PacketType.debugSampleSubscription, 21, "VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 22, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 23, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 24, "VarInt entityId, VarInt $$1, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 25, "long pos, VarInt levels, byte keepJigsaws");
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
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 39, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 40, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 41, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerLoaded, 42, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 43, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 44, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 45, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 46, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 47, "long uuidMost, long uuidLeast, VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 48, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 49, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 50, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 51, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 52, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 53, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 54, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 55, "long pos, String name, String target, String pool, String finalState, String, VarInt selectionPriority, VarInt placementPriority");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 56, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.setTestBlock, 57, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 58, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 59, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 60, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.testInstanceBlockAction, 61, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 62, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 63, "VarInt hand, VarInt sequence, float yRot, float xRot");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 52, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 53, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 54, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 55, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 56, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 57, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 58, "TODO, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call n()); NOTE(unmapped stream call c()); NOTE(helper FriendlyByteBuf.readNullable() consumes stream data); NOTE(helper FilterMask.a() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 59, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 60, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 61, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 62, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 63, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 64, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 65, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRotation, 66, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookAdd, 67, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookRemove, 68, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookSettings, 69, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 70, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 71, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 72, "String string, byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 73, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 74, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 75, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 76, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 77, "long sectionPos, VarInt $$1, $$1 * [VarLong $$3]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 78, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 79, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 80, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 81, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 82, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 83, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 84, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 85, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 86, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 87, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 88, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.setCursorItem, 89, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 90, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 91, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 92, "TODO").needsReview("NOTE(unmapped stream call l()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 93, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 94, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 95, "TODO entity").needsReview("NOTE(unmapped stream call l()); NOTE(do-while((($$1 & -128) != 0)) -> [Byte $$1] NOTE(helper decode() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 96, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 97, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 98, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 99, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call p()); NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, TODO(b) renderType] NOTE(unmapped stream call b()) NOTE(helper decode() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 100, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.setPlayerInventory, 101, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 102, "TODO name, byte method").needsReview("NOTE(unmapped stream call p()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 103, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 104, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 105, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 106, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 107, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 108, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 109, "TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 110, "TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 111, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 112, "byte $$1, if (($$1 & 1) > 0) [VarInt source], if (($$1 & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 113, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 114, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 115, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 116, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 117, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 118, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.testInstanceBlockStatus, 119, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 120, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 121, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 122, "String, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 123, "byte reset, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 124, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 125, "TODO entityId, TODO effectAmplifier, TODO effectDurationTicks, byte flags").needsReview("NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 126, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 127, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 128, "VarInt id, double accelerationPower");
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
