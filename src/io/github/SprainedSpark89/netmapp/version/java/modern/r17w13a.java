package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r17w13a extends r17w06a {
   public r17w13a(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "17w13a";
      this.protocolNumber = 318;
      this.reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 8, "byte reset, VarInt i, VarInt i, VarInt i")
         .needsReview(
            "NOTE(for(j < i) -> [String c_22168528] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String c_221685282]); NOTE(for(l < i) -> [String c_221685283] NOTE(helper AdvancementProgress.deserialize() consumes stream data))"
         );
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockMiningProgress, 9, "VarInt id, long pos, byte progress");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockEntityUpdate, 10, "long pos, byte type, NBT nbt");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockEvent, 11, "long pos, byte type, byte data, VarInt");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blockUpdate, 12, "long pos, VarInt");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.bossEvent,
         13,
         "long idMost, long idLeast, VarInt action, switch action { 0: [String name, float progress, VarInt color, VarInt overlay, byte b], 1: [], 2: [float progress2], 3: [String name2], 4: [VarInt color2, VarInt overlay2], 5: [byte b2] }"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.difficulty, 14, "byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.commandSuggestions, 15, "VarInt suggestionsCount, suggestionsCount * [String string]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.chatMessage, 16, "String message, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.blocksUpdate, 17, "int i, int i2, VarInt updatesCount, updatesCount * [short s, VarInt varInt]");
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
      this.reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 25, "String channel, Bytes");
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
      this.reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 32, "VarInt timeMillis");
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
         .needsReview("NOTE(for(j < i) -> [VarInt parameters[j]])");
      this.reg("PLAY", "CLIENTBOUND", PacketType.login, 36, "int gameVersion, byte i, int dimension, byte, byte maxPlayerCount, String, byte reducedDebugInfo");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.mapData,
         37,
         "VarInt id, byte scale, byte trackingPosition, VarInt decorationsCount, decorationsCount * [byte s, byte b, byte b2], byte dirtyWidth, if (dirtyWidth > 0) [byte dirtyHeight, byte dirtyMinX, byte dirtyMinY, byte[] colors]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMovePosition, 38, "VarInt id, short dx, short dy, short dz, byte onGround");
      this.reg(
         "PLAY", "CLIENTBOUND", PacketType.entityMovePositionAndAngles, 39, "VarInt id, short dx, short dy, short dz, byte yaw, byte pitch, byte onGround"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMoveAngles, 40, "VarInt id, byte yaw, byte pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 41, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 42, "double x, double y, double z, float yaw, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 43, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 44, "byte b, float, float");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerCombat,
         45,
         "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerInfo,
         46,
         "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt c_36868821, VarInt k, byte b, if (!b) [] else [String c_95231345]], 1: [long uuidMost2, long uuidLeast2, VarInt c_368688212], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String c_952313452]], 4: [long uuidMost5, long uuidLeast5] }]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 47, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerSleep, 48, "VarInt id, long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.recipe, 49, "VarInt count, count * [String c_22168528, byte bl, byte bl2]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 50, "int[] ids");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 51, "VarInt id, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 52, "String url, String hash");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 53, "int dimension, byte, byte, String");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 54, "VarInt id, byte headYaw");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldBorder,
         55,
         "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.camera, 56, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 57, "byte slot");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 58, "byte slot, String objective");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 59, "VarInt id, Bytes metadata")
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 60, "int id, int leashHolderId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 61, "VarInt id, short velocityX, short velocityY, short velocityZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 62, "VarInt id, VarInt slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 63, "float levelProgress, VarInt level, VarInt xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 64, "float health, VarInt hunger, float saturation");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.scoreboardObjective,
         65,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String renderType]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 66, "VarInt id, int[] passengerIds");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         67,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, String prefix, String suffix, byte flags, String nameTagVisibility, String collisionRule, byte color], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 68, "String owner, VarInt updateMode, String objective, if (updateMode != 1) [VarInt score]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 69, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 70, "long time, long timeOfDay");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.titles,
         71,
         "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeIn, int duration, int fadeOut]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 72, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tabList, 73, "String header, String footer");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 74, "VarInt id, VarInt collectorId, VarInt count");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 75, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.entityAttributes,
         76,
         "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 77, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.placeRecipe,
         1,
         "byte menuId, short f_16263281, byte f_56117078, byte count, count * [String string, if (string == \"empty\") [short s] else [short s2], byte b, byte c]"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.commandSuggestions, 2, "String command, byte requireLeadingSlash, byte bl, if (bl) != 0 [long pos]");
      this.reg("PLAY", "SERVERBOUND", PacketType.chatMessage, 3, "String message");
      this.reg("PLAY", "SERVERBOUND", PacketType.clientStatus, 4, "VarInt status");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.clientSettings,
         5,
         "String language, byte viewDistance, VarInt chatVisibility, byte chatColors, byte modelParts, VarInt mainArm"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.inventoryMenuConfirm, 6, "byte menuId, short actionId, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.menuClickButton, 7, "byte menuId, byte buttonId");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.inventoryMenuClickSlot,
         8,
         "byte menuId, short slot, byte clickData, short interactionId, VarInt action, ItemStack item"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.closeInventoryMenu, 9, "byte id");
      this.reg("PLAY", "SERVERBOUND", PacketType.customPayload, 10, "String channel, Bytes");
      this.reg(
         "PLAY",
         "SERVERBOUND",
         PacketType.playerInteractEntity,
         11,
         "VarInt targetId, VarInt action, if (action == 2) [float f, float f2, float f3], if ((action == 0) || (action == 2)) [VarInt hand]"
      );
      this.reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 12, "VarInt timeMillis");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 13, "double x, double minY, double z, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 14, "double x, double minY, double z, float yaw, float pitch, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 15, "float yaw, float pitch, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMove, 16, "byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.vehicleMove, 17, "double x, double y, double z, float yaw, float pitch");
      this.reg("PLAY", "SERVERBOUND", PacketType.boatPaddle, 18, "byte left, byte right");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerAbilities, 19, "byte b, float, float");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerHandAction, 20, "VarInt action, long pos, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovementAction, 21, "VarInt id, VarInt action, VarInt data");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerInput, 22, "float sidewaysSpeed, float forwardSpeed, byte b");
      this.reg("PLAY", "SERVERBOUND", PacketType.recipeBookUpdate, 23, "String recipe, int f_24929466");
      this.reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 24, "VarInt response");
      this.reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 25, "short slot");
      this.reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 26, "short slot, ItemStack item");
      this.reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 27, "long pos, String lines0, String lines1, String lines2, String lines3");
      this.reg("PLAY", "SERVERBOUND", PacketType.armSwing, 28, "VarInt hand");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 29, "long targetUuidMost, long targetUuidLeast");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 30, "long pos, VarInt face, VarInt hand, float faceX, float faceY, float faceZ");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 31, "VarInt hand");
   }
}
