package io.github.SprainedSpark89.netmapp;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Hashtable;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;

/**
 * Resolves a listener's {@code proxyHost} (an IP literal or a domain name) to the address the proxy
 * connects to. Domain names use the same lookup order as a Minecraft client when the target port is
 * the default 25565: first a {@code _minecraft._tcp.<host>} SRV record (for servers that are only
 * reachable through SRV, e.g. shared hosting domains), then a normal A/AAAA lookup for the host on
 * the configured port. An explicit non-default {@code proxyPort} skips SRV and connects to the
 * domain directly on that port.
 */
final class ProxyTargetResolver {

	private static final int DEFAULT_MINECRAFT_PORT = 25565;
	private static final long CACHE_TTL_MS = 60_000L;
	private static final ConcurrentHashMap<String, CachedAddress> CACHE = new ConcurrentHashMap<String, CachedAddress>();

	private ProxyTargetResolver() {
	}

	private static final class CachedAddress {
		final InetSocketAddress address;
		final long expiresAt;

		CachedAddress(InetSocketAddress address, long expiresAt) {
			this.address = address;
			this.expiresAt = expiresAt;
		}
	}

	static InetSocketAddress resolve(String host, int port) throws UnknownHostException {
		if (host == null) throw new UnknownHostException("No proxyHost configured");
		String h = host.trim();
		if (h.startsWith("[") && h.endsWith("]") && h.length() > 2) {
			h = h.substring(1, h.length() - 1);
		}
		if (h.isEmpty()) throw new UnknownHostException("No proxyHost configured");

		String key = h.toLowerCase(Locale.ROOT) + "|" + port;
		long now = System.currentTimeMillis();
		CachedAddress cached = CACHE.get(key);
		if (cached != null && cached.expiresAt > now) {
			return cached.address;
		}

		InetSocketAddress resolved;
		if (port == DEFAULT_MINECRAFT_PORT && !isIpLiteral(h) && h.indexOf('.') >= 0) {
			SrvRecord srv = lookupMinecraftSrv(h);
			if (srv != null) {
				InetAddress target = InetAddress.getByName(srv.target);
				resolved = new InetSocketAddress(target, srv.port);
			} else {
				resolved = new InetSocketAddress(InetAddress.getByName(h), port);
			}
		} else {
			resolved = new InetSocketAddress(InetAddress.getByName(h), port);
		}
		CACHE.put(key, new CachedAddress(resolved, now + CACHE_TTL_MS));
		return resolved;
	}

	/** True for IPv4 dotted quads and anything containing ':' (IPv6); no DNS needed for those. */
	static boolean isIpLiteral(String h) {
		if (h.indexOf(':') >= 0) return true;
		String[] parts = h.split("\\.", -1);
		if (parts.length != 4) return false;
		for (String part : parts) {
			if (part.isEmpty() || part.length() > 3) return false;
			for (int i = 0; i < part.length(); i++) {
				if (!Character.isDigit(part.charAt(i))) return false;
			}
			if (Integer.parseInt(part) > 255) return false;
		}
		return true;
	}

	static final class SrvRecord {
		final int priority;
		final int weight;
		final int port;
		final String target;

		SrvRecord(int priority, int weight, int port, String target) {
			this.priority = priority;
			this.weight = weight;
			this.port = port;
			this.target = target;
		}
	}

	/** Best-effort Minecraft SRV lookup; returns null on any lookup/parse failure so callers fall back to A/AAAA. */
	static SrvRecord lookupMinecraftSrv(String host) {
		Hashtable<String, String> env = new Hashtable<String, String>();
		env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.dns.DnsContextFactory");
		// Keep SRV lookups snappy: when a domain has no SRV record we fall back to A/AAAA, and
		// resolution results are cached, so a 0.5s per-attempt timeout is plenty.
		env.put("com.sun.jndi.dns.timeout.initial", "500");
		env.put("com.sun.jndi.dns.timeout.retries", "1");
		DirContext ctx = null;
		try {
			ctx = new InitialDirContext(env);
			Attributes attrs = ctx.getAttributes("_minecraft._tcp." + host, new String[] { "SRV" });
			Attribute attr = attrs.get("SRV");
			if (attr == null) return null;

			List<SrvRecord> records = new ArrayList<SrvRecord>();
			NamingEnumeration<?> values = attr.getAll();
			try {
				while (values.hasMore()) {
					Object value = values.next();
					if (value == null) continue;
					// JNDI formats SRV data as: "<priority> <weight> <port> <target>."
					String[] parts = value.toString().trim().split("\\s+");
					if (parts.length < 4) continue;
					try {
						int priority = Integer.parseInt(parts[0]);
						int weight = Integer.parseInt(parts[1]);
						int port = Integer.parseInt(parts[2]);
						String target = parts[3];
						if (target.endsWith(".")) target = target.substring(0, target.length() - 1);
						// RFC 2782 uses "." for "service not available"
						if (target.isEmpty() || port < 1 || port > 65535) continue;
						records.add(new SrvRecord(priority, weight, port, target));
					} catch (NumberFormatException ignored) {
					}
				}
			} finally {
				values.close();
			}
			if (records.isEmpty()) return null;

			Collections.sort(records, new Comparator<SrvRecord>() {
				@Override
				public int compare(SrvRecord a, SrvRecord b) {
					if (a.priority != b.priority) return Integer.compare(a.priority, b.priority);
					return Integer.compare(b.weight, a.weight);
				}
			});
			return records.get(0);
		} catch (NamingException e) {
			return null;
		} catch (RuntimeException e) {
			return null;
		} finally {
			if (ctx != null) {
				try {
					ctx.close();
				} catch (NamingException ignored) {
				}
			}
		}
	}
}
