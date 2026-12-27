package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 24w40a (protocol 1073742036).
 * Diff table: extends {@code r24w39a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r24w40a extends r24w39a {

	public r24w40a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "24w40a";
		this.protocolNumber = 1073742036;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 36, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 43, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 53, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState, TODO, TODO selectionPriority, TODO placementPriority").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call q()); NOTE(unmapped stream call p()); NOTE(unmapped stream call l()); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityPositionSync, 32, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 33, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 34, "TODO").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 35, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 36, "TODO containerId, TODO inventoryColumns, int entityId").needsReview("NOTE(unmapped stream call x()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 37, "TODO, float").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 38, "double newCenterX, double newCenterZ, double oldSize, double newSize, TODO lerpTime, TODO newAbsoluteMaxSize, TODO warningBlocks, TODO warningTime").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 39, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 40, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 41, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 42, "byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 43, "TODO x, TODO z").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 44, "int, byte, TODO, TODO, TODO, TODO, byte, byte, byte, byte").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 45, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 46, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call x()); NOTE(helper decode() consumes stream data); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 47, "TODO $$1, short $$2, short $$3, short $$4, byte $$5").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 48, "TODO $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.moveMinecart, 49, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 50, "TODO $$1, byte $$2, byte $$3, byte $$4").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 51, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 52, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 53, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 54, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 55, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 56, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 57, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 58, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 59, "TODO, TODO, TODO").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call l()); NOTE(unmapped stream call c()); NOTE(helper FriendlyByteBuf.a() consumes stream data); NOTE(helper FilterMask.a() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 60, "TODO duration").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 61, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 62, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 63, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 64, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 65, "TODO fromAnchor, double x, double y, double z, byte atEntity").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.atEntity)) -> [TODO(l) entity, TODO(b) toAnchor] NOTE(unmapped stream call l()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 66, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRotation, 67, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookAdd, 68, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookRemove, 69, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookSettings, 70, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 71, "TODO entityIds").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 72, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 73, "TODO, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 74, "TODO").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 75, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 76, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 77, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 78, "long, TODO $$1").needsReview("NOTE(unmapped stream call l()); NOTE(for($$2 < $$1) -> [TODO(m) $$3] NOTE(unmapped stream call m())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 79, "TODO tab").needsReview("NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 80, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 81, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 82, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 83, "double oldSize, double newSize, TODO lerpTime").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 84, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 85, "TODO warningDelay").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 86, "TODO warningBlocks").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 87, "TODO cameraId").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 88, "TODO x, TODO z").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 89, "TODO radius").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setCursorItem, 90, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 91, "TODO pos, float angle").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 92, "TODO slot, TODO objectiveName").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 93, "TODO").needsReview("NOTE(unmapped stream call l()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 94, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 95, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 96, "TODO entity").needsReview("NOTE(unmapped stream call l()); NOTE(do-while((($$1 & -128) != 0)) -> [Byte $$1] NOTE(helper decode() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 97, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 98, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 99, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 100, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call p()); NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, TODO(b) renderType] NOTE(unmapped stream call b()) NOTE(helper decode() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 101, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setPlayerInventory, 102, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 103, "TODO name, byte method").needsReview("NOTE(unmapped stream call p()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 104, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 105, "TODO").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 106, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 107, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 108, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 109, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 110, "TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 111, "TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 112, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 113, "byte $$1").needsReview("NOTE(if((($$1 & 1) > 0)) -> [TODO(b) source] NOTE(unmapped stream call b())); NOTE(if((($$1 & 2) > 0)) -> [TODO(q) name] NOTE(unmapped stream call q()))");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 114, "TODO").needsReview("NOTE(unmapped stream call q()); NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 115, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 116, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 117, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 118, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 119, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 120, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 121, "TODO").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 122, "TODO, TODO").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 123, "byte reset, TODO removed, TODO progress").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 124, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 125, "TODO entityId, TODO effectAmplifier, TODO effectDurationTicks, byte flags").needsReview("NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 126, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 127, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 128, "TODO id, double accelerationPower").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customReportDetails, 129, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverLinks, 130, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.recipe, "PLAY", "CLIENTBOUND");
	}
}
