import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

import io.github.SprainedSpark89.netmapp.NetMapp;
import io.github.SprainedSpark89.netmapp.NetMappConfig;
import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketCodec;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.Utils;
import io.github.SprainedSpark89.netmapp.version.base.VersionRegisterHook;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

/**
 * End-to-end checks for the proxy's connection lifecycle: when either side sends a disconnect,
 * the proxy forwards it if the other side understands it and then closes both sockets instead of
 * leaving old clients (like a1.2.6) hanging on an open connection.
 *
 * <p>Compile with {@code javac -d out -sourcepath src tests/ConnectionLifecycleTest.java}.
 */
public final class ConnectionLifecycleTest {
	private static final String USERNAME = "Tester";
	private static final int TIMEOUT_MS = 5000;

	public static void main(String[] args) throws Exception {
		new VersionRegisterHook().registerVersions();
		testTerminalPacketTypes();
		testAlphaClientQuitClosesBothSockets();
		testAlphaServerKickClosesBothSockets();
		testClassicClientKickedWithoutDisconnectPacketClosesSocket();
		System.out.println("Connection lifecycle checks passed");
		System.exit(0);
	}

	private static void testTerminalPacketTypes() {
		require(PacketType.disconnect.endsConnection(), "disconnect should end the connection");
		require(PacketType.loginFail.endsConnection(), "loginFail should end the connection");
		require(!PacketType.chatMessage.endsConnection(), "chatMessage should not end the connection");
		require(!PacketType.keepAlive.endsConnection(), "keepAlive should not end the connection");
	}

	/** a1.2.6 sends a 0xFF "Quitting" packet when the player leaves the game and then waits. */
	private static void testAlphaClientQuitClosesBothSockets() throws Exception {
		Versions alpha = Utils.getVersionByName("a1.2.6");
		byte[] handshake = handshakeFrame(alpha);
		byte[] login = alphaLoginFrame(alpha);
		byte[] quit = disconnectFrame(alpha, "Quitting");

		try (ServerSocket targetServer = new ServerSocket(0, 50, InetAddress.getByName("127.0.0.1"))) {
			AtomicReference<Throwable> targetFailure = new AtomicReference<Throwable>();
			java.util.concurrent.CountDownLatch loginForwarded = new java.util.concurrent.CountDownLatch(1);
			Thread targetThread = new Thread(() -> {
				try (Socket target = targetServer.accept()) {
					target.setSoTimeout(TIMEOUT_MS);
					InputStream in = target.getInputStream();
					byte[] forwardedLogin = readExactly(in, handshake.length + login.length);
					require(forwardedLogin.length == handshake.length + login.length, "expected bridged login bytes");
					loginForwarded.countDown();
					byte[] forwardedQuit = readExactly(in, quit.length);
					require(Arrays.equals(forwardedQuit, quit), "client quit packet was not forwarded to the target");
					require(in.read() == -1, "proxy did not close the target side after the client quit");
				} catch (Throwable t) {
					targetFailure.set(t);
					loginForwarded.countDown();
				}
			}, "lifecycle-quit-target");
			targetThread.start();

			NetMapp proxy = startProxy(targetServer.getLocalPort());
			try (Socket client = connect(proxy)) {
				client.setSoTimeout(TIMEOUT_MS);
				OutputStream out = client.getOutputStream();
				InputStream in = client.getInputStream();
				out.write(handshake);
				out.flush();
				readHandshakeReply(in);
				out.write(login);
				out.flush();
				// Real clients wait for the login reply (here: the target receiving the login)
				// before they can quit, so don't let the two packets share one buffer.
				require(loginForwarded.await(TIMEOUT_MS, java.util.concurrent.TimeUnit.MILLISECONDS),
						"login was not forwarded to the target");
				out.write(quit);
				out.flush();
				require(in.read() == -1, "proxy did not close the client side after the client quit");
			} finally {
				stopProxy(proxy);
			}
			targetThread.join(TIMEOUT_MS + 2000L);
			require(!targetThread.isAlive(), "target side stayed open after the client quit");
			if (targetFailure.get() != null) throw new AssertionError("target side failed", targetFailure.get());
		}
	}

