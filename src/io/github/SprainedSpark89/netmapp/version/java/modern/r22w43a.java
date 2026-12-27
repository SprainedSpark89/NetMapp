package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 22w43a (protocol 1073741929).
 * Diff table: extends {@code r22w42a} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r22w43a extends r22w42a {

	public r22w43a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "22w43a";
		this.protocolNumber = 1073741929;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.entityData, 79, "VarInt").needsReview("NOTE(while((($$2 = $$0.readUnsignedByte()) != 255)) ->  NOTE(helper DataValue.a() consumes stream data))");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.chatSessionUpdate, 32, "").needsReview("NOTE(helper Data.a() consumes stream data)");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 33, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 34, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 35, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 36, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 37, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 38, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 39, "byte flag, if (flag) != 0 [VarInt varInt], byte flag2, if (flag2) != 0 [VarInt varInt2]");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 40, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 41, "long pos, String command, VarInt mode, byte $$1");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 42, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 43, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 44, "long pos, String name, String target, String pool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 45, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte $$3");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 46, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 47, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 48, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 49, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside, VarInt sequence");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 50, "VarInt hand, VarInt sequence");

		// LOGIN / CLIENTBOUND
		reg("LOGIN", "CLIENTBOUND", PacketType.hello, 1, "String serverId, byte[] publicKey, byte[] challenge");

		// LOGIN / SERVERBOUND
		reg("LOGIN", "SERVERBOUND", PacketType.hello, 0, "String string, byte flag, if (flag) != 0 [long uuidMost, long uuidLeast]");
		reg("LOGIN", "SERVERBOUND", PacketType.key, 1, "byte[] keybytes, byte[] encryptedChallenge");
	}
}
