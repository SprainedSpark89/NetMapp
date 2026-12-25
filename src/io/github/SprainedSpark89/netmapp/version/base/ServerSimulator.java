package io.github.SprainedSpark89.netmapp.version.base;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.zip.Deflater;
import java.util.zip.GZIPOutputStream;

import io.github.SprainedSpark89.netmapp.NetMapp;

@Deprecated
public class ServerSimulator implements PacketHandler { // basic server simulator which wont really be used at all except for testing
	@Deprecated
	public Thread keepAliveThread;
	@Deprecated
	public static long lastPacketTimeInNano;
	private final ProtocolFeatures features;

	public ServerSimulator() {
		this(ProtocolFeatures.defaults());
	}

	public ServerSimulator(ProtocolFeatures features) {
		this.features = features == null ? ProtocolFeatures.defaults() : features;
	}
	@Override
	@Deprecated
	public void parsePackets(ParsedPacket pPacket, SocketChannel client, Versions ver, int offset) throws IOException {
		if (ver == null || ver.networkType == null) return;
		if ("classic".equals(ver.networkType)) {
			handleClassic(pPacket, client, ver);
		} else if ("alpha".equals(ver.networkType)) {
			handleAlpha(pPacket, client, ver);
		} else if (ver.networkType.startsWith("beta")) {
			handleBeta(pPacket, client, ver);
		}
	}
	
	/**
	 * @param pPacket
	 * @param client
	 * @param ver
	 * @throws IOException
	 */
	@Override
	@Deprecated
	public void handleBeta(ParsedPacket pPacket, SocketChannel client, Versions ver) throws IOException {
		if (pPacket.packet.packetType == PacketType.login) {
			// 1. Login Response
			int packetSize = 1 + 4 + 2 + 0 + 2 + 0 + Long.BYTES + Byte.BYTES;
			
			

			ByteBuffer buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
			buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.login).packetID); // Login packet ID
																							// (Packet0Login)
			buf.putInt(0); // Protocol version
			buf.putShort((short) 0); // Username length
			// (no username bytes)
			buf.putShort((short) 0); // Password length
			// (no password bytes)
			
			
				buf.putLong(0L);
				buf.put((byte) 0);
			
			
			writeFully(client, buf);

			// Chunk, -176 to 176, both axis
			
			byte[] chunk = makeChunk(ver);
			Deflater deflater = new Deflater();
			deflater.setInput(chunk);
			deflater.finish();
			byte[] compressed = new byte[chunk.length * 2];
			int compressedLen = deflater.deflate(compressed);
			deflater.end();
			
			byte[] chunkA = new byte[(16*128*16) * 5 / 2];
			Deflater deflaterA = new Deflater();
			deflaterA.setInput(chunkA);
			deflaterA.finish();
			byte[] compressedA = new byte[chunkA.length * 2];
			int compressedLenA = deflaterA.deflate(compressedA);
			deflaterA.end();

			packetSize = 1 + 4 + 2 + 4 + 1 + 1 + 1 + 4 + compressedLen;
			int packetSizeA = 1 + 4 + 2 + 4 + 1 + 1 + 1 + 4 + compressedLenA;
			for (int x = -80; x <= 80; x += 16) {
				for (int z = -80; z <= 80; z += 16) {
					if(Math.abs(x) != 80 && Math.abs(z) != 80) {
						writeAlphaChunk(client, ver, packetSize, compressed, compressedLen, x, (short) 0, z);
					} else {
						writeAlphaChunk(client, ver, packetSizeA, compressedA, compressedLenA, x, (short) 0, z);
					}
				}
			}

			// 2. Player Position / Rotation
			packetSize = 1 + 8 + 8 + 8 + 4 + 4;
			
			packetSize++;

			buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
			
				buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.playerMove).packetID); // Entity flying
																									// packet ID
				buf.put((byte) 0);
				writeFully(client, buf);

			
				this.createKeepAliveThread(client, ver, 30);
			
		} else if (pPacket.packet.packetType == PacketType.playerMovePositionAndAngles) {

		} else if (pPacket.packet.packetType == PacketType.playerUse) {
			int blockID;
			
				blockID = (short) pPacket.values.get(4);
			
			if (heldID < 256 && heldID >= 0 && blockID < 256 && blockID >= 0) {
				int x = (int) pPacket.values.get(0);
				byte y = (byte) pPacket.values.get(1);
				int z = (int) pPacket.values.get(2);
				byte face = (byte) pPacket.values.get(3);

				if (face == 0) {
					y--;
				} else if (face == 1) {
					y++;
				} else if (face == 2) {
					z--;
				} else if (face == 3) {
					z++;
				} else if (face == 4) {
					x--;
				} else if (face == 5) {
					x++;
				}

				int packetSize = Byte.BYTES + Integer.BYTES + Byte.BYTES + Integer.BYTES + Byte.BYTES + Byte.BYTES;

				
				packetSize -= Byte.BYTES;
				packetSize += Short.BYTES;
				

				ByteBuffer buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
				buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.blockUpdate).packetID); // id
				buf.putInt(x);
				buf.put(y);
				buf.putInt(z);
				buf.put((byte) blockID);
				buf.put((byte) 0);
				writeFully(client, buf);
			} else {
				byte menu = 1;
				
				if(blockID == 290) {
					menu = 2;
				}
				
				int packetSize = Byte.BYTES +
						Byte.BYTES +
						Byte.BYTES +
						Short.BYTES +
						"Crafting Menu".getBytes().length +
						Byte.BYTES;
				ByteBuffer buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
				buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.openInventoryMenu).packetID); // id
				buf.put((byte)Math.abs((byte)"Crafting Menu".hashCode()));
				buf.put(menu);
				buf.putShort((short)"Crafting Menu".getBytes().length);
				buf.put("Crafting Menu".getBytes());
				buf.put((byte) 46);
				writeFully(client, buf);
			}
		} else if (pPacket.packet.packetType == PacketType.playerHandAction) {
			byte status = (byte) pPacket.values.get(0);
			if (status == 3) {
				int x = (int) pPacket.values.get(1);
				byte y = (byte) pPacket.values.get(2);
				int z = (int) pPacket.values.get(3);

				int packetSize = Byte.BYTES + Integer.BYTES + Byte.BYTES + Integer.BYTES + Byte.BYTES + Byte.BYTES;
				ByteBuffer buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
				buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.blockUpdate).packetID); // id
				buf.putInt(x);
				buf.put(y);
				buf.putInt(z);
				buf.put((byte) 0);
				buf.put((byte) 0);
				writeFully(client, buf);
				
				
				
					packetSize = Byte.BYTES + Integer.BYTES + Short.BYTES + Byte.BYTES + Integer.BYTES
							+ Integer.BYTES + Integer.BYTES + Byte.BYTES + Byte.BYTES + Byte.BYTES;
					boolean itemDropDamage = hasField(ver, PacketType.itemDrop, 3, Short.TYPE);
					if (itemDropDamage) {
						packetSize += Short.BYTES;
					}
					buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
					buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.itemDrop).packetID); // id
					buf.putInt(Math.abs("Item Id".hashCode()));
					buf.putShort((short) 17); // yes, i know i shouldn't do this, but i also don't want to track the
												// world's resources
					buf.put((byte) 1);
					if (itemDropDamage) {
						buf.putShort((short) 0);
					}
					
					buf.putInt((int) ((x + .5) * 32));
					buf.putInt((int) ((y + .5) * 32));
					buf.putInt((int) ((z + .5) * 32));
					buf.put((byte) 0);
					buf.put((byte) 0);
					buf.put((byte) 0);
					writeFully(client, buf);
					

						packetSize = Byte.BYTES + Integer.BYTES + Integer.BYTES;
						buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
						buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.entityPickup).packetID); // id
						buf.putInt(Math.abs("Item Id".hashCode()));
						buf.putInt(-1);
						writeFully(client, buf);

						packetSize = Byte.BYTES + Byte.BYTES + Short.BYTES + Short.BYTES + Byte.BYTES + Short.BYTES;
						buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
						buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.inventoryMenuSlotContent).packetID); // id
						buf.put((byte) 0);
						buf.putShort((short) 0);
						buf.putShort((short) 17);
						buf.put((byte) 1);
						buf.putShort((short) 0);
						writeFully(client, buf);
					
				
			}
		} else if (pPacket.packet.packetType == PacketType.selectSlot) {
			//heldID = (short) pPacket.values.get(0);
		} else if (pPacket.packet.packetType == PacketType.itemDrop) {

			int entityID = (int) pPacket.values.get(0);
			short itemID = (short) pPacket.values.get(1);
			byte itemAmount = (byte) pPacket.values.get(2);
			int x = (int) pPacket.values.get(3);
			int y = (int) pPacket.values.get(4);
			int z = (int) pPacket.values.get(5);

			int packetSize = Byte.BYTES + Integer.BYTES + Short.BYTES + Byte.BYTES + Integer.BYTES + Integer.BYTES
					+ Integer.BYTES + Byte.BYTES + Byte.BYTES + Byte.BYTES;
			ByteBuffer buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
			buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.itemDrop).packetID); // id
			buf.putInt(entityID);
			buf.putShort(itemID); // yes, i know i shouldn't do this, but i also don't want to track the world's
									// resources
			buf.put(itemAmount);
			buf.putInt((int) ((x)));
			buf.putInt((int) ((y)));
			buf.putInt((int) ((z)));
			buf.put((byte) 0);
			buf.put((byte) 0);
			buf.put((byte) 0);
			writeFully(client, buf);
			

				packetSize = Byte.BYTES + Integer.BYTES + Integer.BYTES;
				buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
				buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.entityPickup).packetID); // id
				buf.putInt(entityID);
				buf.putInt(-1);
				writeFully(client, buf);

				packetSize = Byte.BYTES + Byte.BYTES + Short.BYTES + Short.BYTES + Byte.BYTES + Byte.BYTES;
				buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
				buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.inventoryMenuSlotContent).packetID); // id
				buf.put((byte) 0);
				buf.put((byte) 0);
				buf.putShort((short) itemID);
				buf.put((byte) itemAmount);
				buf.putShort((short) 0);
				writeFully(client, buf);
			
		} else if (pPacket.packet.packetType == PacketType.chatMessage) {
			String message = (String) pPacket.values.get(0);
			int packetSize = Byte.BYTES + Short.BYTES + message.length();
			ByteBuffer buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
			buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.chatMessage).packetID); // id
			buf.putShort((short) message.length());
			buf.put(message.getBytes(StandardCharsets.UTF_8));
			writeFully(client, buf);
		} else if(pPacket.packet.packetType == PacketType.handshake) {
			int packetSize = Byte.BYTES + Short.BYTES
					+ "-".length();
			ByteBuffer buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
			buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.handshake).packetID);
			buf.putShort((short) "-".length());
			buf.put("-".getBytes(StandardCharsets.UTF_8));
			writeFully(client, buf);
		}
	}

	/**
	 * @param pPacket
	 * @param client
	 * @param ver
	 * @throws IOException
	 */
	@Override
	@Deprecated
	public void handleAlpha(ParsedPacket pPacket, SocketChannel client, Versions ver) throws IOException {
		if (pPacket.packet.packetType == PacketType.login) {
			// 1. Login Response
			boolean loginSeed = loginHasSeed(ver);
			int packetSize = 1 + 4 + 2 + 0 + 2 + 0;
			if (loginSeed) {
				packetSize += Long.BYTES + Byte.BYTES;
			}

			ByteBuffer buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
			buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.login).packetID); // Login packet ID
																							// (Packet0Login)
			buf.putInt(0); // Protocol version
			buf.putShort((short) 0); // Username length
			// (no username bytes)
			buf.putShort((short) 0); // Password length
			// (no password bytes)
			
			if (loginSeed) {
				buf.putLong(0L);
				buf.put((byte) 0);
			}
			
			writeFully(client, buf);

			// Chunk, -176 to 176, both axis
			
			byte[] chunk = makeChunk(ver);
			Deflater deflater = new Deflater();
			deflater.setInput(chunk);
			deflater.finish();
			byte[] compressed = new byte[chunk.length * 2];
			int compressedLen = deflater.deflate(compressed);
			deflater.end();
			
			byte[] chunkA = new byte[(16*128*16) * 5 / 2];
			Deflater deflaterA = new Deflater();
			deflaterA.setInput(chunkA);
			deflaterA.finish();
			byte[] compressedA = new byte[chunkA.length * 2];
			int compressedLenA = deflaterA.deflate(compressedA);
			deflaterA.end();

			packetSize = 1 + 4 + 2 + 4 + 1 + 1 + 1 + 4 + compressedLen;
			int packetSizeA = 1 + 4 + 2 + 4 + 1 + 1 + 1 + 4 + compressedLenA;
			for (int x = -80; x <= 80; x += 16) {
				for (int z = -80; z <= 80; z += 16) {
					if(Math.abs(x) != 80 && Math.abs(z) != 80) {
						writeAlphaChunk(client, ver, packetSize, compressed, compressedLen, x, (short) 0, z);
					} else {
						writeAlphaChunk(client, ver, packetSizeA, compressedA, compressedLenA, x, (short) 0, z);
					}
				}
			}

			// 2. Player Position / Rotation, built from the version's registered packet schema.
			Packet playerMovePacket = ver.getPacket(PacketType.playerMove);
			Packet positionPacket = ver.getPacket(PacketType.playerMovePositionAndAngles);
			ByteBuffer spawnBuf = null;
			if (playerMovePacket != null) {
				spawnBuf = ByteBuffer.wrap(PacketWriter.writePacket(playerMovePacket, positionValues(playerMovePacket, -1, 0.0)));
			} else if (positionPacket != null) {
				spawnBuf = ByteBuffer.wrap(PacketWriter.writePacket(positionPacket, positionValues(positionPacket, 1, 67.0)));
			}
			if (spawnBuf != null) writeFully(client, spawnBuf);
			if (hasPacket(ver, PacketType.keepAlive)) {
				this.createKeepAliveThread(client, ver, 30);
			}
		} else if (pPacket.packet.packetType == PacketType.playerMovePositionAndAngles) {

			// failed fix, client couldn't make it out of the chunk:

			/*
			 * if(!(ver instanceof a1_0_5 || ver instanceof a1_0_5_01)) { int playerX =
			 * (int)(double)pPacket.values.get(0); int playerZ =
			 * (int)(double)pPacket.values.get(2);
			 * 
			 * int loadChunkPacketSize = Byte.BYTES+ Integer.BYTES+ Integer.BYTES+
			 * Byte.BYTES; byte[] chunkStone = new byte[16 * 128 * 16]; byte[] chunkAir =
			 * new byte[16 * 128 * 16]; //Arrays.fill(chunk, 0, ((16 * 128 * 16)/2)-1,
			 * (byte) 0); // Air //Arrays.fill(chunk, ((16 * 128 * 16)/2)-1, 16 * 128 * 16,
			 * (byte) 1); // Stone for (int x = 0; x < 16; x++) { for (int z = 0; z < 16;
			 * z++) { for (int y = 0; y < 128; y++) { int index = (x << 11) | (z << 7) | y;
			 * // x*2048 + z*128 + y if (y < 64) { chunkStone[index] = 1; // some block ID
			 * (stone) } else { chunkStone[index] = 0; // air } } } }
			 * 
			 * Deflater deflater1 = new Deflater(); deflater1.setInput(chunkStone);
			 * deflater1.finish(); byte[] compressedStone = new byte[chunkStone.length * 2];
			 * int compressedLen1 = deflater1.deflate(compressedStone); deflater1.end();
			 * 
			 * Deflater deflater2 = new Deflater(); deflater2.setInput(chunkAir);
			 * deflater2.finish(); byte[] compressedAir = new byte[chunkStone.length * 2];
			 * int compressedLen2 = deflater2.deflate(compressedAir); deflater2.end();
			 * 
			 * int playerChunkX = playerX >> 4; int playerChunkZ = playerZ >> 4;
			 * 
			 * int packetSizeStone = 1 + 4 + 2 + 4 + 1 + 1 + 1 + 4 + compressedLen1; int
			 * packetSizeAir = 1 + 4 + 2 + 4 + 1 + 1 + 1 + 4 + compressedLen2; if(prevCX !=
			 * playerChunkX || prevCZ != playerChunkZ) { for (int x = -176; x <= 176; x +=
			 * 16) { for (int z = -176; z <= 176; z += 16) { if(playerChunkX + x < -176 ||
			 * playerChunkX + x > 176 || playerChunkZ + z < -176|| playerChunkZ + z > 176) {
			 * writeAlphaChunk(client, ver, packetSizeAir, compressedAir, compressedLen2, x
			 * + playerChunkX, (short) 0, z + playerChunkZ); } else {
			 * writeAlphaChunk(client, ver, packetSizeStone, compressedStone,
			 * compressedLen1, x + playerChunkX, (short) 0, z + playerChunkZ); } } } } /*for
			 * (int x = -1; x <= 1; x += 1) { for (int z = -1; z <= 1; z += 1) {
			 * 
			 * 
			 * ByteBuffer buf =
			 * ByteBuffer.allocate(loadChunkPacketSize).order(ByteOrder.BIG_ENDIAN);
			 * buf.put((byte)Utils.invertMap(ver.packetList).get(PacketType.preChunk).
			 * packetID); buf.putInt((x + (playerX >> 4))); // chunk X buf.putInt((z +
			 * (playerZ >> 4))); // chunk Z buf.put((byte) 1); // load writeFully(client,
			 * buf); } }
			 */
			// prevCX = playerChunkX;prevCZ = playerChunkZ;
			// }
		} else if (pPacket.packet.packetType == PacketType.playerUse) {
			int blockID;
			if (hasField(ver, PacketType.playerUse, 0, Byte.TYPE)) {
				blockID = (byte) pPacket.values.get(0);
			} else {
				blockID = (short) pPacket.values.get(0);
			}
			if (heldID < 256 && heldID >= 0 && blockID < 256 && blockID >= 0) {
				int x = (int) pPacket.values.get(1);
				byte y = (byte) pPacket.values.get(2);
				int z = (int) pPacket.values.get(3);
				byte face = (byte) pPacket.values.get(4);

				if (face == 0) {
					y--;
				} else if (face == 1) {
					y++;
				} else if (face == 2) {
					z--;
				} else if (face == 3) {
					z++;
				} else if (face == 4) {
					x--;
				} else if (face == 5) {
					x++;
				}

				writeBlockUpdate(client, ver, x, y, z, (byte) blockID, (byte) 0);
			}
		} else if (pPacket.packet.packetType == PacketType.playerHandAction) {
			byte status = (byte) pPacket.values.get(0);
			if (status == 3) {
				int x = (int) pPacket.values.get(1);
				byte y = (byte) pPacket.values.get(2);
				int z = (int) pPacket.values.get(3);

				int packetSize = Byte.BYTES + Integer.BYTES + Byte.BYTES + Integer.BYTES + Byte.BYTES + Byte.BYTES;
				ByteBuffer buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
				buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.blockUpdate).packetID); // id
				buf.putInt(x);
				buf.put(y);
				buf.putInt(z);
				buf.put((byte) 0);
				buf.put((byte) 0);
				writeFully(client, buf);
				if (hasPacket(ver, PacketType.itemDrop)) {
					packetSize = Byte.BYTES + Integer.BYTES + Short.BYTES + Byte.BYTES + Integer.BYTES
							+ Integer.BYTES + Integer.BYTES + Byte.BYTES + Byte.BYTES + Byte.BYTES;
					buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
					buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.itemDrop).packetID); // id
					buf.putInt(Math.abs("Item Id".hashCode()));
					buf.putShort((short) 17); // yes, i know i shouldn't do this, but i also don't want to track the
												// world's resources
					buf.put((byte) 1);
					buf.putInt((int) ((x + .5) * 32));
					buf.putInt((int) ((y + .5) * 32));
					buf.putInt((int) ((z + .5) * 32));
					buf.put((byte) 0);
					buf.put((byte) 0);
					buf.put((byte) 0);
					writeFully(client, buf);
					if (hasPacket(ver, PacketType.entityPickup) && hasPacket(ver, PacketType.itemInvAdd)) {

						packetSize = Byte.BYTES + Integer.BYTES + Integer.BYTES;
						buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
						buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.entityPickup).packetID); // id
						buf.putInt(Math.abs("Item Id".hashCode()));
						buf.putInt(-1);
						writeFully(client, buf);

						packetSize = Byte.BYTES + Short.BYTES + Byte.BYTES + Short.BYTES;
						buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
						buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.itemInvAdd).packetID); // id
						buf.putShort((short) 17);
						buf.put((byte) 1);
						buf.putShort((short) 0);
						writeFully(client, buf);
					}
				}
			}
		} else if (pPacket.packet.packetType == PacketType.selectSlot) {
			heldID = (short) pPacket.values.get(1);
		} else if (pPacket.packet.packetType == PacketType.itemDrop) {

			int entityID = (int) pPacket.values.get(0);
			short itemID = (short) pPacket.values.get(1);
			byte itemAmount = (byte) pPacket.values.get(2);
			int x = (int) pPacket.values.get(3);
			int y = (int) pPacket.values.get(4);
			int z = (int) pPacket.values.get(5);

			int packetSize = Byte.BYTES + Integer.BYTES + Short.BYTES + Byte.BYTES + Integer.BYTES + Integer.BYTES
					+ Integer.BYTES + Byte.BYTES + Byte.BYTES + Byte.BYTES;
			ByteBuffer buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
			buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.itemDrop).packetID); // id
			buf.putInt(entityID);
			buf.putShort(itemID); // yes, i know i shouldn't do this, but i also don't want to track the world's
									// resources
			buf.put(itemAmount);
			buf.putInt((int) ((x)));
			buf.putInt((int) ((y)));
			buf.putInt((int) ((z)));
			buf.put((byte) 0);
			buf.put((byte) 0);
			buf.put((byte) 0);
			writeFully(client, buf);
			if (hasPacket(ver, PacketType.entityPickup) && hasPacket(ver, PacketType.itemInvAdd)) {

				packetSize = Byte.BYTES + Integer.BYTES + Integer.BYTES;
				buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
				buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.entityPickup).packetID); // id
				buf.putInt(entityID);
				buf.putInt(-1);
				writeFully(client, buf);

				packetSize = Byte.BYTES + Short.BYTES + Byte.BYTES + Short.BYTES;
				buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
				buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.itemInvAdd).packetID); // id
				buf.putShort(itemID);
				buf.put(itemAmount);
				buf.putShort((short) 0);
				writeFully(client, buf);
			}
		} else if (pPacket.packet.packetType == PacketType.chatMessage) {
			String message = (String) pPacket.values.get(0);
			int packetSize = Byte.BYTES + Short.BYTES + message.length();
			ByteBuffer buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
			buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.chatMessage).packetID); // id
			buf.putShort((short) message.length());
			buf.put(message.getBytes(StandardCharsets.UTF_8));
			writeFully(client, buf);
		} else if(pPacket.packet.packetType == PacketType.handshake) {
			int packetSize = Byte.BYTES + Short.BYTES
					+ "-".length();
			ByteBuffer buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
			buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.handshake).packetID);
			buf.putShort((short) "-".length());
			buf.put("-".getBytes(StandardCharsets.UTF_8));
			writeFully(client, buf);
		}
	}

	/**
	 * @param pPacket
	 * @param client
	 * @param ver
	 * @throws IOException
	 */
	@Override
	@Deprecated
	public void handleClassic(ParsedPacket pPacket, SocketChannel client, Versions ver) throws IOException {
		if (pPacket.packet.packetType == PacketType.login) {
			// resend client login to put client into proper mode
			ByteBuffer buf = ByteBuffer.wrap(pPacket.rawData).order(ByteOrder.BIG_ENDIAN);
			client.write(buf);
			// send world data start
			buf = ByteBuffer.wrap(
					new byte[] { (byte) Utils.invertMap(ver.packetList).get(PacketType.startWorldData).packetID })
					.order(ByteOrder.BIG_ENDIAN);
			client.write(buf);

			buf = ByteBuffer.allocate(1 + 2 + 1024 + 1);
			buf.order(ByteOrder.BIG_ENDIAN);
			byte[] chunk = new byte[1024];
			byte[] level = new byte[4096];
			Arrays.fill(level, 0, 2048, (byte) 1);
			Arrays.fill(level, 2048, 4096, (byte) 0);
			byte[] levelData = buildCompressedLevel(level);

			int length = levelData.length; // size 16x16x16, then compressed
			int sizeOverflow;
			for (int i = 0; length > 0; length -= sizeOverflow, i += sizeOverflow) {
				sizeOverflow = ((length > chunk.length) ? chunk.length : length);
				chunk = new byte[1024];
				System.arraycopy(levelData, i, chunk, 0, sizeOverflow);
				// buf = ByteBuffer.wrap(new byte[] {(byte)
				// Utils.invertMap(ver.packetList).get(PacketType.worldChunk).packetID}).order(ByteOrder.BIG_ENDIAN);
				buf = ByteBuffer.allocate(1 + 2 + 1024 + 1);
				buf.order(ByteOrder.BIG_ENDIAN);

				buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.worldChunk).packetID);
				buf.putShort((short) sizeOverflow);
				buf.put(chunk);
				buf.put((byte) ((i + sizeOverflow) * 100 / 4096));
				buf.flip();
				client.write(buf);
				buf.clear();
			}
			buf.clear();
			buf = ByteBuffer.allocate(7).order(ByteOrder.BIG_ENDIAN);
			buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.worldDataEnd).packetID);
			buf.putShort((short) 16);
			buf.putShort((short) 16);
			buf.putShort((short) 16);
			buf.flip();
			client.write(buf);
		} else if (pPacket.packet.packetType == PacketType.blockUpdate) {
			ByteBuffer buf = ByteBuffer.allocate(Utils.getPacketLength(pPacket.packet, ver))
					.order(ByteOrder.BIG_ENDIAN);
			buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.blockUpdate).packetID);
			buf.putShort((short) pPacket.values.get(0));
			buf.putShort((short) pPacket.values.get(1));
			buf.putShort((short) pPacket.values.get(2));
			buf.put((byte) ((byte) pPacket.values.get(3) * (byte) pPacket.values.get(4)));
			buf.flip();
			client.write(buf);
		} else if (pPacket.packet.packetType == PacketType.chatMessage) {
			client.write(ByteBuffer.wrap(pPacket.rawData).order(ByteOrder.BIG_ENDIAN));
		}
	}

	@Override
	@Deprecated
	public byte[] makeChunk(Versions ver) {
		int blockCount = 16 * 128 * 16;

		byte[] blocks = new byte[blockCount];
		for (int x = 0; x < 16; x++) {
			for (int z = 0; z < 16; z++) {
				for (int y = 0; y < 128; y++) {
					int index = (x << 11) | (z << 7) | y; // x*2048 + z*128 + y
					blocks[index] = (byte) (y < 64 ? 1 : 0); // stone below y=64, air above
				}
			}
		}

		// Every alpha/beta/release MapChunk payload starts with blocks + metadata nibbles (3/2 bytes
		// per block). From a1.0.10 onward the packet also carries block light + sky light arrays
		// (5/2 bytes per block); earlier versions generate lighting client-side.
		boolean chunkLight = features.has(ver, ProtocolFeatures.CHUNK_LIGHT);
		byte[] metadata = new byte[blockCount / 2];
		byte[] finalChunk = new byte[chunkLight ? blockCount * 5 / 2 : blockCount * 3 / 2];

		int offset = 0;
		System.arraycopy(blocks, 0, finalChunk, offset, blocks.length);
		offset += blocks.length;
		System.arraycopy(metadata, 0, finalChunk, offset, metadata.length);
		offset += metadata.length;

		if (chunkLight) {
			byte[] blockLight = new byte[blockCount / 2];
			byte[] skyLight = new byte[blockCount / 2];
			for (int x = 0; x < 16; x++) {
				for (int z = 0; z < 16; z++) {
					for (int y = 0; y < 128; y++) {
						int sky = y < 64 ? 0 : 15;
						int block = 0;
						int nibbleIndex = (x << 11) | (z << 7) | y;
						int byteIndex = nibbleIndex >> 1;
						boolean highNibble = (nibbleIndex & 1) != 0;
						if (highNibble) {
							skyLight[byteIndex] = (byte) ((skyLight[byteIndex] & 0x0F) | (sky << 4));
							blockLight[byteIndex] = (byte) ((blockLight[byteIndex] & 0x0F) | (block << 4));
						} else {
							skyLight[byteIndex] = (byte) ((skyLight[byteIndex] & 0xF0) | sky);
							blockLight[byteIndex] = (byte) ((blockLight[byteIndex] & 0xF0) | block);
						}
					}
				}
			}
			System.arraycopy(blockLight, 0, finalChunk, offset, blockLight.length);
			offset += blockLight.length;
			System.arraycopy(skyLight, 0, finalChunk, offset, skyLight.length);
		}
		return finalChunk;
	}

	@Deprecated
	public short heldID = 0;
	
	
	
	
	
	
	@Override
	@Deprecated
	public void handleHandshake(ByteBuffer readBuffer, SocketChannel client) throws IOException {
		int start = readBuffer.position();
		// Use the detector so the handshake schema (pre-1.5 UTF-8 vs Beta 1.5+ UTF-16BE) is chosen
		// by whichever candidate consumes the buffered handshake packet.
		VersionDetector.LegacyHandshake handshake = VersionDetector.detectLegacyHandshake(readBuffer, null);
		if (handshake == null || handshake.packet.packetType != PacketType.handshake) {
			readBuffer.position(start);
			return;
		}
		// Encode "-" with the matched handshake schema (short + UTF-8 bytes, or short + UTF-16BE).
		byte[] reply = PacketCodec.frame(handshake.packet, java.util.Collections.singletonList("-"), -1);
		writeFully(client, ByteBuffer.wrap(reply));
		readBuffer.position(start);
	}
	
	
	
	

	// int prevCX = 0;
	// int prevCZ = 0;
	@Override
	@Deprecated
	public void createKeepAliveThread(SocketChannel client, Versions ver, long timingInSecconds) {
		this.keepAliveThread = new Thread(() -> {
			ByteBuffer buf = ByteBuffer.allocate(Byte.BYTES).order(ByteOrder.BIG_ENDIAN);
			buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.keepAlive).packetID);
			while (true) {
				if (!client.isConnected()) {
					break;
				}

				if (Duration.ofNanos(System.nanoTime() - lastPacketTimeInNano).getSeconds() >= timingInSecconds) {

					ByteBuffer bufCopy = buf.asReadOnlyBuffer();
					try {
						writeFully(client, bufCopy);
						System.out.println("Sending Keep Alive...");
					} catch (IOException e) {
						// TODO Auto-generated catch block
					}

					/*
					 * try { Thread.sleep(Duration.ofSeconds(timingInSecconds).toMillis());
					 * 
					 * } catch (InterruptedException e) { // TODO Auto-generated catch block }
					 */
				}
			}
		});
		this.keepAliveThread.start();
	}
	@Override
	@Deprecated
	public void writeAlphaChunk(SocketChannel client, Versions ver, int packetSize, byte[] compressed,
			int compressedLen, int x, short y, int z) throws IOException {
		if (hasPacket(ver, PacketType.preChunk)) {
			int loadChunkPacketSize = Byte.BYTES + Integer.BYTES + Integer.BYTES + Byte.BYTES;

			ByteBuffer buf = ByteBuffer.allocate(loadChunkPacketSize).order(ByteOrder.BIG_ENDIAN);
			buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.preChunk).packetID);
			buf.putInt(x / 16); // chunk X
			buf.putInt(z / 16); // chunk Z
			buf.put((byte) 1); // load
			writeFully(client, buf);
		}

		ByteBuffer buf;
		buf = ByteBuffer.allocate(packetSize).order(ByteOrder.BIG_ENDIAN);
		buf.put((byte) Utils.invertMap(ver.packetList).get(PacketType.worldChunk).packetID);
		buf.putInt(x); // chunk X
		buf.putShort((short) y); // chunk Y
		buf.putInt(z); // chunk Z
		buf.put((byte) 15); // xSize - 1
		buf.put((byte) 127); // ySize - 1
		buf.put((byte) 15); // zSize - 1
		buf.putInt(compressedLen);
		buf.put(compressed, 0, compressedLen);
		writeFully(client, buf);

	}
	@Deprecated
	public static void writeFully(SocketChannel ch, ByteBuffer buf) throws IOException {
		buf.flip();
		while (buf.hasRemaining()) {
			ch.write(buf);
		}
		lastPacketTimeInNano = System.nanoTime();
	}
	@Override
	@Deprecated
	public byte[] buildCompressedLevel(byte[] rawBlocks) throws IOException {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		GZIPOutputStream gzip = new GZIPOutputStream(baos);
		DataOutputStream dos = new DataOutputStream(gzip);

		// This int is REQUIRED
		dos.writeInt(rawBlocks.length);

		// Then the raw block bytes
		dos.write(rawBlocks);

		dos.close(); // closes gzip too
		return baos.toByteArray();
	}

	@Deprecated
	@Override
	public void establishConnection(SocketChannel server, Versions ver) throws IOException {
		// TODO Auto-generated method stub
		
	}

	// old
	/*
	 * public byte[] level() { List<Byte> lazyByteArray = new ArrayList<Byte>(); int
	 * i = 0; // i don't feel like using a for loop // 4096 // 2048 while(i <= 2048)
	 * { lazyByteArray.add((byte)0); i++; } i = 0; while(i <= 2048) {
	 * lazyByteArray.add((byte)1); i++; } return
	 * toPrimitivesWithStreams(lazyByteArray.toArray(new Byte[0])); }
	 * 
	 * 
	 * 
	 * public static byte[] toPrimitivesWithStreams(Byte[] oBytes) { // There is no
	 * mapToByte, so we map to IntStream and then convert manually byte[] bytes =
	 * new byte[oBytes.length]; int i = 0; for (Byte b : oBytes) { bytes[i++] = b; }
	 * return bytes; }
	 */


	// ---- packet-schema / config driven capabilities (replaces version class checks) ----

	private static boolean hasPacket(Versions ver, PacketType type) {
		return ver != null && ver.getPacket(type) != null;
	}

	private static boolean hasField(Versions ver, PacketType type, int index, Class<?> fieldType) {
		Packet p = ver == null ? null : ver.getPacket(type);
		return p != null && p.args.size() > index && p.args.get(index) == fieldType;
	}

	private static boolean loginHasSeed(Versions ver) {
		Packet login = ver == null ? null : ver.getPacket(PacketType.login);
		return login != null && login.args.contains(Long.TYPE);
	}

	/** Builds zeroed field values matching a packet schema, optionally overriding one double field (e.g. spawn Y). */
	private static List<Object> positionValues(Packet packet, int doubleIndex, double doubleValue) {
		List<Object> values = new ArrayList<Object>();
		int doubles = 0;
		for (Class<?> arg : packet.args) {
			if (arg == Byte.TYPE) values.add((byte) 0);
			else if (arg == Boolean.TYPE) values.add(Boolean.FALSE);
			else if (arg == Short.TYPE) values.add((short) 0);
			else if (arg == Integer.TYPE) values.add(0);
			else if (arg == Long.TYPE) values.add(0L);
			else if (arg == Float.TYPE) values.add(0.0f);
			else if (arg == Double.TYPE) {
				values.add(doubles == doubleIndex ? Double.valueOf(doubleValue) : Double.valueOf(0.0));
				doubles++;
			} else if (arg == String.class) values.add("");
			else throw new IllegalStateException("Unsupported position packet field " + arg);
		}
		return values;
	}

	/** Writes a blockUpdate packet from the version's registered schema (int x, byte y, int z, byte id, byte meta). */
	private static void writeBlockUpdate(SocketChannel client, Versions ver, int x, byte y, int z, byte blockId, byte meta) throws IOException {
		Packet blockUpdate = ver.getPacket(PacketType.blockUpdate);
		if (blockUpdate == null) return;
		List<Object> values = new ArrayList<Object>();
		for (Class<?> arg : blockUpdate.args) {
			if (arg == Byte.TYPE) values.add(Byte.valueOf((byte) 0));
			else if (arg == Short.TYPE) values.add(Short.valueOf((short) 0));
			else if (arg == Integer.TYPE) values.add(Integer.valueOf(0));
			else throw new IllegalStateException("Unsupported blockUpdate field " + arg);
		}
		// Standard legacy blockUpdate layout: x, y, z, block id, metadata.
		if (values.size() >= 5) {
			values.set(0, Integer.valueOf(x));
			values.set(1, Byte.valueOf(y));
			values.set(2, Integer.valueOf(z));
			values.set(3, Byte.valueOf(blockId));
			values.set(4, Byte.valueOf(meta));
		}
		writeFully(client, ByteBuffer.wrap(PacketWriter.writePacket(blockUpdate, values)));
	}
}
