package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.1 (protocol 775).
 * Diff table: extends {@code r1_21_11} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_1 extends r1_21_11 {

	public r26_1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.1";
		this.protocolNumber = 775;

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.finishConfiguration, 3, "");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.selectKnownPacks, 7, "TODO knownPacks").needsReview("NOTE(unmapped codec KnownPack.STREAM_CODEC.apply(ByteBufCodecs.list(64))); unresolved field in args");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.customClickAction, 8, "String id, TODO payload").needsReview("NOTE(unmapped codec UNTRUSTED_TAG_CODEC); unresolved field in args");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.acceptCodeOfConduct, 9, "");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.disconnect, 2, "NBT reason");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.finishConfiguration, 3, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resetChat, 6, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.registryData, 7, "TODO registry, TODO entries").needsReview("NOTE(unmapped codec REGISTRY_KEY_STREAM_CODEC); NOTE(unmapped codec PackedRegistryEntry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPush, 9, "long idMost, long idLeast, String url, String hash, byte required, NBT prompt");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.selectKnownPacks, 14, "TODO knownPacks").needsReview("NOTE(unmapped codec KnownPack.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.customReportDetails, 15, "TODO details").needsReview("NOTE(unmapped codec DETAILS_STREAM_CODEC); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.serverLinks, 16, "TODO links").needsReview("NOTE(unmapped codec ServerLinks.UNTRUSTED_LINKS_STREAM_CODEC); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.clearDialog, 17, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.showDialog, 18, "TODO dialog").needsReview("NOTE(unmapped codec Dialog.CONTEXT_FREE_STREAM_CODEC.map(Holder::direct, Holder::value)); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.codeOfConduct, 19, "String codeOfConduct");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.attack, 1, "VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.queryBlockEntityNbt, 2, "VarInt transactionId, long pos");
		reg("PLAY", "SERVERBOUND", PacketType.selectBundleItem, 3, "VarInt, VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC42092314, 4, "TODO difficulty").needsReview("NOTE(unmapped codec Difficulty.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.changeGameMode, 5, "TODO mode").needsReview("NOTE(unmapped codec GameType.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatAck, 6, "VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 7, "String");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommandSigned, 8, "String, long, long");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 9, "String string, long l, long l2, byte flag, if (flag) != 0 [byte b]");
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 10, "").needsReview("NOTE(helper Data.read() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.chunkBatchReceived, 11, "float");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 12, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientTickEnd, 13, "");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 14, "");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 15, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 16, "");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 17, "VarInt containerId, VarInt buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 18, "VarInt containerId, VarInt stateId, short slotNum, byte buttonNum, TODO containerInput, TODO changedSlots, TODO carriedItem").needsReview("NOTE(unmapped codec ContainerInput.STREAM_CODEC); NOTE(unmapped codec SLOTS_STREAM_CODEC); NOTE(unmapped codec HashedStack.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 19, "TODO containerId").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 20, "VarInt, TODO, byte").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.cookieResponse, 21, "String, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 22, "String identifier, Bytes data");
		reg("PLAY", "SERVERBOUND", PacketType.debugSampleSubscription, 23, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 24, "VarInt slot, TODO pages, String title").needsReview("NOTE(unmapped codec ByteBufCodecs.stringUtf8(1024).apply(ByteBufCodecs.list(100))); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 25, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 26, "VarInt entityId, VarInt hand, double locationX, double locationY, double locationZ, byte usingSecondaryAction");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 27, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 28, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 29, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 30, "double x, double y, double z, byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 31, "double x, double y, double z, float yRot, float xRot, byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 32, "float yRot, float xRot, byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 33, "byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 34, "double positionX, double positionY, double positionZ, float yRot, float xRot, byte onGround");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 35, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItemFromBlock, 36, "long pos, byte includeData");
		reg("PLAY", "SERVERBOUND", PacketType.pickItemFromEntity, 37, "VarInt id, byte includeData");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 38, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 39, "VarInt containerId, TODO recipe, byte useMaxItems").needsReview("NOTE(unmapped codec RecipeDisplayId.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 40, "byte bitfield");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 41, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 42, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 43, "byte input");
		reg("PLAY", "SERVERBOUND", PacketType.playerLoaded, 44, "");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 45, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 46, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 47, "TODO recipe").needsReview("NOTE(unmapped codec RecipeDisplayId.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 48, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 49, "long uuidMost, long uuidLeast, VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 50, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 51, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 52, "TODO primary, TODO secondary").needsReview("NOTE(unmapped codec MobEffect.STREAM_CODEC.apply(ByteBufCodecs::optional)); NOTE(unmapped codec MobEffect.STREAM_CODEC.apply(ByteBufCodecs::optional)); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 53, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 54, "long pos, String command, VarInt mode, byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 55, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 56, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped codec ItemStack.validatedStreamCodec(ItemStack.OPTIONAL_UNTRUSTED_STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.setGameRule, 57, "TODO entries").needsReview("NOTE(unmapped codec ServerboundSetGameRulePacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 58, "long pos, String name, String target, String pool, String finalState, String, VarInt selectionPriority, VarInt placementPriority");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 59, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.setTestBlock, 60, "long position, TODO mode, String message").needsReview("NOTE(unmapped codec TestBlockMode.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 61, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.unknownServerboundSpectateEntityPacket, 62, "VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 63, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 64, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.testInstanceBlockAction, 65, "long pos, TODO action, TODO data").needsReview("NOTE(unmapped codec ServerboundTestInstanceBlockActionPacket.Action.STREAM_CODEC); NOTE(unmapped codec Data.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 66, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 67, "VarInt hand, VarInt sequence, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.customClickAction, 68, "String id, TODO payload").needsReview("NOTE(unmapped codec UNTRUSTED_TAG_CODEC); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 1, "VarInt id, long uuidMost, long uuidLeast, VarInt type, double x, double y, double z, double movement_x, double movement_y, double movement_z, byte xRot, byte yRot, byte yHeadRot, VarInt data");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 6, "long getPos, VarInt getType, NBT getTag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 7, "long pos, byte b0, byte b1, VarInt block");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 8, "long getPos, VarInt getBlockState");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 9, "long idMost, long idLeast, VarInt type").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 10, "TODO difficulty, byte locked").needsReview("NOTE(unmapped codec Difficulty.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchStart, 12, "");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 15, "VarInt id, VarInt start, VarInt length, TODO suggestions").needsReview("NOTE(unmapped codec ClientboundCommandSuggestionsPacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 18, "VarInt containerId, VarInt stateId, TODO items, ItemStack carriedItem").needsReview("NOTE(unmapped codec ItemStack.OPTIONAL_LIST_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 20, "TODO containerId, VarInt stateId, short slot, ItemStack itemStack").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 22, "String cooldownGroup, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 25, "VarInt, TODO").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugBlockValue, 26, "long blockPos, TODO update").needsReview("NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugChunkValue, 27, "TODO chunkPos, TODO update").needsReview("NOTE(unmapped codec ChunkPos.STREAM_CODEC); NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugEntityValue, 28, "VarInt entityId, TODO update").needsReview("NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugEvent, 29, "TODO event").needsReview("NOTE(unmapped codec Event.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 31, "").needsReview("NOTE(helper Packed.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 32, "NBT reason");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 33, "NBT message, TODO chatType").needsReview("NOTE(unmapped codec Bound.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPositionSync, 35, "VarInt id, TODO values, byte onGround").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 36, "double centerX, double centerY, double centerZ, float radius, int blockCount, double playerKnockbackX, double playerKnockbackY, double playerKnockbackZ, TODO explosionParticle, TODO explosionSound, TODO blockParticles").needsReview("NOTE(unmapped codec ParticleTypes.STREAM_CODEC); NOTE(unmapped codec SoundEvent.STREAM_CODEC); NOTE(unmapped codec WeightedList.streamCodec(ExplosionParticleInfo.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameRuleValues, 39, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameTestHighlightPos, 40, "long absolutePos, long relativePos");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 41, "TODO containerId, VarInt inventoryColumns, int entityId").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 42, "VarInt, float");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 43, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 44, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 45, "int chunkX, int chunkZ, VarInt heightmapCount, heightmapCount * [VarInt heightmapType, long[] heightmapData], VarInt dataLength, Bytes(dataLength) data, VarInt blockEntityCount, blockEntityCount * [byte blockEntityXZ, short blockEntityY, VarInt blockEntityType, NBT blockEntityTag], long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 46, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 47, "byte overrideLimiter, byte alwaysShow, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 48, "VarInt x, VarInt z, long[] skyYMask, long[] blockYMask, long[] emptySkyYMask, long[] emptyBlockYMask, VarInt skyUpdateCount, skyUpdateCount * [byte[] skyUpdate], VarInt blockUpdateCount, blockUpdateCount * [byte[] blockUpdate]");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 49, "int id, byte hardcore, VarInt levelCount, levelCount * [String levelName], VarInt maxPlayerCount, VarInt viewDistance, VarInt simulationDistance, byte reducedDebugInfo, byte showDeathScreen, byte doLimitedCrafting, VarInt dimensionType, String dimension, long seed, byte gameType, byte previousGameType, byte isDebug, byte isFlat, byte hasLastDeath, if hasLastDeath [String deathDimension, long deathPosition], VarInt portalCooldown, VarInt seaLevel, byte onlineMode, byte enforcesSecureChat");
		reg("PLAY", "CLIENTBOUND", PacketType.lowDiskSpaceWarning, 50, "");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 51, "TODO mapId, byte scale, byte locked, TODO decorations, TODO colorPatch").needsReview("NOTE(unmapped codec MapId.STREAM_CODEC); NOTE(unmapped codec MapDecoration.STREAM_CODEC.apply(ByteBufCodecs.list()).apply(ByteBufCodecs::optional)); NOTE(unmapped codec MapPatch.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 52, "TODO containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call readContainerId()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 53, "VarInt entityId, short xa, short ya, short za, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 54, "VarInt entityId, short xa, short ya, short za, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.moveMinecart, 55, "VarInt entityId, TODO lerpSteps").needsReview("NOTE(unmapped codec MinecartStep.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 56, "VarInt entityId, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 57, "double positionX, double positionY, double positionZ, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 58, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 59, "VarInt getContainerId, VarInt getType, NBT getTitle");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 60, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 61, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 62, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 63, "VarInt containerId, TODO recipeDisplay").needsReview("NOTE(unmapped codec RecipeDisplay.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 64, "byte bitfield, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 65, "VarInt, long uuidMost, long uuidLeast, VarInt, TODO").needsReview("NOTE(unmapped stream call readNullable()); NOTE(helper FriendlyByteBuf.readNullable() consumes stream data); NOTE(helper FilterMask.read() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 66, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 67, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 68, "VarInt playerId, NBT message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 69, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 70, "VarInt actions, VarInt varInt, varInt * [long uuidMost, long uuidLeast]");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 71, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 72, "VarInt id, TODO change, TODO relatives").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRotation, 73, "float yRot, byte relativeY, float xRot, byte relativeX");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookAdd, 74, "TODO entries, byte replace").needsReview("NOTE(unmapped codec ClientboundRecipeBookAddPacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookRemove, 75, "TODO recipes").needsReview("NOTE(unmapped codec RecipeDisplayId.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookSettings, 76, "TODO bookSettings").needsReview("NOTE(unmapped codec RecipeBookSettings.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 77, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 78, "VarInt entityId, TODO effect").needsReview("NOTE(unmapped codec MobEffect.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 79, "String string, byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 80, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 81, "long idMost, long idLeast, String url, String hash, byte required, NBT prompt");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 82, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 83, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 84, "long sectionPos, VarInt count").needsReview("NOTE(for(i < count) -> [VarLong packedChange])");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 85, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 86, "NBT motd, byte[] iconBytes");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 87, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 88, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 89, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 90, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 91, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 92, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 93, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 94, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 95, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.setCursorItem, 96, "ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 97, "TODO respawnData").needsReview("NOTE(unmapped codec RespawnData.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 98, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 99, "VarInt").needsReview("NOTE(while(((id = input.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.read() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 100, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 101, "VarInt id, double movementX, double movementY, double movementZ");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 102, "VarInt entity").needsReview("NOTE(do-while(((slotId & -128) != 0)) -> [Byte slotId, ItemStack itemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 103, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 104, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 105, "VarInt slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 106, "String objectiveName, byte method").needsReview("NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, VarInt renderType] NOTE(helper decode() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 107, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.setPlayerInventory, 108, "VarInt slot, ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 109, "String name, byte method, if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 110, "String owner, String objectiveName, VarInt score, NBT display, TODO numberFormat").needsReview("NOTE(unmapped codec NumberFormatTypes.OPTIONAL_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 111, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 112, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 113, "long gameTime, TODO clockUpdates").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, WorldClock.STREAM_CODEC, ClockNetworkState.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 114, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 115, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 116, "VarInt source, VarInt id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 117, "VarInt source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 118, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 119, "byte flags, if ((flags & 1) > 0) [VarInt source], if ((flags & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 120, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 121, "NBT content, byte overlay");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 122, "NBT header, NBT footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 123, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 124, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 125, "VarInt id, TODO change, TODO relatives, byte onGround").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.testInstanceBlockStatus, 126, "NBT status, TODO size").needsReview("NOTE(unmapped codec ByteBufCodecs.optional(Vec3i.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 127, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 128, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 129, "String, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 130, "byte reset, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 131, "VarInt getEntityId, TODO getValues").needsReview("NOTE(unmapped codec ClientboundUpdateAttributesPacket.AttributeSnapshot.STREAM_CODEC.apply(ByteBufCodecs.li...); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 132, "VarInt entityId, VarInt effectAmplifier, VarInt effectDurationTicks, byte flags").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 133, "TODO itemSets, TODO stonecutterRecipes").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, ResourceKey.streamCodec(RecipePropertySet.TYPE_KEY), Re...); NOTE(unmapped codec SingleInputSet.noRecipeCodec()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 134, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 135, "VarInt id, double accelerationPower");
		reg("PLAY", "CLIENTBOUND", PacketType.customReportDetails, 136, "TODO details").needsReview("NOTE(unmapped codec DETAILS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverLinks, 137, "TODO links").needsReview("NOTE(unmapped codec ServerLinks.UNTRUSTED_LINKS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.trackedWaypoint, 138, "TODO operation, TODO waypoint").needsReview("NOTE(unmapped codec ClientboundTrackedWaypointPacket.Operation.STREAM_CODEC); NOTE(unmapped codec TrackedWaypoint.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearDialog, 139, "");
		reg("PLAY", "CLIENTBOUND", PacketType.showDialog, 140, "TODO dialog").needsReview("NOTE(unmapped codec Dialog.STREAM_CODEC); unresolved field in args");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.loginCustomPayload, 2, "VarInt transactionId");
		reg("LOGIN", "SERVERBOUND", PacketType.loginAcknowledged, 3, "");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.loginFail, 0, "NBT reason");
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "TODO gameProfile").needsReview("NOTE(unmapped codec ByteBufCodecs.GAME_PROFILE); unresolved field in args");

		// STATUS / SERVERBOUND
		reg("STATUS", "SERVERBOUND", PacketType.serverStatus, 0, "");

		// STATUS / CLIENTBOUND
		reg("STATUS", "CLIENTBOUND", PacketType.serverStatus, 0, "TODO status").needsReview("NOTE(unmapped codec ByteBufCodecs.lenientJson(32767).apply(ByteBufCodecs.fromCodec(OPS, ServerStatus.CODEC))); unresolved field in args");
	
		// also covers (same protocol and packet table): 26.1.1, 26.1.2
		this.aliases.add("26.1.1");
		this.aliases.add("26.1.2");
}
}
