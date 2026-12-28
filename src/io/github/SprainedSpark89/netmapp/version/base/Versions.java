package io.github.SprainedSpark89.netmapp.version.base;

import java.util.*;

import io.github.SprainedSpark89.netmapp.version.java.JavaVersion;

public class Versions {
	public String version;
	public String protocol;
	public long defaultPort;
	/** Every packet registered for this version, in registration order. */
	public Map<Packet, PacketType> packetList = new LinkedHashMap<Packet, PacketType>();
	public String networkType;
	public int protocolNumber;
	public static Versions instance;
	/** Block types known to this version; populated lazily from {@link ContentRegistry} resources. */
	public List<Block> blocks = new ArrayList<Block>();
	/** Item types known to this version; populated lazily from {@link ContentRegistry} resources. */
	public List<Item> items = new ArrayList<Item>();
	/** Set once {@link ContentRegistry#load(Versions)} has attempted to populate this version. */
	public boolean contentLoaded;
	/**
	 * Other Minecraft version labels that share this exact packet table, e.g. r1_7_6 lists
	 * 1.7.7, 1.7.8, 1.7.9, 1.7.10. Versions are labelled with the lowest version of each
	 * equivalent group.
	 */
	public List<String> aliases = new ArrayList<String>();

	/** True when this version is labelled {@code name} or covers it through {@link #aliases}. */
	public boolean matches(String name) {
		if (name == null) return false;
		if (name.equalsIgnoreCase(version) || aliases.contains(name)) return true;
		// Tolerate hyphen/space/case differences in prerelease labels (e.g. "b1.8-pre1" vs "b1.8 pre1").
		final String normalized = normalizeLabel(name);
		if (normalized.equals(normalizeLabel(version))) return true;
		for (String alias : aliases) {
			if (normalized.equals(normalizeLabel(alias))) return true;
		}
		return false;
	}

	private static String normalizeLabel(String label) {
		return label.trim().toLowerCase(Locale.ROOT).replace("-", "").replace(" ", "");
	}

	/** Lookups kept in sync by {@link #register(Packet)}: every packet per semantic type. */
	public Map<PacketType, List<Packet>> byType = new EnumMap<PacketType, List<Packet>>(PacketType.class);
	/** Legacy single-id-space lookup (id -> packet). Modern packets live in {@link #byChannel}. */
	public Map<Integer, Packet> byId = new HashMap<Integer, Packet>();
	/** Modern lookup keyed by {@link #channelKey(String, String, int)}. */
	public Map<String, Packet> byChannel = new HashMap<String, Packet>();

	public Versions(Versions ver) {
		this.instance = this;
	}

	public void registerVersions() {
		JavaVersion javaVersion = new JavaVersion(instance);
		javaVersion.registerVersions();
	}

	public void registerVersion(Versions ver) {
		Utils.versionList.add(ver);
	}

	/**
	 * Adds a packet to this version. If a packet with the same {@link PacketType} is
	 * already registered it is replaced, and for legacy versions a packet holding the
	 * same wire id is replaced too. That lets a version register its parent first and
	 * then only re-declare what changed.
	 */
	public void register(Packet p) {
		p.ownerVersion = this;
		// Canonicalize hand-written legacy field descriptions (DefinedPacket specs are already canonical).
		if (!(p instanceof DefinedPacket) && p.packetType != null) {
			PacketFieldNames.canonicalizeArgs(p.packetType, p.args, p.argsDesc);
		}
		// Replace the packet that holds the same semantic type and direction slot (for modern packets
		// the opposite direction may share the PacketType, e.g. chat C2S and S2C).
		if (p.packetType != null) {
			List<Packet> sameType = byType.get(p.packetType);
			if (sameType != null) {
				Iterator<Packet> it = sameType.iterator();
				while (it.hasNext()) {
					Packet q = it.next();
					if (sameTypeSlot(q, p)) {
						it.remove();
						packetList.remove(q);
						unindex(q);
					}
				}
				if (sameType.isEmpty()) byType.remove(p.packetType);
			}
		}
		if (isLegacy(p)) {
			Packet sameId = byId.get(p.packetID);
			if (sameId != null) remove(sameId);
			byId.put(p.packetID, p);
		} else {
			String key = channelKey(p.state, p.flow, p.packetID);
			Packet sameSlot = byChannel.get(key);
			if (sameSlot != null) remove(sameSlot);
			byChannel.put(key, p);
		}
		packetList.put(p, p.packetType);
		if (p.packetType != null) {
			List<Packet> list = byType.get(p.packetType);
			if (list == null) {
				list = new ArrayList<Packet>();
				byType.put(p.packetType, list);
			}
			list.add(p);
		}
	}

	/** Legacy: one packet per type in a version. Modern: the same type may exist per state+direction. */
	private static boolean sameTypeSlot(Packet q, Packet p) {
		if (isLegacy(p)) return isLegacy(q);
		if (isLegacy(q)) return false;
		return Objects.equals(q.state, p.state) && Objects.equals(q.flow, p.flow);
	}

	/** Removes every packet registered under this type (used by generated diff tables). */
	protected void unreg(PacketType type) {
		if (type == null) return;
		List<Packet> list = byType.get(type);
		if (list == null) return;
		for (Packet q : new ArrayList<Packet>(list)) remove(q);
	}

