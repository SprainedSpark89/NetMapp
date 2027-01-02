/**
 * 
 */
package io.github.SprainedSpark89.netmapp;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.crypto.SecretKey;

import io.github.SprainedSpark89.netmapp.version.base.DefinedPacket;
import io.github.SprainedSpark89.netmapp.version.base.LegacyEncryption;
import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketCodec;
import io.github.SprainedSpark89.netmapp.version.base.PacketHandler;
import io.github.SprainedSpark89.netmapp.version.base.PacketInspector;
import io.github.SprainedSpark89.netmapp.version.base.PacketListener;
import io.github.SprainedSpark89.netmapp.version.base.PacketSession;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.ParsedPacket;
import io.github.SprainedSpark89.netmapp.version.base.ServerSimulator;
import io.github.SprainedSpark89.netmapp.version.base.Utils;
import io.github.SprainedSpark89.netmapp.version.base.VersionDetector;
import io.github.SprainedSpark89.netmapp.version.base.VersionRegisterHook;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.translation.Proxy;

/**
 * NetMapp's proxy server. One unified connection loop handles classic, alpha, beta and 1.7+
 * clients: it detects the client version from the first login/handshake packet, then translates
 * packets through {@link PacketSession} / {@link Proxy} to the configured target server.
 * {@code directTranslation=true} selects the structural-only direct proxy, while
 * {@code directTranslation=false} selects the full content/registry translation proxy.
 * Listeners (ports, bind addresses, protocols and allowed network types) come from
 * {@link NetMappConfig}.
 */
public class NetMapp {

	public final NetMappConfig config;
	public final List<ServerSocketChannel> serverChannels = new ArrayList<ServerSocketChannel>();
	public volatile boolean isRunning;
	public Logger log;
	public static List<Thread> networkingThreads = new ArrayList<Thread>();
	private final AtomicInteger clientIds = new AtomicInteger();
	private final AtomicInteger threadIds = new AtomicInteger();

	/**
	 * @param args optional config overrides: --config &lt;file&gt; --port &lt;port&gt; --bind &lt;address&gt; --protocol &lt;tcp&gt;
	 * @throws IOException
	 */
	public static void main(String[] args) throws IOException {
		System.out.println("Creating New Instance...");
		new NetMapp(NetMappConfig.load(args));
	}

	/** Loads the default config file ({@code netmapp.properties}) when present, otherwise defaults. */
	public NetMapp() throws IOException {
		this(NetMappConfig.load(new String[0]));
	}

	public NetMapp(NetMappConfig config) throws IOException {
		this.config = config;
		log = Logger.getLogger("NetMapp");
		synchronized (Utils.versionList) {
			if (Utils.versionList.isEmpty()) {
				(new VersionRegisterHook()).registerVersions();
			}
		}
		for (NetMappConfig.Listener listener : config.listeners) {
			startListener(listener);
		}
	}

	/** Opens one TCP listener from the config and starts its accept thread. */
	public void startListener(NetMappConfig.Listener listener) throws IOException {
		if (listener.protocol == null || !"tcp".equalsIgnoreCase(listener.protocol)) {
			throw new IOException("Unsupported protocol '" + listener.protocol + "' for listener " + listener.name + " (only tcp is supported)");
		}
		ServerSocketChannel server = ServerSocketChannel.open();
		server.socket().bind(new InetSocketAddress(listener.bindAddress, listener.port));
		serverChannels.add(server);
		log.info("Listener " + listener.name + ": " + listener.bindAddress + ":" + listener.port + " ("
				+ listener.protocol + ", types=" + (listener.networkTypes.isEmpty() ? "all" : listener.networkTypes)
				+ ", " + (listener.directTranslation ? "direct" : "full") + " proxy -> "
				+ listener.proxyHost + ":" + listener.proxyPort + " as " + listener.proxyVersion
				+ ")");

		isRunning = true;
		Thread acceptThread = new Thread(() -> {
			while (isRunning && server.isOpen()) {
				try {
					SocketChannel channel = server.accept();
					if (channel == null) {
						Thread.sleep(50);
						continue;
					}
					int id = clientIds.incrementAndGet();
					log.info("Got Connection! " + channel.getRemoteAddress() + " on " + listener.name);
					Thread clientThread = new Thread(() -> handleClient(channel, listener), "NetMapp-Client-" + listener.name + "-" + id);
					synchronized (networkingThreads) {
						networkingThreads.add(clientThread);
					}
					clientThread.start();
				} catch (IOException e) {
					if (isRunning) {
						log.log(Level.SEVERE, "Listener " + listener.name + " accept failed", e);
					}
					break;
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					break;
				}
			}
		}, "NetMapp-" + listener.name + "-accept-" + threadIds.incrementAndGet());
		networkingThreads.add(acceptThread);
		acceptThread.start();
	}

	/** Stops all listeners. Open client connections will close when they notice the flag / socket. */
	public void stop() {
		isRunning = false;
		for (ServerSocketChannel server : serverChannels) {
			try {
				server.close();
			} catch (IOException ignored) {
			}
		}
		serverChannels.clear();
	}

	/** Creates the handler used for packets on a new connection. Override to plug in a custom handler. */
	protected PacketHandler createPacketHandler() {
		return new ServerSimulator(config.protocolFeatures);
	}

	/** Creates the proxy used for a connection; {@code directTranslation} enables structural-only mode. */
	protected Proxy createProxy() {
		return createProxy(true);
	}

