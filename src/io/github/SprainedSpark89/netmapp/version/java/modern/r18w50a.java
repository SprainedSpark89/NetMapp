package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r18w50a extends r18w49a {
   public r18w50a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "18w50a";
      this.protocolNumber = 451;
      this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 44, "VarInt f_61198948");
      this.reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 45, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 46, "byte inventoryId, String recipe");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 47, "byte b, float, float");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerCombat,
         48,
         "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerInfo,
         49,
         "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt c_36868821, VarInt k, byte b, if (!b) [] else [String c_95231345]], 1: [long uuidMost2, long uuidLeast2, VarInt c_368688212], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String c_952313452]], 4: [long uuidMost5, long uuidLeast5] }]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 50, "VarInt from, double x, double y, double z, byte flag, if (flag) != 0 [VarInt id, VarInt to]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 51, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 52, "VarInt id, long pos");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.recipe,
         53,
         "VarInt state, byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable, VarInt count, count * [String string], if (state == 0) [VarInt count2, count2 * [String string2]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 54, "int[] ids");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 55, "VarInt id, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 56, "String url, String hash");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 57, "int, byte, byte, String");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 58, "VarInt id, byte headYaw");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 59, "byte flag, if (flag) != 0 [String tab]");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldBorder,
         60,
         "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.camera, 61, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 62, "byte slot");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 63, "byte slot, String objective");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 64, "VarInt id, Bytes metadata")
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 65, "int id, int leashHolderId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 66, "VarInt id, short velocityX, short velocityY, short velocityZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 67, "VarInt id, VarInt slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 68, "float levelProgress, VarInt level, VarInt xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 69, "float health, VarInt hunger, float saturation");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.scoreboardObjective,
         70,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, VarInt renderType]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 71, "VarInt id, int[] passengerIds");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         72,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, byte flags, String nameTagVisibility, String collisionRule, VarInt color, String prefix, String suffix], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 73, "String owner, VarInt updateMode, String string, if (updateMode != 1) [VarInt score]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 74, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 75, "long time, long timeOfDay");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.titles,
         76,
         "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeIn, int duration, int fadeOut]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 77, "byte i, if ((i & 1) > 0) [VarInt category], if ((i & 2) > 0) [String sound]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 78, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 79, "VarInt, VarInt f_65340315, VarInt f_69835840, float f_68796671, float f_52642823");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tabList, 80, "String header, String footer");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 81, "VarInt id, VarInt collectorId, VarInt count");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 82, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 83, "byte reset, VarInt i, VarInt i, VarInt i")
         .needsReview(
            "NOTE(for(j < i) -> [String c_22168528] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String c_221685282]); NOTE(for(l < i) -> [String c_221685283] NOTE(helper AdvancementProgress.deserialize() consumes stream data))"
         );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.entityAttributes,
         84,
         "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 85, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
      this.reg("PLAY", "CLIENTBOUND", PacketType.recipes, 86, "VarInt i")
         .needsReview("NOTE(for(j < i) ->  NOTE(helper RecipeSerializerType.deserialize() consumes stream data))");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tags, 87, "").needsReview("NOTE(helper TagManager.deserialize() consumes stream data)");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.unknownC08834914,
            88,
            "VarInt f_96034083, VarInt f_15802942, VarInt f_96146383, VarInt f_35274636, VarInt f_27327841, VarInt f_19631066"
         )
         .needsReview(
            "NOTE(for(i < 18) -> [byte[]] NOTE(if(((this.f_96146383 & 1 << i) == 0)) -> jump)); NOTE(for(j < 18) -> [byte[]] NOTE(if(((this.f_35274636 & 1 << j) == 0)) -> jump))"
         );
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.recipeBookUpdate,
         27,
         "VarInt purpose, if (purpose == 0) [String recipe] else [if (purpose == 1) [byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable, byte f_82630921, byte f_50136713, byte f_63920509, byte f_58606786]]"
      );
   }
}
