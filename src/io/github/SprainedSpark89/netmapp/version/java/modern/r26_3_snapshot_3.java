package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.3-snapshot-3 (protocol 1073742149).
 * Diff table: extends {@code r26_3_snapshot_2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_3_snapshot_3 extends r26_3_snapshot_2 {

	public r26_3_snapshot_3(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.3-snapshot-3";
		this.protocolNumber = 1073742149;

		// CONFIGURATION / CLIENTBOUND
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.postEffects, 10, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.storeCookie, 11, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.transfer, 12, "String, VarInt");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.updateEnabledFeatures, 13, "TODO").needsReview("NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.tags, 14, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.selectKnownPacks, 15, "TODO knownPacks").needsReview("NOTE(unmapped codec KnownPack.STREAM_CODEC.apply(ByteBufCodecs.list())); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.customReportDetails, 16, "TODO details").needsReview("NOTE(unmapped codec DETAILS_STREAM_CODEC); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.serverLinks, 17, "TODO links").needsReview("NOTE(unmapped codec ServerLinks.UNTRUSTED_LINKS_STREAM_CODEC); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.clearDialog, 18, "");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.showDialog, 19, "TODO dialog").needsReview("NOTE(unmapped codec Dialog.CONTEXT_FREE_STREAM_CODEC.map(Holder::direct, Holder::value)); unresolved field in args");
		reg("CONFIGURATION", "CLIENTBOUND", PacketType.codeOfConduct, 20, "String codeOfConduct");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 34, "TODO movingTo, byte onGround").needsReview("NOTE(unmapped codec PositionAndRotation.STREAM_CODEC); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityPositionSync, 35, "VarInt id, TODO position, float yRot, float xRot, byte onGround").needsReview("NOTE(unmapped codec PositionPath.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.explosion, 36, "double centerX, double centerY, double centerZ, float radius, int blockCount, double playerKnockbackX, double playerKnockbackY, double playerKnockbackZ, TODO explosionParticle, TODO explosionSound, TODO blockParticles, byte playSound").needsReview("NOTE(unmapped codec ParticleTypes.STREAM_CODEC); NOTE(unmapped codec SoundEvent.STREAM_CODEC); NOTE(unmapped codec WeightedList.streamCodec(ExplosionParticleInfo.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 53, "VarInt entityId, VarInt properties").needsReview("NOTE(helper VecDelta.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 54, "VarInt entityId, VarInt properties, byte yRot, byte xRot").needsReview("NOTE(helper VecDelta.read() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 56, "VarInt entityId, byte onGround, byte yRot, byte xRot");
		reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 57, "TODO no read method found").needsReview("NOTE(no read method found); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.postEffects, 82, "TODO").needsReview("NOTE(unmapped stream call readList()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 83, "byte");
		reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 84, "VarInt entityId, byte yHeadRot");
		reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 85, "long sectionPos, VarInt count").needsReview("NOTE(for(i < count) -> [VarLong packedChange])");
		reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 86, "TODO tab").needsReview("NOTE(unmapped stream call readNullable()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverData, 87, "NBT motd, byte[] iconBytes");
		reg("PLAY", "CLIENTBOUND", PacketType.setActionBarText, 88, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderCenter, 89, "double newCenterX, double newCenterZ");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderLerpSize, 90, "double oldSize, double newSize, VarLong lerpTime");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderSize, 91, "double size");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDelay, 92, "VarInt warningDelay");
		reg("PLAY", "CLIENTBOUND", PacketType.setBorderWarningDistance, 93, "VarInt warningBlocks");
		reg("PLAY", "CLIENTBOUND", PacketType.camera, 94, "VarInt cameraId");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 95, "VarInt x, VarInt z");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 96, "VarInt radius");
		reg("PLAY", "CLIENTBOUND", PacketType.setCursorItem, 97, "ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 98, "TODO respawnData").needsReview("NOTE(unmapped codec RespawnData.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 99, "VarInt slot, String objectiveName");
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 100, "VarInt").needsReview("NOTE(while(((id = input.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.read() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 101, "int sourceId, int destId");
		reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 102, "VarInt id, double movementX, double movementY, double movementZ");
		reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 103, "VarInt entity").needsReview("NOTE(do-while(((slotId & -128) != 0)) -> [Byte slotId, ItemStack itemStack])");
		reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 104, "float experienceProgress, VarInt experienceLevel, VarInt totalExperience");
		reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 105, "float health, VarInt food, float saturation");
		reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 106, "VarInt slot");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 107, "String objectiveName, byte method").needsReview("NOTE(if((this.method != 0 && this.method != 2)) -> else[NBT displayName, VarInt renderType] NOTE(helper decode() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 108, "VarInt vehicle, int[] passengers");
		reg("PLAY", "CLIENTBOUND", PacketType.setPlayerInventory, 109, "VarInt slot, ItemStack contents");
		reg("PLAY", "CLIENTBOUND", PacketType.team, 110, "String name, byte method").needsReview("NOTE(if((shouldHaveParameters(this.method))) ->  NOTE(helper decode() consumes stream data)); NOTE(if((shouldHavePlayerList(this.method))) -> [TODO(readList) players] NOTE(unmapped stream call readList()))");
		reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 111, "String owner, String objectiveName, VarInt score, NBT display, TODO numberFormat").needsReview("NOTE(unmapped codec NumberFormatTypes.OPTIONAL_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setSimulationDistance, 112, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.setSubtitleText, 113, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 114, "long gameTime, TODO clockUpdates").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, WorldClock.STREAM_CODEC, ClockNetworkState.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitleText, 115, "NBT text");
		reg("PLAY", "CLIENTBOUND", PacketType.setTitlesAnimation, 116, "int fadeIn, int stay, int fadeOut");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 117, "VarInt source, VarInt id, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 118, "VarInt source, int x, int y, int z, float volume, float pitch, long seed").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.startConfiguration, 119, "");
		reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 120, "byte flags, if ((flags & 1) > 0) [VarInt source], if ((flags & 2) > 0) [String name]");
		reg("PLAY", "CLIENTBOUND", PacketType.storeCookie, 121, "String").needsReview("NOTE(helper PAYLOAD_STREAM_CODEC.decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 122, "NBT content, byte overlay");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 123, "NBT header, NBT footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 124, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 125, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 126, "VarInt id, TODO change, TODO relatives, byte onGround").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.testInstanceBlockStatus, 127, "NBT status, TODO size").needsReview("NOTE(unmapped codec ByteBufCodecs.optional(Vec3i.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 128, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 129, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 130, "String, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 131, "byte reset, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(helper decode() consumes stream data); NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 132, "VarInt getEntityId, TODO getValues").needsReview("NOTE(unmapped codec ClientboundUpdateAttributesPacket.AttributeSnapshot.STREAM_CODEC.apply(ByteBufCodecs.li...); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 133, "VarInt entityId, VarInt effectAmplifier, VarInt effectDurationTicks, byte flags").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 134, "TODO itemSets, TODO stonecutterRecipes").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, ResourceKey.streamCodec(RecipePropertySet.TYPE_KEY), Re...); NOTE(unmapped codec SingleInputSet.noRecipeCodec()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 135, "TODO tags").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 136, "VarInt id, double accelerationPower");
		reg("PLAY", "CLIENTBOUND", PacketType.customReportDetails, 137, "TODO details").needsReview("NOTE(unmapped codec DETAILS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverLinks, 138, "TODO links").needsReview("NOTE(unmapped codec ServerLinks.UNTRUSTED_LINKS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.trackedWaypoint, 139, "TODO operation, TODO waypoint").needsReview("NOTE(unmapped codec ClientboundTrackedWaypointPacket.Operation.STREAM_CODEC); NOTE(unmapped codec TrackedWaypoint.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearDialog, 140, "");
		reg("PLAY", "CLIENTBOUND", PacketType.showDialog, 141, "TODO dialog").needsReview("NOTE(unmapped codec Dialog.STREAM_CODEC); unresolved field in args");
	}
}
