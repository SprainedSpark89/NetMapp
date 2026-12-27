package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r14w21a extends r14w20a {
   public r14w21a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "14w21a";
      this.protocolNumber = 19;
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addPlayer,
            12,
            "VarInt id, long uuidMost, long uuidLeast, int x, int y, int z, byte yaw, byte pitch, short itemInHand, Bytes metadata"
         )
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerInfo,
         56,
         "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt count2, count2 * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt worldSettings__GameMode, VarInt n2], 1: [long uuidMost2, long uuidLeast2, VarInt worldSettings__GameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt n22], 3: [long uuidMost4, long uuidLeast4] }]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 60, "String owner, VarInt updateMode, if (updateMode != 1) [String objective, VarInt score]");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerCombat,
         66,
         "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.titles,
         69,
         "VarInt type, if ((type == 0) || (type == 1)) [String text], if (type == 2) [int fadeIn, int duration, int fadeOut]"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 2, "VarInt targetId, VarInt action");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 7, "VarInt action, long pos, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 11, "VarInt id, VarInt action, VarInt data");
      this.reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 22, "VarInt status");
      this.reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "String key, byte[], byte[] nonce");
      this.reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "byte[] reply, byte[] nonce");
   }
}