	/** Creates the proxy with an explicit direct/full-translation mode. */
	protected Proxy createProxy(boolean directTranslation) {
		return new Proxy(config.protocolFeatures, directTranslation);
	}

	/**
	 * Handles one client connection. Every listener goes through the proxy pipeline:
	 * {@code directTranslation=true} uses the structural-only direct proxy, while
	 * {@code directTranslation=false} uses the full translation proxy (content/registry mappings).
	 */
	protected void handleClient(final SocketChannel channel, final NetMappConfig.Listener listener) {
		handleProxyClient(channel, listener);
	}

	private PacketListener createListener(final PacketHandler handler, final SocketChannel channel) {
		return new PacketListener() {
			@Override
			public void onPacket(PacketSession session, ParsedPacket parsed) {
				if (parsed.packet == null) return;
				log.info("[" + session.version.version + "/" + session.state + "] " + parsed.packet.packetType
						+ " (" + parsed.packet.getClass().getSimpleName() + ") -> " + parsed.textDescriptor);
				try {
					handler.parsePackets(parsed, channel, session.version, 0);
				} catch (IOException e) {
					log.log(Level.WARNING, "Handler failed on packet " + parsed.packet.packetType, e);
				}
			}
		};
	}

	// ------------------------------------------------------------------ proxy pipeline (direct and full translation)

	/**
	 * Proxies one client connection to the listener's {@code proxyHost:proxyPort} target server.
	 * Packet values are mapped by canonical field names in both directions; with
	 * {@code directTranslation=false} the full content/registry translation path is active.
	 */
	protected void handleProxyClient(final SocketChannel client, final NetMappConfig.Listener listener) {
		final Versions targetVersion = Utils.getVersionByName(listener.proxyVersion);
		if (targetVersion == null) {
			log.severe("Proxy listener " + listener.name + " has unknown proxyVersion '" + listener.proxyVersion + "'");
			closeQuietly(client);
			return;
		}
		final SocketChannel server;
		try {
			InetSocketAddress target = ProxyTargetResolver.resolve(listener.proxyHost, listener.proxyPort);
			server = SocketChannel.open(target);
			client.configureBlocking(false);
			server.configureBlocking(false);
		} catch (IOException e) {
			log.log(Level.SEVERE, "Proxy listener " + listener.name + " could not connect to " + listener.proxyHost + ":" + listener.proxyPort, e);
			closeQuietly(client);
			return;
		} catch (RuntimeException e) {
			// e.g. UnresolvedAddressException if DNS resolution failed
			log.log(Level.SEVERE, "Proxy listener " + listener.name + " could not resolve/connect to " + listener.proxyHost + ":" + listener.proxyPort, e);
			closeQuietly(client);
			return;
		}
		final Proxy proxy = createProxy(listener.directTranslation);
		proxy.configureClassicView(listener.classicViewRadius, listener.classicViewHeight, listener.classicViewRecenter,
				listener.classicRecenterOnRespawn, listener.classicRecenterOnChat);
		final PacketSession serverSession = new PacketSession(targetVersion, null);
		final AtomicReference<PacketSession> clientSessionRef = new AtomicReference<PacketSession>();
		// Legacy server-list ping (0xFE) has no version/login info; relay it raw to the target
		// server (which answers in its own version's format) so the server list works.
		final AtomicBoolean rawPing = new AtomicBoolean(false);
		final LinkState link = new LinkState();
		final String suffix = listener.name + "-" + clientIds.incrementAndGet();
		log.info((listener.directTranslation ? "Direct proxy " : "Full translation proxy ") + listener.name
				+ ": forwarding to " + listener.proxyHost + ":" + listener.proxyPort + " as " + targetVersion.version
				+ (listener.directTranslation ? " (structural-only remap)" : " (full content translation)"));
		Thread c2s = new Thread(() -> pumpProxy(client, server, listener, true, proxy, clientSessionRef, serverSession,
				targetVersion, rawPing, link), "NetMapp-Proxy-C2S-" + suffix);
		Thread s2c = new Thread(() -> pumpProxy(server, client, listener, false, proxy, clientSessionRef, serverSession,
				targetVersion, rawPing, link), "NetMapp-Proxy-S2C-" + suffix);
		synchronized (networkingThreads) {
			networkingThreads.add(c2s);
			networkingThreads.add(s2c);
		}
		c2s.start();
		s2c.start();
	}

	/**
	 * Per-connection state shared by the two proxy pumps: extended legacy ping mode and, for
	 * 1.5.x/1.6.x clients, the encrypted legacy login state.
	 */
	private static final class LinkState {
		final Object lock = new Object();
		volatile boolean extendedPing;
		volatile boolean encryptionEnabled;
		volatile LegacyEncryption.Stream cipher;
		volatile boolean clientStatusReceived;
		/** Username from a pre-1.3/1.5 legacy handshake answered locally, used to greet legacy targets. */
		volatile String legacyUsername;
		/** True once the target legacy server was sent its own handshake for that client. */
		volatile boolean legacyTargetHandshakeSent;
	}

