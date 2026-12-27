package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.20.2-pre2 (protocol 1073741973).
 * Diff table: extends {@code r1_20_2_pre1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_20_2_pre2 extends r1_20_2_pre1 {

	public r1_20_2_pre2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.20.2-pre2";
		this.protocolNumber = 1073741973;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 3, "TODO id, byte action").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 4, "TODO stats").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 5, "TODO").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 6, "TODO id, TODO pos, byte progress").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 7, "TODO pos, TODO type, TODO tag").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 8, "TODO pos, byte b0, byte b1, TODO block").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 9, "TODO pos, TODO blockState").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 10, "TODO id, TODO $$1").needsReview("NOTE(unmapped stream call o()); NOTE(unmapped stream call b()); NOTE(helper apply() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 11, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchFinished, 12, "TODO").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchStart, 13, "");
		reg("PLAY", "CLIENTBOUND", PacketType.chunksBiomes, 14, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 15, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "TODO id, TODO $$1, TODO $$2, TODO $$4").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "TODO entries, TODO rootIndex").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 18, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 19, "byte containerId, TODO stateId, TODO items, TODO carriedItem").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 20, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 21, "byte containerId, TODO stateId, short slot, TODO itemStack").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 22, "TODO item, TODO duration").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 23, "TODO, TODO").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "").needsReview("NOTE(helper readPayload() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 25, "TODO, TODO, TODO").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 26, "").needsReview("NOTE(helper Packed.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 27, "TODO reason").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 28, "TODO").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 29, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 30, "double x, double y, double z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 31, "TODO").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 32, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 33, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 34, "TODO, float").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 35, "double newCenterX, double newCenterZ, double oldSize, double newSize, TODO lerpTime, TODO newAbsoluteMaxSize, TODO warningBlocks, TODO warningTime").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 36, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 37, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 38, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 39, "TODO $$1, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(unmapped stream call a()); NOTE(helper readParticle() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 40, "TODO x, TODO z").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 41, "int, byte, TODO, TODO, TODO, TODO, byte, byte, byte").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 42, "TODO mapId, byte scale, byte locked, TODO decorations, byte $$1").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call c()); NOTE(if(($$1 > 0)) -> [Byte $$2, Byte $$3, Byte $$4, TODO(b) $$5] NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 43, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call m()); NOTE(helper MerchantOffers.b() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 44, "TODO $$1, short $$2, short $$3, short $$4, byte $$5").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 45, "TODO $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 46, "TODO $$1, byte $$2, byte $$3, byte $$4").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 47, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 48, "TODO hand").needsReview("NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 49, "TODO containerId, TODO type, TODO title").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 50, "TODO pos, byte isFrontText").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 51, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 52, "long time");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 53, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 54, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 55, "TODO, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call o()); NOTE(unmapped stream call m()); NOTE(unmapped stream call c()); NOTE(helper FilterMask.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 56, "TODO duration").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 57, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 58, "TODO playerId, TODO message").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 59, "TODO").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 60, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 61, "TODO fromAnchor, double x, double y, double z, byte atEntity").needsReview("NOTE(unmapped stream call b()); NOTE(if((this.atEntity)) -> [TODO(m) entity, TODO(b) toAnchor] NOTE(unmapped stream call m()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 62, "double x, double y, double z, float yRot, float xRot, byte, TODO id").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 63, "TODO state, TODO recipes").needsReview("NOTE(unmapped stream call b()); NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call a()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(a) toHighlight] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 64, "TODO entityIds").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 65, "TODO entityId, TODO effect").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 66, "TODO url, TODO hash, byte required, TODO prompt").needsReview("NOTE(unmapped stream call r()); NOTE(unmapped stream call d()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 67, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 68, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 69, "long, TODO $$1").needsReview("NOTE(unmapped stream call m()); NOTE(for($$2 < $$1) -> [TODO(n) $$3] NOTE(unmapped stream call n())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 70, "TODO tab").needsReview("NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 71, "TODO motd, TODO iconBytes, byte enforcesSecureChat").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 72, "TODO text").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 73, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 74, "double oldSize, double newSize, TODO lerpTime").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 75, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 76, "TODO warningDelay").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 77, "TODO warningBlocks").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 78, "TODO cameraId").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 79, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 80, "TODO x, TODO z").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 81, "TODO radius").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 82, "TODO pos, float angle").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 83, "TODO slot, TODO objectiveName").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call r()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 84, "TODO").needsReview("NOTE(unmapped stream call m()); NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 85, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 86, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 87, "TODO entity").needsReview("NOTE(unmapped stream call m()); NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, TODO(q) $$4] NOTE(unmapped stream call q())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 88, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 89, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 90, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call r()); NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(l) displayName, TODO(b) renderType] NOTE(unmapped stream call l()) NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 91, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 92, "TODO name, byte method").needsReview("NOTE(unmapped stream call r()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 93, "TODO owner, TODO method, TODO $$1").needsReview("NOTE(unmapped stream call r()); NOTE(unmapped stream call b()); NOTE(if((this.method != Method.b)) -> [TODO(m) score] NOTE(unmapped stream call m())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 94, "TODO").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 95, "TODO text").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 96, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 97, "TODO text").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 98, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 99, "TODO sound, TODO source, TODO id, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 100, "TODO sound, TODO source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 101, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 102, "byte $$1").needsReview("NOTE(if((($$1 & 1) > 0)) -> [TODO(b) source] NOTE(unmapped stream call b())); NOTE(if((($$1 & 2) > 0)) -> [TODO(s) name] NOTE(unmapped stream call s()))");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 103, "TODO, byte").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 104, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 105, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 106, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 107, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 108, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 109, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 110, "TODO entityId, TODO effect, byte effectAmplifier, TODO effectDurationTicks, byte flags, TODO factorData").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 111, "TODO recipes").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 112, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.addPlayer, "PLAY", "CLIENTBOUND");
	}
}
