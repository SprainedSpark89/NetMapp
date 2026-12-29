package io.github.SprainedSpark89.netmapp;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

/**
 * Server listen configuration loaded from a properties file ({@code netmapp.properties} by default)
 * and optional command-line overrides. Replaces the old hardcoded port/thread settings.
 *
 * <pre>
 * bind=0.0.0.0
 * port=25565
 * protocol=tcp
 * # optional comma-separated Versions.networkType patterns (empty or * = every version)
 * types=
 *
 * # optional multiple listeners, each with its own port/address/protocol/type filter:
 * listeners=main,classic
 * listener.main.port=25565
 * listener.main.bind=0.0.0.0
 * listener.main.protocol=tcp
 * listener.main.types=
 * listener.classic.port=5565
 * listener.classic.types=classic
 * </pre>
 */
import io.github.SprainedSpark89.netmapp.version.translation.WorldSession;

public class NetMappConfig {
	public static final String DEFAULT_FILE = "netmapp.properties";
	public static final int DEFAULT_PORT = 25565;
	public static final String DEFAULT_BIND = "0.0.0.0";
	public static final String DEFAULT_PROTOCOL = "tcp";
	public static final boolean DIRECT_TRANSLATION = false; // Dangerous
	public static final String DEFAULT_PROXY_HOST = "127.0.0.1";
	public static final int DEFAULT_PROXY_PORT = 25566;
	public static final String DEFAULT_PROXY_VERSION = "1.14.4";

	public static class Listener {
		public String name = "main";
		public String bindAddress = DEFAULT_BIND;
		public int port = DEFAULT_PORT;
		public String protocol = DEFAULT_PROTOCOL;
		/** True = structural-only direct proxy; false = full translation proxy with content/registry mappings. */
		public boolean directTranslation = DIRECT_TRANSLATION;
		/** Target server host/port and target protocol version used by both proxy modes. */
		public String proxyHost = DEFAULT_PROXY_HOST;
		public int proxyPort = DEFAULT_PROXY_PORT;
		public String proxyVersion = DEFAULT_PROXY_VERSION;
		/** Allowed {@code Versions.networkType} patterns; empty = all versions. */
		public Set<String> networkTypes = new LinkedHashSet<String>();
		/** When true, log each proxied source/translated packet with version, named fields and raw bytes. */
		public boolean dumpPackets = false;
		/** Limited (classic) client view radius in chunks (0..8; the view is (2r+1)*16 blocks wide/deep). */
		public int classicViewRadius = WorldSession.DEFAULT_CLASSIC_VIEW_RADIUS;
		/** Limited (classic) client view height in blocks (16..128, multiple of 16). */
		public int classicViewHeight = WorldSession.DEFAULT_CLASSIC_VIEW_HEIGHT;
		/** Limited-client auto-recenter mode: edge, page (screen-by-screen), center or off. */
		public String classicViewRecenter = "edge";
		/** Hook the classic R-key respawn position echo to a view recenter. */
		public boolean classicRecenterOnRespawn = false;
		/** Hook classic Enter/chat messages (non-commands) to a view recenter. */
		public boolean classicRecenterOnChat = false;
		/** Version overrides keyed by {@code networkType:protocolNumber} (e.g. {@code alpha:10}). */
		public Map<String, String> protocolVersions = new LinkedHashMap<String, String>();

		public Listener() {
		}

		public Listener(String name, String bindAddress, int port, String protocol, Set<String> networkTypes) {
			this.name = name;
			this.bindAddress = bindAddress;
			this.port = port;
			this.protocol = protocol;
			if (networkTypes != null) this.networkTypes.addAll(networkTypes);
		}

		public boolean allows(String networkType) {
			return io.github.SprainedSpark89.netmapp.version.base.VersionDetector.allows(networkTypes, networkType);
		}
	}

	public List<Listener> listeners = new ArrayList<Listener>();
	/** Global version overrides keyed by {@code networkType:protocolNumber} (e.g. {@code alpha:10}). */
	public Map<String, String> protocolVersions = new LinkedHashMap<String, String>();
	/** Protocol capability flags (from {@code protocol.feature.<name>.*} config entries). */
	public io.github.SprainedSpark89.netmapp.version.base.ProtocolFeatures protocolFeatures =
			io.github.SprainedSpark89.netmapp.version.base.ProtocolFeatures.defaults();

