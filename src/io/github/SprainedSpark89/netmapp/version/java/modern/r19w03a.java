package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 19w03a (protocol 453).
 * Diff table: extends {@code r19w02a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r19w03a extends r19w02a {

	public r19w03a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "19w03a";
		this.protocolNumber = 453;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 86, "VarInt i").needsReview("NOTE(for(j < i) ->  NOTE(helper RecipesS2CPacket.m_99963744() consumes stream data))");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 41, "VarInt hand, long f_65176246_pos, VarInt f_65176246_direction, float f_65176246_offsetX, float f_65176246_offsetY, float f_65176246_offsetZ, byte f_65176246_inside");

		// Full 1.14 layouts (replace truncated PacketGen approximations for direct structural translation)
		this.reg("PLAY", "CLIENTBOUND", PacketType.recipes, 86, "VarInt recipeCount, recipeCount * [String serializer, String recipeId, switch serializer { \"crafting_shaped\": [VarInt shapedWidth, VarInt shapedHeight, String shapedGroup, (shapedWidth * shapedHeight) * [VarInt shapedOptionCount, shapedOptionCount * [ItemStack shapedOption]], ItemStack shapedResult], \"crafting_shapeless\": [String shapelessGroup, VarInt shapelessOptionCount, shapelessOptionCount * [VarInt shapelessItemCount, shapelessItemCount * [ItemStack shapelessItem]], ItemStack shapelessResult], \"smelting\": [String smeltingGroup, VarInt smeltingOptionCount, smeltingOptionCount * [ItemStack smeltingOption], ItemStack smeltingResult, float smeltingXp, VarInt smeltingTime], \"blasting\": [String blastingGroup, VarInt blastingOptionCount, blastingOptionCount * [ItemStack blastingOption], ItemStack blastingResult, float blastingXp, VarInt blastingTime], \"smoking\": [String smokingGroup, VarInt smokingOptionCount, smokingOptionCount * [ItemStack smokingOption], ItemStack smokingResult, float smokingXp, VarInt smokingTime], \"campfire_cooking\": [String campfireGroup, VarInt campfireOptionCount, campfireOptionCount * [ItemStack campfireOption], ItemStack campfireResult, float campfireXp, VarInt campfireTime], \"stonecutting\": [String stonecuttingGroup, VarInt stonecuttingOptionCount, stonecuttingOptionCount * [ItemStack stonecuttingOption], ItemStack stonecuttingResult], default: [] }]");
	}
}
