package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r17w31a extends r1_12_pre7 {
   public r17w31a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "17w31a";
      this.protocolNumber = 336;
      this.reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt count, count * [String c_62649600, VarInt k]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 43, "byte inventoryId, VarInt");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 44, "byte b, float, float");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerCombat,
         45,
         "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerInfo,
         46,
         "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt c_36868821, VarInt k, byte b, if (!b) [] else [String c_95231345]], 1: [long uuidMost2, long uuidLeast2, VarInt c_368688212], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String c_952313452]], 4: [long uuidMost5, long uuidLeast5] }]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 47, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 48, "VarInt id, long pos");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.recipe,
         49,
         "VarInt state, byte guiOpen, byte filteringCraftable, VarInt count, count * [VarInt varInt], if (state == 0) [VarInt count2, count2 * [VarInt varInt2]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 50, "int[] ids");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 51, "VarInt id, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 52, "String url, String hash");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 53, "int dimension, byte, byte, String");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 54, "VarInt id, byte headYaw");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 55, "byte flag, if (flag) != 0 [String tab]");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldBorder,
         56,
         "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.camera, 57, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 58, "byte slot");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 59, "byte slot, String objective");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 60, "VarInt id, Bytes metadata")
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 61, "int id, int leashHolderId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 62, "VarInt id, short velocityX, short velocityY, short velocityZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 63, "VarInt id, VarInt slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 64, "float levelProgress, VarInt level, VarInt xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 65, "float health, VarInt hunger, float saturation");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.scoreboardObjective,
         66,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String renderType]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 67, "VarInt id, int[] passengerIds");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         68,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags, String nameTagVisibility, String collisionRule, byte color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 69, "String owner, VarInt updateMode, String objective, if (updateMode != 1) [VarInt score]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 70, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 71, "long time, long timeOfDay");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.titles,
         72,
         "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeIn, int duration, int fadeOut]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 73, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tabList, 74, "String header, String footer");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 75, "VarInt id, VarInt collectorId, VarInt count");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 76, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 77, "byte reset, VarInt i, VarInt i, VarInt i")
         .needsReview(
            "NOTE(for(j < i) -> [String c_22168528] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String c_221685282]); NOTE(for(l < i) -> [String c_221685283] NOTE(helper AdvancementProgress.deserialize() consumes stream data))"
         );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.entityAttributes,
         78,
         "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 79, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
      this.reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 1, "String command, byte requireLeadingSlash, byte bl, if (bl) != 0 [long pos]");
      this.reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 2, "String message");
      this.reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 3, "VarInt status");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.clientSettings,
         4,
         "String language, byte viewDistance, VarInt chatVisibility, byte chatColors, byte modelParts, VarInt mainArm"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 5, "byte menuId, short actionId, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 6, "byte menuId, byte buttonId");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.inventoryMenuClickSlot,
         7,
         "byte menuId, short slot, byte clickData, short interactionId, VarInt action, ItemStack item"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 8, "byte id");
      this.reg("PLAY", "SERVERBOUND", PacketType.customPayload, 9, "String channel, Bytes");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.playerInteractEntity,
         10,
         "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 11, "VarInt timeMillis");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMove, 12, "byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 13, "double x, double minY, double z, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 14, "double x, double minY, double z, float yaw, float pitch, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 15, "float yaw, float pitch, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 16, "double x, double y, double z, float yaw, float pitch");
      this.reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 17, "byte left, byte right");
      this.reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 18, "byte menuId, VarInt, byte shift");
   }
}
