import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketSession;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.ParsedPacket;
import io.github.SprainedSpark89.netmapp.version.base.Utils;
import io.github.SprainedSpark89.netmapp.version.base.VersionRegisterHook;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.translation.Proxy;

public final class ClassicInteractionTest {
	private static final String PLAY = PacketSession.PLAY;
	private static final String SERVERBOUND = Packet.SERVERBOUND;

	public static void main(String[] args) {
		new VersionRegisterHook().registerVersions();
		Versions classic = version("c0.0.15a");
		for (boolean direct : List.of(false, true)) {
			for (String label : List.of("a1.2.6", "b1.0", "b1.6-tb3", "b1.8-pre1", "1.2.1")) {
				testLegacyUse(version(label), classic, direct);
			}
		}
		testClassicRemoval(classic);
		System.out.println("Classic interaction checks passed");
	}

	private static void testLegacyUse(Versions source, Versions classic, boolean direct) {
		Proxy proxy = new Proxy(null, direct);
		proxy.getWorldSession().setOffset(2, 3, -1);
		expectConsumed(translate(proxy, source, classic, legacyUse(source, -1, 5, 0)), source, "empty hand");
		expectConsumed(translate(proxy, source, classic, legacyUse(source, 0, 5, 1)), source, "air");
		expectConsumed(translate(proxy, source, classic, legacyUse(source, 1, -1, 1)), source, "use in air");
		expectConsumed(translate(proxy, source, classic, legacyUse(source, 257, 5, 1)), source, "tool");
		expectUse(classic, translate(proxy, source, classic, legacyUse(source, 1, 5, 1)), 7, 4, 7, 1, 1);
		Packet packet = source.getPacket(PacketType.playerUse, PLAY, SERVERBOUND);
		if (packet.argsDesc.contains("count")) {
			expectConsumed(translate(proxy, source, classic, legacyUse(source, 1, 5, 0)), source, "zero stack");
		}
	}

	private static void testClassicRemoval(Versions classic) {
		byte[] remove = { 5, 0, 8, 0, 7, 0, 6, 0, 1 };
		expectUse(classic, translate(new Proxy(), classic, classic, remove), 8, 7, 6, 0, 1);
	}

	private static byte[] legacyUse(Versions source, int held, int face, int count) {
		Packet packet = source.getPacket(PacketType.playerUse, PLAY, SERVERBOUND);
		List<Object> values = new ArrayList<>();
		for (String field : packet.argsDesc) {
			switch (field) {
			case "x": values.add(8); break;
			case "y": values.add((byte) 7); break;
			case "z": values.add(6); break;
			case "face": values.add((byte) face); break;
			case "itemId":
			case "blockId": values.add((short) held); break;
			case "count": values.add((byte) count); break;
			case "damage": values.add((short) 0); break;
			case "nbt": values.add(null); break;
			default: throw new AssertionError("Unexpected " + source.version + " field: " + field);
			}
		}
		return new PacketSession(source, null).encode(packet, values);
	}

	private static ParsedPacket translate(Proxy proxy, Versions source, Versions classic, byte[] raw) {
		ByteBuffer wire = ByteBuffer.wrap(raw);
		ParsedPacket use = new PacketSession(source, null).read(wire, SERVERBOUND);
		require(use != null && use.packet != null && !wire.hasRemaining(), source.version + ": invalid fixture");
		return proxy.translate(use, source, classic, PLAY, SERVERBOUND);
	}

	private static void expectConsumed(ParsedPacket packet, Versions source, String action) {
		require(packet != null && packet.consumed && packet.packet == null,
				source.version + ": " + action + " must not send a Classic block edit");
	}

	private static void expectUse(Versions classic, ParsedPacket packet, int x, int y, int z, int action, int block) {
		require(packet != null && packet.packet != null && packet.packet.packetType == PacketType.playerUse,
				"Expected Classic block edit");
		ByteBuffer wire = ByteBuffer.wrap(new PacketSession(classic, null).encode(packet));
		require(wire.remaining() == 9 && wire.get() == 5, "Invalid Classic block edit header");
		require(wire.getShort() == x && wire.getShort() == y && wire.getShort() == z, "Wrong Classic coordinates");
		require(wire.get() == action && wire.get() == block, "Wrong Classic block edit action or block");
	}

	private static Versions version(String label) {
		Versions version = Utils.getVersionByName(label);
		require(version != null, "Missing version: " + label);
		return version;
	}

	private static void require(boolean condition, String message) {
		if (!condition) throw new AssertionError(message);
	}
}