	private void pumpProxy(SocketChannel in, SocketChannel out, NetMappConfig.Listener listener, boolean clientToServer,
			Proxy proxy, AtomicReference<PacketSession> clientSessionRef, PacketSession serverSession, Versions targetVersion,
			AtomicBoolean rawPing, LinkState link) {
		ByteBuffer stream = ByteBuffer.allocate(65536).order(ByteOrder.BIG_ENDIAN);
		ByteBuffer readBuffer = ByteBuffer.allocate(8192).order(ByteOrder.BIG_ENDIAN);
		long unrecognizedSince = 0L;
		String lastPacket = "(none)";
		// Legacy/classic targets have no keep-alive; modern clients disconnect after ~30s
		// without a clientbound keep-alive, so the server-to-client pump synthesizes one.
		long lastClientKeepAlive = 0L;
		long nextClientKeepAlive = 1L;
		try {
			while (in.isOpen() && out.isOpen()) {
				if (unrecognizedSince != 0L && System.currentTimeMillis() - unrecognizedSince > 3000L) {
					log.warning("Proxy: could not detect client protocol (" + stream.position()
							+ " buffered bytes, no version matched); closing connection");
					return;
				}
				if (!clientToServer && clientSessionRef.get() == null && !rawPing.get()) {
					Thread.sleep(10);
					continue;
				}
				// Send packets injected through proxy.queueToClient(...) / queueToServer(...).
				if (clientToServer) {
					flushQueuedPackets(proxy, serverSession, out, false, link);
				} else {
					PacketSession clientSession = clientSessionRef.get();
					if (clientSession != null) {
						flushQueuedPackets(proxy, clientSession, out, true, link);
						if (!rawPing.get() && PacketSession.PLAY.equals(clientSession.state)
								&& PacketCodec.isModernVersion(clientSession.version)
								&& !PacketCodec.isModernVersion(targetVersion)) {
							long now = System.currentTimeMillis();
							if (lastClientKeepAlive == 0L) {
								lastClientKeepAlive = now;
							} else if (now - lastClientKeepAlive >= 10000L) {
								Packet keepAlive = clientSession.version.getPacket(PacketType.keepAlive,
										PacketSession.PLAY, Packet.CLIENTBOUND);
								if (keepAlive != null) {
									Class<?> firstType = keepAlive.args != null && !keepAlive.args.isEmpty()
											? keepAlive.args.get(0) : Long.TYPE;
									Object id = (firstType == Integer.TYPE
											|| firstType == DefinedPacket.VarInt.class)
													? (Object) Integer.valueOf((int) nextClientKeepAlive)
													: (Object) Long.valueOf(nextClientKeepAlive);
									nextClientKeepAlive++;
									List<Object> keepValues = new ArrayList<Object>();
									keepValues.add(id);
									try {
										byte[] bytes;
										synchronized (clientSession) {
											bytes = clientSession.encode(keepAlive, keepValues);
										}
										writeClient(out, bytes, link);
										log.fine("Proxy: sent synthetic keep-alive " + id + " to "
												+ clientSession.version.version);
									} catch (RuntimeException e) {
										log.log(Level.WARNING, "Proxy: could not send synthetic keep-alive to "
												+ clientSession.version.version, e);
									}
								}
								lastClientKeepAlive = now;
							}
						} else {
							lastClientKeepAlive = 0L;
						}
					}
				}
				int read = in.read(readBuffer);
				if (read > 0) {
					readBuffer.flip();
					if (clientToServer && link.encryptionEnabled && link.cipher != null) {
						byte[] encrypted = new byte[readBuffer.remaining()];
						readBuffer.get(encrypted);
						byte[] decrypted = link.cipher.decrypt(encrypted);
						readBuffer.clear();
						readBuffer.put(decrypted);
						readBuffer.flip();
					}
					if (stream.remaining() < readBuffer.remaining()) {
						stream = grow(stream, readBuffer.remaining());
					}
					stream.put(readBuffer);
					readBuffer.clear();
					stream.flip();
					try {
						while (true) {
							if (rawPing.get()) {
								// Server-list ping relay: copy remaining bytes straight through (no
								// version/login to detect, target server owns the ping reply format).
								if (!clientToServer && link.extendedPing) {
									// 1.4+/1.5.x extended ping: rewrite the legacy server's old-format
									// motd§online§max reply into the §1\0... form those clients expect.
									byte[] reply = Proxy.buildExtendedLegacyPingResponse(stream);
									if (reply != null) {
										stream.position(stream.limit());
										writeAll(out, reply);
									}
								} else if (stream.hasRemaining()) {
									byte[] raw = new byte[stream.remaining()];
									stream.get(raw);
									writeAll(out, raw);
								}
								break;
							}
							PacketSession src;
							PacketSession dst;
							if (clientToServer) {
								if (clientSessionRef.get() == null) {
									// Legacy server-list ping: 0xFE with no login/handshake. Forward raw to the target
									// and relay its response back so the server list entry doesn't error.
									if (stream.hasRemaining() && (stream.get(stream.position()) & 0xFF) == 0xFE) {
										boolean extended = stream.remaining() >= 2
												&& (stream.get(stream.position() + 1) & 0xFF) == 0x01;
										if (extended) link.extendedPing = true;
										rawPing.set(true);
										unrecognizedSince = 0L;
										log.info(extended
												? "Proxy: forwarding extended legacy server-list ping (0xFE 0x01)"
												: "Proxy: forwarding legacy server-list ping (0xFE) raw");
										continue;
									}
									VersionDetector.Detection detection = VersionDetector.detect(stream, listener.networkTypes, listener.protocolVersions);
									if (detection == null) {
										// Legacy pre-version handshake (alpha/beta id 2, username): it carries no
										// protocol number, so answer it locally like ServerSimulator does and wait
										// for the login packet, then detect the version from that.
										VersionDetector.LegacyHandshake handshake = VersionDetector.detectLegacyHandshake(stream, listener.networkTypes);
										if (handshake != null) {
											// Encode "-" with the matched handshake schema: pre-1.5 clients expect
											// short + UTF-8 bytes, Beta 1.5+ clients expect short char count + UTF-16BE.
											byte[] reply = PacketCodec.frame(handshake.packet,
													java.util.Collections.singletonList("-"), -1);
											writeAll(in, reply);
											stream.position(stream.position() + handshake.length);
											link.legacyUsername = handshake.username;
											unrecognizedSince = 0L;
											log.info("Proxy: answered legacy handshake (" + handshake.packet.packetType
													+ ") locally; waiting for login");
											continue;
										}
										if (stream.hasRemaining()) {
											if (unrecognizedSince == 0L) unrecognizedSince = System.currentTimeMillis();
										}
										break;
									}
									unrecognizedSince = 0L;
									PacketSession cs = new PacketSession(detection.version, null);
									if (detection.modern) cs.state = detection.state;
									clientSessionRef.set(cs);
									log.info("Proxy client version " + detection.version.version + " -> target " + targetVersion.version);
								}
								src = clientSessionRef.get();
								dst = serverSession;
							} else {
								src = serverSession;
								dst = clientSessionRef.get();
								if (dst == null) break;
							}
							String flow = clientToServer ? Packet.SERVERBOUND : Packet.CLIENTBOUND;
							ParsedPacket parsed;
							synchronized (src) {
								parsed = src.read(stream, flow);
							}
							if (parsed == null) break;
							if (listener.dumpPackets) {
								log.info("Proxy packet (" + (clientToServer ? "C2S" : "S2C") + "):\n"
										+ PacketInspector.dump(parsed));
							}
							// Legacy pre-1.3/1.5 clients got their handshake reply locally (the server's
							// key is always "-" in offline mode); a legacy target server still expects
							// its own handshake packet before the login packet, so synthesize it once.
							if (clientToServer && !PacketCodec.isModernVersion(src.version)
									&& !PacketCodec.isModernVersion(dst.version)
									&& parsed.packet.packetType == PacketType.login
									&& link.legacyUsername != null && !link.legacyTargetHandshakeSent) {
								java.util.List<ParsedPacket> bridge = proxy.bridgeUsernameToLegacy(link.legacyUsername,
										dst.version);
								if (bridge != null && !bridge.isEmpty()
										&& bridge.get(0).packet.packetType == PacketType.handshake) {
									try {
										byte[] bytes;
										synchronized (dst) {
											bytes = dst.encode(bridge.get(0).packet, bridge.get(0).values);
										}
										writeAll(out, bytes);
										link.legacyTargetHandshakeSent = true;
										log.info("Proxy: sent legacy handshake (" + link.legacyUsername + ") to "
												+ dst.version.version);
									} catch (RuntimeException e) {
										log.log(Level.WARNING, "Proxy: could not send legacy handshake to "
												+ dst.version.version, e);
									}
								}
							}
							// 1.5.x-1.6.x clients use the encrypted legacy login sequence: handshake
							// (id 2, 4 fields) -> server key packet (253) -> client key reply (252) ->
							// server key reply (252) -> encrypted client status (205) -> login (1).
							if (clientToServer && Proxy.usesEncryptedLegacyLogin(src.version)) {
								if (parsed.packet.packetType == PacketType.handshake) {
									try {
										handleEncryptedLegacyHandshake(parsed, src, dst, in, out, stream, proxy, link);
									} catch (RuntimeException e) {
										log.log(Level.WARNING, "Proxy: encrypted legacy login handshake failed ("
												+ src.version.version + " -> " + dst.version.version + ")", e);
										closeQuietly(in);
										closeQuietly(out);
										return;
									}
									continue;
								}
								if (parsed.packet.packetType == PacketType.clientStatus) {
									link.clientStatusReceived = true;
									synchronized (link.lock) {
										link.lock.notifyAll();
									}
									log.info("Proxy: completed encrypted legacy login for " + src.version.version
											+ " client; joining world");
									continue;
								}
							}
							// A pre-1.7 client logging in to a 1.7+ server needs the modern handshake +
							// login start instead of its legacy login packet; bridge that here.
							if (clientToServer && !PacketCodec.isModernVersion(src.version)
									&& PacketCodec.isModernVersion(dst.version)
									&& parsed.packet.packetType == PacketType.login) {
								java.util.List<ParsedPacket> bridge = proxy.bridgeLegacyLoginToModern(parsed, dst.version,
										listener.proxyHost, listener.proxyPort);
								if (bridge != null) {
									try {
										for (ParsedPacket bp : bridge) {
											byte[] bytes;
											synchronized (dst) {
												bytes = dst.encode(bp.packet, bp.values);
											}
											writeAll(out, bytes);
										}
										log.info("Proxy: bridged legacy login (" + src.version.version + " -> "
												+ dst.version.version + " handshake + login start)");
									} catch (RuntimeException e) {
										log.log(Level.WARNING, "Proxy: could not bridge legacy login ("
												+ src.version.version + " -> " + dst.version.version + ")", e);
									}
									continue;
								}
							}
							// Reverse bridge: a modern client logging in to a pre-1.7 server sends a
							// framed handshake + Login Start, while the legacy server expects its
							// legacy handshake + login packet.
							if (clientToServer && PacketCodec.isModernVersion(src.version)
									&& !PacketCodec.isModernVersion(dst.version)) {
								if (parsed.packet.packetType == PacketType.handshake) {
									log.info("Proxy: consumed " + src.version.version + " handshake for legacy server");
									continue;
								}
								// Modern STATUS ping: answer the latency probe locally after the legacy
								// server-list response has been bridged.
								if (PacketSession.STATUS.equals(src.state) && parsed.packet.packetType == PacketType.ping) {
									Packet pingReply = src.version.getPacket(PacketType.ping, PacketSession.STATUS, Packet.CLIENTBOUND);
									if (pingReply != null) {
										try {
											byte[] bytes;
											synchronized (src) {
												bytes = src.encode(pingReply, new java.util.ArrayList<Object>(parsed.values));
											}
											writeAll(in, bytes);
											log.info("Proxy: answered modern status ping locally");
										} catch (RuntimeException e) {
											log.log(Level.WARNING, "Proxy: could not answer status ping", e);
										}
									}
									continue;
								}
								if (parsed.packet.packetType == PacketType.hello) {
									java.util.List<ParsedPacket> bridge = proxy.bridgeModernLoginToLegacy(parsed, dst.version);
									if (bridge != null) {
										try {
											for (ParsedPacket bp : bridge) {
												byte[] bytes;
												synchronized (dst) {
													bytes = dst.encode(bp.packet, bp.values);
												}
												writeAll(out, bytes);
											}
											log.info("Proxy: bridged modern login (" + src.version.version + " -> "
													+ dst.version.version + " legacy handshake + login)");
										} catch (RuntimeException e) {
											log.log(Level.WARNING, "Proxy: could not bridge modern login ("
													+ src.version.version + " -> " + dst.version.version + ")", e);
										}
										continue;
									}
								}
								// LOGIN/CONFIGURATION control packets (loginAcknowledged, brand,
								// client settings, selectKnownPacks, finishConfiguration) have
								// no legacy target; the bridge above already handled the login.
								if (parsed.packet.state != null && !PacketSession.STATUS.equals(parsed.packet.state)
										&& !PacketSession.PLAY.equals(parsed.packet.state)) {
									log.fine("Proxy: consumed " + src.version.version + " " + parsed.packet.state
											+ " packet " + parsed.packet.packetType + " for legacy server");
									continue;
								}
							}
							// Reverse bridge: a legacy client was already answered with a local handshake
							// reply; consume the reply to the handshake we synthesized for the legacy target.
							if (!clientToServer && !PacketCodec.isModernVersion(src.version)
									&& !PacketCodec.isModernVersion(dst.version) && link.legacyTargetHandshakeSent
									&& parsed.packet.packetType == PacketType.handshake) {
								log.info("Proxy: consumed legacy handshake reply for " + dst.version.version + " client");
								continue;
							}
							// Reverse bridge: a legacy server's handshake reply and login response become
							// the encrypted legacy login for a 1.5.x/1.6.x client.
							if (!clientToServer && !PacketCodec.isModernVersion(src.version)
									&& Proxy.usesEncryptedLegacyLogin(dst.version)) {
								if (parsed.packet.packetType == PacketType.handshake) {
									log.info("Proxy: consumed legacy handshake reply for " + dst.version.version + " client");
									continue;
								}
								if (parsed.packet.packetType == PacketType.login) {
									ParsedPacket legacyLogin = proxy.bridgeLegacyLoginReplyToVersionedLegacy(parsed, dst.version);
									if (legacyLogin != null) {
										synchronized (link.lock) {
											long deadline = System.currentTimeMillis() + 15000L;
											while (!link.clientStatusReceived && System.currentTimeMillis() < deadline) {
												try {
													link.lock.wait(50L);
												} catch (InterruptedException ie) {
													Thread.currentThread().interrupt();
													break;
												}
											}
										}
										if (!link.clientStatusReceived) {
											log.warning("Proxy: " + dst.version.version
													+ " client did not finish the encrypted login handshake");
											continue;
										}
										try {
											byte[] bytes;
											synchronized (dst) {
												bytes = dst.encode(legacyLogin.packet, legacyLogin.values);
											}
											writeClient(out, bytes, link);
											log.info("Proxy: bridged legacy login reply (" + src.version.version + " -> "
													+ dst.version.version + " encrypted login)");
										} catch (RuntimeException e) {
											log.log(Level.WARNING, "Proxy: could not encode " + dst.version.version
													+ " legacy login reply", e);
										}
										continue;
									}
								}
							}
							// Reverse bridge: legacy server handshake reply and login response become
							// modern Login Success + Join Game for the modern client.
							if (!clientToServer && !PacketCodec.isModernVersion(src.version)
									&& PacketCodec.isModernVersion(dst.version)) {
								if (parsed.packet.packetType == PacketType.handshake) {
									log.info("Proxy: consumed legacy handshake reply for modern client");
									continue;
								}
								if (PacketSession.STATUS.equals(dst.state) && parsed.packet.packetType == PacketType.disconnect) {
									ParsedPacket status = proxy.bridgeLegacyStatusToModern(parsed, src.version, dst.version);
									if (status != null) {
										try {
											byte[] bytes;
											synchronized (dst) {
												bytes = dst.encode(status.packet, status.values);
											}
											writeAll(out, bytes);
											log.info("Proxy: bridged legacy server-list response to modern status JSON");
										} catch (RuntimeException e) {
											log.log(Level.WARNING, "Proxy: could not encode modern status response", e);
										}
										continue;
									}
								}
								if (parsed.packet.packetType == PacketType.login) {
									java.util.List<ParsedPacket> bridge = proxy.bridgeLegacyLoginReplyToModern(parsed, dst.version);
									if (bridge != null) {
										try {
											for (ParsedPacket bp : bridge) {
												byte[] bytes;
												synchronized (dst) {
													bytes = dst.encode(bp.packet, bp.values);
												}
												writeAll(out, bytes);
											}
											log.info("Proxy: bridged legacy login reply (" + src.version.version + " -> "
													+ dst.version.version + " login success + join game)");
										} catch (RuntimeException e) {
											log.log(Level.WARNING, "Proxy: could not bridge legacy login reply ("
													+ src.version.version + " -> " + dst.version.version + ")", e);
										}
										continue;
									}
								}
							}
							// Modern login control packets have no legacy counterpart; consuming them
							// still updates the server session's compression/state for the following stream.
							if (!clientToServer && PacketCodec.isModernVersion(src.version)
									&& !PacketCodec.isModernVersion(dst.version)) {
								if (parsed.packet.packetType == PacketType.compressionThreshold) {
									log.info("Proxy: consumed " + src.version.version + " compression threshold ("
											+ parsed.values.get(0) + ") for legacy client");
									continue;
								}
								if (parsed.packet.packetType == PacketType.loginSuccess) {
									proxy.recordModernLoginSuccess(parsed);
									// 1.20.2+ servers wait for the client's Login Acknowledged before
									// entering CONFIGURATION; the legacy client cannot send it, so
									// acknowledge on its behalf.
									Packet ack = src.version.getPacket(PacketType.loginAcknowledged,
											PacketSession.LOGIN, Packet.SERVERBOUND);
									if (ack != null) {
										try {
											byte[] bytes;
											synchronized (src) {
												bytes = src.encode(ack, new java.util.ArrayList<Object>());
											}
											writeAll(in, bytes);
										} catch (RuntimeException e) {
											log.log(Level.WARNING, "Proxy: could not acknowledge modern login", e);
										}
									}
									log.info("Proxy: consumed " + src.version.version
											+ " login success for legacy client; waiting for Join Game");
									continue;
								}
								// 1.20.2+ CONFIGURATION exchange on behalf of the legacy client: reply
								// to known-packs / keep-alive and finish configuration ourselves.
								if (parsed.packet.state != null
										&& PacketSession.CONFIGURATION.equals(parsed.packet.state)) {
									PacketType ct = parsed.packet.packetType;
									if (ct == PacketType.selectKnownPacks) {
										Packet reply = src.version.getPacket(PacketType.selectKnownPacks,
												PacketSession.CONFIGURATION, Packet.SERVERBOUND);
										if (reply != null) {
											try {
												byte[] bytes;
												synchronized (src) {
													bytes = src.encode(reply, java.util.Collections.<Object>singletonList(
															new DefinedPacket.RawBody(new byte[] { 0 })));
												}
												writeAll(in, bytes);
											} catch (RuntimeException e) {
												log.log(Level.WARNING, "Proxy: could not answer selectKnownPacks", e);
											}
										}
										continue;
									}
									if (ct == PacketType.keepAlive) {
										Packet reply = src.version.getPacket(PacketType.keepAlive,
												PacketSession.CONFIGURATION, Packet.SERVERBOUND);
										if (reply != null) {
											try {
												byte[] bytes;
												synchronized (src) {
													bytes = src.encode(reply, new java.util.ArrayList<Object>(parsed.values));
												}
												writeAll(in, bytes);
											} catch (RuntimeException e) {
												log.log(Level.WARNING, "Proxy: could not answer configuration keep-alive", e);
											}
										}
										continue;
									}
									if (ct == PacketType.finishConfiguration) {
										Packet reply = src.version.getPacket(PacketType.finishConfiguration,
												PacketSession.CONFIGURATION, Packet.SERVERBOUND);
										if (reply != null) {
											try {
												byte[] bytes;
												synchronized (src) {
													bytes = src.encode(reply, new java.util.ArrayList<Object>());
												}
												writeAll(in, bytes);
											} catch (RuntimeException e) {
												log.log(Level.WARNING, "Proxy: could not finish configuration", e);
											}
										}
										continue;
									}
									if (ct == PacketType.disconnect) {
										// fall through to translate the disconnect reason for the legacy client
									} else if (ct != PacketType.loginSuccess) {
										log.fine("Proxy: consumed configuration packet " + ct + " for legacy client");
										continue;
									}
								}
							}
							// Disconnect/kick (and login rejection) end the logical session whichever
							// side sent them. Forward the packet if the destination understands it, then
							// tear the connection down from one place at the bottom of this block.
							// Old clients rely on this: a1.2.6 sends a 0xFF "Quitting" packet when the
							// player leaves and then stops reading, and classic servers without a
							// disconnect packet can only signal a kick by closing the socket.
							boolean sessionEnding = endsSession(parsed, src, dst);
							String previousPacket = lastPacket;
							lastPacket = parsed.packet.packetType + "#" + parsed.packet.packetID + " ("
									+ src.version.version + " -> " + dst.version.version + ", " + flow + ")";
							ParsedPacket translated;
							try {
								translated = proxy.translate(parsed, src.version, dst.version, dst.state, flow);
							} catch (RuntimeException e) {
								log.log(Level.WARNING, "Proxy remap failed for " + parsed.packet.packetType + " ("
										+ src.version.version + " -> " + dst.version.version + "): " + e.getMessage());
								if (sessionEnding) return;
								continue;
							}
							if (translated == null || translated.packet == null) {
								if (translated != null && translated.consumed) {
									log.fine("Proxy: consumed " + parsed.packet.packetType + " locally ("
											+ src.version.version + " -> " + dst.version.version + ")");
								} else if (sessionEnding) {
									// The destination version has no equivalent packet (c0.0.15a has
									// no disconnect packet at all): closing the socket is the disconnect.
									log.fine("Proxy: " + dst.version.version + " has no " + parsed.packet.packetType
											+ " packet; closing the connection");
								} else {
									log.warning("Proxy: no target packet for " + parsed.packet.packetType + " in "
											+ dst.version.version + " (" + dst.state + "/" + flow + ")");
								}
							} else {
								if (listener.dumpPackets) {
									log.info("Proxy translated packet (" + (clientToServer ? "C2S" : "S2C") + "):\n"
											+ PacketInspector.dump(translated));
								}
								byte[] bytes;
								try {
									synchronized (dst) {
										bytes = dst.encode(translated.packet, translated.values);
									}
								} catch (RuntimeException e) {
									log.log(Level.WARNING, "Proxy encode failed for " + translated.packet.packetType + " ("
											+ dst.version.version + "); previous packet " + previousPacket, e);
									if (sessionEnding) return;
									continue;
								}
								if (clientToServer) writeAll(out, bytes);
								else writeClient(out, bytes, link);
								if (translated.followUps != null) {
									for (ParsedPacket extra : translated.followUps) {
										byte[] extraBytes;
										try {
											synchronized (dst) {
												extraBytes = dst.encode(extra.packet, extra.values);
											}
										} catch (RuntimeException e) {
											log.log(Level.WARNING, "Proxy encode failed for follow-up "
													+ extra.packet.packetType + " (" + dst.version.version + "); previous packet "
													+ previousPacket, e);
											break;
										}
										if (clientToServer) writeAll(out, extraBytes);
										else writeClient(out, extraBytes, link);
										if (endsSession(extra, src, dst)) {
											sessionEnding = true;
											break;
										}
									}
								}
								if (endsSession(translated, src, dst)) sessionEnding = true;
							}
							if (sessionEnding) {
								log.fine("Proxy: " + parsed.packet.packetType + " ended the session ("
										+ src.version.version + " -> " + dst.version.version
										+ "); closing both sides");
								return; // finally closes both sockets
							}
						}
					} finally {
						stream.compact();
					}
				} else if (read == -1) {
					break;
				} else {
					Thread.sleep(10);
				}
			}
		} catch (IOException e) {
			if (in.isOpen() || out.isOpen()) log.log(Level.FINE, "Proxy connection closed", e);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} catch (RuntimeException e) {
			log.log(Level.WARNING, "Proxy pump error after last packet " + lastPacket, e);
		} finally {
			// For a modern STATUS query the legacy server closes after its ping reply; keep the
			// client side open so the c2s thread can answer the client's latency ping locally.
			boolean keepClientForStatus = !clientToServer && clientSessionRef.get() != null
					&& PacketSession.STATUS.equals(clientSessionRef.get().state);
			closeQuietly(in);
			if (!keepClientForStatus) closeQuietly(out);
		}
	}

