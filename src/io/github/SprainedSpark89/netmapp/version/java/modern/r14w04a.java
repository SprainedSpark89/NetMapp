package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r14w04a extends r14w03a {
   public r14w04a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "14w04a";
      this.protocolNumber = 7;
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 4, "VarInt id, short slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 6, "float health, VarInt hunger, float saturation");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 10, "VarInt id, long pos");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addPlayer,
            12,
            "VarInt id, String, String, VarInt i, int x, int y, int z, byte yaw, byte pitch, short itemInHand, Bytes metadata"
         )
         .needsReview("NOTE(for(j < i) -> [String string, String string2, String string3]); NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 13, "VarInt id, VarInt collectorId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 18, "VarInt id, short velocityX, short velocityY, short velocityZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 19, "int[] ids");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 20, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 21, "VarInt id, byte dx, byte dy, byte dz");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 22, "VarInt id, byte yaw, byte pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 23, "VarInt id, byte dx, byte dy, byte dz, byte yaw, byte pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 24, "VarInt id, int x, int y, int z, byte yaw, byte pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 25, "VarInt id, byte headYaw");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 28, "VarInt id, Bytes metadata")
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 29, "VarInt id, byte effect, byte amplifier, VarInt duration");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 30, "VarInt id, byte effect");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 31, "float levelProgress, VarInt level, VarInt xp");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.entityAttributes,
         32,
         "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 56, "String playerName, byte online, VarInt ping");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 60, "String owner, byte updateMode, if (updateMode != 1) [String objective, VarInt score]");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         62,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerCombat,
         66,
         "byte event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 0, "VarInt timeMillis");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 2, "VarInt targetId, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 7, "byte, long pos, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.armSwing, 10, "");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 11, "VarInt id, byte, VarInt data");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerInput, 12, "float sidewaysSpeed, float forwardSpeed, byte i");
   }
}
