package io.github.SprainedSpark89.netmapp.version.base;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Utils {
	
	public static List<Versions> versionList = new ArrayList<Versions>();
	
	
	/**
	 * Includes PacketId in the length
	 */
	
	public static int getPacketLength(Packet packet, Versions ver) {
		if (ver != null && "classic".equals(ver.networkType)) {
			int pCS = 1;
			for(Class<?> clazz : packet.args) {
				
				if(clazz == Long.TYPE) {
					pCS += Long.BYTES;
				} else if(clazz == Short.TYPE) {
					pCS += Short.BYTES;
				} else if(clazz == Byte.TYPE) {
					pCS += Byte.BYTES;
				} else if(clazz == Double.TYPE) {
					pCS += Double.BYTES;
				} else if(clazz == Float.TYPE) {
					pCS += Float.BYTES;
				} else if(clazz == byte[].class) {
					pCS += 1024;
				} else if(clazz == String.class) {
					pCS += 64;
				} else {
					System.out.println("Unknown Length of:" + clazz.getSimpleName());
				}
			}
			return pCS;
		}
		return -1;
	}
	
	/** Legacy lookup by wire id (single id space versions). */
	public static Packet getPacketFromID(byte id, Versions ver) {
		return ver.getPacket(id);
	}

	/** 1.7+ lookup by protocol state, direction and wire id. */
	public static Packet getPacketFromID(String state, String flow, int id, Versions ver) {
		return ver.getPacket(state, flow, id);
	}
	
	public static List<Versions> getAllVersions() {
		return versionList;
	}

	/** Finds a version by its label or by one of its aliases (e.g. "1.7.10" resolves to the 1.7.6 entry). */
	public static Versions getVersionByName(String name) {
		for (Versions ver : versionList) {
			if (ver.matches(name)) return ver;
		}
		return null;
	}
	
	
	/**
	 * Finds the newest version with the given network type and protocol number.
	 * networkType is the label carried by {@link Versions#networkType}
	 * (classic, alpha, beta, beta prerelease, release, release snapshot, modern, ...).
	 */
	public static Versions getVersionByProtocol(String networkType, int protocol) {
		Versions newest = null;
		for (Versions ver : versionList) {
			if (Objects.equals(networkType, ver.networkType) && ver.protocolNumber == protocol) {
				newest = ver; // registration order is chronological; keep the newest matching version
			}
		}
		return newest;
	}

	/** Finds the newest 1.7+ (Netty) version whose protocol number matches. */
	public static Versions getModernVersionByProtocol(int protocol) {
		Versions newest = null;
		for (Versions ver : versionList) {
			if (PacketCodec.isModernVersion(ver) && ver.protocolNumber == protocol) {
				newest = ver;
			}
		}
		return newest;
	}

	/**
	 * baseVersion is just to limit the search range, you can use getVersionByProtocol directly
	 */
	public static Versions getVersionFromProtocolNumber(Versions baseVersion, int protocol) { // i'm not dealing with same protocol handling, it's a pain
		return baseVersion == null ? null : getVersionByProtocol(baseVersion.networkType, protocol);
	}
	
	public static List<Versions> getTCPVersions() {
		List<Versions> out = new ArrayList<Versions>();
		for(Versions ver : versionList) {
			if(ver.protocol.toLowerCase().contentEquals("tcp")) {
				out.add(ver);
			}
		}
		return out;
	}
	
	public static List<Versions> getUDPVersions() {
		List<Versions> out = new ArrayList<Versions>();
		for(Versions ver : versionList) {
			if(ver.protocol.toLowerCase().contentEquals("udp")) {
				out.add(ver);
			}
		}
		return out;
	}
	
	public static List<Packet> getLoginPackets(List<Versions> vers) {
		List<Packet> out = new ArrayList<Packet>();
		for(Versions ver : vers) {
			for(Packet packet : ver.packetList.keySet()) {
				// only pre-Netty login packets (the modern loginS2C is the play-state Join Game packet)
				if(packet.packetType == PacketType.login && !packet.isModern()) {
					out.add(packet);
				}
			}
		}
		return out;
	}
	
	public static List<Packet> getHandshakePackets(List<Versions> vers) {
		List<Packet> out = new ArrayList<Packet>();
		for(Versions ver : vers) {
			for(Packet packet : ver.packetList.keySet()) {
				if(packet.packetType == PacketType.handshake && !packet.isModern()) {
					out.add(packet);
				}
			}
		}
		return out;
	}
	
	public static Versions getVersionFromPacket(Packet packet) {
		for(Versions ver : versionList) {
			if(ver.packetList.keySet().contains(packet)) {
				return ver;
			}
		}
		return null;
	}
	
	// ---- 1.7+ variable length integers ----

	/** Reads a VarInt (up to 5 bytes). */
	public static int readVarInt(ByteBuffer buf) {
		int value = 0;
		int shift = 0;
		while (true) {
			if (buf.remaining() < 1) throw new BufferUnderflowException();
			byte b = buf.get();
			value |= (b & 0x7F) << shift;
			if ((b & 0x80) == 0) return value;
			shift += 7;
			if (shift > 35) throw new IllegalStateException("VarInt too big");
		}
	}

	public static void writeVarInt(ByteBuffer out, int value) {
		while ((value & ~0x7F) != 0) {
			out.put((byte) ((value & 0x7F) | 0x80));
			value >>>= 7;
		}
		out.put((byte) value);
	}

	/** Reads a VarLong (up to 10 bytes). */
	public static long readVarLong(ByteBuffer buf) {
		long value = 0L;
		int shift = 0;
		while (true) {
			if (buf.remaining() < 1) throw new BufferUnderflowException();
			byte b = buf.get();
			value |= (long) (b & 0x7F) << shift;
			if ((b & 0x80) == 0) return value;
			shift += 7;
			if (shift > 70) throw new IllegalStateException("VarLong too big");
		}
	}

	public static void writeVarLong(ByteBuffer out, long value) {
		while ((value & ~0x7FL) != 0L) {
			out.put((byte) ((int) (value & 0x7FL) | 0x80));
			value >>>= 7;
		}
		out.put((byte) value);
	}

	public static <K, V> HashMap<V, K> invertMap(Map<K, V> map) {
	    HashMap<V, K> inverted = new HashMap<>();

	    for (Map.Entry<K, V> entry : map.entrySet()) {
	        inverted.put(entry.getValue(), entry.getKey());
	    }

	    return inverted;
	}

}
