import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketInspector;
import io.github.SprainedSpark89.netmapp.version.base.PacketSession;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.ParsedPacket;
import io.github.SprainedSpark89.netmapp.version.base.ProtocolFeatures;
import io.github.SprainedSpark89.netmapp.version.base.Utils;
import io.github.SprainedSpark89.netmapp.version.base.VersionRegisterHook;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.translation.Proxy;

/** Compile with {@code javac -d out -sourcepath src tests/ClassicPlayerTranslationTest.java}. */
public final class ClassicPlayerTranslationTest {
	private static final String CLIENTBOUND = Packet.CLIENTBOUND;
	private static final String PLAY = PacketSession.PLAY;
	private static final byte PLAYER_ID = 5;

	public static void main(String[] args) {
		new VersionRegisterHook().registerVersions();
		Versions classic = Utils.getVersionByName("c0.0.15a");
		ParsedPacket spawn = classicPacket(classic, true, 10 * 32 + 51, 64, -32);
		ParsedPacket move = classicPacket(classic, false, 11 * 32 + 51, 96, 16);
		testLegacyPlayers(classic, spawn, move);
		testModernPlayer(classic, move);
		testNativeClassicPlayer(classic, spawn, move);
		testAlphaCameraSpawn(classic);
		testClassicLoginReply(classic);
		testModernClassicLogin(classic);
		testClassicBlockUpdate(classic);
		testClassicAbilityLimits(classic);
		testOldServerHealth();
		System.out.println("Classic player translation checks passed");
	}

	private static void testClassicLoginReply(Versions classic) {
		Packet login = classic.getPacket(PacketType.login, PLAY, CLIENTBOUND);
		require(login != null, "Missing classic login packet");
		byte[] raw = new PacketSession(classic, null)
				.encode(login, Collections.singletonList(String.format("%-64s", "ClassicPlayer")));
		ParsedPacket source = read(classic, ByteBuffer.wrap(raw));
		for (String label : List.of("a1.2.6", "b1.0", "b1.7.3", "1.2.1")) {
			Versions target = Utils.getVersionByName(label);
			Proxy proxy = fullProxy();
			ParsedPacket translated = proxy.translate(source, classic, target, PLAY, CLIENTBOUND);
			ParsedPacket reply = roundTrip(target, translated);
			require(reply.packet.packetType == PacketType.login, label + " login reply type");
			// Classic self id is -1/255 while its first remote player id is 0; legacy clients read
			// this first field as their own entity id, so it must not collide with id 0.
			expect(reply, "protocolOrPlayerId", 255);

			ParsedPacket remoteSpawn = classicPacket(classic, (byte) 0, true, 64, 0, 0);
			ParsedPacket spawn = roundTrip(target,
					proxy.translate(remoteSpawn, classic, target, PLAY, CLIENTBOUND));
			require(spawn.packet.packetType == PacketType.addPlayer, label + " remote spawn type");
			expect(spawn, "id", 0);
		}
	}

	private static void testModernClassicLogin(Versions classic) {
		Packet login = classic.getPacket(PacketType.login, PLAY, CLIENTBOUND);
		byte[] raw = new PacketSession(classic, null)
				.encode(login, Collections.singletonList(String.format("%-64s", "ClassicPlayer")));
		ParsedPacket source = read(classic, ByteBuffer.wrap(raw));
		for (String label : List.of("1.7.10", "26.2")) {
			ParsedPacket join = null;
			for (ParsedPacket packet : fullProxy().bridgeLegacyLoginReplyToModern(source, Utils.getVersionByName(label))) {
				if (packet.packet.packetType == PacketType.login) join = packet;
			}
			require(join != null, label + " needs a join packet");
			// Classic numbers other players from 0, so the client must not be 0 or 1.
			expect(join, "id", 255);
		}
	}

	private static void testClassicBlockUpdate(Versions classic) {
		ByteBuffer bytes = ByteBuffer.allocate(8);
		bytes.put((byte) 6).putShort((short) 1).putShort((short) 2).putShort((short) 3).put((byte) 17).flip();
		ParsedPacket source = read(classic, bytes);
		for (String label : List.of("a1.2.6", "b1.0")) {
			Versions target = Utils.getVersionByName(label);
			ParsedPacket update = roundTrip(target,
					fullProxy().translate(source, classic, target, PLAY, CLIENTBOUND));
			require(update.packet.packetType == PacketType.blockUpdate, label + " block update type");
			// Classic log id 17 is alpha/beta wood id 17, not alpha TNT id 46.
			expect(update, "blockId", 17);
			expect(update, "metadata", 0);
		}
		Versions target1132 = Utils.getVersionByName("1.13.2");
		ParsedPacket update1132 = roundTrip(target1132,
				fullProxy().translate(source, classic, target1132, PLAY, CLIENTBOUND));
		expect(update1132, "blockState", 73); // oak_log in 1.13.2
		Versions target262 = Utils.getVersionByName("26.2");
		ParsedPacket update262 = roundTrip(target262,
				fullProxy().translate(source, classic, target262, PLAY, CLIENTBOUND));
		expect(update262, "blockState", 137); // oak_log in 26.2
	}