	/** Defaults used when no config file is present: one TCP listener on 0.0.0.0:25565 for all versions. */
	public static NetMappConfig defaults() {
		NetMappConfig config = new NetMappConfig();
		config.listeners.add(new Listener("main", DEFAULT_BIND, DEFAULT_PORT, DEFAULT_PROTOCOL, null));
		return config;
	}

	/**
	 * Loads configuration from {@code --config <file>} (or {@code netmapp.properties} in the working
	 * directory if present) and applies CLI overrides {@code --port}, {@code --bind},
	 * {@code --protocol}.
	 */
	public static NetMappConfig load(String[] args) throws IOException {
		String configPath = null;
		Integer cliPort = null;
		String cliBind = null;
		String cliProtocol = null;
		Boolean cliDirect = null;
		Boolean cliDumpPackets = null;
		String cliProxyHost = null;
		Integer cliProxyPort = null;
		String cliProxyVersion = null;
		if (args != null) {
			for (int i = 0; i < args.length; i++) {
				String arg = args[i];
				if ("--config".equals(arg)) {
					configPath = nextValue(args, ++i, arg);
				} else if ("--port".equals(arg)) {
					cliPort = Integer.valueOf(parsePort(nextValue(args, ++i, arg), "--port"));
				} else if ("--bind".equals(arg)) {
					cliBind = nextValue(args, ++i, arg);
				} else if ("--protocol".equals(arg)) {
					cliProtocol = nextValue(args, ++i, arg);
				} else if ("--direct-translation".equals(arg)) {
					cliDirect = Boolean.valueOf(parseBoolean(nextValue(args, ++i, arg), "--direct-translation"));
				} else if ("--dump-packets".equals(arg)) {
					cliDumpPackets = Boolean.valueOf(parseBoolean(nextValue(args, ++i, arg), "--dump-packets"));
				} else if ("--proxy-host".equals(arg)) {
					cliProxyHost = nextValue(args, ++i, arg);
				} else if ("--proxy-port".equals(arg)) {
					cliProxyPort = Integer.valueOf(parsePort(nextValue(args, ++i, arg), "--proxy-port"));
				} else if ("--proxy-version".equals(arg)) {
					cliProxyVersion = nextValue(args, ++i, arg);
				} else {
					throw new IllegalArgumentException("Unknown argument '" + arg + "' (supported: --config <file>, --port <port>, --bind <address>, --protocol <tcp>, --direct-translation <bool>, --dump-packets <bool>, --proxy-host <host>, --proxy-port <port>, --proxy-version <version>)");
				}
			}
		}

		Properties props = new Properties();
		Path path = Paths.get(configPath != null ? configPath : DEFAULT_FILE);
		if (configPath != null) {
			if (!Files.isRegularFile(path)) throw new IOException("Config file not found: " + path.toAbsolutePath());
			loadProperties(path, props);
		} else if (Files.isRegularFile(path)) {
			loadProperties(path, props);
		}

		String bind = cliBind != null ? cliBind : props.getProperty("bind", DEFAULT_BIND).trim();
		int port = cliPort != null ? cliPort.intValue() : parsePort(props.getProperty("port", String.valueOf(DEFAULT_PORT)).trim(), "port");
		String protocol = cliProtocol != null ? cliProtocol : props.getProperty("protocol", DEFAULT_PROTOCOL).trim();
		String types = props.getProperty("types", "").trim();
		boolean directTranslation = cliDirect != null ? cliDirect.booleanValue()
				: parseBoolean(props.getProperty("directTranslation", String.valueOf(DIRECT_TRANSLATION)).trim(), "directTranslation");
		String proxyHost = cliProxyHost != null ? cliProxyHost : props.getProperty("proxyHost", DEFAULT_PROXY_HOST).trim();
		int proxyPort = cliProxyPort != null ? cliProxyPort.intValue()
				: parsePort(props.getProperty("proxyPort", String.valueOf(DEFAULT_PROXY_PORT)).trim(), "proxyPort");
		String proxyVersion = cliProxyVersion != null ? cliProxyVersion : props.getProperty("proxyVersion", DEFAULT_PROXY_VERSION).trim();
		boolean dumpPackets = cliDumpPackets != null ? cliDumpPackets.booleanValue()
				: parseBoolean(props.getProperty("dumpPackets", "false").trim(), "dumpPackets");
		int classicViewRadius = parseClassicViewRadius(props.getProperty("classicViewRadius",
				String.valueOf(WorldSession.DEFAULT_CLASSIC_VIEW_RADIUS)).trim(), "classicViewRadius");
		int classicViewHeight = parseClassicViewHeight(props.getProperty("classicViewHeight",
				String.valueOf(WorldSession.DEFAULT_CLASSIC_VIEW_HEIGHT)).trim(), "classicViewHeight");
		String classicViewRecenter = parseClassicViewRecenter(props.getProperty("classicViewRecenter", "edge").trim(),
				"classicViewRecenter");
		boolean classicRecenterOnRespawn = parseBoolean(props.getProperty("classicRecenterOnRespawn", "false").trim(),
				"classicRecenterOnRespawn");
		boolean classicRecenterOnChat = parseBoolean(props.getProperty("classicRecenterOnChat", "false").trim(),
				"classicRecenterOnChat");

		NetMappConfig config = new NetMappConfig();
		config.protocolVersions.putAll(parseVersionOverrides(props, "protocol.version."));
		String listenersProp = props.getProperty("listeners", "").trim();
		if (listenersProp.isEmpty()) {
			Listener listener = new Listener("main", bind, port, protocol, parseTypes(types));
			listener.protocolVersions.putAll(config.protocolVersions);
			listener.protocolVersions.putAll(parseVersionOverrides(props, "listener.main.protocol.version."));
			applyProxySettings(listener, props, "listener.main.", directTranslation, dumpPackets, proxyHost, proxyPort,
					proxyVersion, classicViewRadius, classicViewHeight, classicViewRecenter, classicRecenterOnRespawn,
					classicRecenterOnChat);
			config.listeners.add(listener);
		} else {
			for (String rawName : listenersProp.split(",")) {
				String name = rawName.trim();
				if (name.isEmpty()) continue;
				String prefix = "listener." + name + ".";
				String lBind = props.getProperty(prefix + "bind", bind).trim();
				int lPort = parsePort(props.getProperty(prefix + "port", String.valueOf(port)).trim(), prefix + "port");
				String lProtocol = props.getProperty(prefix + "protocol", protocol).trim();
				String lTypes = props.getProperty(prefix + "types", types).trim();
				Listener listener = new Listener(name, lBind, lPort, lProtocol, parseTypes(lTypes));
				listener.protocolVersions.putAll(config.protocolVersions);
				listener.protocolVersions.putAll(parseVersionOverrides(props, prefix + "protocol.version."));
				applyProxySettings(listener, props, prefix, directTranslation, dumpPackets, proxyHost, proxyPort,
						proxyVersion, classicViewRadius, classicViewHeight, classicViewRecenter,
						classicRecenterOnRespawn, classicRecenterOnChat);
				config.listeners.add(listener);
			}
		}
		if (config.listeners.isEmpty()) {
			throw new IllegalArgumentException("No listeners configured");
		}
		for (Listener l : config.listeners) validate(l);
		config.protocolFeatures = loadProtocolFeatures(props);
		return config;
	}

