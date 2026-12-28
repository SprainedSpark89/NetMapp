package io.github.SprainedSpark89.netmapp.version.base;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * Thread-safe outgoing packet queue used by {@link io.github.SprainedSpark89.netmapp.version.translation.Proxy}.
 *
 * <p>Packets queued for the client are encoded with the client's {@link PacketSession} and written
 * by the server-to-client proxy pump; packets queued for the server are encoded with the target
 * server session and written by the client-to-server pump. The queued {@link ParsedPacket} must
 * already use the destination session's version/state schema, e.g.:
 *
 * <pre>
 * ParsedPacket p = new ParsedPacket();
 * p.packet = targetVersion.getPacket(PacketType.chatMessage, PacketSession.PLAY, Packet.CLIENTBOUND);
 * p.values.add(jsonComponent);
 * proxy.queueToClient(p);
 * </pre>
 */
public final class PacketQueue {

	public enum Destination {
		TO_CLIENT,
		TO_SERVER
	}

	private final ConcurrentLinkedQueue<ParsedPacket> toClient = new ConcurrentLinkedQueue<ParsedPacket>();
	private final ConcurrentLinkedQueue<ParsedPacket> toServer = new ConcurrentLinkedQueue<ParsedPacket>();

	/** Enqueues a packet for the client side of the proxy. */
	public void queueToClient(ParsedPacket packet) {
		if (packet != null) toClient.add(packet);
	}

	/** Enqueues a packet for the target server side of the proxy. */
	public void queueToServer(ParsedPacket packet) {
		if (packet != null) toServer.add(packet);
	}

	/** Enqueues using the packet's flow when known; unknown/BOTH flows default to the client. */
	public void queue(ParsedPacket packet) {
		if (packet == null) return;
		String flow = packet.packet == null ? null : packet.packet.flow;
		if (Packet.SERVERBOUND.equals(flow)) queueToServer(packet);
		else queueToClient(packet);
	}

	/** Enqueues using an explicit destination. */
	public void queue(ParsedPacket packet, Destination destination) {
		if (destination == Destination.TO_SERVER) queueToServer(packet);
		else queueToClient(packet);
	}

	/** Removes and returns every packet currently queued for the client, in FIFO order. */
	public List<ParsedPacket> drainToClient() {
		return drain(toClient);
	}

	/** Removes and returns every packet currently queued for the server, in FIFO order. */
	public List<ParsedPacket> drainToServer() {
		return drain(toServer);
	}

	/** Removes and returns every packet currently queued for the given destination. */
	public List<ParsedPacket> drain(Destination destination) {
		return destination == Destination.TO_SERVER ? drainToServer() : drainToClient();
	}

	private static List<ParsedPacket> drain(ConcurrentLinkedQueue<ParsedPacket> queue) {
		List<ParsedPacket> out = new ArrayList<ParsedPacket>();
		ParsedPacket next;
		while ((next = queue.poll()) != null) out.add(next);
		return out;
	}

	/** Number of packets waiting for the client. */
	public int clientSize() {
		return toClient.size();
	}

	/** Number of packets waiting for the server. */
	public int serverSize() {
		return toServer.size();
	}

	public int size() {
		return clientSize() + serverSize();
	}

	public boolean isEmpty() {
		return toClient.isEmpty() && toServer.isEmpty();
	}

	public void clear() {
		toClient.clear();
		toServer.clear();
	}
}
