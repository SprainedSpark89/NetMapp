package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 21w19a (protocol 1073741851).
 * Diff table: extends {@code r21w18a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r21w19a extends r21w18a {

	public r21w19a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "21w19a";
		this.protocolNumber = 1073741851;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 48, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 49, "byte containerId, TODO recipe").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 50, "byte, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 51, "TODO duration, int killerId").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 52, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 53, "TODO playerId, int killerId, TODO message").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 54, "TODO action, TODO entries").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 55, "TODO fromAnchor, double x, double y, double z, byte atEntity").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.atEntity)) -> [TODO(j) entity, TODO(a) toAnchor] NOTE(unmapped stream call j()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 56, "double x, double y, double z, float yRot, float xRot, byte, TODO id, byte dismountVehicle").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 57, "TODO state, TODO recipes").needsReview("NOTE(unmapped stream call a()); NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(a) toHighlight] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownClientboundRemoveEntityPacket, 58, "TODO entityId").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 59, "TODO entityId, byte").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 60, "TODO url, TODO hash, byte required").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call e()); NOTE(if((var1.readBoolean())) -> [TODO(i) prompt] NOTE(unmapped stream call i())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 61, "TODO, long seed, byte, byte, byte isDebug, byte isFlat, byte keepAllPlayerData").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 62, "TODO entityId, byte yHeadRot").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 63, "long, byte suppressLightUpdates, TODO").needsReview("NOTE(unmapped stream call j()); NOTE(for(var3 < var2) -> [TODO(k)] NOTE(unmapped stream call k())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 64, "").needsReview("NOTE(if((var1.readBoolean())) -> [TODO(q) tab] NOTE(unmapped stream call q()))");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 65, "TODO text").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 66, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 67, "double oldSize, double newSize, TODO lerpTime").needsReview("NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 68, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 69, "TODO warningDelay").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 70, "TODO warningBlocks").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 71, "TODO cameraId").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 72, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 73, "TODO x, TODO z").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 74, "TODO radius").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 75, "TODO pos, float angle").needsReview("NOTE(unmapped stream call f()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 76, "byte slot, TODO objectiveName").needsReview("NOTE(unmapped stream call e()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 77, "TODO id").needsReview("NOTE(unmapped stream call j()); NOTE(helper SynchedEntityData.a() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 78, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 79, "TODO id, short xa, short ya, short za").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 80, "TODO entity").needsReview("NOTE(unmapped stream call j()); NOTE(do-while(((var3 & -128) != 0)) -> [Byte, TODO(o)] NOTE(unmapped stream call o())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 81, "float experienceProgress, TODO experienceLevel, TODO totalExperience").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 82, "float health, TODO food, float saturation").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 83, "TODO objectiveName, byte method").needsReview("NOTE(unmapped stream call e()); NOTE(if((this.method != 0 && this.method != 2)) -> else[TODO(i) displayName, TODO(a) renderType] NOTE(unmapped stream call i()) NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 84, "TODO vehicle, TODO passengers").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 85, "TODO name, byte method").needsReview("NOTE(unmapped stream call e()); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(a) players] NOTE(unmapped stream call a())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 86, "TODO owner, TODO method, TODO").needsReview("NOTE(unmapped stream call e()); NOTE(unmapped stream call a()); NOTE(if((this.method != Method.b)) -> [TODO(j) score] NOTE(unmapped stream call j())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 87, "TODO text").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 88, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 89, "TODO text").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 90, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 91, "TODO, TODO source, TODO id, float volume, float pitch").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 92, "TODO, TODO source, int x, int y, int z, float volume, float pitch").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 93, "byte").needsReview("NOTE(if(((var2 & 1) > 0)) -> [TODO(a) source] NOTE(unmapped stream call a())); NOTE(if(((var2 & 2) > 0)) -> [TODO(q) name] NOTE(unmapped stream call q()))");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 94, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call i()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 95, "TODO transactionId, TODO tag").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call m()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 96, "TODO itemId, TODO playerId, TODO amount").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 97, "TODO id, double x, double y, double z, byte yRot, byte xRot, byte onGround").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 98, "byte reset, TODO added, TODO removed, TODO progress").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 99, "TODO entityId, TODO attributes").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 100, "TODO entityId, byte effectId, byte effectAmplifier, TODO effectDurationTicks, byte flags").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 101, "TODO recipes").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 102, "TODO tags").needsReview("NOTE(unmapped stream call a()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.pong, 29, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 30, "TODO bookType, byte isOpen, byte isFiltering").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 31, "TODO recipe").needsReview("NOTE(unmapped stream call q()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 32, "TODO name").needsReview("NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 33, "TODO action").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 34, "TODO action").needsReview("NOTE(unmapped stream call a()); NOTE(if((this.action == ServerboundSeenAdvancementsPacket.Action.OPENED_TAB)) -> [TODO(q) tab] NOTE(unmapped stream call q())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 35, "TODO item").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 36, "TODO primary, TODO secondary").needsReview("NOTE(unmapped stream call j()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 37, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 38, "TODO pos, TODO command, TODO mode, byte").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call p()); NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 39, "TODO entity, TODO command, byte trackOutput").needsReview("NOTE(unmapped stream call j()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 40, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped stream call o()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 41, "TODO pos, TODO name, TODO target, TODO pool, TODO finalState").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call q()); NOTE(unmapped stream call p()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 42, "TODO pos, TODO updateType, TODO mode, TODO name, byte, byte, byte, byte, byte, byte, TODO mirror, TODO rotation, TODO data, float, TODO seed, byte").needsReview("NOTE(unmapped stream call f()); NOTE(unmapped stream call a()); NOTE(unmapped stream call p()); NOTE(unmapped stream call e()); NOTE(unmapped stream call k()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 43, "TODO pos").needsReview("NOTE(unmapped stream call f()); NOTE(for(var2 < 4) -> [TODO(e) lines[var2]] NOTE(unmapped stream call e())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 44, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 45, "TODO uuid").needsReview("NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 46, "TODO hand, TODO blockHit").needsReview("NOTE(unmapped stream call a()); NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 47, "TODO hand").needsReview("NOTE(unmapped stream call a()); unresolved field in args");
	}
}
