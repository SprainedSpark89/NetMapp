package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r18w01a extends r17w50a {
   public r18w01a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "18w01a";
      this.protocolNumber = 352;
      this.reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 48, "byte flag, if (flag) != 0 [VarInt id] else [double x, double y, double z]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 49, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 50, "VarInt id, long pos");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.recipe,
         51,
         "VarInt state, byte guiOpen, byte filteringCraftable, VarInt count, count * [String string], if (state == 0) [VarInt count2, count2 * [String string2]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 52, "int[] ids");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 53, "VarInt id, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 54, "String url, String hash");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 55, "int dimension, byte, byte, String");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 56, "VarInt id, byte headYaw");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 57, "byte flag, if (flag) != 0 [String tab]");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldBorder,
         58,
         "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.camera, 59, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 60, "byte slot");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 61, "byte slot, String objective");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 62, "VarInt id, Bytes metadata")
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 63, "int id, int leashHolderId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 64, "VarInt id, short velocityX, short velocityY, short velocityZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 65, "VarInt id, VarInt slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 66, "float levelProgress, VarInt level, VarInt xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 67, "float health, VarInt hunger, float saturation");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.scoreboardObjective,
         68,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, VarInt renderType]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 69, "VarInt id, int[] passengerIds");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         70,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, byte flags, String nameTagVisibility, String collisionRule, VarInt color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 71, "String owner, VarInt updateMode, String string, if (updateMode != 1) [VarInt score]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 72, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 73, "long time, long timeOfDay");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.titles,
         74,
         "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeIn, int duration, int fadeOut]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 75, "byte i, if ((i & 1) > 0) [VarInt category], if ((i & 2) > 0) [String sound]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 76, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tabList, 77, "String header, String footer");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 78, "VarInt id, VarInt collectorId, VarInt count");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 79, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 80, "byte reset, VarInt i, VarInt i, VarInt i")
         .needsReview(
            "NOTE(for(j < i) -> [String c_22168528] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String c_221685282]); NOTE(for(l < i) -> [String c_221685283] NOTE(helper AdvancementProgress.deserialize() consumes stream data))"
         );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.entityAttributes,
         81,
         "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 82, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
      this.reg("PLAY", "CLIENTBOUND", PacketType.recipes, 83, "VarInt i")
         .needsReview("NOTE(for(j < i) ->  NOTE(helper RecipeSerializerType.deserialize() consumes stream data))");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tags, 84, "").needsReview("NOTE(helper TagManager.deserialize() consumes stream data)");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.commands,
         17,
         "VarInt nodeCount, nodeCount * [byte flags, int[] children, if ((flags & 8) != 0) [VarInt redirect], if ((flags & 3) == 1) [String literal], if ((flags & 3) == 2) [String nodeName, String parser, switch parser { \"brigadier:integer\": [byte intFlags, if ((intFlags & 1) != 0) [int minInt], if ((intFlags & 2) != 0) [int maxInt]], \"brigadier:float\": [byte floatFlags, if ((floatFlags & 1) != 0) [float minFloat], if ((floatFlags & 2) != 0) [float maxFloat]], \"brigadier:double\": [byte doubleFlags, if ((doubleFlags & 1) != 0) [double minDouble], if ((doubleFlags & 2) != 0) [double maxDouble]], \"brigadier:string\": [VarInt stringType], \"minecraft:entity\": [byte entityFlags], \"minecraft:score_holder\": [byte scoreFlags], default: [] }, if ((flags & 16) != 0) [String suggestion]]], VarInt rootIndex"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.particle,
         35,
         "int type, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count, switch type { 3: [VarInt blockState], 20: [VarInt fallingBlockState], 11: [float red, float green, float blue, float scale], 27: [ItemStack item], default: [] }"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.updateAdvancements,
         80,
         "byte reset, VarInt addedCount, addedCount * [String addedId, byte hasParent, if (hasParent != 0) [String parentId], byte hasDisplay, if (hasDisplay != 0) [String title, String description, ItemStack icon, VarInt frameType, int infoFlags, if ((infoFlags & 1) != 0) [String background], float posX, float posY], VarInt criterionCount, criterionCount * [String criterionName], VarInt requirementCount, requirementCount * [VarInt groupSize, groupSize * [String requirement]]], VarInt removedCount, removedCount * [String removedId], VarInt progressCount, progressCount * [String progressId, VarInt progressCriterionCount, progressCriterionCount * [String progressCriterion, byte achieved, if (achieved != 0) [long obtained]]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.recipes,
         83,
         "VarInt recipeCount, recipeCount * [String recipeId, String serializer, switch serializer { \"crafting_shaped\": [VarInt shapedWidth, VarInt shapedHeight, String shapedGroup, (shapedWidth * shapedHeight) * [VarInt shapedOptionCount, shapedOptionCount * [ItemStack shapedOption]], ItemStack shapedResult], \"crafting_shapeless\": [String shapelessGroup, VarInt shapelessOptionCount, shapelessOptionCount * [VarInt shapelessItemCount, shapelessItemCount * [ItemStack shapelessItem]], ItemStack shapelessResult], default: [] }]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.tags,
         84,
         "VarInt blockTagCount, blockTagCount * [String blockTag, int[] blockEntries], VarInt itemTagCount, itemTagCount * [String itemTag, int[] itemEntries]"
      );
   }
}
