package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.3 (protocol 777).
 * Diff table: extends {@code r26_2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_3 extends r26_2 {

	public r26_3(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.3";
		this.protocolNumber = 777;

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.postEffects, 10, "TODO postEffects").needsReview("NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.storeCookie, 11, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.transfer, 12, "String, VarInt");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 13, "TODO features").needsReview("NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.collection(HashSet::new))); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 14, "TODO tags").needsReview("NOTE(unmapped codec ByteBufCodecs.map(IdentityHashMap::new, ResourceKey.REGISTRY_STREAM_CODEC, NetworkPaylo...); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.selectKnownPacks, 15, "TODO knownPacks").needsReview("NOTE(unmapped codec KnownPack.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.customReportDetails, 16, "TODO details").needsReview("NOTE(unmapped codec DETAILS_STREAM_CODEC); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.serverLinks, 17, "TODO links").needsReview("NOTE(unmapped codec ServerLinks.UNTRUSTED_LINKS_STREAM_CODEC); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.clearDialog, 18, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.showDialog, 19, "TODO dialog").needsReview("NOTE(unmapped codec Dialog.CONTEXT_FREE_STREAM_CODEC.map(Holder::direct, Holder::value)); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.codeOfConduct, 20, "String codeOfConduct");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.acceptTeleport, 0, "VarInt id, double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommandSigned, 8, "String command, long timeStamp, long salt, TODO argumentSignatures, TODO lastSeenMessages").needsReview("NOTE(unmapped codec ArgumentSignatures.STREAM_CODEC); NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 9, "String message, long timeStamp, long salt, TODO signature, TODO lastSeenMessages").needsReview("NOTE(unmapped codec MessageSignature.STREAM_CODEC.apply(ByteBufCodecs::optional)); NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 10, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 15, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 34, "TODO movingTo, byte onGround").needsReview("NOTE(unmapped codec PositionAndRotation.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.punch, 46, "");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 47, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 48, "TODO recipe").needsReview("NOTE(unmapped codec RecipeDisplayId.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 49, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 50, "long uuidMost, long uuidLeast, VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 51, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 52, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 53, "TODO primary, TODO secondary").needsReview("NOTE(unmapped codec MobEffect.STREAM_CODEC.apply(ByteBufCodecs::optional)); NOTE(unmapped codec MobEffect.STREAM_CODEC.apply(ByteBufCodecs::optional)); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 54, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 55, "long pos, String command, VarInt mode, byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 56, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 57, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped codec ItemStack.validatedStreamCodec(ItemStack.OPTIONAL_UNTRUSTED_STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.setGameRule, 58, "TODO entries").needsReview("NOTE(unmapped codec ServerboundSetGameRulePacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 59, "long pos, String name, String target, String pool, String finalState, String, VarInt selectionPriority, VarInt placementPriority");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 60, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, String data, float, VarLong seed, byte flags").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.setTestBlock, 61, "long position, TODO mode, String message").needsReview("NOTE(unmapped codec TestBlockMode.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 62, "long pos, String lines, TODO slot").needsReview("NOTE(unmapped codec SignTextSlot.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.spectatorAction, 63, "TODO spectateEntityId").needsReview("NOTE(unmapped codec ByteBufCodecs.OPTIONAL_VAR_INT); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 66, "TODO hand, TODO hitResult, VarInt sequence").needsReview("NOTE(unmapped codec InteractionHand.STREAM_CODEC); NOTE(unmapped codec BlockHitResult.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 67, "TODO hand, VarInt sequence, float yRot, float xRot").needsReview("NOTE(unmapped codec InteractionHand.STREAM_CODEC); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.chunksBiomes, 13, "TODO chunkBiomeData").needsReview("NOTE(unmapped codec ClientboundChunksBiomesPacket.ChunkBiomeData.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 16, "");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 23, "TODO action, TODO entries").needsReview("NOTE(unmapped codec ClientboundCustomChatCompletionsPacket.Action.STREAM_CODEC); NOTE(unmapped codec ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 31, "TODO messageSignature").needsReview("NOTE(unmapped codec Packed.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPositionSync, 35, "VarInt id, TODO position, float yRot, float xRot, byte onGround").needsReview("NOTE(unmapped codec PositionPath.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 36, "double centerX, double centerY, double centerZ, float radius, int blockCount, double playerKnockbackX, double playerKnockbackY, double playerKnockbackZ, TODO explosionParticle, TODO explosionSound, TODO blockParticles, byte playSound").needsReview("NOTE(unmapped codec ParticleTypes.STREAM_CODEC); NOTE(unmapped codec SoundEvent.STREAM_CODEC); NOTE(unmapped codec WeightedList.streamCodec(ExplosionParticleInfo.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addTransientBlock, 37, "long pos, VarInt blockState");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 38, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 39, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.gameRuleValues, 40, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameTestHighlightPos, 41, "long absolutePos, long relativePos");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 42, "TODO containerId, VarInt inventoryColumns, int entityId").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 43, "VarInt, float");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 44, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 45, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 46, "int chunkX, int chunkZ, VarInt heightmapCount, heightmapCount * [VarInt heightmapType, long[] heightmapData], VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], byte[] skyYMask, byte[] blockYMask, byte[] emptySkyYMask, byte[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 47, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 48, "TODO particle, byte overrideLimiter, byte alwaysShow, double x, double y, double z, float xDist, float yDist, float zDist, float xMaxSpeed, float yMaxSpeed, float zMaxSpeed, VarInt count, TODO randomizationType").needsReview("NOTE(unmapped codec ParticleTypes.STREAM_CODEC); NOTE(unmapped codec ClientboundLevelParticlesPacket.RandomizationType.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 49, "VarInt x, VarInt z, byte[] skyYMask, byte[] blockYMask, byte[] emptySkyYMask, byte[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 50, "int playerId, byte hardcore, TODO levels, VarInt maxPlayers, VarInt chunkRadius, VarInt simulationDistance, byte reducedDebugInfo, byte showDeathScreen, byte doLimitedCrafting, TODO commonPlayerSpawnInfo, byte onlineMode, byte enforcesSecureChat").needsReview("NOTE(unmapped codec ResourceKey.streamCodec(Registries.DIMENSION).apply(ByteBufCodecs.collection(Sets::newH...); NOTE(unmapped codec CommonPlayerSpawnInfo.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lowDiskSpaceWarning, 51, "");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 52, "TODO mapId, byte scale, byte locked, TODO decorations, TODO colorPatch").needsReview("NOTE(unmapped codec MapId.STREAM_CODEC); NOTE(unmapped codec MapDecoration.STREAM_CODEC.apply(ByteBufCodecs.list()).apply(ByteBufCodecs::optional)); NOTE(unmapped codec MapPatch.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 53, "TODO containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call readContainerId()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 54, "VarInt entityId, VarInt properties").needsReview("NOTE(helper VecDelta.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 55, "VarInt entityId, VarInt properties, byte yRot, byte xRot").needsReview("NOTE(helper VecDelta.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.moveMinecart, 56, "VarInt entityId, TODO lerpSteps").needsReview("NOTE(unmapped codec MinecartStep.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 57, "VarInt entityId, byte onGround, byte yRot, byte xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 58, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 59, "TODO hand").needsReview("NOTE(unmapped codec InteractionHand.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 60, "VarInt getContainerId, VarInt getType, NBT getTitle");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 61, "long pos, TODO slot").needsReview("NOTE(unmapped codec SignTextSlot.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 62, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 63, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 64, "VarInt containerId, TODO recipeDisplay").needsReview("NOTE(unmapped codec RecipeDisplay.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 65, "byte bitfield, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 66, "VarInt globalIndex, long senderMost, long senderLeast, VarInt index, TODO signature, TODO body, NBT unsignedContent, TODO filterMask, TODO chatType").needsReview("NOTE(unmapped codec MessageSignature.STREAM_CODEC.apply(ByteBufCodecs::optional)); NOTE(unmapped codec Packed.STREAM_CODEC); NOTE(unmapped codec FilterMask.STREAM_CODEC); NOTE(unmapped codec Bound.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 67, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 68, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 69, "VarInt playerId, NBT message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 70, "TODO profileIds").needsReview("NOTE(unmapped codec UUIDUtil.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 71, "VarInt actions").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 72, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 73, "VarInt id, TODO change, TODO relatives").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRotation, 74, "float yRot, byte relativeY, float xRot, byte relativeX");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookAdd, 75, "TODO entries, byte replace").needsReview("NOTE(unmapped codec ClientboundRecipeBookAddPacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookRemove, 76, "TODO recipes").needsReview("NOTE(unmapped codec RecipeDisplayId.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookSettings, 77, "TODO bookSettings").needsReview("NOTE(unmapped codec RecipeBookSettings.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 78, "TODO entityIds").needsReview("NOTE(unmapped codec ID_LIST_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 79, "VarInt entityId, TODO effect").needsReview("NOTE(unmapped codec MobEffect.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 80, "String string, byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 81, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 82, "long idMost, long idLeast, String url, String hash, byte required, NBT prompt");
		reg("PLAY", "CLIENTBOUND", PacketType.postEffects, 83, "TODO postEffects").needsReview("NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 84, "TODO commonPlayerSpawnInfo, byte dataToKeep").needsReview("NOTE(unmapped codec CommonPlayerSpawnInfo.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 85, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 86, "long sectionPos, VarInt count").needsReview("NOTE(for(i < count) -> [VarLong packedChange])");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 87, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 88, "NBT motd, byte[] iconBytes");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 89, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 90, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 91, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 92, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 93, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 94, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 95, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 96, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 97, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.setCursorItem, 98, "ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 99, "TODO respawnData").needsReview("NOTE(unmapped codec RespawnData.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 100, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 101, "VarInt").needsReview("NOTE(while(((id = input.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.read() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 102, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 103, "VarInt id, double movementX, double movementY, double movementZ");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 104, "VarInt entity").needsReview("NOTE(do-while(((slotId & -128) != 0)) -> [Byte slotId, ItemStack itemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 105, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 106, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 107, "VarInt slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 108, "String objectiveName, byte method").needsReview("NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, VarInt renderType] NOTE(helper decode() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 109, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.setPlayerInventory, 110, "VarInt slot, ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 111, "String name, byte method").needsReview("NOTE(if((shouldHaveParameters(this.method))) ->  NOTE(helper decode() consumes stream data)); NOTE(if((shouldHavePlayerList(this.method))) ->  NOTE(helper PLAYER_LIST_STREAM_CODEC.decode() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 112, "String owner, String objectiveName, VarInt score, NBT display, TODO numberFormat").needsReview("NOTE(unmapped codec NumberFormatTypes.OPTIONAL_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 113, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 114, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 115, "long gameTime, TODO clockUpdates").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, WorldClock.STREAM_CODEC, ClockNetworkState.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 116, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 117, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 118, "VarInt source, VarInt id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 119, "VarInt source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 120, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 121, "byte flags, if ((flags & 1) > 0) [VarInt source], if ((flags & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 122, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.swingAnimation, 123, "VarInt entityId, TODO hand, TODO animation").needsReview("NOTE(unmapped codec InteractionHand.STREAM_CODEC); NOTE(unmapped codec SwingAnimation.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 124, "NBT content, byte overlay");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 125, "NBT header, NBT footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 126, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 127, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 128, "VarInt id, TODO change, TODO relatives, byte onGround").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.testInstanceBlockStatus, 129, "NBT status, TODO size").needsReview("NOTE(unmapped codec ByteBufCodecs.optional(Vec3i.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 130, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 131, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 132, "String, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 133, "byte shouldReset, TODO added, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(unmapped codec ClientboundUpdateAdvancementsPacket.PositionedAdvancement.STREAM_CODEC.apply(ByteBufCod...); NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.collection(Sets::newLinkedHashSetWithExpect...); NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, AdvancementProgress.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 134, "VarInt getEntityId, TODO getValues").needsReview("NOTE(unmapped codec ClientboundUpdateAttributesPacket.AttributeSnapshot.STREAM_CODEC.apply(ByteBufCodecs.li...); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 135, "VarInt entityId, VarInt effectAmplifier, VarInt effectDurationTicks, byte flags").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 136, "TODO itemSets, TODO stonecutterRecipes").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, ResourceKey.streamCodec(RecipePropertySet.TYPE_KEY), Re...); NOTE(unmapped codec SingleInputSet.noRecipeCodec()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 137, "TODO tags").needsReview("NOTE(unmapped codec ByteBufCodecs.map(IdentityHashMap::new, ResourceKey.REGISTRY_STREAM_CODEC, NetworkPaylo...); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 138, "VarInt id, double accelerationPower");
		reg("PLAY", "CLIENTBOUND", PacketType.customReportDetails, 139, "TODO details").needsReview("NOTE(unmapped codec DETAILS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverLinks, 140, "TODO links").needsReview("NOTE(unmapped codec ServerLinks.UNTRUSTED_LINKS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.trackedWaypoint, 141, "TODO operation, TODO waypoint").needsReview("NOTE(unmapped codec ClientboundTrackedWaypointPacket.Operation.STREAM_CODEC); NOTE(unmapped codec TrackedWaypoint.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearDialog, 142, "");
		reg("PLAY", "CLIENTBOUND", PacketType.showDialog, 143, "TODO dialog").needsReview("NOTE(unmapped codec Dialog.STREAM_CODEC); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.armSwing, "PLAY", "SERVERBOUND");
	}
}
