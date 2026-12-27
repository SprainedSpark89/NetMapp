package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r13w41b extends r13w41a {
   public r13w41b(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "13w41b";
      this.protocolNumber = 0;
      this.reg("HANDSHAKE", "SERVERBOUND", PacketType.handshake, 0, "VarInt version, String address, short port, VarInt nextState");
      this.reg("PLAY", "CLIENTBOUND", PacketType.login, 1, "int gameVersion, byte i, byte dimension, byte, byte maxPlayerCount");
      this.reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 2, "String");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 7, "int dimension, byte, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 8, "double x, double y, double z, float yaw, float pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 9, "byte slot");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 10, "int id, int x, byte y, int z");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 11, "VarInt id, byte action");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addPlayer,
            12,
            "VarInt id, String uuid, String name, int x, int y, int z, byte yaw, byte pitch, short itemInHand, Bytes metadata"
         )
         .needsReview("NOTE(properties repeat added in 1.7.6; trailing SyncedData metadata preserved as raw Bytes)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 13, "int id, int collectorId");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.addEntity,
         14,
         "VarInt id, byte type, int x, int y, int z, byte pitch, byte yaw, int data, if (data > 0) [short velocityX, short velocityY, short velocityZ]"
      );
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addMob,
            15,
            "VarInt id, byte type, int x, int y, int z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ, Bytes metadata"
         )
         .needsReview("NOTE(trailing SyncedData metadata preserved as raw Bytes)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.addPainting, 16, "VarInt id, String motive, int x, int y, int z, int facing");
      this.reg("PLAY", "CLIENTBOUND", PacketType.addExperienceOrb, 17, "VarInt id, int x, int y, int z, short xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 18, "int id, short velocityX, short velocityY, short velocityZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 19, "byte idsCount, idsCount * [int i]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 20, "int id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 21, "int id, byte dx, byte dy, byte dz");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 22, "int id, byte yaw, byte pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 23, "int id, byte dx, byte dy, byte dz, byte yaw, byte pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 24, "int id, int x, int y, int z, byte yaw, byte pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 25, "int id, byte headYaw");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 26, "int id, byte event");
      this.reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 27, "int id, int attachedId, byte type");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 28, "int id, Bytes metadata").needsReview("NOTE(SyncedData metadata preserved as raw Bytes)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 29, "int id, byte effect, byte amplifier, short duration");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 30, "int id, byte effect");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 31, "float levelProgress, short level, short xp");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.entityAttributes,
         32,
         "int id, int count, count * [String string, double d, short count2, count2 * [long l, long l2, double d2, byte b]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldChunk,
         33,
         "int chunkX, int chunkZ, byte full, short sectionsWithData, short sectionsWithBlockIdsUpper, int compressedSize, Bytes"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.blocksUpdate,
         34,
         "VarInt varInt, VarInt varInt2, short blockChangeCount, int updatesLength, if (updatesLength > 0) [Bytes(updatesLength) updates]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 35, "int x, byte y, int z, VarInt, byte metadata");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 36, "int x, short y, int z, byte type, byte data, VarInt");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 37, "VarInt id, int x, int y, int z, byte progress");
      this.reg(
         "PLAY", "CLIENTBOUND", PacketType.worldChunks, 38, "short count, int size, byte light, Bytes(size) bytes, count * [int i2, int i3, short s, short s2]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.explosion,
         39,
         "float x, float y, float z, float power, int count, count * [byte n, byte o, byte p], float playerVelocityX, float playerVelocityY, float playerVelocityZ"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 40, "int event, int x, byte, int z, int data, byte global");
      this.reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 41, "String name, int x, int y, int z, float volume, byte pitch, byte");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.particle,
         42,
         "String type, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 43, "byte event, float data");
      this.reg("PLAY", "CLIENTBOUND", PacketType.addGlobalEntity, 44, "VarInt id, byte type, int x, int y, int z");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.openInventoryMenu,
         45,
         "byte menuId, byte type, String displayName, byte size, byte hasCustomName, if (type == 11) [int ownerId]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 46, "byte id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 47, "byte menuId, short slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 48, "byte menuId, short count, count * [ItemStack item]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 49, "byte menuId, short dataId, short value");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 50, "byte menuId, short interactionId, byte accepted");
      this.reg("PLAY", "CLIENTBOUND", PacketType.signUpdate, 51, "int x, short y, int z, String lines0, String lines1, String lines2, String lines3");
      this.reg("PLAY", "CLIENTBOUND", PacketType.mapData, 52, "VarInt id, short, Bytes");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 53, "int x, short y, int z, byte type, NBT nbt");
      this.reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 54, "int x, int y, int z");
      this.reg("PLAY", "CLIENTBOUND", PacketType.stats, 55, "VarInt count, count * [String stat, VarInt k]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 56, "String playerName, byte online, short ping");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 57, "byte i, float, float");
      this.reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 58, "VarInt suggestionsCount, suggestionsCount * [String string]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 59, "String name, String displayName, byte action");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 60, "String owner, byte updateMode, if (updateMode != 1) [String objective, int score]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 61, "byte slot, String objective");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         62,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags], if (((action == 0) || (action == 3)) || (action == 4)) [short count, count * [String string]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 63, "String channel, short, Bytes");
      this.reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 64, "String");
      this.unreg(PacketType.playerMovePosition, "PLAY", "CLIENTBOUND");
      this.unreg(PacketType.playerMoveAngles, "PLAY", "CLIENTBOUND");
      this.unreg(PacketType.playerMovePositionAndAngles, "PLAY", "CLIENTBOUND");
   }
}
