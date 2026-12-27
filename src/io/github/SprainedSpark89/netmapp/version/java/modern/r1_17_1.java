package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 1.17.1 (protocol 756).
 * Diff table: extends {@code r1_17} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r1_17_1 extends r1_17 {

	public r1_17_1(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "1.17.1";
		this.protocolNumber = 756;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 20, "byte containerId, VarInt stateId, TODO items, ItemStack carriedItem").needsReview("NOTE(unmapped stream call readCollection()); unresolved field in args");
		reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 22, "byte containerId, VarInt stateId, short slot, ItemStack itemStack");
		reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 58, "TODO entityIds").needsReview("NOTE(unmapped stream call readIntIdList()); unresolved field in args");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuClickSlot, 8, "byte containerId, VarInt stateId, short slotNum, byte buttonNum, VarInt clickType, TODO, ItemStack carriedItem").needsReview("NOTE(unmapped stream call readMap()); unresolved field in args");
		reg("PLAY", "SERVERBOUND", PacketType.editBook, 11, "VarInt slot, TODO pages, TODO title").needsReview("NOTE(unmapped stream call readCollection()); NOTE(unmapped stream call readOptional()); unresolved field in args");

		// present in the parent, gone in this version
		unreg(PacketType.unknownClientboundRemoveEntityPacket, "PLAY", "CLIENTBOUND");
	}
}
