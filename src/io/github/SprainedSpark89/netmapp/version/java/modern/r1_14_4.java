package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r1_14_4 extends r1_14_4_pre7 {
   public r1_14_4(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "1.14.4";
      this.protocolNumber = 498;
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.commandSuggestions,
         16,
         "VarInt id, VarInt i, VarInt j, VarInt count, count * [String string, byte flag, if (flag) != 0 [String text]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "VarInt")
         .needsReview(
            "NOTE(for(i < entrys.length) -> [Byte b, int[] is] NOTE(?: [VarInt] / []) NOTE(helper createBuilder() consumes stream data)); NOTE(while((!deque.isEmpty())) ->  NOTE(while((iterator.hasNext())) ->  NOTE(if((!entry.build(entrys))) -> jump)) NOTE(if((bl)) -> jump))"
         );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.mapData,
         38,
         "VarInt id, byte scale, byte trackingPosition, byte f_77956460, VarInt decorationsCount, decorationsCount * [VarInt type, byte b, byte b2, byte b3, byte flag, if (flag) != 0 [String string]], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerInfo,
         51,
         "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte b, if (!b) [] else [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String text2]], 4: [long uuidMost5, long uuidLeast5] }]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 87, "byte reset, VarInt i, VarInt i, VarInt i")
         .needsReview(
            "NOTE(for(j < i) -> [String identifier] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String identifier2]); NOTE(for(l < i) -> [String identifier3] NOTE(helper AdvancementProgress.deserialize() consumes stream data))"
         );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.commands,
         17,
         "VarInt nodeCount, nodeCount * [byte flags, int[] children, if ((flags & 8) != 0) [VarInt redirect], if ((flags & 3) == 1) [String literal], if ((flags & 3) == 2) [String nodeName, String parser, switch parser { \"brigadier:integer\": [byte intFlags, if ((intFlags & 1) != 0) [int minInt], if ((intFlags & 2) != 0) [int maxInt]], \"brigadier:float\": [byte floatFlags, if ((floatFlags & 1) != 0) [float minFloat], if ((floatFlags & 2) != 0) [float maxFloat]], \"brigadier:double\": [byte doubleFlags, if ((doubleFlags & 1) != 0) [double minDouble], if ((doubleFlags & 2) != 0) [double maxDouble]], \"brigadier:long\": [byte longFlags, if ((longFlags & 1) != 0) [long minLong], if ((longFlags & 2) != 0) [long maxLong]], \"brigadier:string\": [VarInt stringType], \"minecraft:entity\": [byte entityFlags], \"minecraft:score_holder\": [byte scoreFlags], default: [] }, if ((flags & 16) != 0) [String suggestion]]], VarInt rootIndex"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.particle,
         35,
         "int type, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count, switch type { 3: [VarInt blockState], 14: [float red, float green, float blue, float scale], 23: [VarInt fallingBlockState], 32: [ItemStack item], default: [] }"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.updateAdvancements,
         87,
         "byte reset, VarInt addedCount, addedCount * [String addedId, byte hasParent, if (hasParent != 0) [String parentId], byte hasDisplay, if (hasDisplay != 0) [String title, String description, ItemStack icon, VarInt frameType, int infoFlags, if ((infoFlags & 1) != 0) [String background], float posX, float posY], VarInt criterionCount, criterionCount * [String criterionName], VarInt requirementCount, requirementCount * [VarInt groupSize, groupSize * [String requirement]]], VarInt removedCount, removedCount * [String removedId], VarInt progressCount, progressCount * [String progressId, VarInt progressCriterionCount, progressCriterionCount * [String progressCriterion, byte achieved, if (achieved != 0) [long obtained]]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.recipes,
         90,
         "VarInt recipe14Count, recipe14Count * [String serializer, String recipeId, switch serializer { \"crafting_shaped\": [VarInt shapedWidth, VarInt shapedHeight, String shapedGroup, (shapedWidth * shapedHeight) * [VarInt shapedOptionCount, shapedOptionCount * [ItemStack shapedOption]], ItemStack shapedResult], \"crafting_shapeless\": [String shapelessGroup, VarInt shapelessOptionCount, shapelessOptionCount * [VarInt shapelessItemCount, shapelessItemCount * [ItemStack shapelessItem]], ItemStack shapelessResult], \"smelting\": [String smeltingGroup, VarInt smeltingOptionCount, smeltingOptionCount * [ItemStack smeltingOption], ItemStack smeltingResult, float smeltingXp, VarInt smeltingTime], \"blasting\": [String blastingGroup, VarInt blastingOptionCount, blastingOptionCount * [ItemStack blastingOption], ItemStack blastingResult, float blastingXp, VarInt blastingTime], \"smoking\": [String smokingGroup, VarInt smokingOptionCount, smokingOptionCount * [ItemStack smokingOption], ItemStack smokingResult, float smokingXp, VarInt smokingTime], \"campfire_cooking\": [String campfireGroup, VarInt campfireOptionCount, campfireOptionCount * [ItemStack campfireOption], ItemStack campfireResult, float campfireXp, VarInt campfireTime], \"stonecutting\": [String stonecuttingGroup, VarInt stonecuttingOptionCount, stonecuttingOptionCount * [ItemStack stonecuttingOption], ItemStack stonecuttingResult], default: [] }]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.tags,
         91,
         "VarInt blockTagCount, blockTagCount * [String blockTag, int[] blockEntries], VarInt itemTagCount, itemTagCount * [String itemTag, int[] itemEntries], VarInt fluidTagCount, fluidTagCount * [String fluidTag, int[] fluidEntries], VarInt entityTagCount, entityTagCount * [String entityTag, int[] entityEntries]"
      );
   }
}
