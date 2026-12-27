package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.20.5 (protocol 766).
 * Diff table: extends {@code r1_20_3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_20_5 extends r1_20_3 {

	public r1_20_5(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.20.5";
		this.protocolNumber = 766;

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.cookieResponse, 1, "String, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.customPayload, 2, "String identifier, Bytes data");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.finishConfiguration, 3, "");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.keepAlive, 4, "long id");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.pong, 5, "int id");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.resourcePack, 6, "long uuidMost, long uuidLeast, VarInt");
		reg("CONFIGURATION", "SERVERBOUND", PacketType.selectKnownPacks, 7, "TODO knownPacks").needsReview("NOTE(unmapped codec KnownPack.STREAM_CODEC.apply(ByteBufCodecs.list(64))); unresolved field in args");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.cookieRequest, 0, "String");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.customPayload, 1, "String identifier, Bytes data");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.disconnect, 2, "NBT reason");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.finishConfiguration, 3, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.keepAlive, 4, "long id");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.pingRequest, 5, "int id");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resetChat, 6, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.registryData, 7, "TODO registry, TODO entries").needsReview("NOTE(unmapped codec REGISTRY_KEY_STREAM_CODEC); NOTE(unmapped codec PackedRegistryEntry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPop, 8, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.resourcePackPush, 9, "long idMost, long idLeast, String url, String hash, byte required, NBT prompt");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.storeCookie, 10, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.transfer, 11, "String, VarInt");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 12, "TODO").needsReview("NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 13, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.selectKnownPacks, 14, "TODO knownPacks").needsReview("NOTE(unmapped codec KnownPack.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatCommand, 4, "String");
		reg("PLAY", "SERVERBOUND", PacketType.chatCommandSigned, 5, "String, TODO, long").needsReview("NOTE(unmapped stream call readInstant()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 6, "String, TODO, long, TODO").needsReview("NOTE(unmapped stream call readInstant()); NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 7, "").needsReview("NOTE(helper read() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.chunkBatchReceived, 8, "float");
		reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 9, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 10, "");
		reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 11, "VarInt id, String command");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 12, "");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 13, "VarInt containerId, VarInt buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 14, "byte containerId, VarInt stateId, short slotNum, byte buttonNum, VarInt clickType, ItemStack carriedItem").needsReview("NOTE(helper SLOTS_STREAM_CODEC.decode() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 15, "byte containerId");
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 16, "VarInt, VarInt, byte");
		reg("PLAY", "SERVERBOUND", PacketType.cookieResponse, 17, "String, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customPayload, 18, "String identifier, Bytes data");
		reg("PLAY", "SERVERBOUND", PacketType.debugSampleSubscription, 19, "VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 20, "VarInt slot, TODO pages, String title").needsReview("NOTE(unmapped codec ByteBufCodecs.stringUtf8(8192).apply(ByteBufCodecs.list(200))); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.queryEntityNbt, 21, "VarInt transactionId, VarInt entityId");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 22, "VarInt entityId, VarInt $$1, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.jigsawGenerate, 23, "long pos, VarInt levels, byte keepJigsaws");
		reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 24, "long id");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 25, "byte locked");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 26, "double $$1, double $$2, double $$3, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 27, "double $$1, double $$2, double $$3, float $$4, float $$5, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 28, "float $$1, float $$2, byte");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 29, "byte");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 30, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 31, "byte left, byte right");
		reg("PLAY", "SERVERBOUND", PacketType.pickItem, 32, "VarInt slot");
		reg("PLAY", "SERVERBOUND", PacketType.ping, 33, "long time");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 34, "byte containerId, String recipe, byte shiftDown");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 35, "byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 36, "VarInt action, long pos, byte, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 37, "VarInt id, VarInt action, VarInt data");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 38, "float xxa, float zza, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.pong, 39, "int id");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 40, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 41, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 42, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 43, "long uuidMost, long uuidLeast, VarInt");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 44, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 45, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 46, "VarInt primary, VarInt secondary");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 47, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 48, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 49, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 50, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 51, "long pos, String name, String target, String pool, String finalState, VarInt selectionPriority, VarInt placementPriority");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 52, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 53, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 54, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 55, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 56, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 57, "VarInt hand, VarInt sequence");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 4, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 7, "long getPos, VarInt getType, NBT getTag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 9, "long getPos, VarInt getBlockState");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 10, "long idMost, long idLeast, VarInt $$1").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "VarInt id, VarInt start, VarInt length, TODO suggestions").needsReview("NOTE(unmapped codec ClientboundCommandSuggestionsPacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 19, "byte containerId, VarInt stateId, ItemStack carriedItem").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.cookieRequest, 22, "String");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "VarInt item, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 24, "VarInt, TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "String identifier, Bytes data");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 26, "VarInt, TODO").needsReview("NOTE(helper DAMAGE_TYPE_ID_STREAM_CODEC.decode() consumes stream data); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugSample, 27, "long[], VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 28, "").needsReview("NOTE(helper read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 29, "NBT reason");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 30, "NBT message, TODO chatType").needsReview("NOTE(unmapped codec ChatType.Bound.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 31, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 32, "double x, double y, double z, float power, TODO toBlow, float knockbackX, float knockbackY, float knockbackZ, VarInt blockInteraction").needsReview("NOTE(unmapped stream call readList()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 33, "TODO").needsReview("NOTE(unmapped stream call readChunkPos()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 34, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 35, "byte containerId, VarInt size, int entityId");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 36, "VarInt, float");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 37, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 38, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 39, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 40, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 41, "byte overrideLimiter, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 42, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 43, "int, byte, TODO, VarInt, VarInt, VarInt, byte, byte, byte, byte").needsReview("NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 44, "TODO mapId, byte scale, byte locked, TODO decorations, TODO colorPatch").needsReview("NOTE(unmapped codec MapId.STREAM_CODEC); NOTE(unmapped codec MapDecoration.STREAM_CODEC.apply(ByteBufCodecs.list()).apply(ByteBufCodecs::optional)); NOTE(unmapped codec MapPatch.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 45, "VarInt containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 46, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 47, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 48, "VarInt $$1, byte $$2, byte $$3, byte $$4");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 49, "double x, double y, double z, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 50, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 51, "VarInt getContainerId, VarInt getType, NBT getTitle");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 52, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 53, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 54, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 55, "byte containerId, String recipe");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 56, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 57, "long uuidMost, long uuidLeast, VarInt, TODO").needsReview("NOTE(unmapped stream call readNullable()); NOTE(helper FriendlyByteBuf.readNullable() consumes stream data); NOTE(helper FilterMask.read() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 58, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 59, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 60, "VarInt playerId, NBT message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 61, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 62, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call readEnumSet()); NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 63, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 64, "double x, double y, double z, float yRot, float xRot, byte, VarInt id");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 65, "VarInt state, TODO recipes").needsReview("NOTE(helper RecipeBookSettings.read() consumes stream data); NOTE(unmapped stream call readList()); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [TODO(readList) toHighlight] NOTE(unmapped stream call readList())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 66, "TODO entityIds").needsReview("NOTE(unmapped stream call readIntIdList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 67, "VarInt entityId, VarInt effect");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 68, "String, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 69, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 70, "long idMost, long idLeast, String url, String hash, byte required, NBT prompt");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 71, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 72, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 73, "long sectionPos, VarInt $$1, $$1 * [VarLong $$3]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 74, "TODO tab").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 75, "NBT motd, byte[] iconBytes");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 76, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 77, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 78, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 79, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 80, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 81, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 82, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 83, "byte slot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 84, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 85, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 86, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 87, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 88, "VarInt").needsReview("NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper read() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 89, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 90, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 91, "VarInt entity").needsReview("NOTE(do-while((($$2 & -128) != 0)) -> [Byte $$2, ItemStack $$4])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 92, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 93, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 94, "String objectiveName, byte method").needsReview("NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, VarInt renderType] NOTE(helper decode() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 95, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 96, "String name, byte method").needsReview("NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(readList) players] NOTE(unmapped stream call readList()))");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 97, "String owner, String objectiveName, VarInt score, NBT display, TODO numberFormat").needsReview("NOTE(unmapped codec NumberFormatTypes.OPTIONAL_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 98, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 99, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 100, "long gameTime, long dayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 101, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 102, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 103, "VarInt source, VarInt id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 104, "VarInt source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 105, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 106, "byte $$1, if (($$1 & 1) > 0) [VarInt source], if (($$1 & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 107, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 108, "NBT content, byte overlay");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 109, "NBT header, NBT footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 110, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 111, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 112, "VarInt id, double x, double y, double z, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 113, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 114, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 115, "String, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 116, "byte reset, TODO removed, TODO progress").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 117, "VarInt getEntityId, TODO getValues").needsReview("NOTE(unmapped codec ClientboundUpdateAttributesPacket.AttributeSnapshot.STREAM_CODEC.apply(ByteBufCodecs.li...); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 118, "VarInt entityId, VarInt effect, VarInt effectAmplifier, VarInt effectDurationTicks, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 119, "TODO recipes").needsReview("NOTE(unmapped codec RecipeHolder.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 120, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 121, "VarInt id, double xPower, double yPower, double zPower");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.cookieResponse, 4, "String, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "String serverId, byte[] publicKey, byte[] challenge, byte shouldAuthenticate");
		reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "TODO gameProfile, byte strictErrorHandling").needsReview("NOTE(unmapped codec ByteBufCodecs.GAME_PROFILE); unresolved field in args");
		reg("LOGIN", "CLIENTBOUND", PacketType.cookieRequest, 5, "String");

		// STATUS / CLIENTBOUND
		reg("STATUS", "CLIENTBOUND", PacketType.ping, 1, "long");

		// present in the parent, gone in this version
		unreg(PacketType.bundleDelimiter, "CONFIGURATION", "SERVERBOUND");

		// also covers (same protocol and packet table): 1.20.6
		this.aliases.add("1.20.6");
	}
}
