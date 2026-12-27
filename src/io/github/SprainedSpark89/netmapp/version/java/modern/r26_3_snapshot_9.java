package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 26.3-snapshot-9 (protocol 1073742155).
 * Diff table: extends {@code r26_3_snapshot_8} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r26_3_snapshot_9 extends r26_3_snapshot_8 {

	public r26_3_snapshot_9(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "26.3-snapshot-9";
		this.protocolNumber = 1073742155;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 60, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, String data, float, VarLong seed, byte flags").needsReview("NOTE(helper decode() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 66, "TODO hand, TODO hitResult, VarInt sequence").needsReview("NOTE(unmapped codec InteractionHand.STREAM_CODEC); NOTE(unmapped codec BlockHitResult.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 67, "TODO hand, VarInt sequence, float yRot, float xRot").needsReview("NOTE(unmapped codec InteractionHand.STREAM_CODEC); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 58, "TODO hand").needsReview("NOTE(unmapped codec InteractionHand.STREAM_CODEC); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 132, "byte shouldReset, TODO added, TODO removed, TODO progress, byte showAdvancements").needsReview("NOTE(unmapped codec ClientboundUpdateAdvancementsPacket.PositionedAdvancement.STREAM_CODEC.apply(ByteBufCod...); NOTE(unmapped codec Identifier.STREAM_CODEC.apply(ByteBufCodecs.collection(Sets::newLinkedHashSetWithExpect...); NOTE(unmapped codec ByteBufCodecs.map(HashMap::new, Identifier.STREAM_CODEC, AdvancementProgress.STREAM_CODEC)); unresolved field in args");
	}
}