	private static void testClassicAbilityLimits(Versions classic) {
		ParsedPacket spawn = classicPacket(classic, (byte) -1, true, 64, 0, 0);
		for (String label : List.of("b1.8-pre1", "1.2.1", "1.7.10", "26.2", "26.4.1")) {
			Versions target = Utils.getVersionByName(label);
			ParsedPacket teleport = fullProxy().translate(spawn, classic, target, PLAY, CLIENTBOUND);
			require(teleport.followUps != null, label + " should limit abilities on spawn");
			ParsedPacket health = null;
			for (ParsedPacket followUp : teleport.followUps) {
				ParsedPacket sent = roundTrip(target, followUp);
				if (sent.packet.packetType == PacketType.playerHealth) health = sent;
			}
			require(health != null, label + " should receive a food level");
			expect(health, "hunger", 6);
		}
		// Clients from before hunger and flight have nothing to limit.
		Versions alpha = Utils.getVersionByName("a1.2.6");
		ParsedPacket teleport = fullProxy().translate(spawn, classic, alpha, PLAY, CLIENTBOUND);
		require(teleport.followUps == null || teleport.followUps.isEmpty(), "a1.2.6 needs no ability limits");
	}

	private static void testOldServerHealth() {
		Versions server = Utils.getVersionByName("a1.2.6");
		ByteBuffer bytes = ByteBuffer.allocate(2);
		bytes.put((byte) 8).put((byte) 15).flip();
		ParsedPacket source = read(server, bytes);
		for (String label : List.of("b1.8-pre1", "26.2")) {
			Versions target = Utils.getVersionByName(label);
			ParsedPacket health = roundTrip(target,
					fullProxy().translate(source, server, target, PLAY, CLIENTBOUND));
			expect(health, "hunger", 6);
		}
	}

	private static Proxy fullProxy() {
		return new Proxy(ProtocolFeatures.defaults(), false);
	}

	private static void testLegacyPlayers(Versions classic, ParsedPacket spawn, ParsedPacket move) {
		for (String label : List.of("a1.2.6", "b1.0", "b1.6-tb3", "b1.8-pre1", "1.2.1", "1.7.10")) {
			Versions target = Utils.getVersionByName(label);
			require(target != null, "Missing test version " + label);
			Proxy proxy = new Proxy();
			proxy.getWorldSession().setOffset(2, 3, -1);
			ParsedPacket legacySpawn = roundTrip(target, proxy.translate(spawn, classic, target, PLAY, CLIENTBOUND));
			require(legacySpawn.packet.packetType == PacketType.addPlayer, label + " spawn type");
			expect(legacySpawn, "id", PLAYER_ID);
			expect(legacySpawn, "x", 6 * 32);
			expect(legacySpawn, "y", 13 * 32);
			expect(legacySpawn, "z", 7 * 32);
			expect(legacySpawn, "yaw", (byte) 192);
			expect(legacySpawn, "pitch", -32);

			ParsedPacket legacyMove = roundTrip(target, proxy.translate(move, classic, target, PLAY, CLIENTBOUND));
			require(legacyMove.packet.packetType == PacketType.entityTeleport, label + " move type");
			expect(legacyMove, "id", PLAYER_ID);
			expect(legacyMove, "y", 14 * 32);
			expect(legacyMove, "yaw", (byte) 224);
			expect(legacyMove, "pitch", 16);
		}
	}

	private static void testModernPlayer(Versions classic, ParsedPacket move) {
		Versions modern = Utils.getVersionByName("26.2");
		Proxy proxy = new Proxy();
		// Use a legitimate eye height with low bits 16. The remote spawn and teleport must agree.
		ParsedPacket halfUnitSpawn = classicPacket(classic, true, 10 * 32 + 16, 64, -32);
		ParsedPacket info = proxy.translate(halfUnitSpawn, classic, modern, PLAY, CLIENTBOUND);
		require(info.packet.packetType == PacketType.playerInfoUpdate, "Profile must precede spawn");
		require(info.followUps != null && info.followUps.size() == 2, "Relay must send spawn then head rotation");
		ParsedPacket modernSpawn = roundTrip(modern, info.followUps.get(0));
		require(modernSpawn.packet.packetType == PacketType.addEntity, "Expected Add Entity");
		expect(modernSpawn, "id", PLAYER_ID);
		expect(modernSpawn, "y", (10 * 32 + 16 - 51) / 32.0);
		expect(modernSpawn, "yRot", (byte) 192);
		expect(modernSpawn, "xRot", -32);
		expectHead(modern, info.followUps.get(1), (byte) 192);

		ParsedPacket lookUp = classicPacket(classic, false, 10 * 32 + 16, 96, -32);
		ParsedPacket teleport = proxy.translate(lookUp, classic, modern, PLAY, CLIENTBOUND);
		ParsedPacket decoded = roundTrip(modern, teleport);
		expect(decoded, "id", PLAYER_ID);
		expect(decoded, "y", (10 * 32 + 16 - 51) / 32.0);
		expect(decoded, "yaw", 315);
		expect(decoded, "pitch", -45);
		expectHead(modern, teleport.followUps.get(0), (byte) 224);

		ParsedPacket lookDown = roundTrip(modern, proxy.translate(move, classic, modern, PLAY, CLIENTBOUND));
		expect(lookDown, "y", 11);
		expect(lookDown, "pitch", 22.5);
	}

