package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.15.2 (protocol 578).
 * Diff table: extends {@code r1_15_2_pre2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_15_2 extends r1_15_2_pre2 {

	public r1_15_2(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.15.2";
		this.protocolNumber = 578;

		// HANDSHAKE / SERVERBOUND
		reg("HANDSHAKE", "SERVERBOUND", PacketType.handshake, 0, "TODO protocolVersion, TODO hostName, short port, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call e()); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 0, "TODO id, TODO uuid, TODO, double x, double y, double z, byte xRot, byte yRot, int data, short xa, short ya, short za").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addExperienceOrb, 1, "TODO id, double x, double y, double z, short value").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addGlobalEntity, 2, "TODO id, byte type, double x, double y, double z").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addMob, 3, "TODO id, TODO uuid, TODO type, double x, double y, double z, byte yRot, byte xRot, byte yHeadRot, short xd, short yd, short zd").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addPainting, 4, "TODO id, TODO uuid, TODO motive, TODO pos, byte").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call k()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 5, "TODO entityId, TODO playerId, double x, double y, double z, byte yRot, byte xRot").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 6, "TODO id, byte action").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) ->  NOTE(helper readStat() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC36919255, 8, "TODO pos, TODO, TODO action, byte allGood").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 9, "TODO id, TODO pos, byte progress").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 10, "TODO pos, byte type, TODO tag").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 11, "TODO pos, byte b0, byte b1, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 12, "TODO pos, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 13, "TODO id, TODO operation").needsReview("NOTE(unmapped stream call k()); NOTE(unmapped stream call a()); switch((this.operation)){[TODO(h) name, Float pct, TODO(a) color, TODO(a) overlay, Byte, Float pct, TODO(h) name, TODO(a) color, TODO(a) overlay, Byte] NOTE(unmapped stream call h()) NOTE(unmapped stream call a())}; unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 15, "TODO message, byte").needsReview("NOTE(unmapped stream call h()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 16, "int, int, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < this.updates.length) -> [Short, TODO(i)] NOTE(unmapped stream call i())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 17, "TODO id, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var7 < var5) -> [TODO(e)] NOTE(unmapped stream call e()) NOTE(?: [TODO(h)] / [])); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 18, "TODO").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 21, "byte containerId, short").needsReview("NOTE(for(var3 < var2) -> [TODO(m)] NOTE(unmapped stream call m()))");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 23, "byte containerId, short slot, TODO itemStack").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 24, "TODO, TODO duration").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "TODO identifier").needsReview("NOTE(unmapped stream call o()); NOTE(if((var2 >= 0 && var2 <= 1048576)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 26, "TODO name, TODO source, int x, int y, int z, float volume, float pitch").needsReview("NOTE(unmapped stream call o()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 27, "TODO reason").needsReview("NOTE(unmapped stream call h()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 32, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 34, "int x, int z, byte fullChunk, TODO availableSections, TODO heightmaps, TODO, Bytes, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call l()); NOTE(for(var4 < var3) -> [TODO(l)] NOTE(unmapped stream call l())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 35, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 37, "TODO x, TODO z, TODO skyYMask, TODO blockYMask, TODO emptySkyYMask, TODO emptyBlockYMask").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < 18) ->  NOTE(if(((this.skyYMask & 1 << var2) != 0)) -> [TODO(b)] NOTE(unmapped stream call b()))); NOTE(for(var3 < 18) ->  NOTE(if(((this.blockYMask & 1 << var3) != 0)) -> [TODO(b)] NOTE(unmapped stream call b()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int playerId, byte, int, long seed, byte maxPlayers, TODO, TODO chunkRadius, byte reducedDebugInfo, byte showDeathScreen").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 39, "TODO mapId, byte scale, byte trackingPosition, byte locked, TODO, byte width").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < this.decorations.length) -> [TODO(a), Byte, Byte, Byte] NOTE(unmapped stream call a()) NOTE(?: [TODO(h)] / [])); NOTE(if((this.width > 0)) -> [Byte height, Byte startX, Byte startY, TODO(a) mapColors] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 40, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call i()); NOTE(helper MerchantOffers.b() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 44, "TODO entityId").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 46, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 47, "TODO containerId, TODO type, TODO title").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call h()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 48, "TODO pos").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 49, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 51, "TODO event").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.event == ClientboundPlayerCombatPacket.Event.END_COMBAT)) -> [TODO(i) duration, Integer killerId] NOTE(unmapped stream call i()) else[] NOTE(if((this.event == ClientboundPlayerCombatPacket.Event.ENTITY_DIED)) -> [TODO(i) playerId, Integer killerId, TODO(h) message] NOTE(unmapped stream call i()) NOTE(unmapped stream call h()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 52, "TODO action, TODO").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call i()); NOTE(for(var3 < var2) ->  switch((this.action)){[TODO(k), TODO(e), TODO(i), TODO(i), TODO(i), TODO(k), TODO(i), TODO(k), TODO(i), TODO(k), TODO(k)] NOTE(unmapped stream call k()) NOTE(unmapped stream call e()) NOTE(unmapped stream call i()) NOTE(for(var9 < var8) -> [TODO(e), TODO(e)] NOTE(unmapped stream call e()) NOTE(if((var1.readBoolean())) -> [TODO(e)] NOTE(unmapped stream call e()))) NOTE(if((var1.readBoolean())) -> [TODO(h)] NOTE(unmapped stream call h()))}); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 53, "TODO fromAnchor, double x, double y, double z").needsReview("NOTE(unmapped stream call a()); NOTE(if((var1.readBoolean())) -> [TODO(i) entity, TODO(a) toAnchor] NOTE(unmapped stream call i()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 54, "double x, double y, double z, float yRot, float xRot, byte, TODO id").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 55, "TODO state, byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable, TODO").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(o)] NOTE(unmapped stream call o())); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(i)] NOTE(unmapped stream call i()) NOTE(for(var5 < var2) -> [TODO(o)] NOTE(unmapped stream call o()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 56, "TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < this.entityIds.length) -> [TODO(i) entityIds[var2]] NOTE(unmapped stream call i())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 57, "TODO entityId, byte").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 58, "TODO url, TODO hash").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 59, "int, long seed, byte, TODO").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 60, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 61, "").needsReview("NOTE(if((var1.readBoolean())) -> [TODO(o) tab] NOTE(unmapped stream call o()))");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 62, "TODO type").needsReview("NOTE(unmapped stream call a()); switch((this.type)){[Double newSize, Double oldSize, Double newSize, TODO(j) lerpTime, Double newCenterX, Double newCenterZ, TODO(i) warningBlocks, TODO(i) warningTime, Double newCenterX, Double newCenterZ, Double oldSize, Double newSize, TODO(j) lerpTime, TODO(i) newAbsoluteMaxSize, TODO(i) warningBlocks, TODO(i) warningTime] NOTE(unmapped stream call j()) NOTE(unmapped stream call i())}; unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 63, "TODO cameraId").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 65, "TODO x, TODO z").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 66, "TODO radius").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 67, "byte slot, TODO objectiveName").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 68, "TODO id").needsReview("NOTE(unmapped stream call i()); NOTE(helper SynchedEntityData.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 70, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 71, "TODO entity, TODO slot, TODO itemStack").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 72, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 73, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 74, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call e()); NOTE(if((this.method == 0 || this.method == 2)) -> [TODO(h) displayName, TODO(a) renderType] NOTE(unmapped stream call h()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 75, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call b()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 76, "TODO name, byte method").needsReview("NOTE(unmapped stream call e()); NOTE(if((this.method == 0 || this.method == 2)) -> [TODO(h) displayName, Byte options, TODO(e) nametagVisibility, TODO(e) collisionRule, TODO(a) color, TODO(h) playerPrefix, TODO(h) playerSuffix] NOTE(unmapped stream call h()) NOTE(unmapped stream call e()) NOTE(unmapped stream call a())); NOTE(if((this.method == 0 || this.method == 3 || this.method == 4)) -> [TODO(i)] NOTE(unmapped stream call i()) NOTE(for(var3 < var2) -> [TODO(e)] NOTE(unmapped stream call e()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 77, "TODO owner, TODO method, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); NOTE(if((this.method != Method.b)) -> [TODO(i) score] NOTE(unmapped stream call i())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 78, "TODO pos").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 80, "TODO type").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.type == ClientboundSetTitlesPacket.Type.TITLE || this.type == ClientboundSetTitlesPacket.Type.SUBTITLE || this.type == ClientboundSetTitlesPacket.Type.ACTIONBAR)) -> [TODO(h) text] NOTE(unmapped stream call h())); NOTE(if((this.type == ClientboundSetTitlesPacket.Type.TIMES)) -> [Integer fadeInTime, Integer stayTime, Integer fadeOutTime]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 81, "TODO, TODO source, TODO id, float volume, float pitch").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 82, "TODO, TODO source, int x, int y, int z, float volume, float pitch").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 83, "byte").needsReview("NOTE(if(((var2 & 1) > 0)) -> [TODO(a) source] NOTE(unmapped stream call a())); NOTE(if(((var2 & 2) > 0)) -> [TODO(o) name] NOTE(unmapped stream call o()))");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 84, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call h()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 85, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 86, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 87, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 88, "byte reset, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(o)] NOTE(unmapped stream call o()) NOTE(helper Builder.b() consumes stream data)); NOTE(for(var8 < var2) -> [TODO(o)] NOTE(unmapped stream call o())); NOTE(for(var9 < var2) -> [TODO(o)] NOTE(unmapped stream call o()) NOTE(helper AdvancementProgress.b() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 89, "TODO entityId, int").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(e), Double, TODO(i)] NOTE(unmapped stream call e()) NOTE(unmapped stream call i()) NOTE(for(var9 < var8) -> [TODO(k), Double, Byte] NOTE(unmapped stream call k()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 90, "TODO entityId, byte effectId, byte effectAmplifier, TODO effectDurationTicks, byte flags").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 91, "TODO").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 92, "").needsReview("NOTE(helper TagManager.b() consumes stream data)");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.acceptTeleport, 0, "TODO id").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryBlockEntityNbt, 1, "TODO transactionId, TODO pos").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 3, "TODO message").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 4, "TODO action").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 5, "TODO language, byte viewDistance, TODO chatVisibility, byte chatColors, byte modelCustomisation, TODO mainHand").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 6, "TODO id, TODO command").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 9, "byte containerId, short slotNum, byte buttonNum, short uid, TODO clickType, TODO itemStack").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 11, "TODO identifier").needsReview("NOTE(unmapped stream call o()); NOTE(if((var2 >= 0 && var2 <= 32767)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 12, "TODO book, byte signing, TODO hand").needsReview("NOTE(unmapped stream call m()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 13, "TODO transactionId, TODO entityId").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 14, "TODO entityId, TODO action").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); NOTE(if((this.action == ServerboundInteractPacket.Action.INTERACT_AT)) -> [Float, Float, Float]); NOTE(if((this.action == ServerboundInteractPacket.Action.INTERACT || this.action == ServerboundInteractPacket.Action.INTERACT_AT)) -> [TODO(a) hand] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 23, "TODO slot").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 24, "byte containerId, TODO recipe, byte shiftDown").needsReview("NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 26, "TODO action, TODO pos, byte").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 27, "TODO id, TODO action, TODO data").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 29, "TODO purpose").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.purpose == ServerboundRecipeBookUpdatePacket.Purpose.SHOWN)) -> [TODO(o) recipe] NOTE(unmapped stream call o()) else[] NOTE(if((this.purpose == ServerboundRecipeBookUpdatePacket.Purpose.SETTINGS)) -> [Byte guiOpen, Byte filteringCraftable, Byte furnaceGuiOpen, Byte furnaceFilteringCraftable, Byte blastFurnaceGuiOpen, Byte blastFurnaceFilteringCraftable, Byte smokerGuiOpen, Byte smokerFilteringCraftable])); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 30, "TODO name").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 31, "TODO action").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 32, "TODO action").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(o) tab] NOTE(unmapped stream call o())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 33, "TODO item").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 34, "TODO primary, TODO secondary").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 36, "TODO pos, TODO command, TODO mode, byte").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 37, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 38, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 39, "TODO pos, TODO attachementType, TODO targetPool, TODO finalState").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 40, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 41, "TODO pos").needsReview("NOTE(unmapped stream call e()); NOTE(for(var2 < 4) -> [TODO(e) lines[var2]] NOTE(unmapped stream call e())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 42, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 43, "TODO uuid").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 44, "TODO hand, TODO blockHit").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 45, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// STATUS / CLIENTBOUND
		reg("STATUS", "CLIENTBOUND", PacketType.serverStatus, 0, "TODO").needsReview("NOTE(unmapped stream call e()); unresolved field in args");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginFail, 0, "TODO").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "TODO serverId, TODO, TODO nonce").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "TODO, TODO").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.compressionThreshold, 3, "TODO compressionThreshold").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.loginCustomPayload, 4, "TODO transactionId, TODO identifier").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call o()); NOTE(if((var2 >= 0 && var2 <= 1048576)) -> [Bytes]); unresolved field in args");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.hello, 0, "TODO").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "TODO keybytes, TODO nonce").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("LOGIN", "SERVERBOUND", PacketType.loginCustomPayload, 2, "TODO transactionId").needsReview("NOTE(unmapped stream call i()); NOTE(if((var1.readBoolean())) -> [Bytes]); unresolved field in args");
	}
}
