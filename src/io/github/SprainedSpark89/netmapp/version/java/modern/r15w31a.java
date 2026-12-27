package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r15w31a extends r15w14a {
   public r15w31a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "15w31a";
      this.protocolNumber = 49;
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 4, "VarInt id, VarInt slot, ItemStack item");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addPlayer,
            12,
            "VarInt id, long uuidMost, long uuidLeast, int x, int y, int z, byte yaw, byte pitch, Bytes metadata"
         )
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.addEntity,
         14,
         "VarInt id, long uuidMost, long uuidLeast, byte type, int x, int y, int z, byte pitch, byte yaw, int data, short velocityX, short velocityY, short velocityZ"
      );
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addMob,
            15,
            "VarInt id, long uuidMost, long uuidLeast, byte, int x, int y, int z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ, Bytes metadata"
         )
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 30, "VarInt id, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.stats, 55, "VarInt count, count * [String stat, VarInt k]");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerInfo,
         56,
         "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte flag2, if (flag2) != 0 [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte flag3, if (flag3) != 0 [String text2]], 4: [long uuidMost5, long uuidLeast5] }]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 63, "String channel, Bytes bytes");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.bossEvent,
         73,
         "long idMost, long idLeast, VarInt action, switch action { 0: [String name, float progress, VarInt color, VarInt overlay, byte b], 1: [], default: [], 2: [float progress2], 3: [String name2], 4: [VarInt color2, VarInt overlay2], 5: [byte b2] }"
      );
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.playerInteractEntity,
         2,
         "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 8, "VarInt hand");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 9, "long pos, VarInt face, VarInt hand, byte, byte, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 10, "short slot");
      this.reg("PLAY", "SERVERBOUND", PacketType.armSwing, 11, "VarInt hand");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 12, "VarInt id, VarInt action, VarInt data");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerInput, 13, "float sidewaysSpeed, float forwardSpeed, byte b");
      this.reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 14, "byte id");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.inventoryMenuClickSlot,
         15,
         "byte menuId, short slot, byte clickData, short interactionId, byte action, ItemStack item"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 16, "byte menuId, short actionId, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 17, "short slot, ItemStack item");
      this.reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 18, "byte menuId, byte buttonId");
      this.reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 19, "long pos, String string0, String string1, String string2, String string3");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 20, "byte b, float, float");
      this.reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 21, "String command, byte bl, if (bl) != 0 [long pos]");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.clientSettings,
         22,
         "String language, byte viewDistance, VarInt chatVisibility, byte chatColors, byte modelParts, VarInt mainArm"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 23, "VarInt status");
      this.reg("PLAY", "SERVERBOUND", PacketType.customPayload, 24, "String channel, Bytes bytes");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 25, "long targetUuidMost, long targetUuidLeast");
      this.reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 26, "String hash, VarInt response");
      this.unreg(PacketType.entitySync, "PLAY", "CLIENTBOUND");
      this.unreg(PacketType.unknownC58315662, "PLAY", "CLIENTBOUND");
      this.unreg(PacketType.playerUse, "PLAY", "SERVERBOUND");
   }
}
