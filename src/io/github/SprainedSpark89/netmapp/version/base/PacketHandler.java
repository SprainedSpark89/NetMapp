package io.github.SprainedSpark89.netmapp.version.base;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

public interface PacketHandler {
	
	void establishConnection(SocketChannel server, Versions ver) throws IOException;

	
	void parsePackets(ParsedPacket pPacket, SocketChannel client, Versions ver, int offset) throws IOException;

	/**
	 * @param pPacket
	 * @param client
	 * @param ver
	 * @throws IOException
	 */
	
	void handleBeta(ParsedPacket pPacket, SocketChannel client, Versions ver) throws IOException;

	/**
	 * @param pPacket
	 * @param client
	 * @param ver
	 * @throws IOException
	 */
	
	void handleAlpha(ParsedPacket pPacket, SocketChannel client, Versions ver) throws IOException;

	/**
	 * @param pPacket
	 * @param client
	 * @param ver
	 * @throws IOException
	 */
	
	void handleClassic(ParsedPacket pPacket, SocketChannel client, Versions ver) throws IOException;

	
	byte[] makeChunk(Versions ver);

	
	void handleHandshake(ByteBuffer readBuffer, SocketChannel client) throws IOException;

	// int prevCX = 0;
	// int prevCZ = 0;
	
	void createKeepAliveThread(SocketChannel client, Versions ver, long timingInSecconds);

	
	void writeAlphaChunk(SocketChannel client, Versions ver, int packetSize, byte[] compressed, int compressedLen,
			int x, short y, int z) throws IOException;

	
	byte[] buildCompressedLevel(byte[] rawBlocks) throws IOException;

}