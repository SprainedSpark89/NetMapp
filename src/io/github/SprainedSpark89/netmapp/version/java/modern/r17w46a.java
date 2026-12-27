package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r17w46a extends r17w45b {
   public r17w46a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "17w46a";
      this.protocolNumber = 345;
      this.reg("PLAY", "CLIENTBOUND", PacketType.stats, 7, "VarInt count, count * [String stat, VarInt k]");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.bossEvent,
         12,
         "long idMost, long idLeast, VarInt action, switch action { 0: [String name, float progress, VarInt color, VarInt overlay, byte b], 1: [], default: [], 2: [float progress2], 3: [String name2], 4: [VarInt color2, VarInt overlay2], 5: [byte b2] }"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 16, "VarInt id, VarInt count, count * [String string]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.commands, 17, "VarInt")
         .needsReview("NOTE(for(i < entrys.length) -> [Byte b, int[] is] NOTE(?: [VarInt] / []) NOTE(helper createBuilder() consumes stream data))");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuConfirm, 18, "byte menuId, short interactionId, byte accepted");
      this.reg("PLAY", "CLIENTBOUND", PacketType.closeInventoryMenu, 19, "byte id");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.openInventoryMenu,
         20,
         "byte menuId, String type, String displayName, byte size, if (type == \"EntityHorse\") [int ownerId]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 21, "byte menuId, short count, count * [ItemStack item]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 22, "byte menuId, short dataId, short value");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 23, "byte menuId, short slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 24, "VarInt, VarInt cooldown");
      this.reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "String channel, Bytes bytes");
      this.reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 26, "String name, VarInt category, int x, int y, int z, float volume, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 27, "String reason");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 28, "int id, byte event");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.explosion,
         29,
         "float x, float y, float z, float power, int count, count * [byte n, byte o, byte p], float playerVelocityX, float playerVelocityY, float playerVelocityZ"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 30, "int chunkX, int chunkZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 31, "byte event, float data");
      this.reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 32, "long timeMillis");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldChunk,
         33,
         "int chunkX, int chunkZ, byte full, VarInt sections, VarInt dataLength, Bytes(dataLength) data, VarInt count, count * [NBT nbt]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 34, "int event, long pos, int data, byte global");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.particle,
            35,
            "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count"
         )
         .needsReview("NOTE(helper fromPacket() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.login, 36, "int gameVersion, byte i, int dimension, byte, byte maxPlayerCount, String, byte reducedDebugInfo");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.mapData,
         37,
         "VarInt id, byte scale, byte trackingPosition, VarInt decorationsCount, decorationsCount * [byte s, byte b, byte b2], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 38, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 39, "VarInt id, short dx, short dy, short dz, byte onGround");
      this.reg(
         "PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 40, "VarInt id, short dx, short dy, short dz, byte yaw, byte pitch, byte onGround"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 41, "VarInt id, byte yaw, byte pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 42, "double x, double y, double z, float yaw, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 43, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 44, "byte inventoryId, VarInt");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 45, "byte b, float, float");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerCombat,
         46,
         "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerInfo,
         47,
         "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt gameMode, VarInt k, byte flag2, if (flag2) != 0 [String text]], 1: [long uuidMost2, long uuidLeast2, VarInt gameMode2], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte flag3, if (flag3) != 0 [String text2]], 4: [long uuidMost5, long uuidLeast5] }]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 48, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 49, "VarInt id, long pos");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.recipe,
         50,
         "VarInt state, byte guiOpen, byte filteringCraftable, VarInt count, count * [VarInt varInt], if (state == 0) [VarInt count2, count2 * [VarInt varInt2]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 51, "int[] ids");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 52, "VarInt id, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 53, "String url, String hash");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 54, "int dimension, byte, byte, String");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 55, "VarInt id, byte headYaw");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 56, "byte flag, if (flag) != 0 [String tab]");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldBorder,
         57,
         "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.camera, 58, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 59, "byte slot");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 60, "byte slot, String objective");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 61, "VarInt id, Bytes metadata")
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 62, "int id, int leashHolderId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 63, "VarInt id, short velocityX, short velocityY, short velocityZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 64, "VarInt id, VarInt slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 65, "float levelProgress, VarInt level, VarInt xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 66, "float health, VarInt hunger, float saturation");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.scoreboardObjective,
         67,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String renderType]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 68, "VarInt id, int[] passengerIds");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         69,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags, String nameTagVisibility, String collisionRule, byte color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 70, "String owner, VarInt updateMode, String objective, if (updateMode != 1) [VarInt score]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 71, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 72, "long time, long timeOfDay");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.titles,
         73,
         "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeIn, int duration, int fadeOut]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 74, "byte i, if ((i & 1) > 0) [VarInt category], if ((i & 2) > 0) [String sound]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 75, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tabList, 76, "String header, String footer");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 77, "VarInt id, VarInt collectorId, VarInt count");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 78, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 79, "byte reset, VarInt i, VarInt i, VarInt i")
         .needsReview(
            "NOTE(for(j < i) -> [String identifier] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String identifier2]); NOTE(for(l < i) -> [String identifier3] NOTE(helper AdvancementProgress.deserialize() consumes stream data))"
         );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.entityAttributes,
         80,
         "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 81, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
      this.reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 4, "VarInt id, String command");
      this.reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 5, "byte menuId, short actionId, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 6, "byte menuId, byte buttonId");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.inventoryMenuClickSlot,
         7,
         "byte menuId, short slot, byte clickData, short interactionId, VarInt action, ItemStack item"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 8, "byte id");
      this.reg("PLAY", "SERVERBOUND", PacketType.customPayload, 9, "String channel, Bytes bytes");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.playerInteractEntity,
         10,
         "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 11, "long timeMillis");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMove, 12, "byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 13, "double x, double minY, double z, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 14, "double x, double minY, double z, float yaw, float pitch, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 15, "float yaw, float pitch, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 16, "double x, double y, double z, float yaw, float pitch");
      this.reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 17, "byte left, byte right");
      this.reg("PLAY", "SERVERBOUND", PacketType.placeRecipe, 18, "byte menuId, VarInt, byte shift");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 19, "byte b, float, float");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 20, "VarInt action, long pos, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 21, "VarInt id, VarInt action, VarInt data");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerInput, 22, "float sidewaysSpeed, float forwardSpeed, byte b");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.recipeBookUpdate,
         23,
         "VarInt purpose, if (purpose == 0) [int recipe] else [if (purpose == 1) [byte guiOpen, byte filteringCraftable]]"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 24, "VarInt response");
      this.reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 25, "VarInt action, if (action == 0) [String tab]");
      this.reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 26, "short slot");
      this.reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 27, "short slot, ItemStack item");
      this.reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 28, "long pos, String lines0, String lines1, String lines2, String lines3");
      this.reg("PLAY", "SERVERBOUND", PacketType.armSwing, 29, "VarInt hand");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 30, "long targetUuidMost, long targetUuidLeast");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 31, "long pos, VarInt face, VarInt hand, float faceX, float faceY, float faceZ");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 32, "VarInt hand");
   }
}