	/**
	 * True when handling {@code packet} ends the proxied session. Disconnect/kick and login
	 * rejection packets are terminal in every state except STATUS, where legacy servers reuse
	 * the 0xFF disconnect packet as their server-list response.
	 */
	private static boolean endsSession(ParsedPacket packet, PacketSession src, PacketSession dst) {
		if (packet == null || packet.packet == null || !packet.packet.packetType.endsConnection()) return false;
		if (src != null && PacketSession.STATUS.equals(src.state)) return false;
		if (dst != null && PacketSession.STATUS.equals(dst.state)) return false;
		return true;
	}

	/**
	 * Encodes and writes every packet queued for one side of the connection. The destination
	 * session supplies version/state/compression; queued packets are expected to already match
	 * that destination schema.
	 */
	private void flushQueuedPackets(Proxy proxy, PacketSession destination, SocketChannel out, boolean toClient,
			LinkState link) throws IOException, InterruptedException {
		List<ParsedPacket> queued = toClient ? proxy.drainQueuedForClient() : proxy.drainQueuedForServer();
		for (ParsedPacket packet : queued) {
			if (packet != null) writeQueuedPacket(packet, destination, out, toClient, link);
		}
	}

	private void writeQueuedPacket(ParsedPacket packet, PacketSession destination, SocketChannel out,
			boolean toClient, LinkState link) throws IOException, InterruptedException {
		if (packet == null || packet.packet == null) return;
		try {
			byte[] bytes;
			synchronized (destination) {
				bytes = destination.encode(packet.packet, packet.values);
			}
			if (toClient) writeClient(out, bytes, link);
			else writeAll(out, bytes);
			log.info("Proxy: sent queued packet " + packet.packet.packetType + " (" + destination.version.version + ")");
		} catch (RuntimeException e) {
			log.log(Level.WARNING, "Proxy: could not encode queued packet " + packet.packet.packetType
					+ " for " + destination.version.version, e);
		}
		if (packet.followUps != null) {
			for (ParsedPacket followUp : packet.followUps) {
				writeQueuedPacket(followUp, destination, out, toClient, link);
			}
		}
	}

