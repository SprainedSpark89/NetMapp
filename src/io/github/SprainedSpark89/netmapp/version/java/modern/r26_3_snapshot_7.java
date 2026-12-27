package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.3-snapshot-7 (protocol 1073742153).
 * Diff table: extends {@code r26_3_snapshot_6} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_3_snapshot_7 extends r26_3_snapshot_6 {

	public r26_3_snapshot_7(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.3-snapshot-7";
		this.protocolNumber = 1073742153;

		// PLAY / SERVERBOUND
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
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 60, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte flags");
		reg("PLAY", "SERVERBOUND", PacketType.setTestBlock, 61, "long position, TODO mode, String message").needsReview("NOTE(unmapped codec TestBlockMode.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 62, "long pos, String lines, TODO slot").needsReview("NOTE(unmapped codec SignTextSlot.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.spectatorAction, 63, "TODO spectateEntityId").needsReview("NOTE(unmapped codec ByteBufCodecs.OPTIONAL_VAR_INT); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.swingAnimation, 122, "VarInt entityId, TODO hand, TODO animation").needsReview("NOTE(unmapped codec InteractionHand.STREAM_CODEC); NOTE(unmapped codec SwingAnimation.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.systemChat, 123, "NBT content, byte overlay");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 124, "NBT header, NBT footer");
		reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 125, "VarInt transactionId, NBT tag");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 126, "VarInt itemId, VarInt playerId, VarInt amount");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 127, "VarInt id, TODO change, TODO relatives, byte onGround").needsReview("NOTE(unmapped codec PositionMoveRotation.STREAM_CODEC); NOTE(unmapped codec Relative.SET_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.testInstanceBlockStatus, 128, "NBT status, TODO size").needsReview("NOTE(unmapped codec ByteBufCodecs.optional(Vec3i.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingState, 129, "float, byte");
		reg("PLAY", "CLIENTBOUND", PacketType.tickingStep, 130, "VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.transfer, 131, "String, VarInt");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 132, "byte shouldReset, TODO added, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(unmapped codec AdvancementHolder.LIST_STREAM_CODEC); NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.collection(Sets::newLinkedHashSetWithExpect...); NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, AdvancementProgress.STREAM_CODEC)); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 133, "VarInt getEntityId, TODO getValues").needsReview("NOTE(unmapped codec ClientboundUpdateAttributesPacket.AttributeSnapshot.STREAM_CODEC.apply(ByteBufCodecs.li...); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 134, "VarInt entityId, VarInt effectAmplifier, VarInt effectDurationTicks, byte flags").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 135, "TODO itemSets, TODO stonecutterRecipes").needsReview("NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, ResourceKey.streamCodec(RecipePropertySet.TYPE_KEY), Re...); NOTE(unmapped codec SingleInputSet.noRecipeCodec()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 136, "TODO tags").needsReview("NOTE(unmapped codec ByteBufCodecs.map(IdentityHashMap::new, ResourceKey.REGISTRY_STREAM_CODEC, NetworkPaylo...); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.projectilePower, 137, "VarInt id, double accelerationPower");
		reg("PLAY", "CLIENTBOUND", PacketType.customReportDetails, 138, "TODO details").needsReview("NOTE(unmapped codec DETAILS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.serverLinks, 139, "TODO links").needsReview("NOTE(unmapped codec ServerLinks.UNTRUSTED_LINKS_STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.trackedWaypoint, 140, "TODO operation, TODO waypoint").needsReview("NOTE(unmapped codec ClientboundTrackedWaypointPacket.Operation.STREAM_CODEC); NOTE(unmapped codec TrackedWaypoint.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.clearDialog, 141, "");
		reg("PLAY", "CLIENTBOUND", PacketType.showDialog, 142, "TODO dialog").needsReview("NOTE(unmapped codec Dialog.STREAM_CODEC); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.armSwing, "PLAY", "SERVERBOUND");
	}
}