	private static void testNativeClassicPlayer(Versions classic, ParsedPacket spawn, ParsedPacket move) {
		Proxy proxy = new Proxy();
		ParsedPacket spawnOut = roundTrip(classic, proxy.translate(spawn, classic, classic, PLAY, CLIENTBOUND));
		expect(spawnOut, "y", 10 * 32 + 51);
		expect(spawnOut, "yaw", 64);
		ParsedPacket moveOut = roundTrip(classic, proxy.translate(move, classic, classic, PLAY, CLIENTBOUND));
		expect(moveOut, "y", 11 * 32 + 51);
		expect(moveOut, "yaw", 96);
	}

	private static void testAlphaCameraSpawn(Versions classic) {
		Versions alpha = Utils.getVersionByName("a1.2.6");
		Proxy proxy = new Proxy();
		// The Classic client centers its 1.8-block bounding box on this spawn Y.
		ParsedPacket spawn = classicPacket(classic, (byte) -1, true, 4 * 32 + 28, 64, 0);
		ParsedPacket teleport = roundTrip(alpha, proxy.translate(spawn, classic, alpha, PLAY, CLIENTBOUND));
		require(teleport.packet.packetType == PacketType.playerMovePositionAndAngles, "Expected self teleport");
		expect(teleport, "minY", 4.0 + 1.62F);
		expect(teleport, "y", 4);

		// Some Classic servers send the spawn block center instead.
		ParsedPacket blockCenter = classicPacket(classic, (byte) -1, true, 4 * 32 + 16, 64, 0);
		ParsedPacket blockCenterTeleport = roundTrip(alpha, proxy.translate(blockCenter, classic, alpha, PLAY, CLIENTBOUND));
		expect(blockCenterTeleport, "minY", 4.0 + 1.62F);
		expect(blockCenterTeleport, "y", 4);
	}

	private static ParsedPacket classicPacket(Versions classic, boolean spawn, int y, int yaw, int pitch) {
		return classicPacket(classic, PLAYER_ID, spawn, y, yaw, pitch);
	}

	private static ParsedPacket classicPacket(Versions classic, byte id, boolean spawn, int y, int yaw, int pitch) {
		ByteBuffer bytes = ByteBuffer.allocate(spawn ? 74 : 10);
		bytes.put((byte) (spawn ? 7 : 8)).put(id);
		if (spawn) {
			bytes.put(String.format("%-64s", "ClassicPlayer").getBytes(StandardCharsets.US_ASCII));
		}
		bytes.putShort((short) (4 * 32)).putShort((short) y).putShort((short) (8 * 32));
		bytes.put((byte) yaw).put((byte) pitch).flip();
		return read(classic, bytes);
	}

	private static ParsedPacket roundTrip(Versions version, ParsedPacket packet) {
		require(packet != null && packet.packet != null, "Missing translated packet for " + version.version);
		return read(version, ByteBuffer.wrap(new PacketSession(version, null).encode(packet)));
	}

	private static ParsedPacket read(Versions version, ByteBuffer bytes) {
		PacketSession session = new PacketSession(version, null);
		session.state = PLAY;
		ParsedPacket packet = session.read(bytes, CLIENTBOUND);
		require(packet != null && packet.packet != null && !bytes.hasRemaining(), "Invalid " + version.version + " frame");
		return packet;
	}

	private static void expectHead(Versions version, ParsedPacket head, byte yaw) {
		ParsedPacket decoded = roundTrip(version, head);
		require(decoded.packet.packetType == PacketType.entityHeadAngles, "Expected Rotate Head");
		expect(decoded, "id", PLAYER_ID);
		expect(decoded, "headYaw", yaw);
	}

	private static void expect(ParsedPacket packet, String field, double expected) {
		List<Object> values = PacketInspector.fields(packet).get(field);
		require(values != null && values.size() == 1 && values.get(0) instanceof Number
				&& ((Number) values.get(0)).doubleValue() == expected,
				packet.packet.ownerVersion.version + " " + packet.packet.packetType + "." + field
						+ ": expected " + expected + ", got " + values);
	}

	private static void require(boolean condition, String message) {
		if (!condition) throw new AssertionError(message);
	}
}
