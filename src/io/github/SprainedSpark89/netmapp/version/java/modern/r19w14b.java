package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

public class r19w14b extends r19w14a {
   public r19w14b(Versions var1) {
      super(var1);
      this.aliases.clear();
      this.version = "19w14b";
      this.protocolNumber = 471;
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuContent, 20, "byte menuId, short count, count * [ItemStack item]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuData, 21, "byte menuId, short dataId, short value");
      this.reg("PLAY", "CLIENTBOUND", PacketType.inventoryMenuSlotContent, 22, "byte menuId, short slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.itemCooldown, 23, "VarInt, VarInt cooldown");
      this.reg("PLAY", "CLIENTBOUND", PacketType.customPayload, 24, "String channel, Bytes");
      this.reg("PLAY", "CLIENTBOUND", PacketType.customSoundEvent, 25, "String name, VarInt category, int x, int y, int z, float volume, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.disconnect, 26, "String reason");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEvent, 27, "int id, byte event");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.explosion,
         28,
         "float x, float y, float z, float power, int count, count * [byte n, byte o, byte p], float playerVelocityX, float playerVelocityY, float playerVelocityZ"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.forgetWorldChunk, 29, "int chunkX, int chunkZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.gameEvent, 30, "byte event, float data");
      this.reg("PLAY", "CLIENTBOUND", PacketType.openInventoryMenu, 31, "byte menuId, VarInt size, int ownerId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.keepAlive, 32, "long timeMillis");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldChunk,
         33,
         "int chunkX, int chunkZ, byte full, VarInt sections, NBT f_40641193, VarInt dataLength, Bytes(dataLength) data, VarInt count, count * [NBT nbt]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldEvent, 34, "int event, long pos, int data, byte global");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.particle,
            35,
            "int, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count"
         )
         .needsReview("NOTE(helper readOptions() consumes stream data)");
      this.reg(
            "PLAY",
            "CLIENTBOUND",
            PacketType.unknownC08834914,
            36,
            "VarInt f_96034083, VarInt f_15802942, VarInt f_96146383, VarInt f_35274636, VarInt f_27327841, VarInt f_19631066"
         )
         .needsReview(
            "NOTE(for(i < 18) -> [byte[]] NOTE(if(((this.f_96146383 & 1 << i) == 0)) -> jump)); NOTE(for(j < 18) -> [byte[]] NOTE(if(((this.f_35274636 & 1 << j) == 0)) -> jump))"
         );
      this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC24077952, 39, "VarInt f_20294831, VarInt f_10859103, VarInt f_89271531, byte f_60493121")
         .needsReview("NOTE(helper TradeOffers.deserialize() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityMove, 43, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.vehicleMove, 44, "double x, double y, double z, float yaw, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC95129113, 45, "VarInt f_61198948");
      this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC64420968, 46, "VarInt f_71567314, VarInt f_78582239, String f_35567027");
      this.reg("PLAY", "CLIENTBOUND", PacketType.openSignEditor, 47, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.placeRecipe, 48, "byte inventoryId, String recipe");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerAbilities, 49, "byte b, float, float");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerCombat,
         50,
         "VarInt event, if (event == 1) [VarInt duration, int killerId] else [if (event == 2) [VarInt playerId, int killerId2, String message]]"
      );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.playerInfo,
         51,
         "VarInt action, VarInt count, count * [switch action { 0: [long uuidMost, long uuidLeast, String string, VarInt l, l * [String string2, String string22, byte flag, if (flag) != 0 [String string3]], VarInt c_36868821, VarInt k, byte b, if (!b) [] else [String c_95231345]], 1: [long uuidMost2, long uuidLeast2, VarInt c_368688212], 2: [long uuidMost3, long uuidLeast3, VarInt k2], 3: [long uuidMost4, long uuidLeast4, byte b2, if (!b2) [] else [String c_952313452]], 4: [long uuidMost5, long uuidLeast5] }]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.lookAt, 52, "VarInt from, double x, double y, double z, byte flag, if (flag) != 0 [VarInt id, VarInt to]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerMove, 53, "double x, double y, double z, float yaw, float pitch, byte, VarInt teleportId");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.recipe,
         54,
         "VarInt state, byte guiOpen, byte filteringCraftable, byte furnaceGuiOpen, byte furnaceFilteringCraftable, VarInt count, count * [String string], if (state == 0) [VarInt count2, count2 * [String string2]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.removeEntities, 55, "int[] ids");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityRemoveStatusEffect, 56, "VarInt id, byte");
      this.reg("PLAY", "CLIENTBOUND", PacketType.resourcePack, 57, "String url, String hash");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerRespawn, 58, "int, byte, String");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityHeadAngles, 59, "VarInt id, byte headYaw");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectAdvancementsTab, 60, "byte flag, if (flag) != 0 [String tab]");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.worldBorder,
         61,
         "VarInt type, switch type { 0: [double sizeLerpTarget], 1: [double lerpSize, double sizeLerpTarget2, VarLong lerpTime], 2: [double centerX, double centerZ], 5: [VarInt warningBlocks], 4: [VarInt warningTime], 3: [double centerX2, double centerZ2, double lerpSize2, double sizeLerpTarget3, VarLong lerpTime2, VarInt maxSize, VarInt warningBlocks2, VarInt warningTime2] }"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.camera, 62, "VarInt id");
      this.reg("PLAY", "CLIENTBOUND", PacketType.selectSlot, 63, "byte slot");
      this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC20420733, 64, "VarInt f_56063566, VarInt f_32598306");
      this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC03940885, 65, "VarInt f_04994066");
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardDisplay, 66, "byte slot, String objective");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityData, 67, "VarInt id, Bytes metadata")
         .needsReview("NOTE(helper SyncedData.read() consumes stream data)");
      this.reg("PLAY", "CLIENTBOUND", PacketType.attachEntity, 68, "int id, int leashHolderId");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityVelocity, 69, "VarInt id, short velocityX, short velocityY, short velocityZ");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityEquipment, 70, "VarInt id, VarInt slot, ItemStack item");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerXp, 71, "float levelProgress, VarInt level, VarInt xp");
      this.reg("PLAY", "CLIENTBOUND", PacketType.playerHealth, 72, "float health, VarInt hunger, float saturation");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.scoreboardObjective,
         73,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, VarInt renderType]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPassengers, 74, "VarInt id, int[] passengerIds");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.team,
         75,
         "String name, byte action, if ((action == 0) || (action == 2)) [String displayName, byte flags, String nameTagVisibility, String collisionRule, VarInt color, String prefix, String suffix], if (((action == 0) || (action == 3)) || (action == 4)) [VarInt count, count * [String string]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.scoreboardScore, 76, "String owner, VarInt updateMode, String string, if (updateMode != 1) [VarInt score]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.spawnPoint, 77, "long pos");
      this.reg("PLAY", "CLIENTBOUND", PacketType.worldTime, 78, "long time, long timeOfDay");
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.titles,
         79,
         "VarInt type, if (((type == 0) || (type == 1)) || (type == 2)) [String text], if (type == 3) [int fadeIn, int duration, int fadeOut]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC58202347, 80, "VarInt, VarInt f_65340315, VarInt f_69835840, float f_68796671, float f_52642823");
      this.reg("PLAY", "CLIENTBOUND", PacketType.soundEvent, 81, "VarInt, VarInt category, int x, int y, int z, float volume, float pitch");
      this.reg("PLAY", "CLIENTBOUND", PacketType.stopSound, 82, "byte i, if ((i & 1) > 0) [VarInt category], if ((i & 2) > 0) [String sound]");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tabList, 83, "String header, String footer");
      this.reg("PLAY", "CLIENTBOUND", PacketType.nbtQuery, 84, "VarInt id, NBT nbt");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityPickup, 85, "VarInt id, VarInt collectorId, VarInt count");
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityTeleport, 86, "VarInt id, double x, double y, double z, byte yaw, byte pitch, byte onGround");
      this.reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 87, "byte reset, VarInt i, VarInt i, VarInt i")
         .needsReview(
            "NOTE(for(j < i) -> [String c_22168528] NOTE(helper deserialize() consumes stream data)); NOTE(for(k < i) -> [String c_221685282]); NOTE(for(l < i) -> [String c_221685283] NOTE(helper AdvancementProgress.deserialize() consumes stream data))"
         );
      this.reg(
         "PLAY",
         "CLIENTBOUND",
         PacketType.entityAttributes,
         88,
         "VarInt id, int count, count * [String string, double d, VarInt count2, count2 * [long uUIDMost, long uUIDLeast, double d2, byte b]]"
      );
      this.reg("PLAY", "CLIENTBOUND", PacketType.entityStatusEffect, 89, "VarInt id, byte effect, byte amplifier, VarInt duration, byte flags");
      this.reg("PLAY", "CLIENTBOUND", PacketType.recipes, 90, "VarInt i")
         .needsReview("NOTE(for(j < i) ->  NOTE(helper RecipesS2CPacket.m_99963744() consumes stream data))");
      this.reg("PLAY", "CLIENTBOUND", PacketType.tags, 91, "").needsReview("NOTE(helper TagManager.deserialize() consumes stream data)");
      this.reg("PLAY", "SERVERBOUND", PacketType.keepAlive, 15, "long timeMillis");
      this.reg("PLAY", "SERVERBOUND", PacketType.unknownC06708326, 16, "byte f_60785129");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovePosition, 17, "double x, double minY, double z, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMovePositionAndAngles, 18, "double x, double minY, double z, float yaw, float pitch, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMoveAngles, 19, "float yaw, float pitch, byte");
      this.reg("PLAY", "SERVERBOUND", PacketType.playerMove, 20, "byte");

		// Full 1.14 layouts (replace truncated PacketGen approximations for direct structural translation)
		this.reg("PLAY", "CLIENTBOUND", PacketType.particle, 35, "int type, byte ignoreDistance, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count, switch type { 3: [VarInt blockState], 14: [float red, float green, float blue, float scale], 23: [VarInt fallingBlockState], 32: [ItemStack item], default: [] }");
		this.reg("PLAY", "CLIENTBOUND", PacketType.unknownC08834914, 36, "VarInt x, VarInt z, VarInt skyMask, VarInt blockMask, VarInt emptySkyMask, VarInt emptyBlockMask, if ((skyMask & 1) != 0) [byte[] sky0], if ((skyMask & 2) != 0) [byte[] sky1], if ((skyMask & 4) != 0) [byte[] sky2], if ((skyMask & 8) != 0) [byte[] sky3], if ((skyMask & 16) != 0) [byte[] sky4], if ((skyMask & 32) != 0) [byte[] sky5], if ((skyMask & 64) != 0) [byte[] sky6], if ((skyMask & 128) != 0) [byte[] sky7], if ((skyMask & 256) != 0) [byte[] sky8], if ((skyMask & 512) != 0) [byte[] sky9], if ((skyMask & 1024) != 0) [byte[] sky10], if ((skyMask & 2048) != 0) [byte[] sky11], if ((skyMask & 4096) != 0) [byte[] sky12], if ((skyMask & 8192) != 0) [byte[] sky13], if ((skyMask & 16384) != 0) [byte[] sky14], if ((skyMask & 32768) != 0) [byte[] sky15], if ((skyMask & 65536) != 0) [byte[] sky16], if ((skyMask & 131072) != 0) [byte[] sky17], if ((blockMask & 1) != 0) [byte[] block0], if ((blockMask & 2) != 0) [byte[] block1], if ((blockMask & 4) != 0) [byte[] block2], if ((blockMask & 8) != 0) [byte[] block3], if ((blockMask & 16) != 0) [byte[] block4], if ((blockMask & 32) != 0) [byte[] block5], if ((blockMask & 64) != 0) [byte[] block6], if ((blockMask & 128) != 0) [byte[] block7], if ((blockMask & 256) != 0) [byte[] block8], if ((blockMask & 512) != 0) [byte[] block9], if ((blockMask & 1024) != 0) [byte[] block10], if ((blockMask & 2048) != 0) [byte[] block11], if ((blockMask & 4096) != 0) [byte[] block12], if ((blockMask & 8192) != 0) [byte[] block13], if ((blockMask & 16384) != 0) [byte[] block14], if ((blockMask & 32768) != 0) [byte[] block15], if ((blockMask & 65536) != 0) [byte[] block16], if ((blockMask & 131072) != 0) [byte[] block17]");
		this.reg("PLAY", "CLIENTBOUND", PacketType.updateAdvancements, 87, "byte reset, VarInt addedCount, addedCount * [String addedId, byte hasParent, if (hasParent != 0) [String parentId], byte hasDisplay, if (hasDisplay != 0) [String title, String description, ItemStack icon, VarInt frameType, int infoFlags, if ((infoFlags & 1) != 0) [String background], float posX, float posY], VarInt criterionCount, criterionCount * [String criterionName], VarInt requirementCount, requirementCount * [VarInt groupSize, groupSize * [String requirement]]], VarInt removedCount, removedCount * [String removedId], VarInt progressCount, progressCount * [String progressId, VarInt progressCriterionCount, progressCriterionCount * [String progressCriterion, byte achieved, if (achieved != 0) [long obtained]]]");
		this.reg("PLAY", "CLIENTBOUND", PacketType.recipes, 90, "VarInt recipeCount, recipeCount * [String serializer, String recipeId, switch serializer { \"crafting_shaped\": [VarInt shapedWidth, VarInt shapedHeight, String shapedGroup, (shapedWidth * shapedHeight) * [VarInt shapedOptionCount, shapedOptionCount * [ItemStack shapedOption]], ItemStack shapedResult], \"crafting_shapeless\": [String shapelessGroup, VarInt shapelessOptionCount, shapelessOptionCount * [VarInt shapelessItemCount, shapelessItemCount * [ItemStack shapelessItem]], ItemStack shapelessResult], \"smelting\": [String smeltingGroup, VarInt smeltingOptionCount, smeltingOptionCount * [ItemStack smeltingOption], ItemStack smeltingResult, float smeltingXp, VarInt smeltingTime], \"blasting\": [String blastingGroup, VarInt blastingOptionCount, blastingOptionCount * [ItemStack blastingOption], ItemStack blastingResult, float blastingXp, VarInt blastingTime], \"smoking\": [String smokingGroup, VarInt smokingOptionCount, smokingOptionCount * [ItemStack smokingOption], ItemStack smokingResult, float smokingXp, VarInt smokingTime], \"campfire_cooking\": [String campfireGroup, VarInt campfireOptionCount, campfireOptionCount * [ItemStack campfireOption], ItemStack campfireResult, float campfireXp, VarInt campfireTime], \"stonecutting\": [String stonecuttingGroup, VarInt stonecuttingOptionCount, stonecuttingOptionCount * [ItemStack stonecuttingOption], ItemStack stonecuttingResult], default: [] }]");
		this.reg("PLAY", "CLIENTBOUND", PacketType.tags, 91, "VarInt blockTagCount, blockTagCount * [String blockTag, int[] blockEntries], VarInt itemTagCount, itemTagCount * [String itemTag, int[] itemEntries], VarInt fluidTagCount, fluidTagCount * [String fluidTag, int[] fluidEntries], VarInt entityTagCount, entityTagCount * [String entityTag, int[] entityEntries]");
   }
}
