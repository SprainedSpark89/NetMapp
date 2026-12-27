package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.1-snapshot-1 (protocol 1073742111).
 * Diff table: extends {@code r1_21_11_rc3} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_1_snapshot_1 extends r1_21_11_rc3 {

	public r26_1_snapshot_1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.1-snapshot-1";
		this.protocolNumber = 1073742111;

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
		reg("PLAY", "SERVERBOUND", PacketType.unknownC42092314, 3, "TODO difficulty").needsReview("NOTE(unmapped codec Difficulty.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.changeGameMode, 4, "TODO mode").needsReview("NOTE(unmapped codec GameType.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 8, "String string, long l, long l2, byte flag, if (flag) != 0 [byte b]");
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 9, "").needsReview("NOTE(helper Data.read() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.clientTickEnd, 12, "");
		reg("PLAY", "SERVERBOUND", PacketType.configurationAcknowledged, 15, "");
		reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 16, "VarInt containerId, VarInt buttonId");
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 17, "VarInt containerId, VarInt stateId, short slotNum, byte buttonNum, TODO containerInput, TODO changedSlots, TODO carriedItem").needsReview("NOTE(unmapped codec ContainerInput.STREAM_CODEC); NOTE(unmapped codec SLOTS_STREAM_CODEC); NOTE(unmapped codec HashedStack.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 23, "VarInt slot, TODO pages, String title").needsReview("NOTE(unmapped codec ByteBufCodecs.stringUtf8(1024).apply(ByteBufCodecs.list(100))); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 25, "VarInt entityId, VarInt type, byte usingSecondaryAction").needsReview("NOTE(helper apply() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 29, "double x, double y, double z, byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 30, "double x, double y, double z, float yRot, float xRot, byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 31, "float yRot, float xRot, byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.playerMove, 32, "byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 33, "double positionX, double positionY, double positionZ, float yRot, float xRot, byte onGround");
		reg("PLAY", "SERVERBOUND", PacketType.pickItemFromBlock, 35, "long pos, byte includeData");
		reg("PLAY", "SERVERBOUND", PacketType.pickItemFromEntity, 36, "VarInt id, byte includeData");
		reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 38, "VarInt containerId, TODO recipe, byte useMaxItems").needsReview("NOTE(unmapped codec RecipeDisplayId.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 39, "byte bitfield");
		reg("PLAY", "SERVERBOUND", PacketType.playerInput, 42, "TODO input").needsReview("NOTE(unmapped codec Input.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerLoaded, 43, "");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 46, "TODO recipe").needsReview("NOTE(unmapped codec RecipeDisplayId.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 51, "TODO primary, TODO secondary").needsReview("NOTE(unmapped codec MobEffect.STREAM_CODEC.apply(ByteBufCodecs::optional)); NOTE(unmapped codec MobEffect.STREAM_CODEC.apply(ByteBufCodecs::optional)); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 53, "long pos, String command, VarInt mode, byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 55, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped codec ItemStack.validatedStreamCodec(ItemStack.OPTIONAL_UNTRUSTED_STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 57, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.setTestBlock, 58, "long position, TODO mode, String message").needsReview("NOTE(unmapped codec TestBlockMode.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.testInstanceBlockAction, 62, "long pos, TODO action, TODO data").needsReview("NOTE(unmapped codec ServerboundTestInstanceBlockActionPacket.Action.STREAM_CODEC); NOTE(unmapped codec Data.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.customClickAction, 65, "String id, TODO payload").needsReview("NOTE(unmapped codec UNTRUSTED_TAG_CODEC); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 1, "VarInt id, long uuidMost, long uuidLeast, VarInt type, double x, double y, double z, TODO movement, byte xRot, byte yRot, byte yHeadRot, VarInt data").needsReview("NOTE(unmapped stream call readLpVec3()); unresolved field in args");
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
		reg("PLAY", "CLIENTBOUND", PacketType.gameTestHighlightPos, 39, "long absolutePos, long relativePos");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 48, "int i, byte b, VarInt varInt, varInt * [String string], VarInt varInt2, VarInt varInt3, VarInt varInt4, byte b2, byte b3, byte b4, byte b5");
		reg("PLAY", "CLIENTBOUND", PacketType.lowDiskSpaceWarning, 49, "");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 50, "TODO mapId, byte scale, byte locked, TODO decorations, TODO colorPatch").needsReview("NOTE(unmapped codec MapId.STREAM_CODEC); NOTE(unmapped codec MapDecoration.STREAM_CODEC.apply(ByteBufCodecs.list()).apply(ByteBufCodecs::optional)); NOTE(unmapped codec MapPatch.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 51, "TODO containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call readContainerId()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 52, "VarInt entityId, short xa, short ya, short za, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 53, "VarInt entityId, short xa, short ya, short za, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.moveMinecart, 54, "VarInt entityId, TODO lerpSteps").needsReview("NOTE(unmapped codec MinecartStep.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 55, "VarInt entityId, byte yRot, byte xRot, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 56, "double positionX, double positionY, double positionZ, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 57, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 58, "VarInt getContainerId, VarInt getType, NBT getTitle");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 59, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 60, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 61, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 62, "VarInt containerId, TODO recipeDisplay").needsReview("NOTE(unmapped codec RecipeDisplay.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 63, "byte bitfield, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 64, "VarInt, long uuidMost, long uuidLeast, VarInt, TODO").needsReview("NOTE(unmapped stream call readNullable()); NOTE(helper FriendlyByteBuf.readNullable() consumes stream data); NOTE(helper FilterMask.read() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 65, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 66, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 67, "VarInt playerId, NBT message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 68, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 69, "VarInt actions, VarInt varInt, varInt * [long uuidMost, long uuidLeast]");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 70, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 71, "VarInt id, TODO change, TODO relatives").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRotation, 72, "float yRot, byte relativeY, float xRot, byte relativeX");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookAdd, 73, "TODO entries, byte replace").needsReview("NOTE(unmapped codec ClientboundRecipeBookAddPacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookRemove, 74, "TODO recipes").needsReview("NOTE(unmapped codec RecipeDisplayId.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookSettings, 75, "TODO bookSettings").needsReview("NOTE(unmapped codec RecipeBookSettings.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 76, "int[] entityIds");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 77, "VarInt entityId, TODO effect").needsReview("NOTE(unmapped codec MobEffect.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 78, "String string, byte flag, if (flag) != 0 [String string2]");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 79, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 80, "long idMost, long idLeast, String url, String hash, byte required, NBT prompt");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 81, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 82, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 83, "long sectionPos, VarInt count").needsReview("NOTE(for(i < count) -> [VarLong packedChange])");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 84, "byte flag, if (flag) != 0 [String string]");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 85, "NBT motd, byte[] iconBytes");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 86, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 87, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 88, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 89, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 90, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 91, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 92, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 93, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 94, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.setCursorItem, 95, "ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 96, "TODO respawnData").needsReview("NOTE(unmapped codec RespawnData.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 97, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 98, "VarInt").needsReview("NOTE(while(((id = input.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.read() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 99, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 100, "VarInt id, TODO movement").needsReview("NOTE(unmapped stream call readLpVec3()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 101, "VarInt entity").needsReview("NOTE(do-while(((slotId & -128) != 0)) -> [Byte slotId, ItemStack itemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 102, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 103, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 104, "VarInt slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 105, "String objectiveName, byte method").needsReview("NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, VarInt renderType] NOTE(helper decode() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 106, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.setPlayerInventory, 107, "VarInt slot, ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 108, "String name, byte method, if (((method == 0) || (method == 3)) || (method == 4)) [VarInt varInt, varInt * [String string]]");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 109, "String owner, String objectiveName, VarInt score, NBT display, TODO numberFormat").needsReview("NOTE(unmapped codec NumberFormatTypes.OPTIONAL_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 110, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 111, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 112, "long gameTime, long dayTime, byte tickDayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 113, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 114, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 115, "VarInt source, VarInt id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 116, "VarInt source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 117, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 118, "byte flags, if ((flags & 1) > 0) [VarInt source], if ((flags & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 119, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 120, "NBT content, byte overlay");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 121, "NBT header, NBT footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 122, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 123, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 124, "VarInt id, TODO change, TODO relatives, byte onGround").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.testInstanceBlockStatus, 125, "NBT status, TODO size").needsReview("NOTE(unmapped codec ByteBufCodecs.optional(Vec3i.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 126, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 127, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 128, "String, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 129, "byte reset, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 130, "VarInt getEntityId, TODO getValues").needsReview("NOTE(unmapped codec ClientboundUpdateAttributesPacket.AttributeSnapshot.STREAM_CODEC.apply(ByteBufCodecs.li...); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 131, "VarInt entityId, VarInt effectAmplifier, VarInt effectDurationTicks, byte flags").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 132, "TODO itemSets, TODO stonecutterRecipes").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, ResourceKey.streamCodec(RecipePropertySet.TYPE_KEY), Re...); NOTE(unmapped codec SingleInputSet.noRecipeCodec()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 133, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 134, "VarInt id, double accelerationPower");
		reg("PLAY", "CLIENTBOUND", PacketType.customReportDetails, 135, "TODO details").needsReview("NOTE(unmapped codec DETAILS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverLinks, 136, "TODO links").needsReview("NOTE(unmapped codec ServerLinks.UNTRUSTED_LINKS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.trackedWaypoint, 137, "TODO operation, TODO waypoint").needsReview("NOTE(unmapped codec ClientboundTrackedWaypointPacket.Operation.STREAM_CODEC); NOTE(unmapped codec TrackedWaypoint.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearDialog, 138, "");
		reg("PLAY", "CLIENTBOUND", PacketType.showDialog, 139, "TODO dialog").needsReview("NOTE(unmapped codec Dialog.STREAM_CODEC); unresolved field in args");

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
	}
}
