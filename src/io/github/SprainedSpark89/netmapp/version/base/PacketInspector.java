package io.github.SprainedSpark89.netmapp.version.base;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Human-readable packet inspection utilities.
 *
 * <pre>
 * ParsedPacket parsed = ...;                       // from PacketSession.read(...)
 * System.out.println(PacketInspector.describe(parsed)); // one-line summary
 * System.out.println(PacketInspector.dump(parsed));     // multi-line fields + raw bytes
 * Map&lt;String, List&lt;Object&gt;&gt; fields = PacketInspector.fields(parsed);
 * </pre>
 *
 * <p>Fields are named using the same layout/spec rules that {@link PacketLayout} and the flat
 * packet tables use, so structured repeats/conditionals are expanded in wire order.
 */
public final class PacketInspector {

	private static final int MAX_HEX_BYTES = 64;

	private PacketInspector() {
	}

	/** Named field values in wire order. Repeated layout fields are grouped under one key. */
	public static Map<String, List<Object>> fields(ParsedPacket parsed) {
		Map<String, List<Object>> out = new LinkedHashMap<String, List<Object>>();
		if (parsed == null || parsed.packet == null) return out;
		Packet packet = parsed.packet;
		List<Object> values = parsed.values == null ? new ArrayList<Object>() : parsed.values;
		if (packet.layout != null) {
			int[] cursor = new int[] { 0 };
			Map<String, Object> env = new HashMap<String, Object>();
			collectLayout(packet.layout.getItems(), values, cursor, env, out);
			appendExtras(values, cursor[0], out);
		} else {
			int count = Math.max(packet.args.size(), packet.argsDesc.size());
			int consumed = 0;
			for (int i = 0; i < count; i++) {
				String name = i < packet.argsDesc.size() ? packet.argsDesc.get(i) : null;
				if (name == null || name.isEmpty()) name = "arg" + i;
				Object value = i < values.size() ? values.get(i) : null;
				add(out, name, value);
				if (i < values.size()) consumed = i + 1;
			}
			appendExtras(values, consumed, out);
		}
		return out;
	}

	private static void appendExtras(List<Object> values, int consumed, Map<String, List<Object>> out) {
		for (int i = consumed; i < values.size(); i++) add(out, "extra" + (i - consumed), values.get(i));
	}

	private static void collectLayout(List<PacketLayout.Item> items, List<Object> values, int[] cursor,
			Map<String, Object> env, Map<String, List<Object>> out) {
		int synthetic = 0;
		for (PacketLayout.Item item : items) {
			if (item instanceof PacketLayout.Field) {
				PacketLayout.Field f = (PacketLayout.Field) item;
				Object value = cursor[0] < values.size() ? values.get(cursor[0]++) : null;
				String name = f.name != null ? f.name : "field" + (synthetic++);
				add(out, name, value);
				env.put(name, value);
			} else if (item instanceof PacketLayout.Repeat) {
				PacketLayout.Repeat r = (PacketLayout.Repeat) item;
				long n = evalLong(r.countExpr, env, values);
				for (long i = 0; i < n && cursor[0] < values.size(); i++) {
					collectLayout(r.body, values, cursor, env, out);
				}
			} else if (item instanceof PacketLayout.Cond) {
				PacketLayout.Cond c = (PacketLayout.Cond) item;
				boolean takeThen;
				try {
					takeThen = PacketLayout.evalBoolExpr(c.condition, env);
				} catch (RuntimeException e) {
					takeThen = true;
				}
				collectLayout(takeThen ? c.thenItems : c.elseItems, values, cursor, env, out);
			} else if (item instanceof PacketLayout.Switch) {
				PacketLayout.Switch sw = (PacketLayout.Switch) item;
				Object selector;
				try {
					selector = PacketLayout.evalExpr(sw.expr, env);
				} catch (RuntimeException e) {
					selector = null;
				}
				PacketLayout.Case chosen = selectCase(sw, selector);
				if (chosen != null) collectLayout(chosen.body, values, cursor, env, out);
			}
		}
	}

	private static long evalLong(String expr, Map<String, Object> env, List<Object> values) {
		try {
			return PacketLayout.evalLongExpr(expr, env);
		} catch (RuntimeException e) {
			return 0L;
		}
	}

	private static PacketLayout.Case selectCase(PacketLayout.Switch sw, Object value) {
		PacketLayout.Case def = null;
		for (PacketLayout.Case c : sw.cases) {
			if (c.label == null) {
				def = c;
				continue;
			}
			if (value instanceof Number) {
				try {
					if (Long.parseLong(c.label.trim()) == ((Number) value).longValue()) return c;
				} catch (NumberFormatException ignored) {
				}
			}
			if (PacketLayout.matchesLabel(c.label, value)) return c;
		}
		return def;
	}

