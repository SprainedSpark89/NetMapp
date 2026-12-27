package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.21.5 (protocol 770).
 * Diff table: extends {@code r1_21_4} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_21_5 extends r1_21_4 {

	public r1_21_5(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.21.5";
		this.protocolNumber = 770;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 16, "VarInt containerId, VarInt stateId, short slotNum, byte buttonNum, TODO clickType, TODO changedSlots, TODO carriedItem").needsReview("NOTE(unmapped codec ClickType.STREAM_CODEC); NOTE(unmapped codec SLOTS_STREAM_CODEC); NOTE(unmapped codec HashedStack.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 54, "short slotNum, TODO itemStack").needsReview("NOTE(unmapped codec ItemStack.validatedStreamCodec(ItemStack.OPTIONAL_UNTRUSTED_STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.setTestBlock, 57, "long position, TODO mode, String message").needsReview("NOTE(unmapped codec TestBlockMode.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 58, "long pos, byte isFrontText, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 59, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 60, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.testInstanceBlockAction, 61, "long pos, TODO action, TODO data").needsReview("NOTE(unmapped codec ServerboundTestInstanceBlockActionPacket.Action.STREAM_CODEC); NOTE(unmapped codec Data.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 62, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 63, "VarInt hand, VarInt sequence, float yRot, float xRot");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 2, "VarInt id, byte action");
		reg("PLAY", "CLIENTBOUND", PacketType.stats, 3, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.blockChangedAck, 4, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 5, "VarInt id, long pos, byte progress");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 6, "long getPos, VarInt getType, NBT getTag");
		reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 7, "long pos, byte b0, byte b1, VarInt block");
		reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 8, "long getPos, VarInt getBlockState");
		reg("PLAY", "CLIENTBOUND", PacketType.bossEvent, 9, "long idMost, long idLeast, VarInt $$1").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 10, "byte, byte locked");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchFinished, 11, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.chunkBatchStart, 12, "");
		reg("PLAY", "CLIENTBOUND", PacketType.chunksBiomes, 13, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearTitles, 14, "byte resetTimes");
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 15, "VarInt id, VarInt start, VarInt length, TODO suggestions").needsReview("NOTE(unmapped codec ClientboundCommandSuggestionsPacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 16, "TODO entries, VarInt rootIndex").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 17, "TODO containerId").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 18, "VarInt containerId, VarInt stateId, TODO items, ItemStack carriedItem").needsReview("NOTE(unmapped codec ItemStack.OPTIONAL_LIST_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 19, "TODO containerId, short id, short value").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 20, "TODO containerId, VarInt stateId, short slot, ItemStack itemStack").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.cookieRequest, 21, "String");
		reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 22, "String cooldownGroup, VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.customChatCompletions, 23, "VarInt, TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "String identifier, Bytes data");
		reg("PLAY", "CLIENTBOUND", PacketType.damageEvent, 25, "VarInt, TODO").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugSample, 26, "long[], VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 27, "").needsReview("NOTE(helper read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 28, "NBT reason");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 29, "NBT message, TODO chatType").needsReview("NOTE(unmapped codec ChatType.Bound.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 30, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPositionSync, 31, "VarInt id, TODO values, byte onGround").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 32, "double centerX, double centerY, double centerZ, double playerKnockbackX, double playerKnockbackY, double playerKnockbackZ, TODO explosionParticle, TODO explosionSound").needsReview("NOTE(unmapped codec ParticleTypes.STREAM_CODEC); NOTE(unmapped codec SoundEvent.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 33, "TODO").needsReview("NOTE(unmapped stream call readChunkPos()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 34, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 35, "TODO containerId, VarInt inventoryColumns, int entityId").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 36, "VarInt, float");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 37, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 38, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 39, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 40, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 41, "byte overrideLimiter, byte alwaysShow, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 42, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 43, "int, byte, TODO, VarInt, VarInt, VarInt, byte, byte, byte, byte").needsReview("NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 44, "TODO mapId, byte scale, byte locked, TODO decorations, TODO colorPatch").needsReview("NOTE(unmapped codec MapId.STREAM_CODEC); NOTE(unmapped codec MapDecoration.STREAM_CODEC.apply(ByteBufCodecs.list()).apply(ByteBufCodecs::optional)); NOTE(unmapped codec MapPatch.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 45, "TODO containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call readContainerId()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 46, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 47, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7");
		reg("PLAY", "CLIENTBOUND", PacketType.moveMinecart, 48, "VarInt entityId, TODO lerpSteps").needsReview("NOTE(unmapped codec MinecartStep.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 49, "VarInt $$1, byte $$2, byte $$3, byte $$4");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 50, "double positionX, double positionY, double positionZ, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 51, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 52, "VarInt getContainerId, VarInt getType, NBT getTitle");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 53, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 54, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 55, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 56, "VarInt containerId, TODO recipeDisplay").needsReview("NOTE(unmapped codec RecipeDisplay.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 57, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 58, "VarInt, long uuidMost, long uuidLeast, VarInt, TODO").needsReview("NOTE(unmapped stream call readNullable()); NOTE(helper FriendlyByteBuf.readNullable() consumes stream data); NOTE(helper FilterMask.read() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 59, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 60, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 61, "VarInt playerId, NBT message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 62, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 63, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call readEnumSet()); NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 64, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 65, "VarInt id, TODO change, TODO relatives").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRotation, 66, "float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookAdd, 67, "TODO entries, byte replace").needsReview("NOTE(unmapped codec ClientboundRecipeBookAddPacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookRemove, 68, "TODO recipes").needsReview("NOTE(unmapped codec RecipeDisplayId.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookSettings, 69, "TODO bookSettings").needsReview("NOTE(unmapped codec RecipeBookSettings.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 70, "TODO entityIds").needsReview("NOTE(unmapped stream call readIntIdList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 71, "VarInt entityId, TODO effect").needsReview("NOTE(unmapped codec MobEffect.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 72, "String, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 73, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 74, "long idMost, long idLeast, String url, String hash, byte required, NBT prompt");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 75, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 76, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 77, "long sectionPos, VarInt $$1, $$1 * [VarLong $$3]");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 78, "TODO tab").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 79, "NBT motd, byte[] iconBytes");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 80, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 81, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 82, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 83, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 84, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 85, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 86, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 87, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 88, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.setCursorItem, 89, "ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 90, "long pos, float angle");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 91, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 92, "VarInt").needsReview("NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper read() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 93, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 94, "VarInt id, short xa, short ya, short za");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 95, "VarInt entity").needsReview("NOTE(do-while((($$1 & -128) != 0)) -> [Byte $$1, ItemStack $$3])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 96, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 97, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 98, "VarInt slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 99, "String objectiveName, byte method").needsReview("NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, VarInt renderType] NOTE(helper decode() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 100, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.setPlayerInventory, 101, "VarInt slot, ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 102, "String name, byte method").needsReview("NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(readList) players] NOTE(unmapped stream call readList()))");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 103, "String owner, String objectiveName, VarInt score, NBT display, TODO numberFormat").needsReview("NOTE(unmapped codec NumberFormatTypes.OPTIONAL_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 104, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 105, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 106, "long gameTime, long dayTime, byte tickDayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 107, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 108, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 109, "VarInt source, VarInt id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 110, "VarInt source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 111, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 112, "byte $$1, if (($$1 & 1) > 0) [VarInt source], if (($$1 & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 113, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 114, "NBT content, byte overlay");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 115, "NBT header, NBT footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 116, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 117, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 118, "VarInt id, TODO change, TODO relatives, byte onGround").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.testInstanceBlockStatus, 119, "NBT status, TODO size").needsReview("NOTE(unmapped codec ByteBufCodecs.optional(Vec3i.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 123, "byte reset, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readMap()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.addExperienceOrb, "PLAY", "CLIENTBOUND");
	}
}
