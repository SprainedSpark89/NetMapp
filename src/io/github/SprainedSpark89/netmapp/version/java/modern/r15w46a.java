package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r15w46a extends r15w45a {
   public r15w46a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "15w46a";
      this.protocolNumber = 86;
      this.reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 30, "byte event, float data");
      this.reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 31, "VarInt timeMillis");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int chunkX, int chunkZ, byte full, VarInt sections, VarInt i, Bytes");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 33, "int event, long pos, int data, byte global");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.particle,
            34,
            "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count"
         )
         .needsReview("NOTE(for(j < i) -> [VarInt parameters[j]])");
      this.reg("PLAY", "CLIENTBOUND", PacketType.login, 35, "int gameVersion, byte i, byte dimension, byte, byte maxPlayerCount, String, byte reducedDebugInfo");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.mapData,
         36,
         "VarInt id, byte scale, byte trackingPosition, VarInt decorationsCount, decorationsCount * [byte s, byte b, byte b2], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 37, "VarInt id, byte dx, byte dy, byte dz, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 38, "VarInt id, byte dx, byte dy, byte dz, byte yaw, byte pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 39, "VarInt id, byte yaw, byte pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 40, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 41, "double x, double y, double z, float yaw, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 42, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 43, "byte b, float, float");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerCombat,
         44,
         "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerInfo,
         45,
         "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt c_36868821, VarInt k, byte b, if (!b) [] else [String c_95231345]], 1: [long uuidMost2, long uuidLeast2, VarInt c_368688212], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String c_952313452]], 4: [long uuidMost5, long uuidLeast5] }]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 46, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 47, "VarInt id, long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 48, "int[] ids");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 49, "VarInt id, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 50, "String url, String hash");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 51, "int dimension, byte, byte, String");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 52, "VarInt id, byte headYaw");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldBorder,
         53,
         "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.camera, 54, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 55, "byte slot");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 56, "byte slot, String objective");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 57, "VarInt id, Bytes metadata")
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 58, "int id, int leashHolderId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 59, "VarInt id, short velocityX, short velocityY, short velocityZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 60, "VarInt id, VarInt slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 61, "float levelProgress, VarInt level, VarInt xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 62, "float health, VarInt hunger, float saturation");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.scoreboardObjective,
         63,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String renderType]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 64, "VarInt id, int[] passengerIds");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         65,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags, String nameTagVisibility, String collisionRule, byte color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 66, "String owner, VarInt updateMode, String objective, if (updateMode != 1) [VarInt score]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 67, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 68, "long time, long timeOfDay");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.titles,
         69,
         "VarInt type, if ((type == 0) || (type == 1)) [String text], if (type == 2) [int fadeIn, int duration, int fadeOut]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.signUpdate, 70, "long pos, String lines0, String lines1, String lines2, String lines3");
      this.reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 71, "VarInt, int x, int y, int z, float volume, byte pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tabList, 72, "String header, String footer");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 73, "VarInt id, VarInt collectorId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 74, "VarInt id, int x, int y, int z, byte yaw, byte pitch, byte onGround");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.entityAttributes,
         75,
         "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 76, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
      this.unreg(PacketType.compressionThreshold, "PLAY", "CLIENTBOUND");
   }
}
