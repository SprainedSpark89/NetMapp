package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 21w03a (protocol 1073741835).
 * Diff table: extends {@code r1_16_5_rc1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r21w03a extends r1_16_5_rc1 {

	public r21w03a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "21w03a";
		this.protocolNumber = 1073741835;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addVibrationSignal, 5, "").needsReview("NOTE(helper VibrationPath.a() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 6, "TODO id, byte action").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) ->  NOTE(helper readStat() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC36919255, 8, "TODO pos, TODO, TODO action, byte allGood").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 9, "TODO id, TODO pos, byte progress").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 10, "TODO pos, byte type, TODO tag").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 11, "TODO pos, byte b0, byte b1, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 12, "TODO pos, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 13, "TODO id, TODO operation").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); switch((this.operation)){[TODO(h) name, Float pct, TODO(a) color, TODO(a) overlay, Byte, Float pct, TODO(h) name, TODO(a) color, TODO(a) overlay, Byte] NOTE(unmapped stream call h()) NOTE(unmapped stream call a())}; unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 14, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 15, "TODO message, byte, TODO sender").needsReview("NOTE(unmapped stream call h()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "TODO id, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var7 < var5) -> [TODO(e)] NOTE(unmapped stream call e()) NOTE(?: [TODO(h)] / [])); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "TODO").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 18, "byte containerId, short uid, byte accepted");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 19, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 20, "byte containerId, short").needsReview("NOTE(for(var3 < var2) -> [TODO(n)] NOTE(unmapped stream call n()))");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 21, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 22, "byte containerId, short slot, TODO itemStack").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "TODO, TODO duration").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "TODO identifier").needsReview("NOTE(unmapped stream call p()); NOTE(if((var2 >= 0 && var2 <= 1048576)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 25, "TODO name, TODO source, int x, int y, int z, float volume, float pitch").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 26, "TODO reason").needsReview("NOTE(unmapped stream call h()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 27, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 28, "float x, float y, float z, float power, int count, count * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 29, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 30, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 31, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 32, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 33, "int x, int z, TODO availableSections, TODO heightmaps, TODO biomes, TODO, Bytes, TODO").needsReview("NOTE(unmapped stream call s()); NOTE(unmapped stream call l()); NOTE(unmapped stream call c()); NOTE(unmapped stream call i()); NOTE(for(var4 < var3) -> [TODO(l)] NOTE(unmapped stream call l())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 34, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 35, "int, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 36, "TODO x, TODO z, byte trustEdges, TODO skyYMask, TODO blockYMask, TODO emptySkyYMask, TODO emptyBlockYMask, TODO, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call s()); NOTE(for(var3 < var2) -> [TODO(b)] NOTE(unmapped stream call b())); NOTE(for(var4 < var5) -> [TODO(b)] NOTE(unmapped stream call b())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 37, "int playerId, byte hardcore, byte, byte, TODO, TODO registryHolder, TODO, long seed, TODO maxPlayers, TODO chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(p)] NOTE(unmapped stream call p())); NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 38, "TODO mapId, byte scale, byte locked, byte").needsReview("NOTE(unmapped stream call i()); NOTE(if((var1.readBoolean())) -> [TODO(i)] NOTE(unmapped stream call i()) NOTE(for(var2 < this.decorations.length) -> [TODO(a), Byte, Byte, Byte] NOTE(unmapped stream call a()) NOTE(?: [TODO(h)] / []))); NOTE(if((var7 > 0)) -> [Byte, Byte, Byte, TODO(a)] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 39, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call i()); NOTE(helper MerchantOffers.b() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 40, "short xa, short ya, short za, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 41, "short xa, short ya, short za, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 42, "byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 43, "TODO entityId").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 44, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 45, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 46, "TODO containerId, TODO type, TODO title").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call h()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 47, "TODO pos").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 48, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 49, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 50, "TODO event").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.event == ClientboundPlayerCombatPacket.Event.END_COMBAT)) -> [TODO(i) duration, Integer killerId] NOTE(unmapped stream call i()) else[] NOTE(if((this.event == ClientboundPlayerCombatPacket.Event.ENTITY_DIED)) -> [TODO(i) playerId, Integer killerId, TODO(h) message] NOTE(unmapped stream call i()) NOTE(unmapped stream call h()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 51, "TODO action, TODO").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call i()); NOTE(for(var3 < var2) ->  switch((this.action)){[TODO(k), TODO(e), TODO(i), TODO(i), TODO(i), TODO(k), TODO(i), TODO(k), TODO(i), TODO(k), TODO(k)] NOTE(unmapped stream call k()) NOTE(unmapped stream call e()) NOTE(unmapped stream call i()) NOTE(for(var9 < var8) -> [TODO(e), TODO(e)] NOTE(unmapped stream call e()) NOTE(if((var1.readBoolean())) -> [TODO(e)] NOTE(unmapped stream call e()))) NOTE(if((var1.readBoolean())) -> [TODO(h)] NOTE(unmapped stream call h()))}); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 52, "TODO fromAnchor, double x, double y, double z").needsReview("NOTE(unmapped stream call a()); NOTE(if((var1.readBoolean())) -> [TODO(i) entity, TODO(a) toAnchor] NOTE(unmapped stream call i()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 53, "double x, double y, double z, float yRot, float xRot, byte, TODO id").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 54, "TODO state, TODO").needsReview("NOTE(unmapped stream call a()); NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(p)] NOTE(unmapped stream call p())); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(i)] NOTE(unmapped stream call i()) NOTE(for(var5 < var2) -> [TODO(p)] NOTE(unmapped stream call p()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 55, "TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < this.entityIds.length) -> [TODO(i) entityIds[var2]] NOTE(unmapped stream call i())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 56, "TODO entityId, byte").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 57, "TODO url, TODO hash, byte required").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 58, "TODO, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 59, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 60, "long, byte suppressLightUpdates, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < this.positions.length) -> [TODO(j)] NOTE(unmapped stream call j())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 61, "").needsReview("NOTE(if((var1.readBoolean())) -> [TODO(p) tab] NOTE(unmapped stream call p()))");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 62, "TODO type").needsReview("NOTE(unmapped stream call a()); switch((this.type)){[Double newSize, Double oldSize, Double newSize, TODO(j) lerpTime, Double newCenterX, Double newCenterZ, TODO(i) warningBlocks, TODO(i) warningTime, Double newCenterX, Double newCenterZ, Double oldSize, Double newSize, TODO(j) lerpTime, TODO(i) newAbsoluteMaxSize, TODO(i) warningBlocks, TODO(i) warningTime] NOTE(unmapped stream call j()) NOTE(unmapped stream call i())}; unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 63, "TODO cameraId").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 64, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 65, "TODO x, TODO z").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 66, "TODO radius").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 67, "TODO pos").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 68, "byte slot, TODO objectiveName").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 69, "TODO id").needsReview("NOTE(unmapped stream call i()); NOTE(helper SynchedEntityData.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 70, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 71, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 72, "TODO entity").needsReview("NOTE(unmapped stream call i()); NOTE(do-while(((var3 & -128) != 0)) -> [Byte, TODO(n)] NOTE(unmapped stream call n())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 73, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 74, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 75, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call e()); NOTE(if((this.method == 0 || this.method == 2)) -> [TODO(h) displayName, TODO(a) renderType] NOTE(unmapped stream call h()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 76, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 77, "TODO name, byte method").needsReview("NOTE(unmapped stream call e()); NOTE(if((this.method == 0 || this.method == 2)) -> [TODO(h) displayName, Byte options, TODO(e) nametagVisibility, TODO(e) collisionRule, TODO(a) color, TODO(h) playerPrefix, TODO(h) playerSuffix] NOTE(unmapped stream call h()) NOTE(unmapped stream call e()) NOTE(unmapped stream call a())); NOTE(if((this.method == 0 || this.method == 3 || this.method == 4)) -> [TODO(i)] NOTE(unmapped stream call i()) NOTE(for(var3 < var2) -> [TODO(e)] NOTE(unmapped stream call e()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 78, "TODO owner, TODO method, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); NOTE(if((this.method != Method.b)) -> [TODO(i) score] NOTE(unmapped stream call i())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 79, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 80, "TODO type").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.type == ClientboundSetTitlesPacket.Type.TITLE || this.type == ClientboundSetTitlesPacket.Type.SUBTITLE || this.type == ClientboundSetTitlesPacket.Type.ACTIONBAR)) -> [TODO(h) text] NOTE(unmapped stream call h())); NOTE(if((this.type == ClientboundSetTitlesPacket.Type.TIMES)) -> [Integer fadeInTime, Integer stayTime, Integer fadeOutTime]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 81, "TODO, TODO source, TODO id, float volume, float pitch").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 82, "TODO, TODO source, int x, int y, int z, float volume, float pitch").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 83, "byte").needsReview("NOTE(if(((var2 & 1) > 0)) -> [TODO(a) source] NOTE(unmapped stream call a())); NOTE(if(((var2 & 2) > 0)) -> [TODO(p) name] NOTE(unmapped stream call p()))");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 84, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call h()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 85, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 86, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 87, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 88, "byte reset, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(p)] NOTE(unmapped stream call p()) NOTE(helper Builder.b() consumes stream data)); NOTE(for(var8 < var2) -> [TODO(p)] NOTE(unmapped stream call p())); NOTE(for(var9 < var2) -> [TODO(p)] NOTE(unmapped stream call p()) NOTE(helper AdvancementProgress.b() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 89, "TODO entityId, int").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(p), Double, TODO(i)] NOTE(unmapped stream call p()) NOTE(unmapped stream call i()) NOTE(for(var10 < var9) -> [TODO(k), Double, Byte] NOTE(unmapped stream call k()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 90, "TODO entityId, byte effectId, byte effectAmplifier, TODO effectDurationTicks, byte flags").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 91, "TODO").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 92, "TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(p)] NOTE(unmapped stream call p()) NOTE(helper NetworkPayload.b() consumes stream data)); unresolved field in args");
	}
}