	/** Applies global defaults plus per-listener {@code <prefix>directTranslation/dumpPackets/proxyHost/proxyPort/proxyVersion} and classic view settings. */
	private static void applyProxySettings(Listener listener, Properties props, String prefix,
			boolean directTranslation, boolean dumpPackets, String proxyHost, int proxyPort, String proxyVersion,
			int classicViewRadius, int classicViewHeight, String classicViewRecenter, boolean classicRecenterOnRespawn,
			boolean classicRecenterOnChat) {
		listener.directTranslation = parseBoolean(
				props.getProperty(prefix + "directTranslation", String.valueOf(directTranslation)).trim(),
				prefix + "directTranslation");
		listener.dumpPackets = parseBoolean(
				props.getProperty(prefix + "dumpPackets", String.valueOf(dumpPackets)).trim(),
				prefix + "dumpPackets");
		listener.proxyHost = props.getProperty(prefix + "proxyHost", proxyHost).trim();
		listener.proxyPort = parsePort(props.getProperty(prefix + "proxyPort", String.valueOf(proxyPort)).trim(),
				prefix + "proxyPort");
		listener.proxyVersion = props.getProperty(prefix + "proxyVersion", proxyVersion).trim();
		listener.classicViewRadius = parseClassicViewRadius(
				props.getProperty(prefix + "classicViewRadius", String.valueOf(classicViewRadius)).trim(),
				prefix + "classicViewRadius");
		listener.classicViewHeight = parseClassicViewHeight(
				props.getProperty(prefix + "classicViewHeight", String.valueOf(classicViewHeight)).trim(),
				prefix + "classicViewHeight");
		listener.classicViewRecenter = parseClassicViewRecenter(
				props.getProperty(prefix + "classicViewRecenter", classicViewRecenter).trim(),
				prefix + "classicViewRecenter");
		listener.classicRecenterOnRespawn = parseBoolean(
				props.getProperty(prefix + "classicRecenterOnRespawn", String.valueOf(classicRecenterOnRespawn)).trim(),
				prefix + "classicRecenterOnRespawn");
		listener.classicRecenterOnChat = parseBoolean(
				props.getProperty(prefix + "classicRecenterOnChat", String.valueOf(classicRecenterOnChat)).trim(),
				prefix + "classicRecenterOnChat");
	}

