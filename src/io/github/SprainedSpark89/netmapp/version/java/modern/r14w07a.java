package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r14w07a extends r14w06a {
   public r14w07a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "14w07a";
      this.protocolNumber = 11;
      this.reg("PLAY", "CLIENTBOUND", PacketType.login, 1, "int gameVersion, byte n, byte dimension, byte, byte maxPlayerCount, String");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addPlayer,
            12,
            "VarInt id, String, String, VarInt n, int x, int y, int z, byte yaw, byte pitch, short itemInHand, Bytes metadata"
         )
         .needsReview("NOTE(for(i < n) -> [String string, String string2, String string3]); NOTE(helper SyncedData.read() consumes stream data)");
      this.reg(
         "PLAY", "CLIENTBOUND", PacketType.worldChunks, 38, "short count, int size, byte light, Bytes(size) bytes, count * [int i, int i2, short s, short s2]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.explosion,
         39,
         "float x, float y, float z, float power, int count, count * [byte n5, byte n6, byte n7], float playerVelocityX, float playerVelocityY, float playerVelocityZ"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.stats, 55, "VarInt count, count * [String stat, VarInt n2]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 57, "byte by, float, float");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         62,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags, String nameTagVisibility, byte color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.playerInput, 12, "float sidewaysSpeed, float forwardSpeed, byte by");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 19, "byte by, float, float");
      this.reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "String key, short s, Bytes(s) byArray, short s2, Bytes(s2) byArray2");
      this.reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "short s, Bytes(s) byArray, short s2, Bytes(s2) byArray2");
   }
}