	/** Server kicks an a1.2.6 client; both sockets must close even if the client never hangs up. */
	private static void testAlphaServerKickClosesBothSockets() throws Exception {
		Versions alpha = Utils.getVersionByName("a1.2.6");
		byte[] handshake = handshakeFrame(alpha);
		byte[] login = alphaLoginFrame(alpha);
		byte[] kick = disconnectFrame(alpha, "Kicked");

		try (ServerSocket targetServer = new ServerSocket(0, 50, InetAddress.getByName("127.0.0.1"))) {
			AtomicReference<Throwable> targetFailure = new AtomicReference<Throwable>();
			Thread targetThread = new Thread(() -> {
				try (Socket target = targetServer.accept()) {
					target.setSoTimeout(TIMEOUT_MS);
					InputStream in = target.getInputStream();
					OutputStream out = target.getOutputStream();
					readExactly(in, handshake.length + login.length);
					out.write(kick);
					out.flush();
					// Deliberately keep the target socket open; the proxy must close its side
					// after forwarding the disconnect, not wait for the target server to do it.
					require(in.read() == -1, "proxy did not close the target side after the kick");
				} catch (Throwable t) {
					targetFailure.set(t);
				}
			}, "lifecycle-kick-target");
			targetThread.start();

			NetMapp proxy = startProxy(targetServer.getLocalPort());
			try (Socket client = connect(proxy)) {
				client.setSoTimeout(TIMEOUT_MS);
				OutputStream out = client.getOutputStream();
				InputStream in = client.getInputStream();
				out.write(handshake);
				out.flush();
				readHandshakeReply(in);
				out.write(login);
				out.flush();
				byte[] received = readUntilEof(in);
				require(Arrays.equals(received, kick), "client did not receive the translated kick before EOF");
			} finally {
				stopProxy(proxy);
			}
			targetThread.join(TIMEOUT_MS + 2000L);
			require(!targetThread.isAlive(), "target side stayed open after the kick");
			if (targetFailure.get() != null) throw new AssertionError("target side failed", targetFailure.get());
		}
	}

	/**
	 * c0.0.15a has no disconnect packet; a kick can only be delivered by closing the socket.
	 * The proxy must still close the target side and not warn-and-linger.
	 */
	private static void testClassicClientKickedWithoutDisconnectPacketClosesSocket() throws Exception {
		Versions classic = Utils.getVersionByName("c0.0.15a");
		Versions alpha = Utils.getVersionByName("a1.2.6");
		Packet classicLogin = classic.getPacket(PacketType.login);
		require(classicLogin != null, "missing classic login packet");
		byte[] login = new io.github.SprainedSpark89.netmapp.version.base.PacketSession(classic, null)
				.encode(classicLogin, Collections.singletonList(String.format("%-64s", USERNAME)));
		byte[] kick = disconnectFrame(alpha, "Kicked");

		try (ServerSocket targetServer = new ServerSocket(0, 50, InetAddress.getByName("127.0.0.1"))) {
			AtomicReference<Throwable> targetFailure = new AtomicReference<Throwable>();
			Thread targetThread = new Thread(() -> {
				try (Socket target = targetServer.accept()) {
					target.setSoTimeout(TIMEOUT_MS);
					InputStream in = target.getInputStream();
					OutputStream out = target.getOutputStream();
					require(in.read() >= 0, "expected the translated classic login at the target");
					out.write(kick);
					out.flush();
					// No disconnect packet exists in c0.0.15a, but the proxy still has to hang up
					// on the target after deciding the session is over. Drain any leftover login
					// bytes still in flight first.
					readUntilEof(in);
				} catch (Throwable t) {
					targetFailure.set(t);
				}
			}, "lifecycle-classic-kick-target");
			targetThread.start();

			NetMapp proxy = startProxy(targetServer.getLocalPort(), "a1.2.6");
			try (Socket client = connect(proxy)) {
				client.setSoTimeout(TIMEOUT_MS);
				OutputStream out = client.getOutputStream();
				InputStream in = client.getInputStream();
				out.write(login);
				out.flush();
				byte[] received = readUntilEof(in);
				require(received.length == 0, "c0.0.15a client should just see EOF, got " + received.length + " bytes");
			} finally {
				stopProxy(proxy);
			}
			targetThread.join(TIMEOUT_MS + 2000L);
			require(!targetThread.isAlive(), "target side stayed open after the classic kick");
			if (targetFailure.get() != null) throw new AssertionError("target side failed", targetFailure.get());
		}
	}