	/**
	 * Performs the server side of the 1.5.x/1.6.x encrypted login handshake with the client:
	 * bridges the username to the legacy target server, sends the RSA key request ("hello" 253),
	 * reads the client's key reply (252), echoes the server key reply (252) and switches both
	 * directions of the client leg to AES/CFB8 encryption.
	 */
	private void handleEncryptedLegacyHandshake(ParsedPacket handshake, PacketSession src, PacketSession dst,
			SocketChannel client, SocketChannel server, ByteBuffer stream, Proxy proxy, LinkState link)
			throws IOException, InterruptedException {
		String username = handshake.values.size() > 1 && handshake.values.get(1) != null
				? String.valueOf(handshake.values.get(1)) : "";
		List<ParsedPacket> bridge = proxy.bridgeUsernameToLegacy(username, dst.version);
		if (bridge == null) throw new IllegalStateException("No legacy login bridge for " + dst.version.version);
		for (ParsedPacket bp : bridge) {
			byte[] bytes;
			synchronized (dst) {
				bytes = dst.encode(bp.packet, bp.values);
			}
			writeAll(server, bytes);
		}
		log.info("Proxy: bridged encrypted legacy login (" + src.version.version + " -> " + dst.version.version
				+ " legacy handshake + login)");
		Packet keyRequest = src.version.getPacket(PacketType.hello);
		Packet keyReply = src.version.getPacket(PacketType.key);
		if (keyRequest == null || keyReply == null) {
			throw new IllegalStateException("Version " + src.version.version + " has no legacy encryption packets");
		}
		byte[] publicKey = LegacyEncryption.publicKeyEncoded();
		byte[] nonce = LegacyEncryption.newNonce();
		List<Object> requestValues = Arrays.<Object>asList("-", publicKey, nonce);
		writeAll(client, PacketCodec.frame(keyRequest, requestValues, -1));
		ParsedPacket response = readLegacyBlocking(client, stream, src.version, 15000L);
		if (response == null || response.packet.packetType != PacketType.key) {
			throw new IllegalStateException("Expected legacy encryption reply, got "
					+ (response == null ? "nothing" : response.packet.packetType));
		}
		if (response.values.size() < 2 || !(response.values.get(0) instanceof byte[])
				|| !(response.values.get(1) instanceof byte[])) {
			throw new IllegalStateException("Malformed legacy encryption reply");
		}
		SecretKey secretKey = LegacyEncryption.decryptSecretKey((byte[]) response.values.get(0));
		byte[] clientNonce = LegacyEncryption.rsaDecrypt((byte[]) response.values.get(1));
		if (!Arrays.equals(nonce, clientNonce)) {
			throw new IllegalStateException("Legacy encryption nonce mismatch");
		}
		List<Object> replyValues = Arrays.<Object>asList(new byte[0], new byte[0]);
		writeAll(client, PacketCodec.frame(keyReply, replyValues, -1));
		link.cipher = new LegacyEncryption.Stream(secretKey);
		link.encryptionEnabled = true;
	}

