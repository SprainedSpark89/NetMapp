package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r16w32a extends r1_10 {
   public r16w32a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "16w32a";
      this.protocolNumber = 301;
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addMob,
            3,
            "VarInt id, long uuidMost, long uuidLeast, VarInt type, double x, double y, double z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ, Bytes metadata"
         )
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt count, count * [String c_62649600, VarInt k]");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerInfo,
         45,
         "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt c_36868821, VarInt k, byte b, if (!b) [] else [String c_95231345]], 1: [long uuidMost2, long uuidLeast2, VarInt c_368688212], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String c_952313452]], 4: [long uuidMost5, long uuidLeast5] }]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 72, "VarInt id, VarInt collectorId, VarInt count");
   }
}
