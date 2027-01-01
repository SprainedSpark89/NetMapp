import java.nio.ByteBuffer;
import java.util.List;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketSession;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.ParsedPacket;
import io.github.SprainedSpark89.netmapp.version.base.Utils;
import io.github.SprainedSpark89.netmapp.version.base.VersionRegisterHook;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.translation.Proxy;

public final class ClassicMovementTest {
	private static final String PLAY = PacketSession.PLAY;
	private static final String SERVERBOUND = Packet.SERVERBOUND;

	public static void main(String[] args) {
		new VersionRegisterHook().registerVersions();
		Versions classic = version("c0.0.15a");
		for (String name : List.of("a1.2.6", "b1.0", "b1.6-tb3", "b1.8-pre1", "1.2.1")) {
			testLegacyMovement(version(name), classic);
		}
		testModernMovement(version("26.2"), classic);
		System.out.println("Classic movement checks passed");
	}

	private static void testLegacyMovement(Versions client, Versions classic) {
		Proxy proxy = new Proxy();
		proxy.getWorldSession().setOffset(2, 3, -1);
		ByteBuffer look = ByteBuffer.allocate(10).put((byte) 12).putFloat(90).putFloat(-45).put((byte) 1).flip();
		ParsedPacket noPosition = translate(proxy, client, classic, look);
		require(noPosition != null && noPosition.consumed, client.version + ": look before position must be buffered");

		ByteBuffer position = ByteBuffer.allocate(34).put((byte) 11)
				.putDouble(12.25).putDouble(7).putDouble(8.62).putDouble(5.5).put((byte) 1).flip();
		expectClassicPosition(classic, translate(proxy, client, classic, position), 328, 179, 208, -64, -32);

		ByteBuffer ground = ByteBuffer.wrap(new byte[] { 10, 1 });
		expectClassicPosition(classic, translate(proxy, client, classic, ground), 328, 179, 208, -64, -32);

		ByteBuffer combined = ByteBuffer.allocate(42).put((byte) 13).putDouble(13).putDouble(8)
				.putDouble(9.62).putDouble(5).putFloat(180).putFloat(45).put((byte) 0).flip();
		expectClassicPosition(classic, translate(proxy, client, classic, combined), 352, 211, 192, 0, 32);
	}

	private static void testModernMovement(Versions client, Versions classic) {
		Packet move = client.getPacket(PacketType.playerMovePositionAndAngles, PLAY, SERVERBOUND);
		byte[] wire = new PacketSession(client, null).encode(move, List.of(10.25, 4.0, 6.5, 90.0F, -45.0F, (byte) 1));
		expectClassicPosition(classic, translate(new Proxy(), client, classic, ByteBuffer.wrap(wire)),
				328, 179, 208, -64, -32);
	}

	private static ParsedPacket translate(Proxy proxy, Versions client, Versions classic, ByteBuffer wire) {
		PacketSession source = new PacketSession(client, null);
		source.state = PLAY;
		ParsedPacket packet = source.read(wire, SERVERBOUND);
		require(packet != null && packet.packet != null && !wire.hasRemaining(), client.version + ": invalid fixture");
		return proxy.translate(packet, client, classic, PLAY, SERVERBOUND);
	}

	private static void expectClassicPosition(Versions classic, ParsedPacket translated,
			int x, int y, int z, int yaw, int pitch) {
		require(translated != null && translated.packet != null
				&& translated.packet.packetType == PacketType.entityTeleport, "Expected Classic movement");
		ByteBuffer wire = ByteBuffer.wrap(new PacketSession(classic, null).encode(translated));
		require(wire.remaining() == 10 && wire.get() == 8 && wire.get() == -1, "Invalid Classic movement header");
		require(wire.getShort() == x && wire.getShort() == y && wire.getShort() == z, "Wrong Classic position");
		require(wire.get() == yaw && wire.get() == pitch, "Wrong Classic look angles");
	}

	private static Versions version(String name) {
		Versions version = Utils.getVersionByName(name);
		require(version != null, "Missing version: " + name);
		return version;
	}

	private static void require(boolean condition, String message) {
		if (!condition) throw new AssertionError(message);
	}
}