	/** Reads one complete unframed legacy packet from {@code channel}, continuing from {@code stream}. */
	private static ParsedPacket readLegacyBlocking(SocketChannel channel, ByteBuffer stream, Versions version,
			long timeoutMs) throws IOException, InterruptedException {
		long deadline = System.currentTimeMillis() + timeoutMs;
		while (true) {
			if (stream.hasRemaining()) {
				int start = stream.position();
				ParsedPacket parsed = PacketCodec.readLegacy(version, stream);
				if (parsed != null) return parsed;
				stream.position(start);
			}
			if (System.currentTimeMillis() > deadline) return null;
			ByteBuffer tmp = ByteBuffer.allocate(4096);
			int n = channel.read(tmp);
			if (n < 0) return null;
			if (n == 0) {
				Thread.sleep(5L);
				continue;
			}
			tmp.flip();
			if (stream.capacity() - stream.remaining() < n) {
				throw new IOException("Legacy handshake buffer overflow");
			}
			stream.compact();
			stream.put(tmp);
			stream.flip();
		}
	}

	/** Writes bytes to the client channel, encrypting them once legacy stream encryption is active. */
	private static void writeClient(SocketChannel client, byte[] bytes, LinkState link)
			throws IOException, InterruptedException {
		if (link != null && link.encryptionEnabled && link.cipher != null) {
			bytes = link.cipher.encrypt(bytes);
		}
		writeAll(client, bytes);
	}

