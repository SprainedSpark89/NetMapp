package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.21.9 (protocol 773).
 * Diff table: extends {@code r1_21_7} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_21_9 extends r1_21_7 {

	public r1_21_9(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.21.9";
		this.protocolNumber = 773;

		// CONFIGURATION / SERVERBOUND
		reg("CONFIGURATION", "SERVERBOUND", PacketType.acceptCodeOfConduct, 9, "");

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.codeOfConduct, 19, "String codeOfConduct");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.debugSampleSubscription, 22, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.addEntity, 1, "VarInt id, long uuidMost, long uuidLeast, VarInt type, double x, double y, double z, TODO movement, byte xRot, byte yRot, byte yHeadRot, VarInt data").needsReview("NOTE(unmapped stream call readLpVec3()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugBlockValue, 26, "long blockPos, TODO update").needsReview("NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugChunkValue, 27, "TODO chunkPos, TODO update").needsReview("NOTE(unmapped codec ChunkPos.STREAM_CODEC); NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugEntityValue, 28, "VarInt entityId, TODO update").needsReview("NOTE(unmapped codec Update.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugEvent, 29, "TODO event").needsReview("NOTE(unmapped codec Event.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.debugSample, 30, "long[], VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.deleteChat, 31, "").needsReview("NOTE(helper read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 32, "NBT reason");
		reg("PLAY", "CLIENTBOUND", PacketType.disguisedChat, 33, "NBT message, TODO chatType").needsReview("NOTE(unmapped codec ChatType.Bound.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 34, "int entityId, byte eventId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPositionSync, 35, "VarInt id, TODO values, byte onGround").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 36, "double centerX, double centerY, double centerZ, float radius, int blockCount, double playerKnockbackX, double playerKnockbackY, double playerKnockbackZ, TODO explosionParticle, TODO explosionSound, TODO blockParticles").needsReview("NOTE(unmapped codec ParticleTypes.STREAM_CODEC); NOTE(unmapped codec SoundEvent.STREAM_CODEC); NOTE(unmapped codec WeightedList.streamCodec(ExplosionParticleInfo.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 37, "TODO").needsReview("NOTE(unmapped stream call readChunkPos()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 38, "byte, float param");
		reg("PLAY", "CLIENTBOUND", PacketType.gameTestHighlightPos, 39, "long absolutePos, long relativePos");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 40, "TODO containerId, VarInt inventoryColumns, int entityId").needsReview("NOTE(unmapped stream call readContainerId()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.hurtAnimation, 41, "VarInt, float");
		reg("PLAY", "CLIENTBOUND", PacketType.initializeBorder, 42, "double newCenterX, double newCenterZ, double oldSize, double newSize, VarLong lerpTime, VarInt newAbsoluteMaxSize, VarInt warningBlocks, VarInt warningTime");
		reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 43, "long id");
		reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 44, "int x, int z");
		reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 45, "int type, long pos, int data, byte globalEvent");
		reg("PLAY", "CLIENTBOUND", PacketType.particle, 46, "byte overrideLimiter, byte alwaysShow, double x, double y, double z, float xDist, float yDist, float zDist, float maxSpeed, int count").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 47, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.login, 48, "int, byte, TODO, VarInt, VarInt, VarInt, byte, byte, byte, byte").needsReview("NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 49, "TODO mapId, byte scale, byte locked, TODO decorations, TODO colorPatch").needsReview("NOTE(unmapped codec MapId.STREAM_CODEC); NOTE(unmapped codec MapDecoration.STREAM_CODEC.apply(ByteBufCodecs.list()).apply(ByteBufCodecs::optional)); NOTE(unmapped codec MapPatch.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 50, "TODO containerId, VarInt villagerLevel, VarInt villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call readContainerId()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 51, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 52, "VarInt $$1, short $$2, short $$3, short $$4, byte $$5, byte $$6, byte $$7");
		reg("PLAY", "CLIENTBOUND", PacketType.moveMinecart, 53, "VarInt entityId, TODO lerpSteps").needsReview("NOTE(unmapped codec MinecartStep.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 54, "VarInt $$1, byte $$2, byte $$3, byte $$4");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 55, "double positionX, double positionY, double positionZ, float yRot, float xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 56, "VarInt hand");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 57, "VarInt getContainerId, VarInt getType, NBT getTitle");
		reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 58, "long pos, byte isFrontText");
		reg("PLAY", "CLIENTBOUND", PacketType.pingRequest, 59, "int id");
		reg("PLAY", "CLIENTBOUND", PacketType.ping, 60, "long");
		reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 61, "VarInt containerId, TODO recipeDisplay").needsReview("NOTE(unmapped codec RecipeDisplay.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 62, "byte $$1, float flyingSpeed, float walkingSpeed");
		reg("PLAY", "CLIENTBOUND", PacketType.playerChat, 63, "VarInt, long uuidMost, long uuidLeast, VarInt, TODO").needsReview("NOTE(unmapped stream call readNullable()); NOTE(helper FriendlyByteBuf.readNullable() consumes stream data); NOTE(helper FilterMask.read() consumes stream data); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnd, 64, "VarInt duration");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatEnter, 65, "");
		reg("PLAY", "CLIENTBOUND", PacketType.playerCombatKill, 66, "VarInt playerId, NBT message");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoRemove, 67, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfoUpdate, 68, "TODO actions, TODO entries").needsReview("NOTE(unmapped stream call readEnumSet()); NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 69, "VarInt fromAnchor, double x, double y, double z, byte atEntity, if (atEntity) != 0 [VarInt entity, VarInt toAnchor]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 70, "VarInt id, TODO change, TODO relatives").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRotation, 71, "float yRot, byte relativeY, float xRot, byte relativeX");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookAdd, 72, "TODO entries, byte replace").needsReview("NOTE(unmapped codec ClientboundRecipeBookAddPacket.Entry.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookRemove, 73, "TODO recipes").needsReview("NOTE(unmapped codec RecipeDisplayId.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.recipeBookSettings, 74, "TODO bookSettings").needsReview("NOTE(unmapped codec RecipeBookSettings.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 75, "TODO entityIds").needsReview("NOTE(unmapped stream call readIntIdList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 76, "VarInt entityId, TODO effect").needsReview("NOTE(unmapped codec MobEffect.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resetScore, 77, "String, TODO").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPop, 78, "TODO").needsReview("NOTE(unmapped stream call readOptional()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.resourcePackPush, 79, "long idMost, long idLeast, String url, String hash, byte required, NBT prompt");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 80, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 81, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 82, "long sectionPos, VarInt $$1").needsReview("NOTE(for($$2 < $$1) -> [VarLong $$3])");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 83, "TODO tab").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 84, "NBT motd, byte[] iconBytes");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 85, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 86, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 87, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 88, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 89, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 90, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 91, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 92, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 93, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.setCursorItem, 94, "ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 95, "TODO respawnData").needsReview("NOTE(unmapped codec RespawnData.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 96, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 97, "VarInt").needsReview("NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper read() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 98, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 99, "VarInt id, TODO movement").needsReview("NOTE(unmapped stream call readLpVec3()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 100, "VarInt entity").needsReview("NOTE(do-while((($$1 & -128) != 0)) -> [Byte $$1, ItemStack $$3])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 101, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 102, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 103, "VarInt slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 104, "String objectiveName, byte method").needsReview("NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, VarInt renderType] NOTE(helper decode() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 105, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.setPlayerInventory, 106, "VarInt slot, ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 107, "String name, byte method").needsReview("NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(readList) players] NOTE(unmapped stream call readList()))");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 108, "String owner, String objectiveName, VarInt score, NBT display, TODO numberFormat").needsReview("NOTE(unmapped codec NumberFormatTypes.OPTIONAL_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 109, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 110, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 111, "long gameTime, long dayTime, byte tickDayTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 112, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 113, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 114, "VarInt source, VarInt id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 115, "VarInt source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 116, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 117, "byte $$1, if (($$1 & 1) > 0) [VarInt source], if (($$1 & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 118, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 119, "NBT content, byte overlay");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 120, "NBT header, NBT footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 121, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 122, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 123, "VarInt id, TODO change, TODO relatives, byte onGround").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.testInstanceBlockStatus, 124, "NBT status, TODO size").needsReview("NOTE(unmapped codec ByteBufCodecs.optional(Vec3i.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 125, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 126, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 127, "String, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 128, "byte reset, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 129, "VarInt getEntityId, TODO getValues").needsReview("NOTE(unmapped codec ClientboundUpdateAttributesPacket.AttributeSnapshot.STREAM_CODEC.apply(ByteBufCodecs.li...); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 130, "VarInt entityId, VarInt effectAmplifier, VarInt effectDurationTicks, byte flags").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 131, "TODO itemSets, TODO stonecutterRecipes").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, ResourceKey.streamCodec(RecipePropertySet.TYPE_KEY), Re...); NOTE(unmapped codec SingleInputSet.noRecipeCodec()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 132, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 133, "VarInt id, double accelerationPower");
		reg("PLAY", "CLIENTBOUND", PacketType.customReportDetails, 134, "TODO details").needsReview("NOTE(unmapped codec DETAILS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverLinks, 135, "TODO links").needsReview("NOTE(unmapped codec ServerLinks.UNTRUSTED_LINKS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.trackedWaypoint, 136, "TODO operation, TODO waypoint").needsReview("NOTE(unmapped codec ClientboundTrackedWaypointPacket.Operation.STREAM_CODEC); NOTE(unmapped codec TrackedWaypoint.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearDialog, 137, "");
		reg("PLAY", "CLIENTBOUND", PacketType.showDialog, 138, "TODO dialog").needsReview("NOTE(unmapped codec Dialog.STREAM_CODEC); unresolved field in args");

		// also covers (same protocol and packet table): 1.21.10
		this.aliases.add("1.21.10");
	}
}