	private static int parseClassicViewRadius(String value, String key) {
		int radius;
		try {
			radius = Integer.parseInt(value);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Invalid integer for " + key + ": " + value);
		}
		if (radius < 0 || radius > WorldSession.MAX_CLASSIC_VIEW_RADIUS) {
			throw new IllegalArgumentException(key + " must be between 0 and " + WorldSession.MAX_CLASSIC_VIEW_RADIUS);
		}
		return radius;
	}

	private static int parseClassicViewHeight(String value, String key) {
		int height;
		try {
			height = Integer.parseInt(value);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Invalid integer for " + key + ": " + value);
		}
		if (height < WorldSession.MIN_CLASSIC_VIEW_HEIGHT || height > WorldSession.MAX_CLASSIC_VIEW_HEIGHT
				|| height % 16 != 0) {
			throw new IllegalArgumentException(key + " must be a multiple of 16 between "
					+ WorldSession.MIN_CLASSIC_VIEW_HEIGHT + " and " + WorldSession.MAX_CLASSIC_VIEW_HEIGHT);
		}
		return height;
	}

	private static String parseClassicViewRecenter(String value, String key) {
		WorldSession.ClassicRecenterMode mode = WorldSession.ClassicRecenterMode.parse(value);
		if (mode == null) {
			throw new IllegalArgumentException("Invalid " + key + " '" + value
					+ "' (expected edge, page, center or off)");
		}
		return mode.name().toLowerCase(Locale.ROOT);
	}

	private static boolean parseBoolean(String value, String key) {
		if ("true".equalsIgnoreCase(value)) return true;
		if ("false".equalsIgnoreCase(value)) return false;
		throw new IllegalArgumentException("Invalid boolean for " + key + ": " + value);
	}

	private static Map<String, String> parseVersionOverrides(Properties props, String prefix) {
		Map<String, String> out = new LinkedHashMap<String, String>();
		for (String key : props.stringPropertyNames()) {
			if (!key.startsWith(prefix)) continue;
			String rest = key.substring(prefix.length()).trim();
			if (rest.isEmpty()) continue;
			int dot = rest.lastIndexOf('.');
			String network = dot < 0 ? "*"
					: io.github.SprainedSpark89.netmapp.version.base.VersionDetector.normalizeNetworkType(rest.substring(0, dot));
			String protocolStr = dot < 0 ? rest : rest.substring(dot + 1);
			int protocol;
			try {
				protocol = Integer.parseInt(protocolStr.trim());
			} catch (NumberFormatException e) {
				throw new IllegalArgumentException("Invalid protocol number in " + key + ": " + protocolStr);
			}
			String value = props.getProperty(key).trim();
			if (value.isEmpty()) throw new IllegalArgumentException("Missing version for " + key);
			out.put(network + ":" + protocol, value);
		}
		return out;
	}