	private static void add(Map<String, List<Object>> map, String name, Object value) {
		List<Object> list = map.get(name);
		if (list == null) {
			list = new ArrayList<Object>();
			map.put(name, list);
		}
		list.add(value);
	}

	/** One-line summary suitable for logs. */
	public static String describe(ParsedPacket parsed) {
		if (parsed == null || parsed.packet == null) return "(null packet)";
		Packet p = parsed.packet;
		StringBuilder sb = new StringBuilder();
		sb.append(p.packetType).append('#').append(p.packetID);
		Versions version = p.ownerVersion;
		if (version != null) sb.append(" [").append(version.version).append(']');
		Map<String, List<Object>> fields = fields(parsed);
		if (!fields.isEmpty()) sb.append(' ');
		boolean first = true;
		for (Map.Entry<String, List<Object>> entry : fields.entrySet()) {
			if (!first) sb.append(", ");
			first = false;
			sb.append(entry.getKey()).append('=');
			List<Object> values = entry.getValue();
			if (values.size() == 1) {
				sb.append(formatValue(values.get(0)));
			} else {
				sb.append('[');
				for (int i = 0; i < values.size(); i++) {
					if (i > 0) sb.append(", ");
					sb.append(formatValue(values.get(i)));
				}
				sb.append(']');
			}
		}
		return sb.toString();
	}

	/** Multi-line dump including packet identity, named fields, raw bytes and follow-up packets. */
	public static String dump(ParsedPacket parsed) {
		StringBuilder sb = new StringBuilder();
		appendDump(sb, parsed, "");
		return sb.toString();
	}

	private static void appendDump(StringBuilder sb, ParsedPacket parsed, String indent) {
		if (parsed == null || parsed.packet == null) {
			sb.append(indent).append("(null packet)\n");
			return;
		}
		Packet p = parsed.packet;
		Versions version = p.ownerVersion;
		sb.append(indent).append("Packet: ").append(p.packetType).append(" (id=0x")
				.append(Integer.toHexString(p.packetID)).append(", class=").append(p.getClass().getSimpleName()).append(")\n");
		sb.append(indent).append("  Version: ").append(version == null ? "unknown" : version.version)
				.append("  State: ").append(p.state == null ? "*" : p.state)
				.append("  Flow: ").append(p.flow == null ? "*" : p.flow).append('\n');
		if (parsed.rawData != null) {
			sb.append(indent).append("  Raw (").append(parsed.rawData.length).append(" bytes): ")
					.append(hex(parsed.rawData, MAX_HEX_BYTES)).append('\n');
		} else {
			sb.append(indent).append("  Raw: (none)\n");
		}
		Map<String, List<Object>> fields = fields(parsed);
		sb.append(indent).append("  Fields (").append(fields.size()).append("):\n");
		if (fields.isEmpty()) {
			sb.append(indent).append("    (none)\n");
		} else {
			for (Map.Entry<String, List<Object>> entry : fields.entrySet()) {
				List<Object> values = entry.getValue();
				if (values.size() == 1) {
					sb.append(indent).append("    ").append(entry.getKey()).append(" = ")
							.append(formatValue(values.get(0))).append('\n');
				} else {
					sb.append(indent).append("    ").append(entry.getKey()).append(" [").append(values.size()).append("]:\n");
					for (int i = 0; i < values.size(); i++) {
						sb.append(indent).append("      [").append(i).append("] = ")
								.append(formatValue(values.get(i))).append('\n');
					}
				}
			}
		}
		if (parsed.followUps != null && !parsed.followUps.isEmpty()) {
			sb.append(indent).append("  Follow-ups (").append(parsed.followUps.size()).append("):\n");
			for (int i = 0; i < parsed.followUps.size(); i++) {
				sb.append(indent).append("    #").append(i).append('\n');
				appendDump(sb, parsed.followUps.get(i), indent + "      ");
			}
		}
	}

