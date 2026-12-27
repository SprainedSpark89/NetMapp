package io.github.SprainedSpark89.netmapp.version.java.modern;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.modern.ModernVersion;

/**
 * Minecraft Java 20w27a (protocol 738).
 * Diff table: extends {@code r1_16_1} and only registers what changed.
 * Generated from Feather decompiled sources by PacketGen. Do not edit by hand.
 * Packets ending in .needsReview(...) have an approximate field list: their read method
 * uses loops, conditionals, NBT/item payloads or helpers the extractor cannot linearise yet.
 */
public class r20w27a extends r1_16_1 {

	public r20w27a(Versions ver) {
		super(ver);
		this.aliases.clear(); // drop aliases inherited from the parent table
		this.version = "20w27a";
		this.protocolNumber = 738;

		// PLAY / CLIENTBOUND
		reg("PLAY", "CLIENTBOUND", PacketType.login, 37, "int playerId, byte hardcore, byte gameType, byte previousGameType, VarInt varInt, varInt * [String string], NBT registryHolder, String string2, String string3, long seed, VarInt maxPlayers, VarInt chunkRadius, byte reducedDebugInfo, byte showDeathScreen, byte isDebug, byte isFlat");
		reg("PLAY", "CLIENTBOUND", PacketType.recipe, 54, "VarInt state, VarInt").needsReview("NOTE(helper RecipeBookSettings.a() consumes stream data); NOTE(for(var3 < var2) -> [String]); NOTE(if((this.state == ClientboundRecipePacket.State.INIT)) -> [VarInt] NOTE(for(var5 < var2) -> [String]))");
		reg("PLAY", "CLIENTBOUND", PacketType.tags, 91, "").needsReview("NOTE(helper TagContainer.b() consumes stream data)");

		// PLAY / SERVERBOUND
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookChangeSettings, 30, "VarInt bookType, byte isOpen, byte isFiltering");
		reg("PLAY", "SERVERBOUND", PacketType.recipeBookSeenRecipe, 31, "String recipe");
		reg("PLAY", "SERVERBOUND", PacketType.renameItem, 32, "String name");
		reg("PLAY", "SERVERBOUND", PacketType.resourcePack, 33, "VarInt action");
		reg("PLAY", "SERVERBOUND", PacketType.seenAdvancements, 34, "VarInt action, if (action == 0) [String tab]");
		reg("PLAY", "SERVERBOUND", PacketType.selectTrade, 35, "VarInt item");
		reg("PLAY", "SERVERBOUND", PacketType.beacon, 36, "VarInt primary, VarInt secondary");
		reg("PLAY", "SERVERBOUND", PacketType.selectSlot, 37, "short slot");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlock, 38, "long pos, String command, VarInt mode, byte");
		reg("PLAY", "SERVERBOUND", PacketType.commandBlockMinecart, 39, "VarInt entity, String command, byte trackOutput");
		reg("PLAY", "SERVERBOUND", PacketType.creativeMenuSlot, 40, "short slotNum, ItemStack itemStack");
		reg("PLAY", "SERVERBOUND", PacketType.unknownC83417865, 41, "long pos, String name, String target, String pool, String finalState");
		reg("PLAY", "SERVERBOUND", PacketType.structureBlock, 42, "long pos, VarInt updateType, VarInt mode, String name, byte, byte, byte, byte, byte, byte, VarInt mirror, VarInt rotation, String data, float, VarLong seed, byte");
		reg("PLAY", "SERVERBOUND", PacketType.signUpdate, 43, "long pos, String lines0, String lines1, String lines2, String lines3");
		reg("PLAY", "SERVERBOUND", PacketType.armSwing, 44, "VarInt hand");
		reg("PLAY", "SERVERBOUND", PacketType.playerSpectate, 45, "long uuidMost, long uuidLeast");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseBlock, 46, "VarInt hand, long blockHit_pos, VarInt blockHit_direction, float blockHit_offsetX, float blockHit_offsetY, float blockHit_offsetZ, byte blockHit_inside");
		reg("PLAY", "SERVERBOUND", PacketType.playerUseItem, 47, "VarInt hand");

		// present in the parent, gone in this version
		unreg(PacketType.recipeBookUpdate, "PLAY", "SERVERBOUND");
	}
}
