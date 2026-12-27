package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 25w43a (protocol 1073742099).
 * Diff table: extends {@code r1_21_10_rc1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r25w43a extends r1_21_10_rc1 {

	public r25w43a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "25w43a";
		this.protocolNumber = 1073742099;

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatCommandSigned, 7, "TODO, TODO, long").needsReview("NOTE(unmapped stream call p()); NOTE(unmapped stream call s()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 8, "TODO, TODO, long, TODO").needsReview("NOTE(unmapped stream call d()); NOTE(unmapped stream call s()); NOTE(unmapped stream call c()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 18, "TODO containerId").needsReview("NOTE(unmapped stream call w()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.containerSlotStateChanged, 19, "TODO, TODO, byte").needsReview("NOTE(unmapped stream call l()); NOTE(unmapped stream call w()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 63, "TODO hand, TODO blockHit, TODO sequence").needsReview("NOTE(unmapped stream call b()); NOTE(unmapped stream call u()); NOTE(unmapped stream call l()); unresolved field in args");

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 17, "TODO containerId").needsReview("NOTE(unmapped stream call w()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 19, "TODO containerId, short id, short value").needsReview("NOTE(unmapped stream call w()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 20, "TODO containerId, TODO stateId, short slot").needsReview("NOTE(unmapped stream call w()); NOTE(unmapped stream call l()); NOTE(helper decode() consumes stream data); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 40, "TODO containerId, TODO inventoryColumns, int entityId").needsReview("NOTE(unmapped stream call w()); NOTE(unmapped stream call l()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 50, "TODO containerId, TODO villagerLevel, TODO villagerXp, byte showProgress, byte canRestock").needsReview("NOTE(unmapped stream call w()); NOTE(helper decode() consumes stream data); NOTE(unmapped stream call l()); unresolved field in args");
	}
}