	/** Removes the packet registered under this type in one modern state/direction (generated diff tables). */
	protected void unreg(PacketType type, String state, String flow) {
		if (type == null) return;
		List<Packet> list = byType.get(type);
		if (list == null) return;
		for (Packet q : new ArrayList<Packet>(list)) {
			if (!isLegacy(q) && Objects.equals(q.state, state) && Objects.equals(q.flow, flow)) remove(q);
		}
	}

	private void unindex(Packet q) {
		if (isLegacy(q)) byId.remove(q.packetID, q);
		else byChannel.remove(channelKey(q.state, q.flow, q.packetID), q);
	}

	private void remove(Packet q) {
		packetList.remove(q);
		unindex(q);
		if (q.packetType != null) {
			List<Packet> list = byType.get(q.packetType);
			if (list != null) {
				list.remove(q);
				if (list.isEmpty()) byType.remove(q.packetType);
			}
		}
	}

	/** Legacy packets are the pre-Netty single-id-space ones; their flow marker does not make them modern. */
	public static boolean isLegacy(Packet p) {
		return !p.isModern();
	}

	public static String channelKey(String state, String flow, int id) {
		return state + "/" + flow + "/" + (id & 0xFF);
	}

	/** Legacy single-id-space lookup. */
	public Packet getPacket(int id) {
		return byId.get(id & 0xFF);
	}

	/**
	 * Modern lookup. state = HANDSHAKE/STATUS/LOGIN/PLAY, flow = CLIENTBOUND/SERVERBOUND.
	 * Falls back to the legacy id map for single-id-space versions (where flow may also be BOTH).
	 */
	public Packet getPacket(String state, String flow, int id) {
		Packet p = byChannel.get(channelKey(state, flow, id));
		return p != null ? p : byId.get(id & 0xFF);
	}

	/** All packets of a semantic type in this version (modern versions may have one per direction). */
	public List<Packet> getPackets(PacketType type) {
		List<Packet> list = type == null ? null : byType.get(type);
		return list == null ? Collections.<Packet>emptyList() : Collections.unmodifiableList(list);
	}

	/** Finds a block by its namespaced or bare name, loading this version's content data if needed. */
	public Block getBlockByName(String name) {
		ContentRegistry.load(this);
		String wanted = ContentRegistry.normalizeName(name);
		if (wanted.isEmpty()) return null;
		for (Block block : blocks) {
			if (wanted.equals(ContentRegistry.normalizeName(block.blockName))
					|| wanted.equals(ContentRegistry.normalizeName(block.blockIdString))) {
				return block;
			}
		}
		return null;
	}

	/** Finds an item by its namespaced or bare name, loading this version's content data if needed. */
	public Item getItemByName(String name) {
		ContentRegistry.load(this);
		String wanted = ContentRegistry.normalizeName(name);
		if (wanted.isEmpty()) return null;
		for (Item item : items) {
			if (wanted.equals(ContentRegistry.normalizeName(item.itemName))
					|| wanted.equals(ContentRegistry.normalizeName(item.itemIdString))) {
				return item;
			}
		}
		return null;
	}

	/** The packet registered under this type when a version has only one; otherwise the first one. */
	public Packet getPacket(PacketType type) {
		List<Packet> list = type == null ? null : byType.get(type);
		return list == null || list.isEmpty() ? null : list.get(0);
	}

	/**
	 * Direction-aware type lookup used for translation. For modern versions {@code state} and {@code flow}
	 * must match the packet's channel; for legacy packets the state is ignored and {@code flow} matches
	 * either side they travel ({@code CLIENTBOUND} matches CLIENTBOUND/BOTH, {@code SERVERBOUND} matches
	 * SERVERBOUND/BOTH). {@code null} or "*" act as wildcards.
	 */
	public Packet getPacket(PacketType type, String state, String flow) {
		List<Packet> list = type == null ? null : byType.get(type);
		if (list == null) return null;
		for (Packet q : list) {
			if (isLegacy(q)) {
				// Legacy single-id-space packets all live in state "*"; the protocol state is
				// ignored, so a modern source session's PLAY/LOGIN state must not hide them.
				if (flow == null || "*".equals(flow)) return q;
				if (Packet.CLIENTBOUND.equals(flow) && q.isClientbound()) return q;
				if (Packet.SERVERBOUND.equals(flow) && q.isServerbound()) return q;
				if (flow.equals(q.flow)) return q;
			} else {
				if (state != null && !"*".equals(state) && !state.equals(q.state)) continue;
				if (flow == null || "*".equals(flow) || flow.equals(q.flow)) return q;
			}
		}
		return null;
	}

	// ---- compact helpers used by generated version tables ----

	/** Registers a legacy (single id space) packet; spec is a {@link DefinedPacket} field list. */
	protected Packet reg(PacketType type, int id, String spec) {
		Packet p = new DefinedPacket(type, id, spec);
		register(p);
		return p;
	}

	/** Registers a 1.7+ packet in one state/direction's id space. */
	protected Packet reg(String state, String flow, PacketType type, int id, String spec) {
		DefinedPacket p = new DefinedPacket(type, id, spec);
		p.modern = true;
		p.state = state;
		p.flow = flow;
		register(p);
		return p;
	}
}
