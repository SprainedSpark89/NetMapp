package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r13w41a extends ModernVersion {
   public r13w41a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "13w41a";
      this.protocolNumber = 0;
      this.reg("HANDSHAKE", "SERVERBOUND", PacketType.handshake, 0, "VarInt version, String address, VarInt port, VarInt nextState");
      this.reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 0, "int timeMillis");
      this.reg(
         "PLAY", "CLIENTBOUND", PacketType.login, 1, "int gameVersion, String string, byte i, byte dimension, byte, byte worldHeight, byte maxPlayerCount"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 2, "String message");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 3, "long time, long timeOfDay");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 4, "int id, short slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 5, "int x, int y, int z");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 6, "float health, short hunger, float saturation");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 7, "int dimension, byte, byte, short worldHeight, String string");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 8, "byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMovePosition, 9, "double x, double minY, double y, double z, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMoveAngles, 10, "float yaw, float pitch, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMovePositionAndAngles, 11, "double x, double minY, double y, double z, float yaw, float pitch, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 12, "short slot");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 13, "int id, byte action, int x, byte y, int z");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 14, "int id, byte action");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addPlayer,
            15,
            "int id, String uuid, String name, int x, int y, int z, byte yaw, byte pitch, short itemInHand, Bytes metadata"
         )
         .needsReview("NOTE(trailing SyncedData metadata preserved as raw Bytes)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 16, "int id, int collectorId");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.addEntity,
         17,
         "int id, byte type, int x, int y, int z, byte pitch, byte yaw, int data, if (data > 0) [short velocityX, short velocityY, short velocityZ]"
      );
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addMob,
            18,
            "int id, byte type, int x, int y, int z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ, Bytes metadata"
         )
         .needsReview("NOTE(trailing SyncedData metadata preserved as raw Bytes)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.addPainting, 19, "int id, String motive, int x, int y, int z, int facing");
      this.reg("PLAY", "CLIENTBOUND", PacketType.addExperienceOrb, 20, "int id, int x, int y, int z, short xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 21, "int id, short velocityX, short velocityY, short velocityZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 22, "byte idsCount, idsCount * [int i]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 23, "int id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 24, "int id, byte dx, byte dy, byte dz");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 25, "int id, byte yaw, byte pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 26, "int id, byte dx, byte dy, byte dz, byte yaw, byte pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 27, "int id, int x, int y, int z, byte yaw, byte pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 28, "int id, byte headYaw");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 29, "int id, byte event");
      this.reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 30, "int id, int attachedId, byte type");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 31, "int id, Bytes metadata").needsReview("NOTE(SyncedData metadata preserved as raw Bytes)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 32, "int id, byte effect, byte amplifier, short duration");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 33, "int id, byte effect");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 34, "float levelProgress, short level, short xp");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.entityAttributes,
         35,
         "int id, int count, count * [String string, double d, short count2, count2 * [long l, long l2, double d2, byte b]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldChunk,
         36,
         "int chunkX, int chunkZ, byte full, short sectionsWithData, short sectionsWithBlockIdsUpper, int compressedSize, Bytes"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.blocksUpdate,
         37,
         "int chunkX, int chunkZ, short blockChangeCount, int updatesLength, if (updatesLength > 0) [Bytes(updatesLength) updates]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 38, "int x, byte y, int z, short, byte metadata");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 39, "int x, short y, int z, byte type, byte data, short");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 40, "int id, int x, int y, int z, byte progress");
      this.reg(
         "PLAY", "CLIENTBOUND", PacketType.worldChunks, 41, "short count, int size, byte light, Bytes(size) bytes, count * [int i2, int i3, short s, short s2]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.explosion,
         42,
         "double x, double y, double z, float power, int count, count * [byte n, byte o, byte p], float playerVelocityX, float playerVelocityY, float playerVelocityZ"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 43, "int event, int x, byte, int z, int data, byte global");
      this.reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 44, "String name, int x, int y, int z, float volume, byte pitch, byte");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.particle,
         45,
         "String type, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 46, "byte event, float data");
      this.reg("PLAY", "CLIENTBOUND", PacketType.addGlobalEntity, 47, "int id, byte type, int x, int y, int z");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.openInventoryMenu,
         48,
         "byte menuId, byte type, String displayName, byte size, byte hasCustomName, if ((type & 255) == 11) [int ownerId]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 49, "byte id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 50, "byte menuId, short slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 51, "byte menuId, short count, count * [ItemStack item]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 52, "byte menuId, short dataId, short value");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 53, "byte menuId, short interactionId, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.signUpdate, 54, "int x, short y, int z, String lines0, String lines1, String lines2, String lines3");
      this.reg("PLAY", "CLIENTBOUND", PacketType.mapData, 55, "short type, short id, short, Bytes");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 56, "int x, short y, int z, byte type, NBT nbt");
      this.reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 57, "byte action, int x, int y, int z");
      this.reg("PLAY", "CLIENTBOUND", PacketType.stats, 58, "int count, count * [String stat, int k]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerInfo, 59, "String playerName, byte, short ping");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 60, "byte i, float, float");
      this.reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 61, "String suggestions");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardObjective, 62, "String name, String displayName, byte action");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 63, "String owner, byte updateMode, if (updateMode != 1) [String objective, int score]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 64, "byte slot, String objective");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         65,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags], if (((action == 0) || (action == 3)) || (action == 4)) [short count, count * [String string]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 66, "String channel, short size, if ((size > 0) && (size < 32767)) [Bytes(size) data]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 67, "String");
      this.reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 0, "int timeMillis");
      this.reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 1, "String message");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerInteractEntity, 2, "int targetId, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMove, 3, "byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 4, "double x, double minY, double y, double z, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 5, "float yaw, float pitch, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 6, "double x, double minY, double y, double z, float yaw, float pitch, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 7, "byte action, int x, byte y, int z, byte face");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerUse, 8, "int x, byte y, int z, byte face, ItemStack itemInHand, byte, byte, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 9, "short slot");
      this.reg("PLAY", "SERVERBOUND", PacketType.armSwing, 10, "int entityId, byte type");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 11, "int id, byte action, int data");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerInput, 12, "float sidewaysSpeed, float forwardSpeed, byte jumping, byte sneaking");
      this.reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 13, "byte id");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.inventoryMenuClickSlot,
         14,
         "byte menuId, short slot, byte clickData, short interactionId, byte action, ItemStack item"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 15, "byte menuId, short actionId, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 16, "short slot, ItemStack item");
      this.reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 17, "byte menuId, byte buttonId");
      this.reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 18, "int x, short y, int z, String lines0, String lines1, String lines2, String lines3");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 19, "byte i, float, float");
      this.reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 20, "String command");
      this.reg("PLAY", "SERVERBOUND", PacketType.clientSettings, 21, "String language, byte viewDistance, byte, byte chatColors, byte, byte showCape");
      this.reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 22, "byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.customPayload, 23, "String channel, short length, if ((length > 0) && (length < 32767)) [Bytes(length) data]");
      this.reg("STATUS", "SERVERBOUND", PacketType.serverStatus, 0, "");
      this.reg("STATUS", "CLIENTBOUND", PacketType.serverStatus, 0, "String");
      this.reg("STATUS", "SERVERBOUND", PacketType.ping, 1, "long time");
      this.reg("STATUS", "CLIENTBOUND", PacketType.ping, 1, "long time");
      this.reg("LOGIN", "CLIENTBOUND", PacketType.loginFail, 0, "String");
      this.reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "String key, short bsLength, Bytes(bsLength) bs, short bsLength2, Bytes(bsLength2) bs2");
      this.reg("LOGIN", "CLIENTBOUND", PacketType.loginSuccess, 2, "String string, String string2");
      this.reg("LOGIN", "SERVERBOUND", PacketType.hello, 0, "String");
      this.reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "short bsLength, Bytes(bsLength) bs, short bsLength2, Bytes(bsLength2) bs2");
   }
}