	/** Formats one packet field value compactly and safely (truncates large byte arrays). */
	public static String formatValue(Object value) {
		if (value == null) return "null";
		if (value instanceof String) return quote((String) value);
		if (value instanceof byte[]) return "byte[" + ((byte[]) value).length + "] " + hex((byte[]) value, 32);
		if (value instanceof short[]) return arrayString("short", (short[]) value, ((short[]) value).length);
		if (value instanceof int[]) return arrayString("int", (int[]) value, ((int[]) value).length);
		if (value instanceof long[]) return arrayString("long", (long[]) value, ((long[]) value).length);
		if (value instanceof float[]) return arrayString("float", (float[]) value, ((float[]) value).length);
		if (value instanceof double[]) return arrayString("double", (double[]) value, ((double[]) value).length);
		if (value instanceof boolean[]) return arrayString("boolean", (boolean[]) value, ((boolean[]) value).length);
		if (value instanceof char[]) return arrayString("char", (char[]) value, ((char[]) value).length);
		if (value instanceof Object[]) {
			Object[] array = (Object[]) value;
			StringBuilder sb = new StringBuilder("[");
			for (int i = 0; i < array.length && i < 32; i++) {
				if (i > 0) sb.append(", ");
				sb.append(formatValue(array[i]));
			}
			if (array.length > 32) sb.append(", ...(").append(array.length - 32).append(" more)");
			return sb.append(']').toString();
		}
		if (value instanceof Collection) {
			Collection<?> collection = (Collection<?>) value;
			StringBuilder sb = new StringBuilder("[");
			int i = 0;
			for (Object item : collection) {
				if (i > 0) sb.append(", ");
				if (i++ >= 32) {
					sb.append("...(").append(collection.size() - 32).append(" more)");
					break;
				}
				sb.append(formatValue(item));
			}
			return sb.append(']').toString();
		}
		if (value instanceof Map) {
			StringBuilder sb = new StringBuilder("{");
			boolean first = true;
			for (Map.Entry<?, ?> entry : ((Map<?, ?>) value).entrySet()) {
				if (!first) sb.append(", ");
				first = false;
				sb.append(formatValue(entry.getKey())).append(": ").append(formatValue(entry.getValue()));
			}
			return sb.append('}').toString();
		}
		if (value instanceof Nbt) return "NBT " + ((Nbt) value).snbt();
		if (value instanceof ItemStackData) return "ItemStack{" + value + "}";
		if (value instanceof IDable) {
			IDable ref = (IDable) value;
			return "IDable{" + (ref.stringID == null ? "" : ref.stringID) + "|" + ref.numID + "}";
		}
		if (value instanceof Character) return "'" + value + "'";
		return String.valueOf(value);
	}

	private static String arrayString(String type, Object array, int length) {
		StringBuilder sb = new StringBuilder(type).append('[').append(length).append("] [");
		int shown = Math.min(length, 16);
		for (int i = 0; i < shown; i++) {
			if (i > 0) sb.append(", ");
			Object v;
			if (array instanceof short[]) v = Short.valueOf(((short[]) array)[i]);
			else if (array instanceof int[]) v = Integer.valueOf(((int[]) array)[i]);
			else if (array instanceof long[]) v = Long.valueOf(((long[]) array)[i]);
			else if (array instanceof float[]) v = Float.valueOf(((float[]) array)[i]);
			else if (array instanceof double[]) v = Double.valueOf(((double[]) array)[i]);
			else if (array instanceof boolean[]) v = Boolean.valueOf(((boolean[]) array)[i]);
			else v = Character.valueOf(((char[]) array)[i]);
			sb.append(v);
		}
		if (length > shown) sb.append(", ...(").append(length - shown).append(" more)");
		return sb.append(']').toString();
	}

	/** Lowercase hex preview, limited to {@code maxBytes} bytes (append {@code ...} when truncated). */
	public static String hex(byte[] data, int maxBytes) {
		if (data == null) return "null";
		int limit = Math.min(data.length, Math.max(0, maxBytes));
		StringBuilder sb = new StringBuilder(limit * 3 + 3);
		for (int i = 0; i < limit; i++) {
			if (i > 0) sb.append(' ');
			int b = data[i] & 0xFF;
			if (b < 16) sb.append('0');
			sb.append(Integer.toHexString(b));
		}
		if (limit < data.length) sb.append(" ...");
		return sb.toString();
	}

	private static String quote(String value) {
		StringBuilder sb = new StringBuilder("\"");
		for (int i = 0; i < value.length(); i++) {
			char c = value.charAt(i);
			switch (c) {
			case '\\': sb.append("\\\\"); break;
			case '"': sb.append("\\\""); break;
			case '\n': sb.append("\\n"); break;
			case '\r': sb.append("\\r"); break;
			case '\t': sb.append("\\t"); break;
			default:
				if (c < 0x20 || c > 0x7e) sb.append(String.format("\\u%04x", Integer.valueOf(c)));
				else sb.append(c);
			}
		}
		return sb.append('"').toString();
	}
}
