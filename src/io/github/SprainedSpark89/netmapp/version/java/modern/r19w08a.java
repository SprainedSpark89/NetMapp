package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r19w08a extends r19w07a {
   public r19w08a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "19w08a";
      this.protocolNumber = 461;
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.recipe,
         52,
         "VarInt state, byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable, VarInt count, count * [String string], if (state == 0) [VarInt count2, count2 * [String string2]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 53, "int[] ids");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 54, "VarInt id, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 55, "String url, String hash");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 56, "int, byte, byte, String");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 57, "VarInt id, byte headYaw");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 58, "byte flag, if (flag) != 0 [String tab]");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldBorder,
         59,
         "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.camera, 60, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 61, "byte slot");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 62, "byte slot, String objective");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 63, "VarInt id, Bytes metadata")
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 64, "int id, int leashHolderId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 65, "VarInt id, short velocityX, short velocityY, short velocityZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 66, "VarInt id, VarInt slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 67, "float levelProgress, VarInt level, VarInt xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 68, "float health, VarInt hunger, float saturation");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.scoreboardObjective,
         69,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, VarInt renderType]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 70, "VarInt id, int[] passengerIds");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         71,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, byte flags, String nameTagVisibility, String collisionRule, VarInt color, String prefix, String suffix], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 72, "String owner, VarInt updateMode, String string, if (updateMode != 1) [VarInt score]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 73, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 74, "long time, long timeOfDay");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.titles,
         75,
         "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeIn, int duration, int fadeOut]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 76, "byte i, if ((i & 1) > 0) [VarInt category], if ((i & 2) > 0) [String sound]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 77, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 78, "VarInt, VarInt f_65340315, VarInt f_69835840, float f_68796671, float f_52642823");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tabList, 79, "String header, String footer");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 80, "VarInt id, VarInt collectorId, VarInt count");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 81, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 82, "byte reset, VarInt i, VarInt i, VarInt i")
         .needsReview(
            "NOTE(for(j < i) -> [String c_22168528] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String c_221685282]); NOTE(for(l < i) -> [String c_221685283] NOTE(helper AdvancementProgress.deserialize() consumes stream data))"
         );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.entityAttributes,
         83,
         "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 84, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
      this.reg("PLAY", "CLIENTBOUND", PacketType.recipes, 85, "VarInt i")
         .needsReview("NOTE(for(j < i) ->  NOTE(helper RecipesS2CPacket.m_99963744() consumes stream data))");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tags, 86, "").needsReview("NOTE(helper TagManager.deserialize() consumes stream data)");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.unknownC08834914,
            87,
            "VarInt f_96034083, VarInt f_15802942, VarInt f_96146383, VarInt f_35274636, VarInt f_27327841, VarInt f_19631066"
         )
         .needsReview(
            "NOTE(for(i < 18) -> [byte[]] NOTE(if(((this.f_96146383 & 1 << i) == 0)) -> jump)); NOTE(for(j < 18) -> [byte[]] NOTE(if(((this.f_35274636 & 1 << j) == 0)) -> jump))"
         );
      this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 88, "VarInt f_71567314, VarInt f_78582239, String f_35567027");
      this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 89, "VarInt f_20294831")
         .needsReview("NOTE(helper TradeOffers.deserialize() consumes stream data)");
      this.unreg(PacketType.playerSleep, "PLAY", "CLIENTBOUND");
   }
}
