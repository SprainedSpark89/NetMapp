package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 18w43a (protocol 440).
 * Diff table: extends {@code r1_13_2} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r18w43a extends r1_13_2 {

	public r18w43a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "18w43a";
		this.protocolNumber = 440;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "VarInt id, VarInt i, VarInt j, VarInt count, count * [String string, byte flag, if (flag) != 0 [String c_95231345]]");
		reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "VarInt").needsReview("NOTE(for(i < c_93448799s.length) -> [Byte b, int[] is] NOTE(?: [VarInt] / []) NOTE(helper createBuilder() consumes stream data)); NOTE(while((!deque.isEmpty())) ->  NOTE(while((iterator.hasNext())) ->  NOTE(if((!c_93448799.build(c_93448799s))) -> jump)) NOTE(if((bl)) -> jump))");
		reg("PLAY", "CLIENTBOUND", PacketType.mapData, 38, "VarInt id, byte scale, byte trackingPosition, VarInt decorationsCount, decorationsCount * [VarInt c_07660422, byte b, byte b2, byte b3, byte flag, if (flag) != 0 [String string]], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]");
		reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 48, "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt c_36868821, VarInt k, byte b, if (!b) [] else [String c_95231345]], 1: [long uuidMost2, long uuidLeast2, VarInt c_368688212], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String c_952313452]], 4: [long uuidMost5, long uuidLeast5] }]");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 78, "VarInt, VarInt f_65340315, VarInt f_69835840, float f_68796671, float f_52642823");
		reg("PLAY", "CLIENTBOUND", PacketType.tabList, 79, "String header, String footer");
		reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 80, "VarInt id, VarInt collectorId, VarInt count");
		reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 81, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
		reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 82, "byte reset, VarInt i, VarInt i, VarInt i").needsReview("NOTE(for(j < i) -> [String c_22168528] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String c_221685282]); NOTE(for(l < i) -> [String c_221685283] NOTE(helper AdvancementProgress.deserialize() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.entityAttributes, 83, "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]");
		reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 84, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
		reg("PLAY", "CLIENTBOUND", PacketType.recipes, 85, "VarInt i").needsReview("NOTE(for(j < i) ->  NOTE(helper RecipeSerializerType.deserialize() consumes stream data))");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 86, "").needsReview("NOTE(helper TagManager.deserialize() consumes stream data)");
		reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 87, "VarInt f_96034083, VarInt f_15802942, VarInt f_96146383, VarInt f_35274636").needsReview("NOTE(for(i < 18) -> [byte[]] NOTE(if(((this.f_96146383 & 1 << i) == 0)) -> jump)); NOTE(for(j < 18) -> [byte[]] NOTE(if(((this.f_35274636 & 1 << j) == 0)) -> jump))");

		// Full 18w43a layouts (replace truncated PacketGen approximations for same-version roundtrips)
		this.reg("PLAY", "CLIENTBOUND", PacketType.commands, 17,
				"VarInt nodeCount, nodeCount * [byte flags, int[] children, if ((flags & 8) != 0) [VarInt redirect], if ((flags & 3) == 1) [String literal], if ((flags & 3) == 2) [String nodeName, String parser, switch parser { \"brigadier:integer\": [byte intFlags, if ((intFlags & 1) != 0) [int minInt], if ((intFlags & 2) != 0) [int maxInt]], \"brigadier:float\": [byte floatFlags, if ((floatFlags & 1) != 0) [float minFloat], if ((floatFlags & 2) != 0) [float maxFloat]], \"brigadier:double\": [byte doubleFlags, if ((doubleFlags & 1) != 0) [double minDouble], if ((doubleFlags & 2) != 0) [double maxDouble]], \"brigadier:string\": [VarInt stringType], \"minecraft:entity\": [byte entityFlags], \"minecraft:score_holder\": [byte scoreFlags], default: [] }, if ((flags & 16) != 0) [String suggestion]]], VarInt rootIndex");
		this.reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 82,
				"byte reset, VarInt addedCount, addedCount * [String addedId, byte hasParent, if (hasParent != 0) [String parentId], byte hasDisplay, if (hasDisplay != 0) [String title, String description, ItemStack icon, VarInt frameType, int infoFlags, if ((infoFlags & 1) != 0) [String background], float posX, float posY], VarInt criterionCount, criterionCount * [String criterionName], VarInt requirementCount, requirementCount * [VarInt groupSize, groupSize * [String requirement]]], VarInt removedCount, removedCount * [String removedId], VarInt progressCount, progressCount * [String progressId, VarInt progressCriterionCount, progressCriterionCount * [String progressCriterion, byte achieved, if (achieved != 0) [long obtained]]]");
		this.reg("PLAY", "CLIENTBOUND", PacketType.recipes, 85,
				"VarInt recipeCount, recipeCount * [String recipeId, String serializer, switch serializer { \"crafting_shaped\": [VarInt shapedWidth, VarInt shapedHeight, String shapedGroup, (shapedWidth * shapedHeight) * [VarInt shapedOptionCount, shapedOptionCount * [ItemStack shapedOption]], ItemStack shapedResult], \"crafting_shapeless\": [String shapelessGroup, VarInt shapelessOptionCount, shapelessOptionCount * [VarInt shapelessItemCount, shapelessItemCount * [ItemStack shapelessItem]], ItemStack shapelessResult], \"smelting\": [String smeltingGroup, VarInt smeltingOptionCount, smeltingOptionCount * [ItemStack smeltingOption], ItemStack smeltingResult, float smeltingXp, VarInt smeltingTime], \"blasting\": [String blastingGroup, VarInt blastingOptionCount, blastingOptionCount * [ItemStack blastingOption], ItemStack blastingResult, float blastingXp, VarInt blastingTime], \"smoking\": [String smokingGroup, VarInt smokingOptionCount, smokingOptionCount * [ItemStack smokingOption], ItemStack smokingResult, float smokingXp, VarInt smokingTime], \"campfire_cooking\": [String campfireGroup, VarInt campfireOptionCount, campfireOptionCount * [ItemStack campfireOption], ItemStack campfireResult, float campfireXp, VarInt campfireTime], \"stonecutting\": [String stonecuttingGroup, VarInt stonecuttingOptionCount, stonecuttingOptionCount * [ItemStack stonecuttingOption], ItemStack stonecuttingResult], default: [] }]");
		this.reg("PLAY", "CLIENTBOUND", PacketType.tags, 86,
				"VarInt blockTagCount, blockTagCount * [String blockTag, int[] blockEntries], VarInt itemTagCount, itemTagCount * [String itemTag, int[] itemEntries], VarInt fluidTagCount, fluidTagCount * [String fluidTag, int[] fluidEntries], VarInt entityTagCount, entityTagCount * [String entityTag, int[] entityEntries]");
		this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 87,
				"VarInt x, VarInt z, VarInt skyMask, VarInt blockMask, if ((skyMask & 1) != 0) [byte[] sky0], if ((skyMask & 2) != 0) [byte[] sky1], if ((skyMask & 4) != 0) [byte[] sky2], if ((skyMask & 8) != 0) [byte[] sky3], if ((skyMask & 16) != 0) [byte[] sky4], if ((skyMask & 32) != 0) [byte[] sky5], if ((skyMask & 64) != 0) [byte[] sky6], if ((skyMask & 128) != 0) [byte[] sky7], if ((skyMask & 256) != 0) [byte[] sky8], if ((skyMask & 512) != 0) [byte[] sky9], if ((skyMask & 1024) != 0) [byte[] sky10], if ((skyMask & 2048) != 0) [byte[] sky11], if ((skyMask & 4096) != 0) [byte[] sky12], if ((skyMask & 8192) != 0) [byte[] sky13], if ((skyMask & 16384) != 0) [byte[] sky14], if ((skyMask & 32768) != 0) [byte[] sky15], if ((skyMask & 65536) != 0) [byte[] sky16], if ((skyMask & 131072) != 0) [byte[] sky17], if ((blockMask & 1) != 0) [byte[] block0], if ((blockMask & 2) != 0) [byte[] block1], if ((blockMask & 4) != 0) [byte[] block2], if ((blockMask & 8) != 0) [byte[] block3], if ((blockMask & 16) != 0) [byte[] block4], if ((blockMask & 32) != 0) [byte[] block5], if ((blockMask & 64) != 0) [byte[] block6], if ((blockMask & 128) != 0) [byte[] block7], if ((blockMask & 256) != 0) [byte[] block8], if ((blockMask & 512) != 0) [byte[] block9], if ((blockMask & 1024) != 0) [byte[] block10], if ((blockMask & 2048) != 0) [byte[] block11], if ((blockMask & 4096) != 0) [byte[] block12], if ((blockMask & 8192) != 0) [byte[] block13], if ((blockMask & 16384) != 0) [byte[] block14], if ((blockMask & 32768) != 0) [byte[] block15], if ((blockMask & 65536) != 0) [byte[] block16], if ((blockMask & 131072) != 0) [byte[] block17]");
	}
}
