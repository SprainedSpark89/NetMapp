package io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w39b;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.ReleaseSnapshotVersion;

/**
 * Minecraft Java 13w39b (protocol 80).
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r13w39b extends ReleaseSnapshotVersion {

	public r13w39b(Versions ver) {
		super(ver);
		this.version = "13w39b";
		this.protocolNumber = 80;

		// BOTH
		reg(PacketType.keepAlive, 0, "int timeMillis").flow("BOTH");
		reg(PacketType.login, 1, "int gameVersion, String string, byte i, byte dimension, byte difficulty, byte worldHeight, byte maxPlayerCount").flow("BOTH");

		// C2S
		reg(PacketType.handshake, 2, "byte version, String username, String address, int port").flow("SERVERBOUND");

		// BOTH
		reg(PacketType.chatMessage, 3, "String message").flow("BOTH");

		// S2C
		reg(PacketType.worldTime, 4, "long time, long timeOfDay").flow("CLIENTBOUND");
		reg(PacketType.entityEquipment, 5, "int id, short slot").flow("CLIENTBOUND").needsReview("NOTE(helper EntityEquipmentPacket.readItem() consumes stream data)");
		reg(PacketType.spawnPoint, 6, "int x, int y, int z").flow("CLIENTBOUND");

		// C2S
		reg(PacketType.playerInteractEntity, 7, "int playerId, int targetId, byte action").flow("SERVERBOUND");

		// S2C
		reg(PacketType.playerHealth, 8, "float health, short hunger, float saturation").flow("CLIENTBOUND");

		// BOTH
		reg(PacketType.playerRespawn, 9, "int dimension, byte difficulty, byte, short worldHeight, String string").flow("BOTH");
		reg(PacketType.playerMove, 10, "byte").flow("BOTH");
		reg(PacketType.playerMovePosition, 11, "double x, double minY, double y, double z, byte").flow("BOTH");
		reg(PacketType.playerMoveAngles, 12, "float yaw, float pitch, byte").flow("BOTH");
		reg(PacketType.playerMovePositionAndAngles, 13, "double x, double minY, double y, double z, float yaw, float pitch, byte").flow("BOTH");

		// C2S
		reg(PacketType.playerHandAction, 14, "byte action, int x, byte y, int z, byte face").flow("SERVERBOUND");
		reg(PacketType.playerUse, 15, "int x, byte y, int z, byte face, byte, byte, byte").flow("SERVERBOUND").needsReview("NOTE(helper PlayerUsePacket.readItem() consumes stream data)");

		// BOTH
		reg(PacketType.selectSlot, 16, "short slot").flow("BOTH");

		// S2C
		reg(PacketType.playerSleep, 17, "int id, byte action, int x, byte y, int z").flow("CLIENTBOUND");

		// BOTH
		reg(PacketType.entityAnimation, 18, "int id, byte action").flow("BOTH");

		// C2S
		reg(PacketType.playerMovementAction, 19, "int id, byte action, int data").flow("SERVERBOUND");

		// S2C
		reg(PacketType.addPlayer, 20, "int id, String, String, int x, int y, int z, byte yaw, byte pitch, short itemInHand").flow("CLIENTBOUND").needsReview("NOTE(helper SyncedData.deserialize() consumes stream data)");
		reg(PacketType.entityPickup, 22, "int id, int collectorId").flow("CLIENTBOUND");
		reg(PacketType.addEntity, 23, "int id, byte type, int x, int y, int z, byte pitch, byte yaw, int data").flow("CLIENTBOUND").needsReview("NOTE(if((this.data > 0)) -> [Short velocityX, Short velocityY, Short velocityZ])");
		reg(PacketType.addMob, 24, "int id, byte, int x, int y, int z, byte yaw, byte pitch, byte headYaw, short velocityX, short velocityY, short velocityZ").flow("CLIENTBOUND").needsReview("NOTE(helper SyncedData.deserialize() consumes stream data)");
		reg(PacketType.addPainting, 25, "int id, String motive, int x, int y, int z, int facing").flow("CLIENTBOUND");
		reg(PacketType.addExperienceOrb, 26, "int id, int x, int y, int z, short xp").flow("CLIENTBOUND");

		// C2S
		reg(PacketType.playerInput, 27, "float sidewaysSpeed, float forwardSpeed, byte jumping, byte sneaking").flow("SERVERBOUND");

		// S2C
		reg(PacketType.entityVelocity, 28, "int id, short velocityX, short velocityY, short velocityZ").flow("CLIENTBOUND");
		reg(PacketType.removeEntities, 29, "byte").flow("CLIENTBOUND").needsReview("NOTE(for(i < this.ids.length) -> [Integer ids[i]])");
		reg(PacketType.entityMove, 30, "int id").flow("CLIENTBOUND");
		reg(PacketType.entityMovePosition, 31, "int id, byte dx, byte dy, byte dz").flow("CLIENTBOUND");
		reg(PacketType.entityMoveAngles, 32, "int id, byte yaw, byte pitch").flow("CLIENTBOUND");
		reg(PacketType.entityMovePositionAndAngles, 33, "int id, byte dx, byte dy, byte dz, byte yaw, byte pitch").flow("CLIENTBOUND");
		reg(PacketType.entityTeleport, 34, "int id, int x, int y, int z, byte yaw, byte pitch").flow("CLIENTBOUND");
		reg(PacketType.entityHeadAngles, 35, "int id, byte headYaw").flow("CLIENTBOUND");
		reg(PacketType.entityEvent, 38, "int id, byte event").flow("CLIENTBOUND");
		reg(PacketType.attachEntity, 39, "int id, int attachedId, byte type").flow("CLIENTBOUND");
		reg(PacketType.entityData, 40, "int id").flow("CLIENTBOUND").needsReview("NOTE(helper SyncedData.deserialize() consumes stream data)");
		reg(PacketType.entityStatusEffect, 41, "int id, byte effect, byte amplifier, short duration").flow("CLIENTBOUND");
		reg(PacketType.entityRemoveStatusEffect, 42, "int id, byte effect").flow("CLIENTBOUND");
		reg(PacketType.playerXp, 43, "float levelProgress, short level, short xp").flow("CLIENTBOUND");
		reg(PacketType.entityAttributes, 44, "int id, int i").flow("CLIENTBOUND").needsReview("NOTE(for(j < i) -> [String string, Double d, Short k] NOTE(for(l < k) -> [Long, Long, Double, Byte]))");
		reg(PacketType.worldChunk, 51, "int chunkX, int chunkZ, byte full, short sectionsWithData, short sectionsWithBlockIdsUpper, int compressedSize, byte[]").flow("CLIENTBOUND");
		reg(PacketType.blocksUpdate, 52, "int chunkX, int chunkZ, short, int i").flow("CLIENTBOUND").needsReview("NOTE(if((i > 0)) -> [byte[]])");
		reg(PacketType.blockUpdate, 53, "int x, byte y, int z, short, byte metadata").flow("CLIENTBOUND");
		reg(PacketType.blockEvent, 54, "int x, short y, int z, byte type, byte data, short").flow("CLIENTBOUND");
		reg(PacketType.blockMiningProgress, 55, "int id, int x, int y, int z, byte progress").flow("CLIENTBOUND");
		reg(PacketType.worldChunks, 56, "short i, int size, byte light, byte[]").flow("CLIENTBOUND").needsReview("NOTE(for(k < i) -> [Integer chunkX[k], Integer chunkZ[k], Short sections[k], Short sectionsWithBlockIdsUpper[k]])");
		reg(PacketType.explosion, 60, "double x, double y, double z, float power, int i, float playerVelocityX, float playerVelocityY, float playerVelocityZ").flow("CLIENTBOUND").needsReview("NOTE(for(m < i) -> [Byte, Byte, Byte])");
		reg(PacketType.worldEvent, 61, "int event, int x, byte, int z, int data, byte global").flow("CLIENTBOUND");
		reg(PacketType.soundEvent, 62, "String name, int x, int y, int z, float volume, byte pitch, byte").flow("CLIENTBOUND");
		reg(PacketType.particle, 63, "String type, float x, float y, float z, float velocityX, float velocityY, float velocityZ, float velocityScale, int count").flow("CLIENTBOUND");
		reg(PacketType.gameEvent, 70, "byte event, float data").flow("CLIENTBOUND");
		reg(PacketType.addGlobalEntity, 71, "int id, byte type, int x, int y, int z").flow("CLIENTBOUND");
		reg(PacketType.openInventoryMenu, 100, "byte, byte, String displayName, byte, byte hasCustomName").flow("CLIENTBOUND").needsReview("NOTE(if((this.type == 11)) -> [Integer ownerId])");

		// BOTH
		reg(PacketType.closeInventoryMenu, 101, "byte id").flow("BOTH");

		// C2S
		reg(PacketType.inventoryMenuClickSlot, 102, "byte menuId, short slot, byte clickData, short interactionId, byte action").flow("SERVERBOUND").needsReview("NOTE(helper InventoryMenuClickSlotPacket.readItem() consumes stream data)");

		// S2C
		reg(PacketType.inventoryMenuSlotContent, 103, "byte menuId, short slot").flow("CLIENTBOUND").needsReview("NOTE(helper InventoryMenuSlotContentPacket.readItem() consumes stream data)");
		reg(PacketType.inventoryMenuContent, 104, "byte menuId, short i").flow("CLIENTBOUND").needsReview("NOTE(for(j < i) ->  NOTE(helper InventoryMenuContentPacket.readItem() consumes stream data))");
		reg(PacketType.inventoryMenuData, 105, "byte menuId, short dataId, short value").flow("CLIENTBOUND");

		// BOTH
		reg(PacketType.inventoryMenuConfirm, 106, "byte menuId, short interactionId, byte").flow("BOTH");
		reg(PacketType.creativeMenuSlot, 107, "short slot").flow("BOTH").needsReview("NOTE(helper CreativeMenuSlotPacket.readItem() consumes stream data)");

		// C2S
		reg(PacketType.menuClickButton, 108, "byte menuId, byte buttonId").flow("SERVERBOUND");

		// BOTH
		reg(PacketType.signUpdate, 130, "int x, short y, int z").flow("BOTH").needsReview("NOTE(for(i < 4) -> [String lines[i]])");

		// S2C
		reg(PacketType.mapData, 131, "short type, short id, short, byte[]").flow("CLIENTBOUND");
		reg(PacketType.blockEntityUpdate, 132, "int x, short y, int z, byte type").flow("CLIENTBOUND").needsReview("NOTE(helper BlockEntityUpdatePacket.readCompound() consumes stream data)");
		reg(PacketType.openSignEditor, 133, "byte action, int x, int y, int z").flow("CLIENTBOUND");
		reg(PacketType.stats, 200, "int i").flow("CLIENTBOUND").needsReview("NOTE(for(j < i) -> [String, Integer k])");
		reg(PacketType.playerInfo, 201, "String playerName, byte, short ping").flow("CLIENTBOUND");

		// BOTH
		reg(PacketType.playerAbilities, 202, "byte i, float, float").flow("BOTH");
		reg(PacketType.commandSuggestions, 203, "String command").flow("BOTH");

		// C2S
		reg(PacketType.clientSettings, 204, "String language, byte viewDistance, byte i, byte difficulty, byte showCape").flow("SERVERBOUND");
		reg(PacketType.clientStatus, 205, "byte status").flow("SERVERBOUND");

		// S2C
		reg(PacketType.scoreboardObjective, 206, "String name, String displayName, byte action").flow("CLIENTBOUND");
		reg(PacketType.scoreboardScore, 207, "String owner, byte updateMode").flow("CLIENTBOUND").needsReview("NOTE(if((this.updateMode != 1)) -> [String objective, Integer score])");
		reg(PacketType.scoreboardDisplay, 208, "byte slot, String objective").flow("CLIENTBOUND");
		reg(PacketType.team, 209, "String name, byte action").flow("CLIENTBOUND").needsReview("NOTE(if((this.action == 0 || this.action == 2)) -> [String displayName, String prefix, String suffix, Byte flags]); NOTE(if((this.action == 0 || this.action == 3 || this.action == 4)) -> [Short i] NOTE(for(j < i) -> [String]))");

		// BOTH
		reg(PacketType.customPayload, 250, "String channel, short size").flow("BOTH").needsReview("NOTE(if((this.size > 0 && this.size < Short.MAX_VALUE)) -> [byte[]])");
		reg(PacketType.key, 252, "").flow("BOTH").needsReview("NOTE(helper ClientReplyPacket.readData() consumes stream data)");

		// S2C
		reg(PacketType.hello, 253, "String key").flow("CLIENTBOUND").needsReview("NOTE(helper KeyPacket.readData() consumes stream data)");

		// C2S
		reg(PacketType.serverStatus, 254, "").flow("SERVERBOUND").needsReview("NOTE(try -> [Byte protocol] NOTE(try -> [Byte, String, Short, Byte protocol] NOTE(if((this.protocol >= 73)) -> [String address, Integer port])))");

		// BOTH
		reg(PacketType.disconnect, 255, "String reason").flow("BOTH");
	}
}