	/** Applies {@code protocol.feature.<name>.(from|versions|networkTypes|default)} entries. */
	private static io.github.SprainedSpark89.netmapp.version.base.ProtocolFeatures loadProtocolFeatures(Properties props) {
		io.github.SprainedSpark89.netmapp.version.base.ProtocolFeatures features =
				io.github.SprainedSpark89.netmapp.version.base.ProtocolFeatures.defaults();
		String prefix = "protocol.feature.";
		for (String key : props.stringPropertyNames()) {
			if (!key.startsWith(prefix)) continue;
			String rest = key.substring(prefix.length());
			int dot = rest.lastIndexOf('.');
			String name = dot < 0 ? rest : rest.substring(0, dot);
			String field = dot < 0 ? "default" : rest.substring(dot + 1);
			if (name.trim().isEmpty()) throw new IllegalArgumentException("Invalid protocol feature key: " + key);
			String value = props.getProperty(key).trim();
			io.github.SprainedSpark89.netmapp.version.base.ProtocolFeatures.Rule rule =
					features.rule(name.trim());
			if ("from".equals(field)) {
				rule.clear();
				rule.fromVersion = value;
			} else if ("versions".equals(field)) {
				rule.clear();
				rule.versions.addAll(parseTypes(value));
			} else if ("networkTypes".equals(field)) {
				rule.clear();
				rule.networkTypes.addAll(parseTypes(value));
			} else if ("default".equals(field)) {
				rule.clear();
				if (!"true".equalsIgnoreCase(value) && !"false".equalsIgnoreCase(value)) {
					throw new IllegalArgumentException("Invalid boolean for " + key + ": " + value);
				}
				rule.defaultValue = Boolean.valueOf(value);
			} else {
				throw new IllegalArgumentException("Unknown protocol feature field '" + field + "' in " + key);
			}
		}
		return features;
	}

	private static void loadProperties(Path path, Properties props) throws IOException {
		try (InputStream in = Files.newInputStream(path);
			 InputStreamReader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
			props.load(reader);
		}
	}

	private static String nextValue(String[] args, int index, String option) {
		if (index >= args.length) throw new IllegalArgumentException("Missing value for " + option);
		return args[index];
	}

	private static int parsePort(String value, String key) {
		int port;
		try {
			port = Integer.parseInt(value);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Invalid port for " + key + ": " + value);
		}
		if (port < 1 || port > 65535) {
			throw new IllegalArgumentException("Port for " + key + " must be 1-65535: " + port);
		}
		return port;
	}

	private static Set<String> parseTypes(String value) {
		Set<String> out = new LinkedHashSet<String>();
		if (value == null) return out;
		for (String part : value.split(",")) {
			String s = part.trim();
			if (!s.isEmpty()) out.add(s);
		}
		return out;
	}

	private static void validate(Listener l) {
		if (l.name == null || l.name.trim().isEmpty()) throw new IllegalArgumentException("Listener name cannot be empty");
		if (l.bindAddress == null || l.bindAddress.trim().isEmpty()) throw new IllegalArgumentException("Listener " + l.name + " has no bind address");
		if (l.port < 1 || l.port > 65535) throw new IllegalArgumentException("Listener " + l.name + " has invalid port " + l.port);
		if (l.protocol == null || l.protocol.trim().isEmpty()) throw new IllegalArgumentException("Listener " + l.name + " has no protocol");
		if (l.proxyHost == null || l.proxyHost.trim().isEmpty()) throw new IllegalArgumentException("Listener " + l.name + " has no proxyHost");
		if (l.proxyVersion == null || l.proxyVersion.trim().isEmpty()) throw new IllegalArgumentException("Listener " + l.name + " has no proxyVersion");
	}
}
