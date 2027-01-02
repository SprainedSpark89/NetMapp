package io.github.SprainedSpark89.netmapp.version.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Canonical packet field names. Normalizes legacy argsDesc descriptions and generated 1.7+
 * defined-packet specs so the same semantic field uses the same lowerCamelCase name across
 * every version, giving protocol translation a stable name-based schema to lean on.
 * <p>Applied when packets are built/registered: {@link DefinedPacket} canonicalizes its spec
 * (flat and structured layouts, including expression references) and {@link Versions#register}
 * canonicalizes hand-written legacy argsDesc lists.
 */
public final class PacketFieldNames {
	private PacketFieldNames() {
	}

	private static final Set<String> TYPES = new HashSet<String>(java.util.Arrays.asList(
		"byte[]", "short[]", "int[]", "long[]", "byte", "short", "int", "long", "float",
		"double", "boolean", "char", "String", "NBT", "ItemStack", "VarInt", "VarLong", "LpVec3", "TODO"));

	private static final Map<String, String> GENERIC = new HashMap<String, String>();
	private static final Map<PacketType, Map<String, String>> ALIASES = new HashMap<PacketType, Map<String, String>>();
	private static final Map<PacketType, String[][]> RAW_FIXES = new HashMap<PacketType, String[][]>();

	static {
		GENERIC.put("x", "x");
		GENERIC.put("y", "y");
		GENERIC.put("z", "z");
		GENERIC.put("entityid", "id");
		GENERIC.put("netid", "id");
		GENERIC.put("id", "id");
		GENERIC.put("playerid", "id");
		GENERIC.put("xvel", "velocityX");
		GENERIC.put("yvel", "velocityY");
		GENERIC.put("zvel", "velocityZ");
		GENERIC.put("velx", "velocityX");
		GENERIC.put("vely", "velocityY");
		GENERIC.put("velz", "velocityZ");
		GENERIC.put("blockid", "blockId");
		GENERIC.put("metadata", "metadata");
		GENERIC.put("itemid", "itemId");
		GENERIC.put("itemamount", "count");
		GENERIC.put("itemcount", "count");
		GENERIC.put("itemdamage", "damage");
		GENERIC.put("itemnbt", "nbt");
		GENERIC.put("itemnbtlenght", "nbtLength");
		GENERIC.put("itemnbtlength", "nbtLength");
		GENERIC.put("nbtdata", "nbt");
		GENERIC.put("nbtdatalength", "nbtLength");
		GENERIC.put("nbtlength", "nbtLength");

		alias(PacketType.addEntity);
		alias(PacketType.addEntity, "varint", "type");
		alias(PacketType.addEntity, "vehicletype", "type");
		alias(PacketType.addEntity, "xvel", "velocityX");
		alias(PacketType.addEntity, "yvel", "velocityY");
		alias(PacketType.addEntity, "zvel", "velocityZ");
		alias(PacketType.addExperienceOrb);
		alias(PacketType.addExperienceOrb, "executionpointamount", "xp");
		alias(PacketType.addExperienceOrb, "netid", "id");
		alias(PacketType.addGlobalEntity);
		alias(PacketType.addGlobalEntity, "entitytype", "type");
		alias(PacketType.addMob);
		alias(PacketType.addMob, "byte", "type");
		alias(PacketType.addMob, "entitytype", "type");
		alias(PacketType.addMob, "xvel", "velocityX");
		alias(PacketType.addMob, "yvel", "velocityY");
		alias(PacketType.addMob, "zvel", "velocityZ");
		alias(PacketType.addPainting);
		alias(PacketType.addPainting, "byte", "facing");
		alias(PacketType.addPainting, "paintingname", "motive");
		alias(PacketType.addPlayer);
		alias(PacketType.addPlayer, "data", "data");
		alias(PacketType.addPlayer, "helditemid", "itemInHand");
		alias(PacketType.addPlayer, "i", "data");
		alias(PacketType.addPlayer, "n", "data");
		alias(PacketType.addPlayer, "name", "name");
		alias(PacketType.addPlayer, "rot", "yaw");
		alias(PacketType.addPlayer, "string#1", "uuid");
		alias(PacketType.addPlayer, "string#2", "name");
		alias(PacketType.addPlayer, "username", "name");
		alias(PacketType.addPlayer, "uuid", "uuid");
		alias(PacketType.addPlayer, "xrot", "pitch");
		alias(PacketType.addPlayer, "yrot", "yaw");
		alias(PacketType.attachEntity);
		alias(PacketType.attachEntity, "entityidrider", "id");
		alias(PacketType.attachEntity, "entityidvictim", "attachedId");
		alias(PacketType.attachEntity, "type", "type");
		alias(PacketType.blockEntityUpdate);
		alias(PacketType.blockEntityUpdate, "byte", "type");
		alias(PacketType.blockEntityUpdate, "getpos", "pos");
		alias(PacketType.blockEntityUpdate, "gettype", "type");
		alias(PacketType.blockEntityUpdate, "gettag", "nbt");
		alias(PacketType.blockEntityUpdate, "compressednbt", "nbt");
		alias(PacketType.blockEntityUpdate, "compressednbtlength", "nbtLength");
		alias(PacketType.blockEntityUpdate, "datatype", "type");
		alias(PacketType.blockEntityUpdate, "i", "x");
		alias(PacketType.blockEntityUpdate, "j", "y");
		alias(PacketType.blockEntityUpdate, "k", "z");
		alias(PacketType.blockEntityUpdate, "nbt", "nbt");
		alias(PacketType.blockEntityUpdate, "nbtlength", "nbtLength");
		alias(PacketType.blockEntityUpdate, "val1", "value1");
		alias(PacketType.blockEntityUpdate, "val2", "value2");
		alias(PacketType.blockEntityUpdate, "val3", "value3");
		alias(PacketType.blockEvent);
		alias(PacketType.blockEvent, "blockid", "blockId");
		alias(PacketType.blockEvent, "data", "data");
		alias(PacketType.blockEvent, "i", "x");
		alias(PacketType.blockEvent, "j", "y");
		alias(PacketType.blockEvent, "k", "z");
		alias(PacketType.blockEvent, "short", "blockId");
		alias(PacketType.blockEvent, "short#1", "blockId");
		alias(PacketType.blockEvent, "type", "type");
		alias(PacketType.blockEvent, "varint", "blockId");
		alias(PacketType.blockMiningProgress);
		alias(PacketType.blockMiningProgress, "i", "x");
		alias(PacketType.blockMiningProgress, "id", "id");
		alias(PacketType.blockMiningProgress, "j", "y");
		alias(PacketType.blockMiningProgress, "k", "z");
		alias(PacketType.blockMiningProgress, "progress", "progress");
		alias(PacketType.blockUpdate);
		alias(PacketType.blockUpdate, "blockid", "blockId");
		alias(PacketType.blockUpdate, "getpos", "pos");
		alias(PacketType.blockUpdate, "getblockstate", "blockState");
		alias(PacketType.blockUpdate, "i", "x");
		alias(PacketType.blockUpdate, "j", "y");
		alias(PacketType.blockUpdate, "k", "z");
		alias(PacketType.blockUpdate, "metadata", "metadata");
		alias(PacketType.blockUpdate, "short", "blockState");
		alias(PacketType.blockUpdate, "varint", "blockState");
		alias(PacketType.blocksUpdate);
		alias(PacketType.blocksUpdate, "changeamount", "blockChangeCount");
		alias(PacketType.blocksUpdate, "coordarray", "positions");
		alias(PacketType.blocksUpdate, "coordarraysize", "blockChangeCount");
		alias(PacketType.blocksUpdate, "i", "chunkX");
		alias(PacketType.blocksUpdate, "i2", "chunkZ");
		alias(PacketType.blocksUpdate, "metadataarray", "metadata");
		alias(PacketType.blocksUpdate, "s", "packedPosition");
		alias(PacketType.blocksUpdate, "short", "blockChangeCount");
		alias(PacketType.blocksUpdate, "typearray", "blockIds");
		alias(PacketType.blocksUpdate, "updatescount", "blockChangeCount");
		alias(PacketType.blocksUpdate, "varint", "chunkX");
		alias(PacketType.blocksUpdate, "varint2", "chunkZ");
		alias(PacketType.blocksUpdate, "x", "chunkX");
		alias(PacketType.blocksUpdate, "z", "chunkZ");
		alias(PacketType.bossEvent);
		alias(PacketType.bossEvent, "b", "flags");
		alias(PacketType.bossEvent, "b2", "flags");
		alias(PacketType.bossEvent, "color2", "color");
		alias(PacketType.bossEvent, "name2", "name");
		alias(PacketType.bossEvent, "overlay2", "overlay");
		alias(PacketType.bossEvent, "progress2", "progress");
		alias(PacketType.chatMessage);
		alias(PacketType.chatMessage, "byte", "type");
		alias(PacketType.chatMessage, "chatmessage", "message");
		alias(PacketType.chatMessage, "playerid", "sender");
		alias(PacketType.chatMessage, "string", "message");
		alias(PacketType.clientSettings);
		alias(PacketType.clientSettings, "byte#1", "chatVisibility");
		alias(PacketType.clientSettings, "byte#2", "modelParts");
		alias(PacketType.clientSettings, "chatoptions", "chatVisibility");
		alias(PacketType.clientSettings, "difficulty", "difficulty");
		alias(PacketType.clientSettings, "i", "chatVisibility");
		alias(PacketType.clientSettings, "lang", "language");
		alias(PacketType.clientSettings, "renderdistance", "viewDistance");
		alias(PacketType.clientSettings, "showcape", "showCape");
		alias(PacketType.clientStatus);
		alias(PacketType.clientStatus, "byte", "status");
		alias(PacketType.clientStatus, "clientplaystate", "status");
		alias(PacketType.closeInventoryMenu);
		alias(PacketType.closeInventoryMenu, "id", "menuId");
		alias(PacketType.closeInventoryMenu, "invid", "menuId");
		alias(PacketType.commandBlock);
		alias(PacketType.commandBlock, "i", "trackOutput");
		alias(PacketType.commandBlock, "input", "command");
		alias(PacketType.commandBlockMinecart);
		alias(PacketType.commandBlockMinecart, "input", "command");
		alias(PacketType.commandSuggestions);
		alias(PacketType.commandSuggestions, "bl", "hasPosition");
		alias(PacketType.commandSuggestions, "c95231345", "tooltip");
		alias(PacketType.commandSuggestions, "i", "start");
		alias(PacketType.commandSuggestions, "j", "length");
		alias(PacketType.commandSuggestions, "requireleadingslash", "requireLeadingSlash");
		alias(PacketType.commandSuggestions, "string", "suggestion");
		alias(PacketType.commandSuggestions, "text", "tooltip");
		alias(PacketType.commandSuggestions, "varint", "suggestionsCount");
		alias(PacketType.commands);
		alias(PacketType.commands, "varint", "nodeCount");
		alias(PacketType.creativeMenuSlot);
		alias(PacketType.creativeMenuSlot, "damage", "damage");
		alias(PacketType.creativeMenuSlot, "itemid", "itemId");
		alias(PacketType.creativeMenuSlot, "nbtdata", "nbt");
		alias(PacketType.creativeMenuSlot, "nbtdatalength", "nbtLength");
		alias(PacketType.creativeMenuSlot, "size", "count");
		alias(PacketType.creativeMenuSlot, "slot", "slot");
		alias(PacketType.customPayload);
		alias(PacketType.customPayload, "bytes", "data");
		alias(PacketType.customPayload, "data", "data");
		alias(PacketType.customPayload, "datalength", "dataLength");
		alias(PacketType.customPayload, "length", "dataLength");
		alias(PacketType.customPayload, "n", "dataLength");
		alias(PacketType.customPayload, "short", "dataLength");
		alias(PacketType.customPayload, "size", "dataLength");
		alias(PacketType.customPayload, "text", "channel");
		alias(PacketType.customPayload, "identifier", "channel");
		alias(PacketType.difficulty);
		alias(PacketType.difficulty, "byte", "difficulty");
		alias(PacketType.difficulty, "byte#1", "difficulty");
		alias(PacketType.disconnect);
		alias(PacketType.disconnect, "kickmessage", "reason");
		alias(PacketType.disconnect, "reason", "reason");
		alias(PacketType.disconnect, "string", "reason");
		alias(PacketType.entityAnimation);
		alias(PacketType.entityAnimation, "animation", "action");
		alias(PacketType.entityAttributes);
		alias(PacketType.entityAttributes, "b", "operation");
		alias(PacketType.entityAttributes, "count", "count");
		alias(PacketType.entityAttributes, "count2", "modifierCount");
		alias(PacketType.entityAttributes, "d", "value");
		alias(PacketType.entityAttributes, "d2", "modifierAmount");
		alias(PacketType.entityAttributes, "dataentries", "count");
		alias(PacketType.entityAttributes, "datakeys", "attributeNames");
		alias(PacketType.entityAttributes, "datavalues", "attributeValues");
		alias(PacketType.entityAttributes, "i", "count");
		alias(PacketType.entityAttributes, "idleastsigbits", "modifierUuidLeast");
		alias(PacketType.entityAttributes, "idmostsigbits", "modifierUuidMost");
		alias(PacketType.entityAttributes, "l", "uuidMost");
		alias(PacketType.entityAttributes, "l2", "uuidLeast");
		alias(PacketType.entityAttributes, "modifier", "modifierAmounts");
		alias(PacketType.entityAttributes, "modifiers", "modifierCounts");
		alias(PacketType.entityAttributes, "operation", "modifierOperations");
		alias(PacketType.entityAttributes, "short", "modifierCount");
		alias(PacketType.entityAttributes, "string", "attributeName");
		alias(PacketType.entityAttributes, "uuidleast", "uuidLeast");
		alias(PacketType.entityAttributes, "uuidmost", "uuidMost");
		alias(PacketType.entityData);
		alias(PacketType.entityData, "data", "data");
		alias(PacketType.entityEquipment);
		alias(PacketType.entityEquipment, "damage", "damage");
		alias(PacketType.entityEquipment, "itemamount", "count");
		alias(PacketType.entityEquipment, "itemdamage", "damage");
		alias(PacketType.entityEquipment, "itemid", "itemId");
		alias(PacketType.entityEquipment, "nbt", "nbt");
		alias(PacketType.entityEquipment, "slot", "slot");
		alias(PacketType.entityEvent);
		alias(PacketType.entityEvent, "triggerid", "event");
		alias(PacketType.entityHeadAngles);
		alias(PacketType.entityHeadAngles, "entityid", "id");
		alias(PacketType.entityHeadAngles, "headyaw", "headYaw");
		alias(PacketType.entityHeadAngles, "yheadrot", "headYaw");
		alias(PacketType.entityMoveAngles);
		alias(PacketType.entityMoveAngles, "x", "yaw");
		alias(PacketType.entityMoveAngles, "xrot", "pitch");
		alias(PacketType.entityMoveAngles, "y", "pitch");
		alias(PacketType.entityMoveAngles, "yrot", "yaw");
		alias(PacketType.entityMoveAngles, "z", "onGround");
		alias(PacketType.entityMovePosition);
		alias(PacketType.entityMovePosition, "x", "dx");
		alias(PacketType.entityMovePosition, "y", "dy");
		alias(PacketType.entityMovePosition, "z", "dz");
		alias(PacketType.entityMovePositionAndAngles);
		alias(PacketType.entityMovePositionAndAngles, "x", "dx");
		alias(PacketType.entityMovePositionAndAngles, "xrot", "pitch");
		alias(PacketType.entityMovePositionAndAngles, "y", "dy");
		alias(PacketType.entityMovePositionAndAngles, "yrot", "yaw");
		alias(PacketType.entityMovePositionAndAngles, "z", "dz");
		alias(PacketType.entityPickup);
		alias(PacketType.entityPickup, "entityidcollected", "id");
		alias(PacketType.entityPickup, "entityidcollector", "collectorId");
		alias(PacketType.entityRemoveStatusEffect);
		alias(PacketType.entityRemoveStatusEffect, "byte", "effect");
		alias(PacketType.entityRemoveStatusEffect, "effectid", "effect");
		alias(PacketType.entityRemoveStatusEffect, "id", "id");
		alias(PacketType.entityStatusEffect);
		alias(PacketType.entityStatusEffect, "effectid", "effect");
		alias(PacketType.entityStatusEffect, "effectlength", "duration");
		alias(PacketType.entityStatusEffect, "effectstrength", "amplifier");
		alias(PacketType.entityStatusEffect, "id", "id");
		alias(PacketType.entityTeleport);
		alias(PacketType.entityTeleport, "xrot", "pitch");
		alias(PacketType.entityTeleport, "yrot", "yaw");
		alias(PacketType.explosion);
		alias(PacketType.explosion, "blocksdamaged", "count");
		alias(PacketType.explosion, "centerx", "x");
		alias(PacketType.explosion, "centery", "y");
		alias(PacketType.explosion, "centerz", "z");
		alias(PacketType.explosion, "damagedxs", "offsetXs");
		alias(PacketType.explosion, "damagedys", "offsetYs");
		alias(PacketType.explosion, "damagedzs", "offsetZs");
		alias(PacketType.explosion, "i", "count");
		alias(PacketType.explosion, "n", "offsetX");
		alias(PacketType.explosion, "n5", "offsetX");
		alias(PacketType.explosion, "n6", "offsetY");
		alias(PacketType.explosion, "n7", "offsetZ");
		alias(PacketType.explosion, "o", "offsetY");
		alias(PacketType.explosion, "p", "offsetZ");
		alias(PacketType.explosion, "playervelx", "playerVelocityX");
		alias(PacketType.explosion, "playervely", "playerVelocityY");
		alias(PacketType.explosion, "playervelz", "playerVelocityZ");
		alias(PacketType.explosion, "power", "power");
		alias(PacketType.gameEvent);
		alias(PacketType.gameEvent, "data", "data");
		alias(PacketType.gameEvent, "id", "event");
		alias(PacketType.handshake);
		alias(PacketType.handshake, "address", "address");
		alias(PacketType.handshake, "hostname", "address");
		alias(PacketType.handshake, "port", "port");
		alias(PacketType.handshake, "protocol", "version");
		alias(PacketType.handshake, "protocolversion", "version");
		alias(PacketType.handshake, "username", "username");
		alias(PacketType.handshake, "varint", "nextState");
		alias(PacketType.handshake, "version", "version");
		alias(PacketType.hello);
		alias(PacketType.hello, "bs", "publicKey");
		alias(PacketType.hello, "challenge", "nonce");
		alias(PacketType.hello, "bs2", "nonce");
		alias(PacketType.hello, "bslength", "publicKeyLength");
		alias(PacketType.hello, "bslength2", "nonceLength");
		alias(PacketType.hello, "byarray", "publicKey");
		alias(PacketType.hello, "byarray2", "nonce");
		alias(PacketType.hello, "byte#1", "publicKey");
		alias(PacketType.hello, "byte#2", "nonce");
		alias(PacketType.hello, "encodedpublickey", "publicKey");
		alias(PacketType.hello, "key", "serverId");
		alias(PacketType.hello, "nonce", "nonce");
		alias(PacketType.hello, "s", "publicKeyLength");
		alias(PacketType.hello, "s2", "nonceLength");
		alias(PacketType.hello, "serverkey", "publicKey");
		alias(PacketType.hello, "string", "serverId");
		alias(PacketType.inventoryMenuClickSlot);
		alias(PacketType.inventoryMenuClickSlot, "boolean", "action");
		alias(PacketType.inventoryMenuClickSlot, "byte", "action");
		alias(PacketType.inventoryMenuClickSlot, "clicktype", "clickData");
		alias(PacketType.inventoryMenuClickSlot, "interactionid", "interactionId");
		alias(PacketType.inventoryMenuClickSlot, "invid", "menuId");
		alias(PacketType.inventoryMenuClickSlot, "shiftclick", "action");
		alias(PacketType.inventoryMenuClickSlot, "short", "action");
		alias(PacketType.inventoryMenuConfirm);
		alias(PacketType.inventoryMenuConfirm, "actionid", "interactionId");
		alias(PacketType.inventoryMenuConfirm, "byte", "accepted");
		alias(PacketType.inventoryMenuConfirm, "interactionid", "interactionId");
		alias(PacketType.inventoryMenuConfirm, "invid", "menuId");
		alias(PacketType.inventoryMenuConfirm, "short", "interactionId");
		alias(PacketType.inventoryMenuConfirm, "undo", "accepted");
		alias(PacketType.inventoryMenuContent);
		alias(PacketType.inventoryMenuContent, "byte", "nbts");
		alias(PacketType.inventoryMenuContent, "i", "count");
		alias(PacketType.inventoryMenuContent, "invid", "menuId");
		alias(PacketType.inventoryMenuContent, "invlength", "count");
		alias(PacketType.inventoryMenuContent, "itemamount", "amounts");
		alias(PacketType.inventoryMenuContent, "itemdamage", "damages");
		alias(PacketType.inventoryMenuContent, "itemid", "itemIds");
		alias(PacketType.inventoryMenuContent, "itemnbt", "nbts");
		alias(PacketType.inventoryMenuContent, "itemnbtlenght", "nbtLengths");
		alias(PacketType.inventoryMenuContent, "short", "count");
		alias(PacketType.inventoryMenuContent, "short#1", "count");
		alias(PacketType.inventoryMenuContent, "containerid", "menuId");
		alias(PacketType.inventoryMenuContent, "s", "count");
		alias(PacketType.inventoryMenuContent, "itemstack", "item");
		alias(PacketType.inventoryMenuData);
		alias(PacketType.inventoryMenuData, "dataid", "dataId");
		alias(PacketType.inventoryMenuData, "invid", "menuId");
		alias(PacketType.inventoryMenuData, "value", "value");
		alias(PacketType.inventoryMenuSlotContent);
		alias(PacketType.inventoryMenuSlotContent, "invid", "menuId");
		alias(PacketType.inventoryMenuSlotContent, "itemamount", "count");
		alias(PacketType.inventoryMenuSlotContent, "itemdamage", "damage");
		alias(PacketType.inventoryMenuSlotContent, "itemid", "itemId");
		alias(PacketType.inventoryMenuSlotContent, "nbtdata", "nbt");
		alias(PacketType.inventoryMenuSlotContent, "nbtdatalength", "nbtLength");
		alias(PacketType.inventoryMenuSlotContent, "short", "slot");
		alias(PacketType.inventoryMenuSlotContent, "containerid", "menuId");
		alias(PacketType.inventoryMenuSlotContent, "itemstack", "item");
		alias(PacketType.itemCooldown);
		alias(PacketType.itemCooldown, "varint", "itemId");
		alias(PacketType.itemCooldown, "varint#1", "itemId");
		alias(PacketType.itemDrop);
		alias(PacketType.itemDrop, "itemamount", "count");
		alias(PacketType.itemDrop, "itemcount", "count");
		alias(PacketType.itemDrop, "rot", "rotation");
		alias(PacketType.itemInvAdd);
		alias(PacketType.itemInvAdd, "itemamount", "count");
		alias(PacketType.keepAlive);
		alias(PacketType.keepAlive, "timeinmills", "timeMillis");
		alias(PacketType.keepAlive, "timemillis", "id");
		alias(PacketType.key);
		alias(PacketType.key, "bs", "sharedSecret");
		alias(PacketType.key, "bs2", "verifyToken");
		alias(PacketType.key, "bslength", "sharedSecretLength");
		alias(PacketType.key, "bslength2", "verifyTokenLength");
		alias(PacketType.key, "byarray", "sharedSecret");
		alias(PacketType.key, "byarray2", "verifyToken");
		alias(PacketType.key, "nonce", "verifyToken");
		alias(PacketType.key, "publickeyandencodedsecretkey", "sharedSecret");
		alias(PacketType.key, "reply", "sharedSecret");
		alias(PacketType.key, "s", "sharedSecretLength");
		alias(PacketType.key, "s2", "verifyTokenLength");
		alias(PacketType.login);
		alias(PacketType.login, "blockid", "blockId");
		alias(PacketType.login, "byte", "difficulty");
		alias(PacketType.login, "chunkradius", "viewDistance");
		alias(PacketType.login, "f18641261", "viewDistance");
		alias(PacketType.login, "maxplayers", "maxPlayerCount");
		alias(PacketType.login, "gamemode", "gameMode");
		alias(PacketType.login, "gamemodehardcore", "gameMode");
		alias(PacketType.login, "gameversion", "id");
		alias(PacketType.login, "generator", "levelType");
		alias(PacketType.login, "i", "gameMode");
		alias(PacketType.login, "int", "dimension");
		alias(PacketType.login, "likelymppass", "mppass");
		alias(PacketType.login, "maxplayercount", "maxPlayerCount");
		alias(PacketType.login, "n", "gameMode");
		alias(PacketType.login, "password", "password");
		alias(PacketType.login, "protocol", "protocolOrPlayerId");
		alias(PacketType.login, "protocolnumber", "protocol");
		alias(PacketType.login, "seed", "seed");
		alias(PacketType.login, "string", "levelType");
		alias(PacketType.login, "unused", "unused");
		alias(PacketType.login, "username", "username");
		alias(PacketType.login, "worldgenerator", "levelType");
		alias(PacketType.login, "worldheight", "worldHeight");
		alias(PacketType.loginCustomPayload);
		alias(PacketType.loginCustomPayload, "bytes", "data");
		alias(PacketType.loginCustomPayload, "flag", "hasData");
		alias(PacketType.loginCustomPayload, "id", "transactionId");
		alias(PacketType.loginFail);
		alias(PacketType.loginFail, "string", "reason");
		alias(PacketType.loginSuccess);
		alias(PacketType.loginSuccess, "string", "uuid");
		alias(PacketType.loginSuccess, "string2", "username");
		alias(PacketType.mapData);
		alias(PacketType.mapData, "b", "x");
		alias(PacketType.mapData, "b2", "z");
		alias(PacketType.mapData, "b3", "rotation");
		alias(PacketType.mapData, "byte", "colors");
		alias(PacketType.mapData, "bytes", "colors");
		alias(PacketType.mapData, "c07660422", "type");
		alias(PacketType.mapData, "data", "colors");
		alias(PacketType.mapData, "dataid", "id");
		alias(PacketType.mapData, "datasize", "scale");
		alias(PacketType.mapData, "datatype", "type");
		alias(PacketType.mapData, "f77956460", "locked");
		alias(PacketType.mapData, "flag", "hasLabel");
		alias(PacketType.mapData, "j", "type");
		alias(PacketType.mapData, "s", "type");
		alias(PacketType.mapData, "short", "dataLength");
		alias(PacketType.mapData, "string", "label");
		alias(PacketType.nbtQuery);
		alias(PacketType.nbtQuery, "id", "transactionId");
		alias(PacketType.openInventoryMenu);
		alias(PacketType.openInventoryMenu, "byte#1", "menuId");
		alias(PacketType.openInventoryMenu, "byte#2", "type");
		alias(PacketType.openInventoryMenu, "byte#3", "size");
		alias(PacketType.openInventoryMenu, "customname", "hasCustomName");
		alias(PacketType.openInventoryMenu, "displayedname", "displayName");
		alias(PacketType.openInventoryMenu, "menuid", "menuId");
		alias(PacketType.openInventoryMenu, "menutype", "type");
		alias(PacketType.openInventoryMenu, "ownerid", "ownerId");
		alias(PacketType.openSignEditor);
		alias(PacketType.openSignEditor, "i", "x");
		alias(PacketType.openSignEditor, "j", "y");
		alias(PacketType.openSignEditor, "k", "z");
		alias(PacketType.openSignEditor, "operation", "action");
		alias(PacketType.particle);
		alias(PacketType.particle, "amount", "count");
		alias(PacketType.particle, "int", "type");
		alias(PacketType.particle, "particletype", "type");
		alias(PacketType.particle, "velscale", "velocityScale");
		alias(PacketType.particle, "velx", "velocityX");
		alias(PacketType.particle, "vely", "velocityY");
		alias(PacketType.particle, "velz", "velocityZ");
		alias(PacketType.placeRecipe);
		alias(PacketType.placeRecipe, "b", "inputData1");
		alias(PacketType.placeRecipe, "b2", "outputData1");
		alias(PacketType.placeRecipe, "c", "inputData2");
		alias(PacketType.placeRecipe, "c2", "outputData2");
		alias(PacketType.placeRecipe, "c88708284", "input");
		alias(PacketType.placeRecipe, "c887082842", "output");
		alias(PacketType.placeRecipe, "count", "inputCount");
		alias(PacketType.placeRecipe, "count2", "outputCount");
		alias(PacketType.placeRecipe, "f16263281", "recipeId");
		alias(PacketType.placeRecipe, "f56117078", "makeAll");
		alias(PacketType.placeRecipe, "inventoryid", "menuId");
		alias(PacketType.placeRecipe, "itemstack", "input");
		alias(PacketType.placeRecipe, "itemstack2", "output");
		alias(PacketType.placeRecipe, "s", "itemId");
		alias(PacketType.placeRecipe, "s2", "itemId");
		alias(PacketType.placeRecipe, "string", "input");
		alias(PacketType.placeRecipe, "varint", "recipe");
		alias(PacketType.playerAbilities);
		alias(PacketType.playerAbilities, "b", "flags");
		alias(PacketType.playerAbilities, "by", "flags");
		alias(PacketType.playerAbilities, "canfly", "canFly");
		alias(PacketType.playerAbilities, "canswitchtocreative", "creativeMode");
		alias(PacketType.playerAbilities, "currentlyflying", "flying");
		alias(PacketType.playerAbilities, "float#1", "flyingSpeed");
		alias(PacketType.playerAbilities, "float#2", "walkingSpeed");
		alias(PacketType.playerAbilities, "flyingspeed", "flyingSpeed");
		alias(PacketType.playerAbilities, "i", "flags");
		alias(PacketType.playerAbilities, "invincible", "invincible");
		alias(PacketType.playerAbilities, "invinciblecurrentlyflyingcanflycanswitchtocreative", "flags");
		alias(PacketType.playerAbilities, "walkingspeed", "walkingSpeed");
		alias(PacketType.playerCombat);
		alias(PacketType.playerCombat, "killerid2", "killerId");
		alias(PacketType.playerCombat, "playerid", "playerId");
		alias(PacketType.playerHandAction);
		alias(PacketType.playerHandAction, "byte#1", "action");
		alias(PacketType.playerHandAction, "byte#2", "face");
		alias(PacketType.playerHandAction, "i", "x");
		alias(PacketType.playerHandAction, "j", "y");
		alias(PacketType.playerHandAction, "k", "z");
		alias(PacketType.playerHandAction, "status", "action");
		alias(PacketType.playerHealth);
		alias(PacketType.playerHealth, "health", "health");
		alias(PacketType.playerHealth, "food", "hunger");
		alias(PacketType.playerHealth, "hunger", "hunger");
		alias(PacketType.playerHealth, "saturation", "saturation");
		alias(PacketType.playerInfo);
		alias(PacketType.playerInfo, "addremove", "action");
		alias(PacketType.playerInfo, "b", "hasDisplayName");
		alias(PacketType.playerInfo, "b2", "hasDisplayName");
		alias(PacketType.playerInfo, "byte", "online");
		alias(PacketType.playerInfo, "c36868821", "gameMode");
		alias(PacketType.playerInfo, "c368688212", "gameMode");
		alias(PacketType.playerInfo, "c95231345", "displayName");
		alias(PacketType.playerInfo, "c952313452", "displayName");
		alias(PacketType.playerInfo, "count2", "propertyCount");
		alias(PacketType.playerInfo, "flag", "hasSignature");
		alias(PacketType.playerInfo, "flag2", "hasDisplayName");
		alias(PacketType.playerInfo, "flag3", "hasDisplayName");
		alias(PacketType.playerInfo, "gamemode2", "gameMode");
		alias(PacketType.playerInfo, "k", "ping");
		alias(PacketType.playerInfo, "k2", "ping");
		alias(PacketType.playerInfo, "l", "propertyCount");
		alias(PacketType.playerInfo, "n2", "ping");
		alias(PacketType.playerInfo, "n22", "ping");
		alias(PacketType.playerInfo, "object9", "displayName");
		alias(PacketType.playerInfo, "string", "name");
		alias(PacketType.playerInfo, "string2", "propertyName");
		alias(PacketType.playerInfo, "string22", "propertyValue");
		alias(PacketType.playerInfo, "string3", "signature");
		alias(PacketType.playerInfo, "text", "displayName");
		alias(PacketType.playerInfo, "text2", "displayName");
		alias(PacketType.playerInfo, "username", "playerName");
		alias(PacketType.playerInfo, "uuidleast", "uuidLeast");
		alias(PacketType.playerInfo, "uuidleast2", "uuidLeast");
		alias(PacketType.playerInfo, "uuidleast3", "uuidLeast");
		alias(PacketType.playerInfo, "uuidleast4", "uuidLeast");
		alias(PacketType.playerInfo, "uuidleast5", "uuidLeast");
		alias(PacketType.playerInfo, "uuidmost", "uuidMost");
		alias(PacketType.playerInfo, "uuidmost2", "uuidMost");
		alias(PacketType.playerInfo, "uuidmost3", "uuidMost");
		alias(PacketType.playerInfo, "uuidmost4", "uuidMost");
		alias(PacketType.playerInfo, "uuidmost5", "uuidMost");
		alias(PacketType.playerInfo, "worldsettingsgamemode", "gameMode");
		alias(PacketType.playerInfo, "worldsettingsgamemode2", "gameMode");
		alias(PacketType.playerInput);
		alias(PacketType.playerInput, "b", "jumping");
		alias(PacketType.playerInput, "by", "jumping");
		alias(PacketType.playerInput, "forwardspeed", "forwardSpeed");
		alias(PacketType.playerInput, "i", "jumping");
		alias(PacketType.playerInput, "jumping", "jumping");
		alias(PacketType.playerInput, "sidewaysspeed", "sidewaysSpeed");
		alias(PacketType.playerInput, "sneaking", "sneaking");
		alias(PacketType.playerInteractEntity);
		alias(PacketType.playerInteractEntity, "byte", "action");
		alias(PacketType.playerInteractEntity, "entityid", "targetId");
		alias(PacketType.playerInteractEntity, "f", "targetX");
		alias(PacketType.playerInteractEntity, "f2", "targetY");
		alias(PacketType.playerInteractEntity, "f3", "targetZ");
		alias(PacketType.playerInteractEntity, "mouseclickid", "action");
		alias(PacketType.playerInteractEntity, "playerid", "playerId");
		alias(PacketType.playerMove);
		alias(PacketType.playerMove, "byte", "onGround");
		alias(PacketType.playerMove, "id", "teleportId");
		alias(PacketType.playerMove, "onground", "onGround");
		alias(PacketType.playerMoveAngles);
		alias(PacketType.playerMoveAngles, "byte", "onGround");
		alias(PacketType.playerMoveAngles, "onground", "onGround");
		alias(PacketType.playerMovePosition);
		alias(PacketType.playerMovePosition, "byte", "onGround");
		alias(PacketType.playerMovePosition, "onground", "onGround");
		alias(PacketType.playerMovePosition, "yminbb", "minY");
		alias(PacketType.playerMovePositionAndAngles);
		alias(PacketType.playerMovePositionAndAngles, "byte", "onGround");
		alias(PacketType.playerMovePositionAndAngles, "mode", "onGround");
		alias(PacketType.playerMovePositionAndAngles, "onground", "onGround");
		alias(PacketType.playerMovePositionAndAngles, "ybbmin", "minY");
		alias(PacketType.playerMovementAction);
		alias(PacketType.playerMovementAction, "action", "action");
		alias(PacketType.playerMovementAction, "byte", "action");
		alias(PacketType.playerMovementAction, "data", "data");
		alias(PacketType.playerMovementAction, "entityid", "id");
		alias(PacketType.playerRespawn);
		alias(PacketType.playerRespawn, "byte#1", "difficulty");
		alias(PacketType.playerRespawn, "byte#2", "gameMode");
		alias(PacketType.playerRespawn, "difficulty", "difficulty");
		alias(PacketType.playerRespawn, "gamemode", "gameMode");
		alias(PacketType.playerRespawn, "generator", "worldType");
		alias(PacketType.playerRespawn, "int", "dimension");
		alias(PacketType.playerRespawn, "seed", "seed");
		alias(PacketType.playerRespawn, "string", "worldType");
		alias(PacketType.playerRespawn, "worldheight", "worldHeight");
		alias(PacketType.playerSleep);
		alias(PacketType.playerSleep, "action", "action");
		alias(PacketType.playerSleep, "entityid", "id");
		alias(PacketType.playerSleep, "i", "x");
		alias(PacketType.playerSleep, "j", "y");
		alias(PacketType.playerSleep, "k", "z");
		alias(PacketType.playerSleep, "x", "x");
		alias(PacketType.playerSleep, "y", "y");
		alias(PacketType.playerSleep, "z", "z");
		alias(PacketType.playerUse);
		alias(PacketType.playerUse, "blockid", "blockId");
		alias(PacketType.playerUse, "byte#1", "cursorX");
		alias(PacketType.playerUse, "byte#2", "cursorY");
		alias(PacketType.playerUse, "byte#3", "cursorZ");
		alias(PacketType.playerUse, "faceplacedon", "face");
		alias(PacketType.playerUse, "facex", "cursorX");
		alias(PacketType.playerUse, "facey", "cursorY");
		alias(PacketType.playerUse, "facez", "cursorZ");
		alias(PacketType.playerUse, "i", "x");
		alias(PacketType.playerUse, "itemamount", "count");
		alias(PacketType.playerUse, "itemdamage", "damage");
		alias(PacketType.playerUse, "itemid", "itemId");
		alias(PacketType.playerUse, "j", "y");
		alias(PacketType.playerUse, "k", "z");
		alias(PacketType.playerUse, "nbt", "nbt");
		alias(PacketType.playerUse, "placeorbreak", "action");
		alias(PacketType.playerUseBlock);
		alias(PacketType.playerUseBlock, "byte#1", "cursorX");
		alias(PacketType.playerUseBlock, "byte#2", "cursorY");
		alias(PacketType.playerUseBlock, "byte#3", "cursorZ");
		alias(PacketType.playerUseBlock, "direction", "face");
		alias(PacketType.playerUseBlock, "f65176246direction", "face");
		alias(PacketType.playerUseBlock, "f65176246inside", "inside");
		alias(PacketType.playerUseBlock, "f65176246offsetx", "cursorX");
		alias(PacketType.playerUseBlock, "f65176246offsety", "cursorY");
		alias(PacketType.playerUseBlock, "f65176246offsetz", "cursorZ");
		alias(PacketType.playerUseBlock, "f65176246pos", "pos");
		alias(PacketType.playerUseBlock, "facex", "cursorX");
		alias(PacketType.playerUseBlock, "facey", "cursorY");
		alias(PacketType.playerUseBlock, "facez", "cursorZ");
		alias(PacketType.playerXp);
		alias(PacketType.playerXp, "executionpoints", "xp");
		alias(PacketType.playerXp, "levelofviolence", "level");
		alias(PacketType.playerXp, "nextlevelofviolence", "levelProgress");
		alias(PacketType.preChunk);
		alias(PacketType.preChunk, "loadchunk", "load");
		alias(PacketType.preChunk, "x", "chunkX");
		alias(PacketType.preChunk, "z", "chunkZ");
		alias(PacketType.recipe);
		alias(PacketType.recipe, "bl", "flag1");
		alias(PacketType.recipe, "bl2", "flag2");
		alias(PacketType.recipe, "c22168528", "recipe");
		alias(PacketType.recipe, "count", "count");
		alias(PacketType.recipe, "count2", "count2");
		alias(PacketType.recipe, "f33798246", "state");
		alias(PacketType.recipe, "f71827875", "state");
		alias(PacketType.recipe, "i2", "recipe");
		alias(PacketType.recipe, "i4", "recipe2");
		alias(PacketType.recipe, "state", "state");
		alias(PacketType.recipe, "string", "recipe");
		alias(PacketType.recipe, "string2", "recipe2");
		alias(PacketType.recipe, "varint", "recipe");
		alias(PacketType.recipe, "varint2", "recipe2");
		alias(PacketType.recipeBookUpdate);
		alias(PacketType.recipeBookUpdate, "f24929466", "purpose");
		alias(PacketType.recipeBookUpdate, "f50136713", "blastFurnaceFilteringCraftable");
		alias(PacketType.recipeBookUpdate, "f58606786", "smokerFilteringCraftable");
		alias(PacketType.recipeBookUpdate, "f63920509", "smokerGuiOpen");
		alias(PacketType.recipeBookUpdate, "f82630921", "blastFurnaceGuiOpen");
		alias(PacketType.recipeBookUpdate, "f96755148", "purpose");
		alias(PacketType.recipeBookUpdate, "purpose", "purpose");
		alias(PacketType.recipeBookUpdate, "recipe", "recipe");
		alias(PacketType.recipes);
		alias(PacketType.recipes, "i", "count");
		alias(PacketType.removeEntities);
		alias(PacketType.removeEntities, "byte", "count");
		alias(PacketType.removeEntities, "entityid", "id");
		alias(PacketType.removeEntities, "entityidlistlength", "count");
		alias(PacketType.removeEntities, "entityids", "ids");
		alias(PacketType.removeEntities, "i", "id");
		alias(PacketType.removeEntities, "idscount", "count");
		alias(PacketType.removeEntities, "playerid", "id");
		alias(PacketType.scoreboardDisplay);
		alias(PacketType.scoreboardDisplay, "objective", "objective");
		alias(PacketType.scoreboardDisplay, "slot", "slot");
		alias(PacketType.scoreboardObjective);
		alias(PacketType.scoreboardObjective, "action", "action");
		alias(PacketType.scoreboardObjective, "displayname", "displayName");
		alias(PacketType.scoreboardObjective, "name", "name");
		alias(PacketType.scoreboardScore);
		alias(PacketType.scoreboardScore, "objective", "objective");
		alias(PacketType.scoreboardScore, "owner", "owner");
		alias(PacketType.scoreboardScore, "score", "score");
		alias(PacketType.scoreboardScore, "string", "objective");
		alias(PacketType.scoreboardScore, "updatemode", "updateMode");
		alias(PacketType.selectSlot);
		alias(PacketType.selectSlot, "currentslot", "slot");
		alias(PacketType.selectSlot, "entityid", "id");
		alias(PacketType.selectSlot, "itemid", "itemId");
		alias(PacketType.serverStatus);
		alias(PacketType.serverStatus, "1", "magic");
		alias(PacketType.serverStatus, "ip", "address");
		alias(PacketType.serverStatus, "packetmodplugindatatransferid", "channel");
		alias(PacketType.serverStatus, "packetsize", "packetSize");
		alias(PacketType.serverStatus, "ping", "magic");
		alias(PacketType.serverStatus, "pingheader", "pingHeader");
		alias(PacketType.serverStatus, "port", "port");
		alias(PacketType.serverStatus, "protocol", "protocol");
		alias(PacketType.serverStatus, "string", "response");
		alias(PacketType.signUpdate);
		alias(PacketType.signUpdate, "i", "x");
		alias(PacketType.signUpdate, "j", "y");
		alias(PacketType.signUpdate, "k", "z");
		alias(PacketType.signUpdate, "line1", "lines0");
		alias(PacketType.signUpdate, "line2", "lines1");
		alias(PacketType.signUpdate, "line3", "lines2");
		alias(PacketType.signUpdate, "line4", "lines3");
		alias(PacketType.signUpdate, "string0", "lines0");
		alias(PacketType.signUpdate, "string1", "lines1");
		alias(PacketType.signUpdate, "string2", "lines2");
		alias(PacketType.signUpdate, "string3", "lines3");
		alias(PacketType.signUpdate, "x", "x");
		alias(PacketType.signUpdate, "y", "y");
		alias(PacketType.signUpdate, "z", "z");
		alias(PacketType.soundEvent);
		alias(PacketType.soundEvent, "byte", "category");
		alias(PacketType.soundEvent, "categoryid", "category");
		alias(PacketType.soundEvent, "i", "soundId");
		alias(PacketType.soundEvent, "pitch", "pitch");
		alias(PacketType.soundEvent, "soundid", "name");
		alias(PacketType.soundEvent, "string", "name");
		alias(PacketType.soundEvent, "varint", "soundId");
		alias(PacketType.soundEvent, "volume", "volume");
		alias(PacketType.soundEvent, "x", "x");
		alias(PacketType.soundEvent, "y", "y");
		alias(PacketType.soundEvent, "z", "z");
		alias(PacketType.spawnPoint);
		alias(PacketType.spawnPoint, "i", "x");
		alias(PacketType.spawnPoint, "j", "y");
		alias(PacketType.spawnPoint, "k", "z");
		alias(PacketType.spawnPoint, "x", "x");
		alias(PacketType.spawnPoint, "y", "y");
		alias(PacketType.spawnPoint, "z", "z");
		alias(PacketType.stats);
		alias(PacketType.stats, "c62649600", "stat");
		alias(PacketType.stats, "i", "count");
		alias(PacketType.stats, "i2", "value");
		alias(PacketType.stats, "id", "stat");
		alias(PacketType.stats, "j", "value2");
		alias(PacketType.stats, "k", "value");
		alias(PacketType.stats, "n2", "value");
		alias(PacketType.stats, "statlistlength", "count");
		alias(PacketType.stats, "stats", "stats");
		alias(PacketType.stats, "value", "value");
		alias(PacketType.stats, "values", "values");
		alias(PacketType.stats, "varint", "stat");
		alias(PacketType.stopSound);
		alias(PacketType.stopSound, "i", "flags");
		alias(PacketType.structureBlock);
		alias(PacketType.structureBlock, "byte#1", "offsetX");
		alias(PacketType.structureBlock, "byte#2", "offsetY");
		alias(PacketType.structureBlock, "byte#3", "offsetZ");
		alias(PacketType.structureBlock, "byte#4", "sizeX");
		alias(PacketType.structureBlock, "byte#5", "sizeY");
		alias(PacketType.structureBlock, "byte#6", "sizeZ");
		alias(PacketType.structureBlock, "data", "metadata");
		alias(PacketType.structureBlock, "float", "integrity");
		alias(PacketType.structureBlock, "i", "flags");
		alias(PacketType.team);
		alias(PacketType.team, "friendlyfire", "flags");
		alias(PacketType.team, "memberamount", "count");
		alias(PacketType.team, "membernames", "members");
		alias(PacketType.team, "operation", "action");
		alias(PacketType.team, "string", "member");
		alias(PacketType.team, "teamdisplayname", "displayName");
		alias(PacketType.team, "teamname", "name");
		alias(PacketType.team, "teamprefix", "prefix");
		alias(PacketType.team, "teamsettings", "flags");
		alias(PacketType.team, "teamsuffix", "suffix");
		alias(PacketType.unknownC03940885);
		alias(PacketType.unknownC03940885, "f04994066", "value1");
		alias(PacketType.unknownC06708326);
		alias(PacketType.unknownC06708326, "f60785129", "value1");
		alias(PacketType.unknownC08834914);
		alias(PacketType.unknownC08834914, "f15802942", "value2");
		alias(PacketType.unknownC08834914, "f19631066", "value6");
		alias(PacketType.unknownC08834914, "f27327841", "value5");
		alias(PacketType.unknownC08834914, "f35274636", "value4");
		alias(PacketType.unknownC08834914, "f96034083", "value1");
		alias(PacketType.unknownC08834914, "f96146383", "value3");
		alias(PacketType.unknownC08834914, "skymask", "skyYMask");
		alias(PacketType.unknownC08834914, "blockmask", "blockYMask");
		alias(PacketType.unknownC08834914, "emptyskymask", "emptySkyYMask");
		alias(PacketType.unknownC08834914, "emptyblockmask", "emptyBlockYMask");
		alias(PacketType.unknownC20420733);
		alias(PacketType.unknownC20420733, "f32598306", "value2");
		alias(PacketType.unknownC20420733, "f56063566", "value1");
		alias(PacketType.unknownC24077952);
		alias(PacketType.unknownC24077952, "f10859103", "value2");
		alias(PacketType.unknownC24077952, "f20294831", "value1");
		alias(PacketType.unknownC24077952, "f60493121", "value4");
		alias(PacketType.unknownC24077952, "f83408739", "value5");
		alias(PacketType.unknownC24077952, "f89271531", "value3");
		alias(PacketType.unknownC36919255);
		alias(PacketType.unknownC36919255, "f06635149", "value3");
		alias(PacketType.unknownC36919255, "f49717554", "value1");
		alias(PacketType.unknownC36919255, "f81934182", "value4");
		alias(PacketType.unknownC36919255, "varint", "value2");
		alias(PacketType.unknownC42092314);
		alias(PacketType.unknownC42092314, "byte", "value1");
		alias(PacketType.unknownC58202347);
		alias(PacketType.unknownC58202347, "f52642823", "value5");
		alias(PacketType.unknownC58202347, "f65340315", "value2");
		alias(PacketType.unknownC58202347, "f68796671", "value4");
		alias(PacketType.unknownC58202347, "f69835840", "value3");
		alias(PacketType.unknownC58202347, "varint", "value1");
		alias(PacketType.unknownC58315662);
		alias(PacketType.unknownC58315662, "f61349964", "value1");
		alias(PacketType.unknownC64420968);
		alias(PacketType.unknownC64420968, "f35567027", "value3");
		alias(PacketType.unknownC64420968, "f71567314", "value1");
		alias(PacketType.unknownC64420968, "f78582239", "value2");
		alias(PacketType.unknownC83417865);
		alias(PacketType.unknownC83417865, "f08726941", "value1");
		alias(PacketType.unknownC83417865, "f31461528", "value4");
		alias(PacketType.unknownC83417865, "f36705452", "value3");
		alias(PacketType.unknownC83417865, "f93343992", "value2");
		alias(PacketType.unknownC95129113);
		alias(PacketType.unknownC95129113, "f61198948", "value1");
		alias(PacketType.updateAdvancements);
		alias(PacketType.updateAdvancements, "i#1", "added");
		alias(PacketType.updateAdvancements, "i#2", "removed");
		alias(PacketType.updateAdvancements, "i#3", "progress");
		alias(PacketType.userType);
		alias(PacketType.userType, "usertype", "userType");
		alias(PacketType.worldBorder);
		alias(PacketType.worldBorder, "centerx2", "centerX");
		alias(PacketType.worldBorder, "centerz2", "centerZ");
		alias(PacketType.worldBorder, "lerpsize2", "lerpSize");
		alias(PacketType.worldBorder, "lerptime2", "lerpTime");
		alias(PacketType.worldBorder, "sizelerptarget2", "sizeLerpTarget");
		alias(PacketType.worldBorder, "sizelerptarget3", "sizeLerpTarget");
		alias(PacketType.worldBorder, "warningblocks2", "warningBlocks");
		alias(PacketType.worldBorder, "warningtime2", "warningTime");
		alias(PacketType.worldChunk);
		alias(PacketType.worldChunk, "blockarraysizelenthenumberofbytestowrite", "dataLength");
		alias(PacketType.worldChunk, "availablesections", "sections");
		alias(PacketType.worldChunk, "byte", "data");
		alias(PacketType.worldChunk, "bytes", "data");
		alias(PacketType.worldChunk, "chunkdata", "data");
		alias(PacketType.worldChunk, "compresseddata", "data");
		alias(PacketType.worldChunk, "compressedsize", "compressedSize");
		alias(PacketType.worldChunk, "count", "blockEntityCount");
		alias(PacketType.worldChunk, "f40641193", "heightmaps");
		alias(PacketType.worldChunk, "fullchunk", "full");
		alias(PacketType.worldChunk, "gzippedblockarraytheworld", "data");
		alias(PacketType.worldChunk, "highids", "sectionsWithBlockIdsUpper");
		alias(PacketType.worldChunk, "i", "dataLength");
		alias(PacketType.worldChunk, "lowids", "sectionsWithData");
		alias(PacketType.worldChunk, "nbt", "blockEntity");
		alias(PacketType.worldChunk, "progressbar", "progress");
		alias(PacketType.worldChunk, "short", "dataLength");
		alias(PacketType.worldChunk, "unusedint", "unused");
		alias(PacketType.worldChunk, "x", "chunkX");
		alias(PacketType.worldChunk, "xsize", "sizeX");
		alias(PacketType.worldChunk, "y", "chunkY");
		alias(PacketType.worldChunk, "ysize", "sizeY");
		alias(PacketType.worldChunk, "z", "chunkZ");
		alias(PacketType.worldChunk, "zsize", "sizeZ");
		alias(PacketType.worldChunks);
		alias(PacketType.worldChunks, "byte", "data");
		alias(PacketType.worldChunks, "bytes", "data");
		alias(PacketType.worldChunks, "chunksxlength", "count");
		alias(PacketType.worldChunks, "compresseddata", "data");
		alias(PacketType.worldChunks, "groundup", "light");
		alias(PacketType.worldChunks, "higherids", "sectionsWithBlockIdsUpper");
		alias(PacketType.worldChunks, "i", "chunkX");
		alias(PacketType.worldChunks, "i2", "chunkZ");
		alias(PacketType.worldChunks, "i3", "chunkZ");
		alias(PacketType.worldChunks, "lowerids", "sectionsWithData");
		alias(PacketType.worldChunks, "n2", "count");
		alias(PacketType.worldChunks, "s", "sectionsWithData");
		alias(PacketType.worldChunks, "s2", "sectionsWithBlockIdsUpper");
		alias(PacketType.worldChunks, "short", "count");
		alias(PacketType.worldChunks, "size", "size");
		alias(PacketType.worldChunks, "xchunks", "chunkXs");
		alias(PacketType.worldChunks, "zchunks", "chunkZs");
		alias(PacketType.worldDataEnd);
		alias(PacketType.worldDataEnd, "leveldepth", "depth");
		alias(PacketType.worldDataEnd, "levelheight", "height");
		alias(PacketType.worldDataEnd, "levelwidth", "width");
		alias(PacketType.worldEvent);
		alias(PacketType.worldEvent, "byte", "y");
		alias(PacketType.worldEvent, "data", "data");
		alias(PacketType.worldEvent, "eventid", "event");
		alias(PacketType.worldEvent, "global", "global");
		alias(PacketType.worldEvent, "i", "x");
		alias(PacketType.worldEvent, "k", "z");
		alias(PacketType.worldEvent, "y", "y");
		alias(PacketType.worldTime);
		alias(PacketType.worldTime, "visualtime", "timeOfDay");

		RAW_FIXES.put(PacketType.blocksUpdate, new String[][] { { "short s, VarInt varInt", "short packedPosition, VarInt blockState" }, { "int chunkX, int chunkZ, short, int i", "int chunkX, int chunkZ, short blockChangeCount, int updatesLength" } });
		RAW_FIXES.put(PacketType.playerRespawn, new String[][] { { "int dimension, byte difficulty, byte, short worldHeight, String string", "int dimension, byte difficulty, byte gameMode, short worldHeight, String string" } });
		RAW_FIXES.put(PacketType.playerHandAction, new String[][] {
			{ "byte action, long pos, byte byte", "byte action, long pos, byte face" },
			{ "VarInt action, long pos, byte byte", "VarInt action, long pos, byte face" },
			{ "byte action, int i, byte j, int k, byte byte", "byte action, int i, byte j, int k, byte face" },
			{ "byte action, int x, byte y, int z, byte byte", "byte action, int x, byte y, int z, byte face" },
			{ "VarInt action, long pos, byte", "VarInt action, long pos, byte face" },
			{ "byte action, long pos, byte", "byte action, long pos, byte face" },
			{ "byte, long pos, byte", "byte action, long pos, byte face" },
			{ "byte action, int i, byte j, int k, byte", "byte action, int i, byte j, int k, byte face" },
			{ "byte action, int x, byte y, int z, byte", "byte action, int x, byte y, int z, byte face" }
		});
		RAW_FIXES.put(PacketType.worldChunks, new String[][] {
			{ "short i, int size, byte light, byte[]", "short count, int size, byte light, byte[] bytes" },
			{ "count * [int i2, int i3, short s, short s2]", "count * [int chunkX, int chunkZ, short s, short s2]" },
			{ "byte light, TODO chunkX, TODO chunkZ, TODO sections, VarInt i, Bytes Bytes", "byte light, TODO chunkX, TODO chunkZ, TODO sections, VarInt dataLength, Bytes Bytes" },
			{ "byte light, TODO chunkX, TODO chunkZ, TODO sections, VarInt i, Bytes", "byte light, TODO chunkX, TODO chunkZ, TODO sections, VarInt dataLength, Bytes data" },
			{ "byte light, VarInt i", "byte light, VarInt dataLength" },
			{ "byte light, VarInt n2", "byte light, VarInt dataLength" }
		});
	}

	private static void alias(PacketType type) {
		if (!ALIASES.containsKey(type)) ALIASES.put(type, new HashMap<String, String>());
	}

	private static void alias(PacketType type, String oldKey, String canonical) {
		alias(type);
		ALIASES.get(type).put(oldKey, canonical);
	}

	/** Normalized lookup key: text before '|' (drops ReadOrder notes), lower-case alphanumerics only. */
	static String normKey(String raw) {
		if (raw == null) return "";
		int bar = raw.indexOf('|');
		if (bar >= 0) raw = raw.substring(0, bar);
		StringBuilder sb = new StringBuilder();
		String lower = raw.toLowerCase(Locale.ROOT);
		for (int i = 0; i < lower.length(); i++) {
			char c = lower.charAt(i);
			if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')) sb.append(c);
		}
		return sb.toString();
	}

	private static String canonicalFor(PacketType type, String old, int occurrence) {
		Map<String, String> tmap = ALIASES.get(type);
		String k = normKey(old);
		if (tmap != null) {
			String v = tmap.get(k + "#" + occurrence);
			if (v != null) return v;
			v = tmap.get(k);
			if (v != null) return v;
		}
		return GENERIC.get(k);
	}

	/** Fallback lowerCamelCase conversion for legacy descriptions not covered by an alias. */
	static String toCamel(String raw) {
		if (raw == null) return "";
		int bar = raw.indexOf('|');
		if (bar >= 0) raw = raw.substring(0, bar);
		raw = raw.trim();
		if (raw.isEmpty()) return "";
		if (raw.matches("f_\\d+")) return raw;
		String[] parts = raw.split("[^A-Za-z0-9]+");
		List<String> words = new ArrayList<String>();
		for (String p : parts) if (!p.isEmpty()) words.add(p);
		if (words.isEmpty()) return raw;
		String first = words.get(0);
		StringBuilder out = new StringBuilder();
		if (first.equalsIgnoreCase("ID") || first.equalsIgnoreCase("NBT")
				|| first.equalsIgnoreCase("UUID") || first.equalsIgnoreCase("XP")) {
			out.append(first.toLowerCase(Locale.ROOT));
		} else {
			out.append(Character.toLowerCase(first.charAt(0))).append(first.substring(1));
		}
		for (int i = 1; i < words.size(); i++) {
			String p = words.get(i);
			boolean allUpper = true;
			for (int j = 0; j < p.length(); j++) if (Character.isLowerCase(p.charAt(j))) { allUpper = false; break; }
			if (allUpper && p.length() > 1) {
				out.append(p.charAt(0)).append(p.substring(1).toLowerCase(Locale.ROOT));
			} else {
				out.append(Character.toUpperCase(p.charAt(0))).append(p.substring(1));
			}
		}
		return out.toString();
	}

	/** Canonicalizes a legacy/flat argsDesc list in place. */
	public static void canonicalizeArgs(PacketType type, List<String> argsDesc) {
		canonicalizeArgs(type, null, argsDesc);
	}

	/** Canonicalizes a legacy/flat argsDesc list in place; args (if given) allows type-dependent aliases. */
	public static void canonicalizeArgs(PacketType type, List<Class<?>> args, List<String> argsDesc) {
		if (argsDesc == null) return;
		Map<String, Integer> occ = new HashMap<String, Integer>();
		for (int i = 0; i < argsDesc.size(); i++) {
			String old = argsDesc.get(i);
			if (old == null) continue;
			String k = normKey(old);
			int n = occ.containsKey(k) ? occ.get(k) + 1 : 1;
			occ.put(k, n);
			Class<?> argType = args != null && i < args.size() ? args.get(i) : null;
			String canon = canonicalForTyped(type, old, n, argType);
			if (canon == null || canon.isEmpty()) canon = toCamel(old);
			argsDesc.set(i, canon);
		}
	}

	/** Type-aware alias resolution (only needed where one old description means different fields by wire type). */
	private static String canonicalForTyped(PacketType type, String old, int occurrence, Class<?> argType) {
		String k = normKey(old);
		if (type == PacketType.blocksUpdate) {
			if ("coordarraysize".equals(k)) {
				return argType == Integer.TYPE ? "updatesLength" : "blockChangeCount";
			}
			if ("coordarray".equals(k)) {
				return argType == byte[].class ? "updates" : "positions";
			}
		}
		return canonicalFor(type, old, occurrence);
	}

	private static final class Tok {
		final char kind; // i = identifier/keyword/number-ish word, n = number, p = punctuation, s = string, w = combined type with []
		String text;
		Tok(char kind, String text) { this.kind = kind; this.text = text; }
	}

	private static boolean isTypeKeyword(String s) {
		if ("Bytes".equals(s)) return false;
		return TYPES.contains(s);
	}

	private static boolean isWordChar(String s) {
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (!(Character.isLetterOrDigit(c) || c == '_' || c == '$' || c == '[' || c == ']')) return false;
		}
		return !s.isEmpty();
	}

	/**
	 * Canonicalizes a packet spec string (flat or structured): field declarations and every
	 * identifier reference in repeat counts / conditions / switch subjects are renamed together.
	 */
	public static String canonicalizeSpec(PacketType type, String spec) {
		if (spec == null) return "";
		String[][] fixes = RAW_FIXES.get(type);
		if (fixes != null) {
			for (String[] fix : fixes) spec = spec.replace(fix[0], fix[1]);
		}
		List<Tok> toks = new ArrayList<Tok>();
		int i = 0, n = spec.length();
		while (i < n) {
			char c = spec.charAt(i);
			if (Character.isWhitespace(c)) { i++; continue; }
			if (c == '"') {
				int j = i + 1;
				while (j < n) {
					if (spec.charAt(j) == '\\') { j += 2; continue; }
					if (spec.charAt(j) == '"') { j++; break; }
					j++;
				}
				toks.add(new Tok('s', spec.substring(i, j)));
				i = j;
				continue;
			}
			if (Character.isLetter(c) || c == '_') {
				int j = i + 1;
				while (j < n && (Character.isLetterOrDigit(spec.charAt(j)) || spec.charAt(j) == '_' || spec.charAt(j) == '$')) j++;
				String word = spec.substring(i, j);
				int end = j;
				if ((word.equals("byte") || word.equals("short") || word.equals("int") || word.equals("long") || word.equals("char"))
						&& spec.startsWith("[]", j)) {
					word = word + "[]";
					end = j + 2;
				}
				toks.add(new Tok('i', word));
				i = end;
				continue;
			}
			if (Character.isDigit(c)) {
				int j = i + 1;
				while (j < n && Character.isDigit(spec.charAt(j))) j++;
				toks.add(new Tok('n', spec.substring(i, j)));
				i = j;
				continue;
			}
			toks.add(new Tok('p', String.valueOf(c)));
			i++;
		}

		List<int[]> decls = new ArrayList<int[]>();
		int t = 0;
		while (t < toks.size()) {
			Tok tok = toks.get(t);
			if (tok.kind == 'i' && isTypeKeyword(tok.text)) {
				if (t + 1 < toks.size() && toks.get(t + 1).kind == 'i') {
					decls.add(new int[] { t, t + 1 });
					t += 2;
					continue;
				}
				// bare unnamed field type, e.g. "byte" or "VarInt"
				decls.add(new int[] { t, -1 });
				t++;
				continue;
			}
			if (tok.kind == 'i' && "Bytes".equals(tok.text)) {
				if (t + 1 < toks.size() && "(".equals(toks.get(t + 1).text)) {
					int depth = 0, k = t + 1;
					while (k < toks.size()) {
						String tx = toks.get(k).text;
						if ("(".equals(tx)) depth++;
						else if (")".equals(tx)) {
							depth--;
							if (depth == 0) break;
						}
						k++;
					}
					if (k + 1 < toks.size() && toks.get(k + 1).kind == 'i') {
						decls.add(new int[] { t, k + 1 });
						t = k + 2;
					} else {
						// unnamed Bytes(expr) field
						decls.add(new int[] { t, -1 });
						t = k + 1;
					}
					continue;
				} else if (t + 1 < toks.size() && toks.get(t + 1).kind == 'i') {
					decls.add(new int[] { t, t + 1 });
					t += 2;
					continue;
				} else {
					// bare unnamed Bytes field (rest of buffer)
					decls.add(new int[] { t, -1 });
					t++;
					continue;
				}
			}
			t++;
		}

		Set<Integer> typeIdx = new HashSet<Integer>();
		Set<Integer> fieldIdx = new HashSet<Integer>();
		for (int[] d : decls) {
			typeIdx.add(d[0]);
			fieldIdx.add(d[1]);
		}
		Map<String, Integer> occ = new HashMap<String, Integer>();
		Map<String, String> rename = new HashMap<String, String>();
		Set<String> ambiguous = new HashSet<String>();
		Map<Integer, String> canonicalAt = new HashMap<Integer, String>();
		Map<Integer, String> unnamedAt = new HashMap<Integer, String>();
		for (int[] d : decls) {
			int ti = d[0];
			int fi = d[1];
			String old = fi >= 0 ? toks.get(fi).text : toks.get(ti).text;
			String k = normKey(old);
			int count = occ.containsKey(k) ? occ.get(k) + 1 : 1;
			occ.put(k, count);
			String canon = canonicalFor(type, old, count);
			if (canon == null || canon.isEmpty()) {
				canon = (old.indexOf(' ') >= 0 || Character.isUpperCase(old.charAt(0))) ? toCamel(old) : old;
			}
			if (fi < 0) {
				unnamedAt.put(ti, canon);
				continue;
			}
			canonicalAt.put(fi, canon);
			toks.get(fi).text = canon;
			String prev = rename.get(k);
			if (prev == null) rename.put(k, canon);
			else if (!prev.equals(canon)) ambiguous.add(k);
		}

		StringBuilder res = new StringBuilder();
		for (int idx = 0; idx < toks.size(); idx++) {
			Tok tok = toks.get(idx);
			String part;
			if (fieldIdx.contains(idx)) {
				part = canonicalAt.get(idx);
			} else if (tok.kind == 'i') {
				if (typeIdx.contains(idx)) part = tok.text;
				else {
					String k = normKey(tok.text);
					if (rename.containsKey(k) && !ambiguous.contains(k)) part = rename.get(k);
					else part = tok.text;
				}
			} else {
				part = tok.text;
			}
			if (part == null || part.isEmpty()) continue;
			if (res.length() > 0 && isWordChar(part)) {
				char last = res.charAt(res.length() - 1);
				if (Character.isLetterOrDigit(last) || last == '_' || last == ')' || last == ']') res.append(' ');
			}
			res.append(part);
			if (unnamedAt.containsKey(idx)) res.append(' ').append(unnamedAt.get(idx));
		}
		return res.toString();
	}
}