	private static NetMapp startProxy(int targetPort) throws IOException {
		return startProxy(targetPort, "a1.2.6");
	}

	private static NetMapp startProxy(int targetPort, String proxyVersion) throws IOException {
		NetMappConfig config = new NetMappConfig();
		NetMappConfig.Listener listener = new NetMappConfig.Listener();
		listener.name = "lifecycle";
		listener.bindAddress = "127.0.0.1";
		listener.port = 0;
		listener.protocol = "tcp";
		listener.proxyHost = "127.0.0.1";
		listener.proxyPort = targetPort;
		listener.proxyVersion = proxyVersion;
		listener.directTranslation = false;
		config.listeners.add(listener);
		if (!Boolean.getBoolean("lifecycle.debug")) java.util.logging.Logger.getLogger("NetMapp").setLevel(Level.OFF);
		return new NetMapp(config);
	}

	private static Socket connect(NetMapp proxy) throws IOException {
		int port = ((InetSocketAddress) proxy.serverChannels.get(0).getLocalAddress()).getPort();
		return new Socket("127.0.0.1", port);
	}

	private static void stopProxy(NetMapp proxy) {
		try {
			proxy.stop();
			for (java.nio.channels.ServerSocketChannel channel : proxy.serverChannels) {
				try {
					channel.close();
				} catch (IOException ignored) {
				}
			}
		} catch (RuntimeException ignored) {
		}
	}

	private static byte[] handshakeFrame(Versions version) {
		Packet handshake = version.getPacket(PacketType.handshake);
		require(handshake != null, "missing alpha handshake packet");
		return PacketCodec.frame(handshake, Collections.singletonList(USERNAME), -1);
	}

	private static byte[] alphaLoginFrame(Versions version) {
		Packet login = version.getPacket(PacketType.login);
		require(login != null, "missing alpha login packet");
		List<Object> values = Arrays.<Object>asList(Integer.valueOf(version.protocolNumber), USERNAME, "", Long.valueOf(0L),
				Byte.valueOf((byte) 0));
		return PacketCodec.frame(login, values, -1);
	}

	private static byte[] disconnectFrame(Versions version, String reason) {
		Packet disconnect = version.getPacket(PacketType.disconnect);
		require(disconnect != null, "missing alpha disconnect packet");
		return PacketCodec.frame(disconnect, Collections.singletonList(reason), -1);
	}

	private static void readHandshakeReply(InputStream in) throws IOException {
		byte[] buf = new byte[64];
		int n = in.read(buf);
		require(n > 0, "proxy did not answer the legacy handshake");
	}

	private static byte[] readExactly(InputStream in, int length) throws IOException {
		byte[] out = new byte[length];
		int offset = 0;
		while (offset < length) {
			int n = in.read(out, offset, length - offset);
			if (n < 0) throw new EOFException("EOF after " + offset + "/" + length + " bytes");
			offset += n;
		}
		return out;
	}

	private static byte[] readUntilEof(InputStream in) throws IOException {
		java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
		byte[] buf = new byte[256];
		try {
			while (true) {
				int n = in.read(buf);
				if (n < 0) return out.toByteArray();
				out.write(buf, 0, n);
			}
		} catch (SocketTimeoutException e) {
			throw new AssertionError("timed out waiting for the proxy to close the connection", e);
		}
	}

	private static void require(boolean condition, String message) {
		if (!condition) throw new AssertionError(message);
	}
}
