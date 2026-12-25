package io.github.SprainedSpark89.netmapp.version.base;

/**
 * Callback for packets parsed by a {@link PacketSession}. Listeners can mutate the session
 * (version/state/compression), inspect or forward the packet, or log it.
 */
public interface PacketListener {
	void onPacket(PacketSession session, ParsedPacket packet);
}
