package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 25w37a (protocol 1073742092).
 * Diff table: extends {@code r25w36b} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r25w37a extends r25w36b {

	public r25w37a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "25w37a";
		this.protocolNumber = 1073742092;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.debugSampleSubscription, 22, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 1, "TODO id, TODO uuid, double x, double y, double z, TODO movement, byte xRot, byte yRot, byte yHeadRot, TODO data").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call n()); NOTE(helper decode() consumes stream data); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 9, "TODO id, TODO").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call b()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 20, "TODO containerId, TODO stateId, short slot").needsReview("NOTE(unmapped stream call x()); NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 25, "TODO, TODO").needsReview("NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugBlockValue, 26, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugChunkValue, 27, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugEntityValue, 28, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugEvent, 29, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugSample, 30, "long[], VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 31, "").needsReview("NOTE(helper Packed.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 32, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 33, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 34, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPositionSync, 35, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 36, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 37, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 38, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.gameTestHighlightPos, 39, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 40, "TODO containerId, VarInt inventoryColumns, int entityId").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 41, "VarInt, float");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 42, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 43, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 44, "int chunkX, int chunkZ, VarInt heightmapCount, heightmapCount * [VarInt heightmapType, long[] heightmapData], VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 45, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 46, "byte overrideLimiter, byte alwaysShow, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 47, "VarInt x, VarInt z, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 48, "int, byte, TODO, TODO, TODO, TODO, byte, byte, byte, byte").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 49, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 50, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call x()); NOTE(helper decode() consumes stream data); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 51, "VarInt, short, short, short, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 52, "VarInt, short, short, short, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.moveMinecart, 53, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 54, "VarInt, byte, byte, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 55, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 56, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 57, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 58, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 59, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 60, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 61, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 62, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 63, "TODO, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call n()); NOTE(unmapped stream call c()); NOTE(helper FriendlyByteBuf.readNullable() consumes stream data); NOTE(helper FilterMask.a() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 64, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 65, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 66, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 67, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 68, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 69, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 70, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRotation, 71, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookAdd, 72, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookRemove, 73, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookSettings, 74, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 75, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 76, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 77, "String string, byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 78, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 79, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 80, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 81, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 82, "VarInt").needsReview("NOTE(helper decode() consumes stream data); NOTE(for($$2 < $$1) -> [VarLong])");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 83, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 84, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 85, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 86, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 87, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 88, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 89, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 90, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 91, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 92, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 93, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.setCursorItem, 94, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 95, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 96, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 97, "TODO").needsReview("NOTE(unmapped stream call l()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 98, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 99, "VarInt id, TODO movement").needsReview("NOTE(unmapped stream call readLpVec3()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 100, "TODO entity").needsReview("NOTE(unmapped stream call l()); NOTE(do-while((($$1 & -128) != 0)) -> [Byte] NOTE(helper decode() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 101, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 102, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 103, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 104, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call p()); NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, TODO(b) renderType] NOTE(unmapped stream call b()) NOTE(helper decode() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 105, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.setPlayerInventory, 106, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 107, "TODO name, byte method").needsReview("NOTE(unmapped stream call p()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 108, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 109, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 110, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 111, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 112, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 113, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 114, "TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 115, "TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 116, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 117, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 118, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 119, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 120, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 121, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 122, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 123, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.testInstanceBlockStatus, 124, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 125, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 126, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 127, "String, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 128, "byte reset, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 129, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 130, "TODO entityId, TODO effectAmplifier, TODO effectDurationTicks, byte flags").needsReview("NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 131, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 132, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 133, "VarInt id, double accelerationPower");
		reg("PLAY", "CLIENTBOUND", PacketType.customReportDetails, 134, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverLinks, 135, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.trackedWaypoint, 136, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearDialog, 137, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.showDialog, 138, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
	}
}
