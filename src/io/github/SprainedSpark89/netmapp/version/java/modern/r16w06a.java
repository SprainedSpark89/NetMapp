package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r16w06a extends r16w05b {
   public r16w06a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "16w06a";
      this.protocolNumber = 100;
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.addEntity,
         0,
         "VarInt id, long uuidMost, long uuidLeast, byte type, double x, double y, double z, byte pitch, byte yaw, int data, short velocityX, short velocityY, short velocityZ"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.addExperienceOrb, 1, "VarInt id, double x, double y, double z, short xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.addGlobalEntity, 2, "VarInt id, byte type, double x, double y, double z");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addMob,
            3,
            "VarInt id, long uuidMost, long uuidLeast, byte, double x, double y, double z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ, Bytes metadata"
         )
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addPlayer,
            5,
            "VarInt id, long uuidMost, long uuidLeast, double x, double y, double z, byte yaw, byte pitch, Bytes metadata"
         )
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 37, "VarInt id, short dx, short dy, short dz, byte onGround");
      this.reg(
         "PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 38, "VarInt id, short dx, short dy, short dz, byte yaw, byte pitch, byte onGround"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 74, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
   }
}
