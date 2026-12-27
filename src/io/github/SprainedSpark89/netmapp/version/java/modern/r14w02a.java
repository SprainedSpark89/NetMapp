package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r14w02a extends r1_7_6 {
   public r14w02a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "14w02a";
      this.protocolNumber = 5;
      this.reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 2, "String, byte type");
      this.reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 5, "int i, int j, int k");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 8, "double x, double y, double z, float yaw, float pitch, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 10, "int id, int i, byte j, int k");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addPlayer,
            12,
            "VarInt id, String, String, int x, int y, int z, byte yaw, byte pitch, short itemInHand, Bytes metadata"
         )
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 35, "int i, byte j, int k, VarInt, byte metadata");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 36, "int i, short j, int k, byte type, byte data, VarInt");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 37, "VarInt id, int i, int j, int k, byte progress");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 40, "int event, int i, byte, int k, int data, byte global");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.openInventoryMenu,
         45,
         "byte menuId, String type, String displayName, byte size, if (type == \"EntityHorse\") [int ownerId]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.signUpdate, 51, "int i, short j, int k, String lines0, String lines1, String lines2, String lines3");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 53, "int i, short j, int k, byte type, NBT nbt");
      this.reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 54, "int i, int j, int k");
      this.reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 65, "byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 7, "byte action, int i, byte j, int k, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerUse, 8, "int i, byte j, int k, byte face, ItemStack itemInHand, byte, byte, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 18, "int i, short j, int k, String lines0, String lines1, String lines2, String lines3");
      this.reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 21, "String language, byte viewDistance, byte, byte chatColors, byte showCape");
      this.aliases.add("14w02b");
      this.aliases.add("14w02c");
   }
}
