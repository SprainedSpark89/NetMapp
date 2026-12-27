package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r15w36a extends r15w35e {
   public r15w36a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "15w36a";
      this.protocolNumber = 67;
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.addEntity,
         0,
         "VarInt id, long uuidMost, long uuidLeast, byte type, int x, int y, int z, byte pitch, byte yaw, int data, short velocityX, short velocityY, short velocityZ"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.addExperienceOrb, 1, "VarInt id, int x, int y, int z, short xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.addGlobalEntity, 2, "VarInt id, byte type, int x, int y, int z");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addMob,
            3,
            "VarInt id, long uuidMost, long uuidLeast, byte, int x, int y, int z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ, Bytes metadata"
         )
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.addPainting, 4, "VarInt id, String motive, long pos, byte");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.addPlayer,
            5,
            "VarInt id, long uuidMost, long uuidLeast, int x, int y, int z, byte yaw, byte pitch, Bytes metadata"
         )
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityAnimation, 6, "VarInt id, byte action");
      this.reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt count, count * [String c_62649600, VarInt k]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 8, "VarInt id, long pos, byte progress");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 9, "long pos, byte type, NBT nbt");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 10, "long pos, byte type, byte data, VarInt");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 11, "long pos, VarInt");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.bossEvent,
         12,
         "long idMost, long idLeast, VarInt action, switch action { 0: [String name, float progress, VarInt color, VarInt overlay, byte b], 1: [], 2: [float progress2], 3: [String name2], 4: [VarInt color2, VarInt overlay2], 5: [byte b2] }"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 13, "byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 14, "VarInt suggestionsCount, suggestionsCount * [String string]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 15, "String message, byte type");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 16, "int i, int i2, VarInt updatesCount, updatesCount * [short s, VarInt varInt]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 17, "byte menuId, short interactionId, byte accepted");
      this.reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 18, "byte id");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.openInventoryMenu,
         19,
         "byte menuId, String type, String displayName, byte size, if (type == \"EntityHorse\") [int ownerId]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 20, "byte menuId, short count, count * [ItemStack item]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 21, "byte menuId, short dataId, short value");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 22, "byte menuId, short slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "VarInt, VarInt cooldown");
      this.reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "String channel, Bytes");
      this.reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 25, "String reason");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.explosion,
         27,
         "float x, float y, float z, float power, int count, count * [byte n, byte o, byte p], float playerVelocityX, float playerVelocityY, float playerVelocityZ"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 28, "int chunkX, int chunkZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.compressionThreshold, 29, "VarInt compressionThreshold");
      this.reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 30, "byte event, float data");
      this.reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 31, "VarInt timeMillis");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldChunk, 32, "int chunkX, int chunkZ, byte full, int sections, VarInt i, Bytes");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 33, "int event, long pos, int data, byte global");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.particle,
            34,
            "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count"
         )
         .needsReview("NOTE(for(j < i) -> [VarInt parameters[j]])");
      this.reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 35, "String name, int x, int y, int z, float volume, byte pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.login, 36, "int gameVersion, byte i, byte dimension, byte, byte maxPlayerCount, String, byte reducedDebugInfo");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.mapData,
         37,
         "VarInt id, byte scale, byte trackingPosition, VarInt decorationsCount, decorationsCount * [byte s, byte b, byte b2], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 38, "VarInt id, byte dx, byte dy, byte dz, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 39, "VarInt id, byte dx, byte dy, byte dz, byte yaw, byte pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 40, "VarInt id, byte yaw, byte pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 41, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 42, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 43, "byte b, float, float");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerCombat,
         44,
         "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerInfo,
         45,
         "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt c_36868821, VarInt k, byte b, if (!b) [] else [String c_95231345]], 1: [long uuidMost2, long uuidLeast2, VarInt c_368688212], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String c_952313452]], 4: [long uuidMost5, long uuidLeast5] }]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 46, "double x, double y, double z, float yaw, float pitch, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 47, "VarInt id, long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 48, "int[] ids");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 49, "VarInt id, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 50, "String url, String hash");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 51, "int dimension, byte, byte, String");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 52, "VarInt id, byte headYaw");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldBorder,
         53,
         "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.camera, 54, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 55, "byte slot");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 56, "byte slot, String objective");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 57, "VarInt id, Bytes metadata")
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 58, "int id, int attachedId, byte type");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 59, "VarInt id, short velocityX, short velocityY, short velocityZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 60, "VarInt id, VarInt slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 61, "float levelProgress, VarInt level, VarInt xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 62, "float health, VarInt hunger, float saturation");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.scoreboardObjective,
         63,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String renderType]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         64,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags, String nameTagVisibility, String collisionRule, byte color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 65, "String owner, VarInt updateMode, String objective, if (updateMode != 1) [VarInt score]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 66, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 67, "long time, long timeOfDay");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.titles,
         68,
         "VarInt type, if ((type == 0) || (type == 1)) [String text], if (type == 2) [int fadeIn, int duration, int fadeOut]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.signUpdate, 69, "long pos, String lines0, String lines1, String lines2, String lines3");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tabList, 70, "String header, String footer");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 71, "VarInt id, VarInt collectorId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 72, "VarInt id, int x, int y, int z, byte yaw, byte pitch, byte onGround");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.entityAttributes,
         73,
         "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 74, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
      this.reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 0, "String command, byte requireLeadingSlash, byte bl, if (bl) != 0 [long pos]");
      this.reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 2, "VarInt status");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.clientSettings,
         3,
         "String language, byte viewDistance, VarInt chatVisibility, byte chatColors, byte modelParts, VarInt mainArm"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 4, "byte menuId, short actionId, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 5, "byte menuId, byte buttonId");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.inventoryMenuClickSlot,
         6,
         "byte menuId, short slot, byte clickData, short interactionId, byte action, ItemStack item"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 7, "byte id");
      this.reg("PLAY", "SERVERBOUND", PacketType.customPayload, 8, "String channel, Bytes");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.playerInteractEntity,
         9,
         "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 10, "VarInt timeMillis");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 11, "double x, double minY, double z, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 12, "double x, double minY, double z, float yaw, float pitch, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 13, "float yaw, float pitch, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMove, 14, "byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 15, "byte b, float, float");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 16, "VarInt action, long pos, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 17, "VarInt id, VarInt action, VarInt data");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerInput, 18, "float sidewaysSpeed, float forwardSpeed, byte b");
      this.reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 19, "String hash, VarInt response");
      this.reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 20, "short slot");
      this.reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 21, "short slot, ItemStack item");
      this.reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 22, "long pos, String lines0, String lines1, String lines2, String lines3");
      this.reg("PLAY", "SERVERBOUND", PacketType.armSwing, 23, "VarInt hand");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 24, "long targetUuidMost, long targetUuidLeast");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 25, "long pos, VarInt face, VarInt hand, byte, byte, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 26, "VarInt hand");
   }
}
