package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 19w36a (protocol 552).
 * Diff table: extends {@code r1_14_4} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r19w36a extends r1_14_4 {

	public r19w36a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "19w36a";
		this.protocolNumber = 552;

		// HANDSHAKE / SERVERBOUND
		reg("HANDSHAKE", "SERVERBOUND", PacketType.handshake, 0, "VarInt protocolVersion, String hostName, short port, VarInt");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 0, "VarInt id, long uuidMost, long uuidLeast, VarInt, double x, double y, double z, byte xRot, byte yRot, int data, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.addExperienceOrb, 1, "VarInt id, double x, double y, double z, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.addMob, 3, "VarInt id, long uuidMost, long uuidLeast, VarInt type, double x, double y, double z, byte yRot, byte xRot, byte yHeadRot, short xd, short yd, short zd");
		reg("PLAY", "CLIENTBOUND", PacketType.addPlayer, 5, "VarInt entityId, long playerIdMost, long playerIdLeast, double x, double y, double z, byte yRot, byte xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt").needsReview("NOTE(for(var3 < var2) ->  NOTE(helper readStat() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC36919255, 8, "long pos, VarInt, VarInt action, byte allGood");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 9, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 10, "long pos, byte type, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 11, "long pos, byte b0, byte b1, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 12, "long pos, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 13, "long idMost, long idLeast, VarInt operation").needsReview("switch((this.operation)){[TODO(readComponent) name, Float pct, VarInt color, VarInt overlay, Byte, Float pct, TODO(readComponent) name, VarInt color, VarInt overlay, Byte] NOTE(unmapped stream call readComponent())}");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 14, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 15, "TODO message, byte").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 16, "int i, int i2, VarInt updatesCount, updatesCount * [short s, VarInt varInt]");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 17, "VarInt id, VarInt, VarInt, VarInt").needsReview("NOTE(for(var7 < var5) -> [String] NOTE(?: [TODO(readComponent)] / []))");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 18, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 19, "byte containerId, short uid, byte accepted");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 20, "byte containerId");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 21, "byte containerId, short s, s * [ItemStack item]");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 22, "byte containerId, short id, short value");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 23, "byte containerId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 24, "VarInt, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "String identifier, Bytes bytes");
		reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 26, "String name, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 27, "TODO reason").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 28, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 29, "float x, float y, float z, float power, int count, count * [byte b, byte b2, byte b3], float knockbackX, float knockbackY, float knockbackZ");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 30, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 31, "byte event, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 32, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 33, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 34, "int x, int z, byte fullChunk, VarInt availableSections, NBT heightmaps, VarInt varInt, Bytes(varInt) buffer, VarInt varInt2, varInt2 * [NBT nbt]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 35, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 36, "int, byte overrideLimiter, float x, float y, float z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper readParticle() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 37, "VarInt x, VarInt z, VarInt skyYMask, VarInt blockYMask, VarInt emptySkyYMask, VarInt emptyBlockYMask").needsReview("NOTE(for(var2 < 18) ->  NOTE(if(((this.skyYMask & 1 << var2) != 0)) -> [byte[]])); NOTE(for(var3 < 18) ->  NOTE(if(((this.blockYMask & 1 << var3) != 0)) -> [byte[]]))");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 38, "int playerId, byte, int, long seed, byte maxPlayers, String, VarInt chunkRadius, byte reducedDebugInfo, byte showDeathScreen");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 39, "VarInt mapId, byte scale, byte trackingPosition, byte locked, VarInt, byte width").needsReview("NOTE(for(var2 < this.decorations.length) -> [VarInt, Byte, Byte, Byte] NOTE(?: [TODO(readComponent)] / [])); NOTE(if((this.width > 0)) -> [Byte height, Byte startX, Byte startY, byte[] mapColors])");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 40, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper MerchantOffers.createFromStream() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 41, "short xa, short ya, short za, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 42, "short xa, short ya, short za, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 43, "byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 44, "VarInt entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 45, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 46, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 47, "VarInt containerId, VarInt type, TODO title").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 48, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 49, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 50, "byte, float, float");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombat, 51, "VarInt event").needsReview("NOTE(if((this.event == ClientboundPlayerCombatPacket.Event.END_COMBAT)) -> [VarInt duration, Integer killerId] else[] NOTE(if((this.event == ClientboundPlayerCombatPacket.Event.ENTITY_DIED)) -> [VarInt playerId, Integer killerId, TODO(readComponent) message] NOTE(unmapped stream call readComponent())))");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 52, "VarInt action, VarInt").needsReview("NOTE(for(var3 < var2) ->  switch((this.action)){[Long uuidMost, Long uuidLeast, String, VarInt, VarInt, VarInt, Long uuidMost, Long uuidLeast, VarInt, Long uuidMost, Long uuidLeast, VarInt, Long uuidMost, Long uuidLeast, Long uuidMost, Long uuidLeast] NOTE(for(var9 < var8) -> [String, String] NOTE(if((var1.readBoolean())) -> [String])) NOTE(if((var1.readBoolean())) -> [TODO(readComponent)] NOTE(unmapped stream call readComponent()))})");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 53, "VarInt fromAnchor, double x, double y, double z, byte flag, if (flag) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 54, "double x, double y, double z, float yRot, float xRot, byte, VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 55, "VarInt state, byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable, VarInt varInt, varInt * [String string], if (state == 0) [VarInt varInt2, varInt2 * [String string2]]");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 56, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 57, "VarInt entityId, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 58, "String url, String hash");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 59, "int, long seed, byte, String");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 60, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 61, "byte flag, if (flag) != 0 [String tab]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldBorder, 62, "VarInt type, switch type { 0: [double newSize], 1: [double oldSize, double newSize2, VarLong lerpTime], 2: [double newCenterX, double newCenterZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double newCenterX2, double newCenterZ2, double oldSize2, double newSize3, VarLong lerpTime2, VarInt newAbsoluteMaxSize, VarInt warningBlocks2, VarInt warningTime2] }");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 63, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 64, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 65, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 66, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 67, "byte slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 68, "VarInt id").needsReview("NOTE(helper SynchedEntityData.unpack() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 69, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 70, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 71, "VarInt entity, VarInt slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 72, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 73, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 74, "String objectiveName, byte method").needsReview("NOTE(if((this.method == 0 || this.method == 2)) -> [TODO(readComponent) displayName, VarInt renderType] NOTE(unmapped stream call readComponent()))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 75, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 76, "String name, byte method").needsReview("NOTE(if((this.method == 0 || this.method == 2)) -> [TODO(readComponent) displayName, Byte options, String nametagVisibility, String collisionRule, VarInt color, TODO(readComponent) playerPrefix, TODO(readComponent) playerSuffix] NOTE(unmapped stream call readComponent())); NOTE(if((this.method == 0 || this.method == 3 || this.method == 4)) -> [VarInt] NOTE(for(var3 < var2) -> [String]))");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 77, "String owner, VarInt method, String").needsReview("NOTE(if((this.method != Method.REMOVE)) -> [VarInt score])");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 78, "long pos");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 79, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.titles, 80, "VarInt type").needsReview("NOTE(if((this.type == ClientboundSetTitlesPacket.Type.TITLE || this.type == ClientboundSetTitlesPacket.Type.SUBTITLE || this.type == ClientboundSetTitlesPacket.Type.ACTIONBAR)) -> [TODO(readComponent) text] NOTE(unmapped stream call readComponent())); NOTE(if((this.type == ClientboundSetTitlesPacket.Type.TIMES)) -> [Integer fadeInTime, Integer stayTime, Integer fadeOutTime])");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 81, "VarInt, VarInt source, VarInt id, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 82, "VarInt, VarInt source, int x, int y, int z, float volume, float pitch");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 83, "byte b, if ((b & 1) > 0) [VarInt source], if ((b & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 84, "TODO header, TODO footer").needsReview("NOTE(unmapped stream call readComponent()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 85, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 86, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 87, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 88, "byte reset, VarInt, VarInt, VarInt").needsReview("NOTE(for(var3 < var2) -> [String] NOTE(helper Builder.fromNetwork() consumes stream data)); NOTE(for(var8 < var2) -> [String]); NOTE(for(var9 < var2) -> [String] NOTE(helper AdvancementProgress.fromNetwork() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 89, "VarInt entityId, int count, count * [String string, double d, VarInt varInt, varInt * [TODO v, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 90, "VarInt entityId, byte effectId, byte effectAmplifier, VarInt effectDurationTicks, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 91, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 92, "").needsReview("NOTE(helper TagManager.deserializeFromNetwork() consumes stream data)");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 4, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 5, "String language, byte viewDistance, VarInt chatVisibility, byte chatColors, byte modelCustomisation, VarInt mainHand");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 7, "byte containerId, short uid, byte");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 8, "byte containerId, byte buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 9, "byte containerId, short slotNum, byte buttonNum, short uid, VarInt clickType, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 10, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 11, "String identifier, Bytes bytes");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 12, "ItemStack book, byte signing, VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 14, "VarInt entityId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 15, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 16, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 17, "double x, double y, double z");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 18, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 19, "float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 21, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 24, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 25, "byte, float, float");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 28, "float xxa, float zza, byte");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 29, "VarInt purpose, if (purpose == 0) [String recipe] else [if (purpose == 1) [byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable, byte blastFurnaceGuiOpen, byte blastFurnaceFilteringCraftable, byte smokerGuiOpen, byte smokerFilteringCraftable]]");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 31, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 33, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 34, "VarInt primary, VarInt secondary");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 36, "long pos, String command, VarInt mode, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 37, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 38, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 39, "long pos, String attachementType, String targetPool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 40, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 43, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 44, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "String serverId, byte[], byte[] nonce");
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "String, String");
		reg("LOGIN", "CLIENTBOUND", PacketType.loginCustomPayload, 4, "VarInt transactionId, String identifier, Bytes bytes");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "byte[] keybytes, byte[] nonce");
		reg("LOGIN", "SERVERBOUND", PacketType.loginCustomPayload, 2, "VarInt transactionId, byte flag, if (flag) != 0 [Bytes bytes]");
	}
}
