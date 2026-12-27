package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.4 (protocol 778).
 * Diff table: extends {@code r26_3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_4 extends r26_3 {

	public r26_4(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.4";
		this.protocolNumber = 778;

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.transfer, 12, "String host, VarInt port, TODO properties").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, ByteBufCodecs.STRING_UTF8, ByteBufCodecs.STRING_UTF8)); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.commands, 21, "byte flags, int[] children").needsReview("NOTE(?: [VarInt] / []); NOTE(helper read() consumes stream data)");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntityMotion, 2, "VarInt id, double impulseX, double impulseY, double impulseZ");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 3, "VarInt id, byte action");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 4, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 5, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 6, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 7, "long getPos, VarInt getType, NBT getTag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 8, "long pos, byte b0, byte b1, VarInt block");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 9, "long getPos, TODO getBlockState").needsReview("NOTE(unmapped codec Block.BLOCK_STATE_REGISTRY_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 10, "long idMost, long idLeast, VarInt type").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 11, "TODO difficulty, byte locked").needsReview("NOTE(unmapped codec Difficulty.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchFinished, 12, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchStart, 13, "");
		reg("PLAY", "CLIENTBOUND", PacketType.chunksBiomes, 14, "TODO chunkBiomeData").needsReview("NOTE(unmapped codec ClientboundChunksBiomesPacket.ChunkBiomeData.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 15, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "VarInt id, VarInt start, VarInt length, TODO suggestions").needsReview("NOTE(unmapped codec ClientboundCommandSuggestionsPacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "byte flags, int[] children").needsReview("NOTE(?: [VarInt] / []); NOTE(helper read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 18, "TODO containerId").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 19, "VarInt containerId, VarInt stateId, TODO items, ItemStack carriedItem").needsReview("NOTE(unmapped codec ItemStack.OPTIONAL_LIST_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 20, "TODO containerId, short id, short value").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 21, "TODO containerId, VarInt stateId, short slot, ItemStack itemStack").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.cookieRequest, 22, "String");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "String cooldownGroup, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 24, "TODO action, TODO entries").needsReview("NOTE(unmapped codec ClientboundCustomChatCompletionsPacket.Action.STREAM_CODEC); NOTE(unmapped codec ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "String identifier, Bytes data");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 26, "VarInt, TODO").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugBlockValue, 27, "long blockPos, TODO update").needsReview("NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugChunkValue, 28, "TODO chunkPos, TODO update").needsReview("NOTE(unmapped codec ChunkPos.STREAM_CODEC); NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugEntityValue, 29, "VarInt entityId, TODO update").needsReview("NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugEvent, 30, "TODO event").needsReview("NOTE(unmapped codec Event.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugSample, 31, "long[], VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 32, "TODO messageSignature").needsReview("NOTE(unmapped codec MessageSignature.Packed.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 33, "NBT reason");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 34, "NBT message, TODO chatType").needsReview("NOTE(unmapped codec ChatType.Bound.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 35, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPositionSync, 36, "VarInt id, TODO position, float yRot, float xRot, float yHeadRot, byte onGround").needsReview("NOTE(unmapped codec PositionPath.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 37, "double centerX, double centerY, double centerZ, float radius, int blockCount, TODO explosionParticle, TODO explosionSound, TODO blockParticles").needsReview("NOTE(unmapped codec ParticleTypes.STREAM_CODEC.apply(ByteBufCodecs::optional)); NOTE(unmapped codec SoundEvent.STREAM_CODEC.apply(ByteBufCodecs::optional)); NOTE(unmapped codec WeightedList.streamCodec(ExplosionParticleInfo.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.addTransientBlock, 38, "long pos").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 39, "TODO").needsReview("NOTE(unmapped stream call readChunkPos()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 40, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.gameRuleValues, 41, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameTestHighlightPos, 42, "long absolutePos, long relativePos");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 43, "TODO containerId, VarInt inventoryColumns, int entityId").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 44, "VarInt, float");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 45, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 46, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 47, "int x, int z, TODO chunkData, TODO lightData").needsReview("NOTE(unmapped codec ClientboundLevelChunkPacketData.STREAM_CODEC); NOTE(unmapped codec ClientboundLightUpdatePacketData.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 48, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 49, "TODO particle, byte overrideLimiter, byte alwaysShow, double x, double y, double z, float xDist, float yDist, float zDist, float xMaxSpeed, float yMaxSpeed, float zMaxSpeed, VarInt count, TODO randomizationType").needsReview("NOTE(unmapped codec ParticleTypes.STREAM_CODEC); NOTE(unmapped codec ClientboundLevelParticlesPacket.RandomizationType.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 50, "VarInt x, VarInt z, TODO lightData").needsReview("NOTE(unmapped codec ClientboundLightUpdatePacketData.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 51, "int playerId, byte hardcore, TODO levels, VarInt maxPlayers, VarInt chunkRadius, VarInt simulationDistance, byte reducedDebugInfo, byte showDeathScreen, byte doLimitedCrafting, TODO commonPlayerSpawnInfo, byte onlineMode, byte enforcesSecureChat").needsReview("NOTE(unmapped codec ResourceKey.streamCodec(Registries.DIMENSION).apply(ByteBufCodecs.collection(HashSet::n...); NOTE(unmapped codec CommonPlayerSpawnInfo.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lowDiskSpaceWarning, 52, "");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 53, "TODO mapId, byte scale, byte locked, TODO decorations, TODO colorPatch").needsReview("NOTE(unmapped codec MapId.STREAM_CODEC); NOTE(unmapped codec MapDecoration.STREAM_CODEC.apply(ByteBufCodecs.list()).apply(ByteBufCodecs::optional)); NOTE(unmapped codec MapPatch.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 54, "TODO containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call readContainerId()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 55, "VarInt entityId, VarInt properties").needsReview("NOTE(helper VecDelta.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 56, "VarInt entityId, VarInt properties, byte yRot, byte xRot").needsReview("NOTE(helper VecDelta.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.moveMinecart, 57, "VarInt entityId, TODO lerpSteps").needsReview("NOTE(unmapped codec MinecartStep.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 58, "VarInt entityId, byte onGround, byte yRot, byte xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 59, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 60, "TODO hand").needsReview("NOTE(unmapped codec InteractionHand.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 61, "VarInt getContainerId, VarInt getType, NBT getTitle");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 62, "long pos, TODO slot").needsReview("NOTE(unmapped codec SignTextSlot.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 63, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 64, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 65, "VarInt containerId, TODO recipeDisplay").needsReview("NOTE(unmapped codec RecipeDisplay.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 66, "byte bitfield, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 67, "VarInt globalIndex, long senderMost, long senderLeast, VarInt index, TODO signature, TODO body, NBT unsignedContent, TODO filterMask, TODO chatType").needsReview("NOTE(unmapped codec MessageSignature.STREAM_CODEC.apply(ByteBufCodecs::optional)); NOTE(unmapped codec SignedMessageBody.Packed.STREAM_CODEC); NOTE(unmapped codec FilterMask.STREAM_CODEC); NOTE(unmapped codec ChatType.Bound.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 68, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 69, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 70, "VarInt playerId, NBT message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 71, "TODO profileIds").needsReview("NOTE(unmapped codec UUIDUtil.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 72, "TODO actions").needsReview("NOTE(unmapped stream call readEnumSet()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 73, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 74, "VarInt id, TODO change, TODO relatives").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRotation, 75, "float yRot, byte relativeY, float xRot, byte relativeX");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookAdd, 76, "TODO entries, byte replace").needsReview("NOTE(unmapped codec ClientboundRecipeBookAddPacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookRemove, 77, "TODO recipes").needsReview("NOTE(unmapped codec RecipeDisplayId.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookSettings, 78, "TODO bookSettings").needsReview("NOTE(unmapped codec RecipeBookSettings.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 79, "TODO entityIds").needsReview("NOTE(unmapped codec ID_LIST_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 80, "VarInt entityId, TODO effect").needsReview("NOTE(unmapped codec MobEffect.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 81, "String, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 82, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 83, "long idMost, long idLeast, String url, String hash, byte required, NBT prompt");
		reg("PLAY", "CLIENTBOUND", PacketType.postEffects, 84, "TODO postEffects").needsReview("NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 85, "TODO commonPlayerSpawnInfo, byte dataToKeep").needsReview("NOTE(unmapped codec CommonPlayerSpawnInfo.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 86, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 87, "long sectionPos, VarInt count").needsReview("NOTE(for(i < count) -> [VarLong packedChange])");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 88, "TODO tab").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 89, "NBT motd, byte[] iconBytes");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 90, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 91, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 92, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 93, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 94, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 95, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 96, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 97, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 98, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.setCursorItem, 99, "ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 100, "TODO respawnData").needsReview("NOTE(unmapped codec RespawnData.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 101, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 102, "VarInt").needsReview("NOTE(while(((id = input.readUnsignedByte()) != 255)) ->  NOTE(helper read() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 103, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 104, "VarInt id, double movementX, double movementY, double movementZ");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 105, "VarInt entity").needsReview("NOTE(do-while(((slotId & -128) != 0)) -> [Byte slotId, ItemStack itemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 106, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 107, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 108, "VarInt slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 109, "String objectiveName, byte method").needsReview("NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, VarInt renderType] NOTE(helper decode() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 110, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.setPlayerInventory, 111, "VarInt slot, ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 112, "String name, byte method").needsReview("NOTE(if((shouldHaveParameters(this.method))) ->  NOTE(helper decode() consumes stream data)); NOTE(if((shouldHavePlayerList(this.method))) ->  NOTE(helper PLAYER_LIST_STREAM_CODEC.decode() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 113, "String owner, String objectiveName, VarInt score, NBT display, TODO numberFormat").needsReview("NOTE(unmapped codec NumberFormatTypes.OPTIONAL_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 114, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 115, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 116, "long gameTime, TODO clockUpdates").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, WorldClock.STREAM_CODEC, ClockNetworkState.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 117, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 118, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 119, "VarInt source, VarInt id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 120, "VarInt source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 121, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 122, "byte flags, if ((flags & 1) > 0) [VarInt source], if ((flags & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 123, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.swingAnimation, 124, "VarInt entityId, TODO hand, TODO animation").needsReview("NOTE(unmapped codec InteractionHand.STREAM_CODEC); NOTE(unmapped codec SwingAnimation.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 125, "NBT content, byte overlay");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 126, "NBT header, NBT footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 127, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 128, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 129, "VarInt id, TODO change, TODO relatives, byte onGround").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.testInstanceBlockStatus, 130, "NBT status, TODO size").needsReview("NOTE(unmapped codec ByteBufCodecs.optional(Vec3i.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 131, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 132, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 133, "String host, VarInt port, TODO properties").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, ByteBufCodecs.STRING_UTF8, ByteBufCodecs.STRING_UTF8)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 134, "byte shouldReset, TODO added, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(unmapped codec ClientboundUpdateAdvancementsPacket.PositionedAdvancement.STREAM_CODEC.apply(ByteBufCod...); NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.collection(LinkedHashSet::new))); NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, AdvancementProgress.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 135, "VarInt getEntityId, TODO getValues").needsReview("NOTE(unmapped codec ClientboundUpdateAttributesPacket.AttributeSnapshot.STREAM_CODEC.apply(ByteBufCodecs.li...); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 136, "VarInt entityId, VarInt effectAmplifier, VarInt effectDurationTicks, byte flags").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 137, "TODO itemSets, TODO stonecutterRecipes").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, ResourceKey.streamCodec(RecipePropertySet.TYPE_KEY), Re...); NOTE(unmapped codec SingleInputSet.noRecipeCodec()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 138, "TODO tags").needsReview("NOTE(unmapped codec ByteBufCodecs.map(IdentityHashMap::new, ResourceKey.REGISTRY_STREAM_CODEC, NetworkPaylo...); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 139, "VarInt id, double accelerationPower");
		reg("PLAY", "CLIENTBOUND", PacketType.customReportDetails, 140, "TODO details").needsReview("NOTE(unmapped codec DETAILS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverLinks, 141, "TODO links").needsReview("NOTE(unmapped codec ServerLinks.UNTRUSTED_LINKS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.trackedWaypoint, 142, "TODO operation, TODO waypoint").needsReview("NOTE(unmapped codec ClientboundTrackedWaypointPacket.Operation.STREAM_CODEC); NOTE(unmapped codec TrackedWaypoint.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearDialog, 143, "");
		reg("PLAY", "CLIENTBOUND", PacketType.showDialog, 144, "TODO dialog").needsReview("NOTE(unmapped codec Dialog.STREAM_CODEC); unresolved field in args");

		// HANDSHAKE / SERVERBOUND
		reg("HANDSHAKE", "SERVERBOUND", PacketType.handshake, 0, "VarInt protocolVersion, String hostName, short port, TODO intention").needsReview("NOTE(unmapped codec ClientIntent.STREAM_CODEC); unresolved field in args");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "byte[] clientKey, TODO signature").needsReview("NOTE(unmapped codec ByteBufCodecs.fixedSizeByteArray(32)); unresolved field in args");
		reg("LOGIN", "SERVERBOUND", PacketType.optionsApplied, 5, "");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "long salt, String serverId, byte[] serverKey, byte shouldAuthenticate");
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "TODO gameProfile, long sessionIdMost, long sessionIdLeast, byte options").needsReview("NOTE(unmapped codec ByteBufCodecs.GAME_PROFILE); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.applyOptions, 6, "byte options");
	}
}
