package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.19.3-pre3 (protocol 1073741935).
 * Diff table: extends {@code r1_19_3_pre2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_19_3_pre3 extends r1_19_3_pre2 {

	public r1_19_3_pre3(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.19.3-pre3";
		this.protocolNumber = 1073741935;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 22, "").needsReview("NOTE(helper Packed.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 23, "TODO reason").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 24, "TODO").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 25, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 26, "double x, double y, double z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 27, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 28, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 29, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 30, "double newCenterX, double newCenterZ, double oldSize, double newSize, TODO lerpTime, TODO newAbsoluteMaxSize, TODO warningBlocks, TODO warningTime").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 31, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 33, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 34, "TODO $$1, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(unmapped stream call a()); NOTE(helper readParticle() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 35, "TODO x, TODO z").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 36, "int, byte, byte, byte, TODO, TODO, TODO, long, TODO, TODO, TODO, byte, byte, byte, byte, TODO").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call k()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 37, "TODO mapId, byte scale, byte locked, TODO decorations, byte $$1").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call c()); NOTE(if(($$1 > 0)) -> [Byte $$2, Byte $$3, Byte $$4, TODO(b) $$5] NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 38, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call k()); NOTE(helper MerchantOffers.b() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 39, "TODO $$1, short $$2, short $$3, short $$4, byte $$5").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 40, "TODO $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 41, "TODO $$1, byte $$2, byte $$3, byte $$4").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 42, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 43, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 44, "TODO containerId, TODO type, TODO title").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 45, "TODO pos").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 46, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 47, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 48, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 49, "TODO, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call k()); NOTE(unmapped stream call c()); NOTE(helper FilterMask.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 50, "TODO duration, int killerId").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 51, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 52, "TODO playerId, int killerId, TODO message").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 53, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 54, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 55, "TODO fromAnchor, double x, double y, double z, byte atEntity").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.atEntity)) -> [TODO(k) entity, TODO(b) toAnchor] NOTE(unmapped stream call k()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 56, "double x, double y, double z, float yRot, float xRot, byte, TODO id, byte dismountVehicle").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 57, "TODO state, TODO recipes").needsReview("NOTE(unmapped stream call b()); NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call a()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(a) toHighlight] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 58, "TODO entityIds").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 59, "TODO entityId, TODO effect").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 60, "TODO url, TODO hash, byte required, TODO prompt").needsReview("NOTE(unmapped stream call q()); NOTE(unmapped stream call e()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 61, "TODO dimensionType, TODO dimension, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData, TODO lastDeathLocation").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 62, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 63, "long, byte suppressLightUpdates, TODO $$1").needsReview("NOTE(unmapped stream call k()); NOTE(for($$2 < $$1) -> [TODO(l) $$3] NOTE(unmapped stream call l())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 64, "TODO tab").needsReview("NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 65, "TODO motd, TODO iconBase64, byte enforcesSecureChat").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 66, "TODO text").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 67, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 68, "double oldSize, double newSize, TODO lerpTime").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 69, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 70, "TODO warningDelay").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 71, "TODO warningBlocks").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 72, "TODO cameraId").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 73, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 74, "TODO x, TODO z").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 75, "TODO radius").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 76, "TODO pos, float angle").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 77, "byte slot, TODO objectiveName").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 78, "TODO").needsReview("NOTE(unmapped stream call k()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 79, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 80, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 81, "TODO entity").needsReview("NOTE(unmapped stream call k()); NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, TODO(p) $$4] NOTE(unmapped stream call p())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 82, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 83, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 84, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call q()); NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(j) displayName, TODO(b) renderType] NOTE(unmapped stream call j()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 85, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 86, "TODO name, byte method").needsReview("NOTE(unmapped stream call q()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 87, "TODO owner, TODO method, TODO $$1").needsReview("NOTE(unmapped stream call q()); NOTE(unmapped stream call b()); NOTE(if((this.method != Method.b)) -> [TODO(k) score] NOTE(unmapped stream call k())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 88, "TODO").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 89, "TODO text").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 90, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 91, "TODO text").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 92, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 93, "TODO sound, TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 94, "TODO sound, TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 95, "byte $$1").needsReview("NOTE(if((($$1 & 1) > 0)) -> [TODO(b) source] NOTE(unmapped stream call b())); NOTE(if((($$1 & 2) > 0)) -> [TODO(r) name] NOTE(unmapped stream call r()))");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 96, "TODO, byte").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 97, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 98, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 99, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 100, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 101, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 102, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateEnabledFeatures, 103, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 104, "TODO entityId, TODO effect, byte effectAmplifier, TODO effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 105, "TODO recipes").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 106, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.customSoundEvent, "PLAY", "CLIENTBOUND");
	}
}
