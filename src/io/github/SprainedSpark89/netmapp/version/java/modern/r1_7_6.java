package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r1_7_6 extends r1_7_2 {
   public r1_7_6(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "1.7.6";
      this.protocolNumber = 5;
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addPlayer,
            12,
            "VarInt id, String uuid, String name, VarInt data, int x, int y, int z, byte yaw, byte pitch, short itemInHand, Bytes metadata"
         )
         .needsReview("NOTE(properties repeat and SyncedData metadata handled by Proxy; trailing metadata preserved as raw Bytes)");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addMob,
            15,
            "VarInt id, byte type, int x, int y, int z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ, Bytes metadata"
         )
         .needsReview("NOTE(trailing SyncedData metadata preserved as raw Bytes)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 28, "int id, Bytes metadata").needsReview("NOTE(SyncedData metadata preserved as raw Bytes)");
      this.aliases.add("1.7.6-pre1");
      this.aliases.add("1.7.6-pre2");
      this.aliases.add("1.7.7");
      this.aliases.add("1.7.8");
      this.aliases.add("1.7.9");
      this.aliases.add("1.7.10");
      this.aliases.add("1.7.10-pre1");
      this.aliases.add("1.7.10-pre2");
      this.aliases.add("1.7.10-pre3");
      this.aliases.add("1.7.10-pre4");
   }
}