	private static void writeAll(SocketChannel out, byte[] bytes) throws IOException, InterruptedException {
		ByteBuffer buf = ByteBuffer.wrap(bytes);
		while (buf.hasRemaining()) {
			int n = out.write(buf);
			if (n == 0) Thread.sleep(1);
		}
	}

	private static void closeQuietly(SocketChannel channel) {
		if (channel == null) return;
		try {
			channel.close();
		} catch (IOException ignored) {
		}
	}

	private static ByteBuffer grow(ByteBuffer stream, int extra) {
		int needed = stream.position() + extra;
		int newCapacity = stream.capacity();
		while (newCapacity < needed) newCapacity *= 2;
		ByteBuffer bigger = ByteBuffer.allocate(newCapacity).order(ByteOrder.BIG_ENDIAN);
		stream.flip();
		bigger.put(stream);
		return bigger;
	}

	// ---- parsing helpers kept for existing special readers and tests ----

	public static ParsedPacket tryParseAlphaPacket(Packet packet, ByteBuffer buf) {
		return PacketCodec.read(packet, buf);
	}

	public static void parseArgs(Packet packet, ByteBuffer buf, ParsedPacket out, StringBuilder desc, Class<?> arg)
			throws BufferUnderflowException, IllegalStateException {
		PacketCodec.readField(packet, buf, out, desc, arg);
	}

	public static Object parseArgs(Packet packet, ByteBuffer buf, Class<?> arg, short length)
			throws BufferUnderflowException, IllegalStateException {
		return PacketCodec.readSpecialField(packet, buf, arg, length);
	}

	public static String byteArrayToString(byte[] bytes) {
		String out = "";
		for (byte b : bytes) {
			out += b + ",";
		}
		return out;
	}
}
