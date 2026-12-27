package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w28a (protocol 740).
 * Diff table: extends {@code r20w27a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w28a extends r20w27a {

	public r20w28a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w28a";
		this.protocolNumber = 740;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 15, "TODO id, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var7 < var5) -> [TODO(e)] NOTE(unmapped stream call e()) NOTE(?: [TODO(h)] / [])); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 16, "TODO").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 17, "byte containerId, short uid, byte accepted");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 18, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 19, "byte containerId, short").needsReview("NOTE(for(var3 < var2) -> [TODO(n)] NOTE(unmapped stream call n()))");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 20, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 21, "byte containerId, short slot, TODO itemStack").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 22, "TODO, TODO duration").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 23, "TODO identifier").needsReview("NOTE(unmapped stream call p()); NOTE(if((var2 >= 0 && var2 <= 1048576)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 24, "TODO name, TODO source, int x, int y, int z, float volume, float pitch").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 25, "TODO reason").needsReview("NOTE(unmapped stream call h()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 26, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 27, "float x, float y, float z, float power, int count, count * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 28, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 29, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 30, "byte containerId, TODO size, int entityId").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 31, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int x, int z, byte fullChunk, byte forgetOldData, TODO availableSections, TODO heightmaps, TODO, Bytes, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call l()); NOTE(if((this.fullChunk)) -> [TODO(c) biomes] NOTE(unmapped stream call c())); NOTE(for(var4 < var3) -> [TODO(l)] NOTE(unmapped stream call l())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 33, "int type, TODO pos, int data, byte globalEvent").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 34, "int, byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 35, "TODO x, TODO z, byte trustEdges, TODO skyYMask, TODO blockYMask, TODO emptySkyYMask, TODO emptyBlockYMask").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < 18) ->  NOTE(if(((this.skyYMask & 1 << var2) != 0)) -> [TODO(b)] NOTE(unmapped stream call b()))); NOTE(for(var3 < 18) ->  NOTE(if(((this.blockYMask & 1 << var3) != 0)) -> [TODO(b)] NOTE(unmapped stream call b()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 36, "int playerId, byte hardcore, byte, byte, TODO, TODO registryHolder, TODO, TODO, long seed, TODO maxPlayers, TODO chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(p)] NOTE(unmapped stream call p())); NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 37, "TODO mapId, byte scale, byte trackingPosition, byte locked, TODO, byte width").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < this.decorations.length) -> [TODO(a), Byte, Byte, Byte] NOTE(unmapped stream call a()) NOTE(?: [TODO(h)] / [])); NOTE(if((this.width > 0)) -> [Byte height, Byte startX, Byte startY, TODO(a) mapColors] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 38, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call i()); NOTE(helper MerchantOffers.b() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 39, "short xa, short ya, short za, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 40, "short xa, short ya, short za, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 41, "byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 42, "TODO entityId").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 43, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 44, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 45, "TODO containerId, TODO type, TODO title").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call h()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 46, "TODO pos").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 47, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 48, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 49, "TODO event").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.event == ClientboundPlayerCombatPacket.Event.END_COMBAT)) -> [TODO(i) duration, Integer killerId] NOTE(unmapped stream call i()) else[] NOTE(if((this.event == ClientboundPlayerCombatPacket.Event.ENTITY_DIED)) -> [TODO(i) playerId, Integer killerId, TODO(h) message] NOTE(unmapped stream call i()) NOTE(unmapped stream call h()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 50, "TODO action, TODO").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call i()); NOTE(for(var3 < var2) ->  switch((this.action)){[TODO(k), TODO(e), TODO(i), TODO(i), TODO(i), TODO(k), TODO(i), TODO(k), TODO(i), TODO(k), TODO(k)] NOTE(unmapped stream call k()) NOTE(unmapped stream call e()) NOTE(unmapped stream call i()) NOTE(for(var9 < var8) -> [TODO(e), TODO(e)] NOTE(unmapped stream call e()) NOTE(if((var1.readBoolean())) -> [TODO(e)] NOTE(unmapped stream call e()))) NOTE(if((var1.readBoolean())) -> [TODO(h)] NOTE(unmapped stream call h()))}); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 51, "TODO fromAnchor, double x, double y, double z").needsReview("NOTE(unmapped stream call a()); NOTE(if((var1.readBoolean())) -> [TODO(i) entity, TODO(a) toAnchor] NOTE(unmapped stream call i()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 52, "double x, double y, double z, float yRot, float xRot, byte, TODO id").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 53, "TODO state, TODO").needsReview("NOTE(unmapped stream call a()); NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(p)] NOTE(unmapped stream call p())); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(i)] NOTE(unmapped stream call i()) NOTE(for(var5 < var2) -> [TODO(p)] NOTE(unmapped stream call p()))); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 54, "TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var2 < this.entityIds.length) -> [TODO(i) entityIds[var2]] NOTE(unmapped stream call i())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 55, "TODO entityId, byte").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 56, "TODO url, TODO hash").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 57, "TODO, TODO, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 58, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 59, "long, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < this.positions.length) -> [TODO(j)] NOTE(unmapped stream call j())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 60, "").needsReview("NOTE(if((var1.readBoolean())) -> [TODO(p) tab] NOTE(unmapped stream call p()))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 71, "TODO entity").needsReview("NOTE(unmapped stream call i()); NOTE(do-while(((var3 & -128) != 0)) -> [Byte, TODO(n)] NOTE(unmapped stream call n())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 82, "byte").needsReview("NOTE(if(((var2 & 1) > 0)) -> [TODO(a) source] NOTE(unmapped stream call a())); NOTE(if(((var2 & 2) > 0)) -> [TODO(p) name] NOTE(unmapped stream call p()))");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 87, "byte reset, TODO, TODO, TODO").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(p)] NOTE(unmapped stream call p()) NOTE(helper Builder.b() consumes stream data)); NOTE(for(var8 < var2) -> [TODO(p)] NOTE(unmapped stream call p())); NOTE(for(var9 < var2) -> [TODO(p)] NOTE(unmapped stream call p()) NOTE(helper AdvancementProgress.b() consumes stream data)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 88, "TODO entityId, int").needsReview("NOTE(unmapped stream call i()); NOTE(for(var3 < var2) -> [TODO(p), Double, TODO(i)] NOTE(unmapped stream call p()) NOTE(unmapped stream call i()) NOTE(for(var10 < var9) -> [TODO(k), Double, Byte] NOTE(unmapped stream call k()))); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 9, "byte containerId, short slotNum, byte buttonNum, short uid, TODO clickType, TODO itemStack").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 11, "TODO identifier").needsReview("NOTE(unmapped stream call p()); NOTE(if((var2 >= 0 && var2 <= 32767)) -> [Bytes]); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 12, "TODO book, byte signing, TODO hand").needsReview("NOTE(unmapped stream call n()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 25, "byte containerId, TODO recipe, byte shiftDown").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 31, "TODO recipe").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 34, "TODO action").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(p) tab] NOTE(unmapped stream call p())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 40, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped stream call n()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 41, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 46, "TODO hand, TODO blockHit").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call r()); unresolved field in args");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginCustomPayload, 4, "TODO transactionId, TODO identifier").needsReview("NOTE(unmapped stream call i()); NOTE(unmapped stream call p()); NOTE(if((var2 >= 0 && var2 <= 1048576)) -> [Bytes]); unresolved field in args");
	}
}
