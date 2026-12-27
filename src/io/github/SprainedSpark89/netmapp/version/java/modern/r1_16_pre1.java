package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.16-pre1 (protocol 721).
 * Diff table: extends {@code r20w22a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_16_pre1 extends r20w22a {

	public r1_16_pre1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.16-pre1";
		this.protocolNumber = 721;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addMob, 2, "TODO id, TODO uuid, TODO type, double x, double y, double z, byte yRot, byte xRot, byte yHeadRot, short xd, short yd, short zd").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addPainting, 3, "TODO id, TODO uuid, TODO motive, TODO pos, byte").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call k()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 4, "TODO entityId, TODO playerId, double x, double y, double z, byte yRot, byte xRot").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 5, "TODO id, byte action").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 6, "TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) ->  NOTE(helper readStat() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC36919255, 7, "TODO pos, TODO, TODO action, byte allGood").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 8, "TODO id, TODO pos, byte progress").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 9, "TODO pos, byte type, TODO tag").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 10, "TODO pos, byte b0, byte b1, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 11, "TODO pos, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 12, "TODO id, TODO operation").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); switch((this.operation)){[TODO(h) name, Float pct, TODO(a) color, TODO(a) overlay, Byte, Float pct, TODO(h) name, TODO(a) color, TODO(a) overlay, Byte] NOTE(unmapped stream call h()) NOTE(unmapped stream call a())}; unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 13, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 14, "TODO message, byte, TODO sender").needsReview("NOTE(unmapped stream call h()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 15, "int, int, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < this.updates.length) -> [Short, TODO(i)] NOTE(unmapped stream call i())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "TODO id, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var7 < var5) -> [TODO(e)] NOTE(unmapped stream call e()) NOTE(?: [TODO(h)] / [])); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "TODO").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 18, "byte containerId, short uid, byte accepted");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 19, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 20, "byte containerId, short").needsReview("NOTE(for(var3 < var2) -> [TODO(m)] NOTE(unmapped stream call m()))");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 21, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 22, "byte containerId, short slot, TODO itemStack").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "TODO, TODO duration").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "TODO identifier").needsReview("NOTE(unmapped stream call o()); NOTE(if((var2 >= 0 && var2 <= 1048576)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 25, "TODO name, TODO source, int x, int y, int z, float volume, float pitch").needsReview("NOTE(unmapped stream call o()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 26, "TODO reason").needsReview("NOTE(unmapped stream call h()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 27, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 28, "float x, float y, float z, float power, int count, count * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 29, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 30, "byte event, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 31, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 32, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int x, int z, byte fullChunk, TODO availableSections, TODO heightmaps, TODO, Bytes, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call l()); NOTE(for(var4 < var3) -> [TODO(l)] NOTE(unmapped stream call l())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 34, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 35, "int, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 36, "TODO x, TODO z, TODO skyYMask, TODO blockYMask, TODO emptySkyYMask, TODO emptyBlockYMask").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < 18) ->  NOTE(if(((this.skyYMask & 1 << var2) != 0)) -> [TODO(b)] NOTE(unmapped stream call b()))); NOTE(for(var3 < 18) ->  NOTE(if(((this.blockYMask & 1 << var3) != 0)) -> [TODO(b)] NOTE(unmapped stream call b()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 37, "int playerId, byte, TODO, TODO registryHolder, TODO, TODO, long seed, byte maxPlayers, TODO chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat").needsReview("NOTE(unmapped stream call i()); NOTE(for(var4 < var3) -> [TODO(o)] NOTE(unmapped stream call o())); NOTE(unmapped stream call a()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 38, "TODO mapId, byte scale, byte trackingPosition, byte locked, TODO, byte width").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < this.decorations.length) -> [TODO(a), Byte, Byte, Byte] NOTE(unmapped stream call a()) NOTE(?: [TODO(h)] / [])); NOTE(if((this.width > 0)) -> [Byte height, Byte startX, Byte startY, TODO(a) mapColors] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 39, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call i()); NOTE(helper MerchantOffers.b() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 40, "short xa, short ya, short za, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 41, "short xa, short ya, short za, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 42, "byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 43, "TODO entityId").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 44, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 45, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 46, "TODO containerId, TODO type, TODO title").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call h()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 47, "TODO pos").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 48, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 49, "byte, float, float");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 50, "TODO event").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.event == ClientboundPlayerCombatPacket.Event.END_COMBAT)) -> [TODO(i) duration, Integer killerId] NOTE(unmapped stream call i()) else[] NOTE(if((this.event == ClientboundPlayerCombatPacket.Event.ENTITY_DIED)) -> [TODO(i) playerId, Integer killerId, TODO(h) message] NOTE(unmapped stream call i()) NOTE(unmapped stream call h()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 51, "TODO action, TODO").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call i()); NOTE(for(var3 < var2) ->  switch((this.action)){[TODO(k), TODO(e), TODO(i), TODO(i), TODO(i), TODO(k), TODO(i), TODO(k), TODO(i), TODO(k), TODO(k)] NOTE(unmapped stream call k()) NOTE(unmapped stream call e()) NOTE(unmapped stream call i()) NOTE(for(var9 < var8) -> [TODO(e), TODO(e)] NOTE(unmapped stream call e()) NOTE(if((var1.readBoolean())) -> [TODO(e)] NOTE(unmapped stream call e()))) NOTE(if((var1.readBoolean())) -> [TODO(h)] NOTE(unmapped stream call h()))}); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 52, "TODO fromAnchor, double x, double y, double z").needsReview("NOTE(unmapped stream call a()); NOTE(if((var1.readBoolean())) -> [TODO(i) entity, TODO(a) toAnchor] NOTE(unmapped stream call i()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 53, "double x, double y, double z, float yRot, float xRot, byte, TODO id").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 54, "TODO state, byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable, TODO").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(o)] NOTE(unmapped stream call o())); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(i)] NOTE(unmapped stream call i()) NOTE(for(var5 < var2) -> [TODO(o)] NOTE(unmapped stream call o()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 55, "TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < this.entityIds.length) -> [TODO(i) entityIds[var2]] NOTE(unmapped stream call i())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 56, "TODO entityId, byte").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 57, "TODO url, TODO hash").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 58, "TODO, TODO, long seed, byte, byte isDebug, byte isFlat, byte keepAllPlayerData").needsReview("NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 59, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 60, "").needsReview("NOTE(if((var1.readBoolean())) -> [TODO(o) tab] NOTE(unmapped stream call o()))");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 61, "TODO type").needsReview("NOTE(unmapped stream call a()); switch((this.type)){[Double newSize, Double oldSize, Double newSize, TODO(j) lerpTime, Double newCenterX, Double newCenterZ, TODO(i) warningBlocks, TODO(i) warningTime, Double newCenterX, Double newCenterZ, Double oldSize, Double newSize, TODO(j) lerpTime, TODO(i) newAbsoluteMaxSize, TODO(i) warningBlocks, TODO(i) warningTime] NOTE(unmapped stream call j()) NOTE(unmapped stream call i())}; unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 62, "TODO cameraId").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 63, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 64, "TODO x, TODO z").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 65, "TODO radius").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 66, "TODO pos").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 67, "byte slot, TODO objectiveName").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 68, "TODO id").needsReview("NOTE(unmapped stream call i()); NOTE(helper SynchedEntityData.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 69, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 70, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 71, "TODO entity, TODO slot, TODO itemStack").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 72, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 73, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 74, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call e()); NOTE(if((this.method == 0 || this.method == 2)) -> [TODO(h) displayName, TODO(a) renderType] NOTE(unmapped stream call h()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 75, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 76, "TODO name, byte method").needsReview("NOTE(unmapped stream call e()); NOTE(if((this.method == 0 || this.method == 2)) -> [TODO(h) displayName, Byte options, TODO(e) nametagVisibility, TODO(e) collisionRule, TODO(a) color, TODO(h) playerPrefix, TODO(h) playerSuffix] NOTE(unmapped stream call h()) NOTE(unmapped stream call e()) NOTE(unmapped stream call a())); NOTE(if((this.method == 0 || this.method == 3 || this.method == 4)) -> [TODO(i)] NOTE(unmapped stream call i()) NOTE(for(var3 < var2) -> [TODO(e)] NOTE(unmapped stream call e()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 77, "TODO owner, TODO method, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); NOTE(if((this.method != Method.b)) -> [TODO(i) score] NOTE(unmapped stream call i())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 78, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 79, "TODO type").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.type == ClientboundSetTitlesPacket.Type.TITLE || this.type == ClientboundSetTitlesPacket.Type.SUBTITLE || this.type == ClientboundSetTitlesPacket.Type.ACTIONBAR)) -> [TODO(h) text] NOTE(unmapped stream call h())); NOTE(if((this.type == ClientboundSetTitlesPacket.Type.TIMES)) -> [Integer fadeInTime, Integer stayTime, Integer fadeOutTime]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 80, "TODO, TODO source, TODO id, float volume, float pitch").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 81, "TODO, TODO source, int x, int y, int z, float volume, float pitch").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 82, "byte").needsReview("NOTE(if(((var2 & 1) > 0)) -> [TODO(a) source] NOTE(unmapped stream call a())); NOTE(if(((var2 & 2) > 0)) -> [TODO(o) name] NOTE(unmapped stream call o()))");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 83, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call h()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 84, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 85, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 86, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 87, "byte reset, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(o)] NOTE(unmapped stream call o()) NOTE(helper Builder.b() consumes stream data)); NOTE(for(var8 < var2) -> [TODO(o)] NOTE(unmapped stream call o())); NOTE(for(var9 < var2) -> [TODO(o)] NOTE(unmapped stream call o()) NOTE(helper AdvancementProgress.b() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 88, "TODO entityId, int").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(o), Double, TODO(i)] NOTE(unmapped stream call o()) NOTE(unmapped stream call i()) NOTE(for(var10 < var9) -> [TODO(k), Double, Byte] NOTE(unmapped stream call k()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 89, "TODO entityId, byte effectId, byte effectAmplifier, TODO effectDurationTicks, byte flags").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 90, "TODO").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 91, "").needsReview("NOTE(helper TagManager.b() consumes stream data)");

		// present in the parent, gone in this version
		unreg(PacketType.addGlobalEntity, "PLAY", "CLIENTBOUND");
	}
}
