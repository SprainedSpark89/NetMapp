package io.github.SprainedSpark89.netmapp.version.base;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.github.SprainedSpark89.netmapp.NetMapp;

/**
 * Structured packet layout used by generated version tables for packets whose fields cannot be
 * expressed as a flat list. A spec string is a comma separated list of items:
 *
 * <pre>
 *   VarInt id, VarInt count, count * [String name, VarInt value]
 *   byte flags, if flags != 0 [ String optional ]
 *   VarInt type, switch type { 0: [float progress], 2: [String name], default: [] }
 * </pre>
 *
 * <ul>
 *   <li><b>field</b> - normal {@code type name} pair, same tokens as the flat specs in
 *       {@link DefinedPacket}. {@code Bytes(expr)} is a raw byte run whose length is the value of
 *       an earlier field / expression (no length prefix on the wire).</li>
 *   <li><b>repeat</b> - {@code expr * [ items ]}: reads the body repeatedly, {@code expr} evaluates
 *       to the repeat count using previously read fields.</li>
 *   <li><b>if</b> - {@code if expr [ items ]} with optional {@code else [ items ]}; only the taken
 *       branch is on the wire.</li>
 *   <li><b>switch</b> - {@code switch expr { label: [ items ], ... }} with integer or string labels
 *       and an optional {@code default}.</li>
 * </ul>
 *
 * Expressions use earlier field names, integer/string literals, parentheses and the operators
 * {@code == != < <= > >= && || ! & | << >> + - * /}. Booleans are numbers on the wire (0 = false).
 *
 * <p>Values stay in one flat list in {@link ParsedPacket#values} (and in {@link Packet#args} order
 * for flat specs): repeats contribute one value per field per iteration and conditionals only
 * contribute the fields of the branch taken, so writing replays the same decisions from the values
 * already written.
 */
public final class PacketLayout {

	public interface Item {
	}

	public static final class Field implements Item {
		public final String token;       // as written, e.g. "VarInt", "int[]", "Bytes(dataLength)"
		public final Class<?> type;
		public final String name;
		public final String lengthExpr;  // non-null only for Bytes(expr)

		Field(String token, Class<?> type, String name, String lengthExpr) {
			this.token = token;
			this.type = type;
			this.name = name;
			this.lengthExpr = lengthExpr;
		}
	}

	public static final class Repeat implements Item {
		public final String countExpr;
		public final List<Item> body;

		Repeat(String countExpr, List<Item> body) {
			this.countExpr = countExpr;
			this.body = body;
		}
	}

	public static final class Cond implements Item {
		public final String condition;
		public final List<Item> thenItems;
		public final List<Item> elseItems;

		Cond(String condition, List<Item> thenItems, List<Item> elseItems) {
			this.condition = condition;
			this.thenItems = thenItems;
			this.elseItems = elseItems;
		}
	}

	public static final class Switch implements Item {
		public final String expr;
		public final List<Case> cases;

		Switch(String expr, List<Case> cases) {
			this.expr = expr;
			this.cases = cases;
		}
	}

	public static final class Case {
		public final String label;     // null for default
		public final List<Item> body;

		Case(String label, List<Item> body) {
			this.label = label;
			this.body = body;
		}
	}

	private final List<Item> items;

	private PacketLayout(List<Item> items) {
		this.items = items;
	}

	/** True when the layout contains anything beyond a flat field list (repeat / if / switch / Bytes(n)). */
	public boolean isStructured() {
		for (Item i : items) {
			if (!(i instanceof Field)) return true;
			if (((Field) i).lengthExpr != null) return true;
		}
		return false;
	}

	public List<Item> getItems() {
		return items;
	}

	// ------------------------------------------------------------------ parse

	public static PacketLayout parse(String spec) {
		Parser p = new Parser(spec == null ? "" : spec);
		List<Item> items = p.parseItems('\0');
		p.skipSpace();
		if (!p.eof()) throw new IllegalArgumentException("Unexpected '" + p.peek() + "' in packet layout: " + spec);
		return new PacketLayout(items);
	}

	private static final class Parser {
		final String s;
		int pos;

		Parser(String s) {
			this.s = s;
		}

		boolean eof() {
			return pos >= s.length();
		}

		char peek() {
			return s.charAt(pos);
		}

		void skipSpace() {
			while (pos < s.length() && Character.isWhitespace(s.charAt(pos))) pos++;
		}

		boolean startsKeyword(String kw) {
			skipSpace();
			if (!s.startsWith(kw, pos)) return false;
			int end = pos + kw.length();
			return end >= s.length() || !Character.isLetterOrDigit(s.charAt(end));
		}

		/** Parses comma separated items until end of input (stop == 0) or the given closing character. */
		List<Item> parseItems(char stop) {
			List<Item> items = new ArrayList<Item>();
			while (true) {
				skipSpace();
				if (eof()) {
					if (stop != 0) throw new IllegalArgumentException("Missing '" + stop + "' in packet layout: " + s);
					return items;
				}
				if (stop != 0 && peek() == stop) {
					pos++;
					return items;
				}
				items.add(parseItem());
				skipSpace();
				if (!eof() && peek() == ',') {
					pos++;
				} else if (!eof() && peek() != stop) {
					throw new IllegalArgumentException("Expected ',' in packet layout at " + pos + ": " + s);
				}
			}
		}

		/** Reads raw text until one of the stop characters at bracket depth 0 (does not consume it). */
		String readExprUntil(char... stops) {
			skipSpace();
			int start = pos;
			while (pos < s.length()) {
				char c = s.charAt(pos);
				for (char st : stops) if (c == st) return s.substring(start, pos).trim();
				pos++;
			}
			throw new IllegalArgumentException("Unterminated expression in packet layout: " + s);
		}

		Item parseItem() {
			skipSpace();
			if (startsKeyword("if")) {
				pos += 2;
				String cond = readExprUntil('[');
				pos++; // [
				List<Item> thenItems = parseItems(']');
				List<Item> elseItems = new ArrayList<Item>();
				skipSpace();
				if (startsKeyword("else")) {
					pos += 4;
					skipSpace();
					if (eof() || peek() != '[') throw new IllegalArgumentException("Expected '[' after else in packet layout: " + s);
					pos++;
					elseItems = parseItems(']');
				}
				return new Cond(cond, thenItems, elseItems);
			}
			if (startsKeyword("switch")) {
				pos += 6;
				String expr = readExprUntil('{');
				pos++; // {
				List<Case> cases = new ArrayList<Case>();
				while (true) {
					skipSpace();
					if (eof()) throw new IllegalArgumentException("Unterminated switch in packet layout: " + s);
					if (peek() == '}') {
						pos++;
						break;
					}
					String label;
					if (startsKeyword("default")) {
						pos += 7;
						label = null;
					} else if (peek() == '"') {
						int end = s.indexOf('"', pos + 1);
						if (end < 0) throw new IllegalArgumentException("Unterminated string label in packet layout: " + s);
						label = s.substring(pos + 1, end);
						pos = end + 1;
					} else {
						int start = pos;
						while (pos < s.length() && (Character.isLetterOrDigit(s.charAt(pos)) || s.charAt(pos) == '-')) pos++;
						label = s.substring(start, pos);
						if (label.isEmpty()) throw new IllegalArgumentException("Expected case label in packet layout: " + s);
					}
					skipSpace();
					if (eof() || peek() != ':') throw new IllegalArgumentException("Expected ':' after switch label in packet layout: " + s);
					pos++;
					skipSpace();
					if (eof() || peek() != '[') throw new IllegalArgumentException("Expected '[' after switch label in packet layout: " + s);
					pos++;
					List<Item> body = parseItems(']');
					cases.add(new Case(label, body));
					skipSpace();
					if (!eof() && peek() == ',') pos++;
				}
				return new Switch(expr, cases);
			}
			// A repeat looks like `expr * [ items ]`: scan to the first top-level '[' and see whether
			// the text just before it ends with '*'. A field in contrast never contains '[' except the
			// `[]` array suffix directly after its type token.
			int scan = pos;
			int bracket = -1;
			while (scan < s.length()) {
				char c = s.charAt(scan);
				if (c == '[') {
					if (scan + 1 < s.length() && s.charAt(scan + 1) == ']') {
						scan += 2; // array type suffix, part of the type token
						continue;
					}
					bracket = scan;
					break;
				}
				if (c == ',' || c == ']' || c == '}') break;
				if (c == '(') {
					// skip parenthesised type parameter such as Bytes(dataLength)
					int depth = 1;
					scan++;
					while (scan < s.length() && depth > 0) {
						if (s.charAt(scan) == '(') depth++;
						else if (s.charAt(scan) == ')') depth--;
						scan++;
					}
					continue;
				}
				scan++;
			}
			if (bracket >= 0) {
				String before = s.substring(pos, bracket).trim();
				if (before.endsWith("*")) {
					String countExpr = before.substring(0, before.length() - 1).trim();
					if (countExpr.isEmpty()) throw new IllegalArgumentException("Missing repeat count in packet layout: " + s);
					pos = bracket + 1;
					List<Item> body = parseItems(']');
					return new Repeat(countExpr, body);
				}
			}
			return parseField();
		}

		Field parseField() {
			skipSpace();
			int start = pos;
			// type token: identifier, optional (parameter), optional [] suffix(es)
			while (pos < s.length() && (Character.isLetterOrDigit(s.charAt(pos)) || s.charAt(pos) == '_')) pos++;
			if (pos == start) throw new IllegalArgumentException("Expected field type in packet layout at " + pos + ": " + s);
			StringBuilder tok = new StringBuilder(s.substring(start, pos));
			while (pos < s.length() && (s.charAt(pos) == '[' || s.charAt(pos) == '(')) {
				if (s.charAt(pos) == '[') {
					if (pos + 1 < s.length() && s.charAt(pos + 1) == ']') {
						tok.append("[]");
						pos += 2;
					} else break;
				} else {
					int depth = 1;
					int pstart = pos;
					pos++;
					while (pos < s.length() && depth > 0) {
						if (s.charAt(pos) == '(') depth++;
						else if (s.charAt(pos) == ')') depth--;
						pos++;
					}
					tok.append(s.substring(pstart, pos));
				}
			}
			skipSpace();
			int nstart = pos;
			while (pos < s.length() && s.charAt(pos) != ',' && s.charAt(pos) != ']' && s.charAt(pos) != '}') pos++;
			String name = s.substring(nstart, pos).trim();
			String token = tok.toString();
			String typeName = token;
			String lenExpr = null;
			int lp = token.indexOf('(');
			if (lp >= 0 && token.endsWith(")")) {
				typeName = token.substring(0, lp);
				lenExpr = token.substring(lp + 1, token.length() - 1).trim();
				if (!typeName.equals("Bytes") || lenExpr.isEmpty())
					throw new IllegalArgumentException("Unsupported parameterised field type '" + token + "' in packet layout: " + s);
			}
			Class<?> type;
			try {
				type = DefinedPacket.resolveType(typeName);
			} catch (IllegalArgumentException e) {
				throw new IllegalArgumentException("Unknown packet field type '" + token + "' in packet layout: " + s);
			}
			return new Field(token, type, name.isEmpty() ? null : name, lenExpr);
		}
	}

	// ------------------------------------------------------------------ read

	public void read(Packet packet, ByteBuffer buf, ParsedPacket out, StringBuilder desc) {
		Map<String, Object> env = new HashMap<String, Object>();
		readItems(items, packet, buf, out, desc, env);
	}

	private void readItems(List<Item> list, Packet packet, ByteBuffer buf, ParsedPacket out, StringBuilder desc,
			Map<String, Object> env) {
		for (Item item : list) {
			if (item instanceof Field) {
				Field f = (Field) item;
				Object value;
				if (f.lengthExpr != null) {
					int n = (int) Expr.evalLong(f.lengthExpr, env);
					if (n < 0 || buf.remaining() < n) throw new BufferUnderflowException();
					byte[] arr = new byte[n];
					buf.get(arr);
					out.values.add(arr);
					desc.append("Bytes[").append(n).append("], ");
					value = arr;
				} else {
					NetMapp.parseArgs(packet, buf, out, desc, f.type);
					value = out.values.get(out.values.size() - 1);
				}
				if (f.name != null) env.put(f.name, value);
			} else if (item instanceof Repeat) {
				Repeat r = (Repeat) item;
				long n = Expr.evalLong(r.countExpr, env);
				if (n < 0 || n > Integer.MAX_VALUE) throw new IllegalArgumentException("Bad repeat count " + n + " for " + r.countExpr);
				for (long i = 0; i < n; i++) readItems(r.body, packet, buf, out, desc, env);
			} else if (item instanceof Cond) {
				Cond c = (Cond) item;
				if (Expr.evalBool(c.condition, env)) readItems(c.thenItems, packet, buf, out, desc, env);
				else readItems(c.elseItems, packet, buf, out, desc, env);
			} else if (item instanceof Switch) {
				Switch sw = (Switch) item;
				Object v = Expr.eval(sw.expr, env);
				Case c = selectCase(sw, v);
				if (c != null) readItems(c.body, packet, buf, out, desc, env);
			}
		}
	}

	/** Matches a switch label, tolerating bare vs {@code minecraft:} namespaced identifiers. */
	public static boolean matchesLabel(String label, Object value) {
		if (label == null || value == null) return false;
		String text = String.valueOf(value);
		if (label.equals(text)) return true;
		if (label.startsWith("minecraft:")) return label.substring(10).equals(text);
		if (text.startsWith("minecraft:")) return label.equals(text.substring(10));
		return false;
	}

	private static Case selectCase(Switch sw, Object value) {
		Case def = null;
		for (Case c : sw.cases) {
			if (c.label == null) {
				def = c;
			} else if (value instanceof Number) {
				try {
					if (Long.parseLong(c.label.trim()) == ((Number) value).longValue()) return c;
				} catch (NumberFormatException ignored) {
				}
			} else if (matchesLabel(c.label, value)) {
				return c;
			}
		}
		return def;
	}

	// ------------------------------------------------------------------ write

	public void write(ByteBuffer out, Packet packet, List<?> values) {
		Map<String, Object> env = new HashMap<String, Object>();
		int[] cursor = new int[] { 0 };
		writeItems(items, out, packet, values, cursor, env, packet.isModern());
		if (cursor[0] != values.size()) {
			throw new IllegalArgumentException("Packet " + packet.packetType + " layout consumed " + cursor[0]
					+ " values, got " + values.size());
		}
	}

	private void writeItems(List<Item> list, ByteBuffer out, Packet packet, List<?> values, int[] cursor,
			Map<String, Object> env, boolean modern) {
		for (Item item : list) {
			if (item instanceof Field) {
				Field f = (Field) item;
				if (cursor[0] >= values.size()) {
					throw new IllegalArgumentException("Packet " + packet.packetType + " is missing value for field " + f.token + " " + f.name);
				}
				Object value = values.get(cursor[0]++);
				if (f.lengthExpr != null) {
					byte[] arr = (byte[]) value;
					int n = (int) Expr.evalLong(f.lengthExpr, env);
					if (arr == null || arr.length != n) {
						throw new IllegalArgumentException("Packet " + packet.packetType + " field " + f.name + " expects "
								+ n + " bytes, got " + (arr == null ? "null" : arr.length));
					}
					out.put(arr);
				} else {
					PacketWriter.writeValue(out, packet, f.type, value, modern);
				}
				if (f.name != null) env.put(f.name, value);
			} else if (item instanceof Repeat) {
				Repeat r = (Repeat) item;
				long n = Expr.evalLong(r.countExpr, env);
				for (long i = 0; i < n; i++) writeItems(r.body, out, packet, values, cursor, env, modern);
			} else if (item instanceof Cond) {
				Cond c = (Cond) item;
				if (Expr.evalBool(c.condition, env)) writeItems(c.thenItems, out, packet, values, cursor, env, modern);
				else writeItems(c.elseItems, out, packet, values, cursor, env, modern);
			} else if (item instanceof Switch) {
				Switch sw = (Switch) item;
				Object v = Expr.eval(sw.expr, env);
				Case c = selectCase(sw, v);
				if (c != null) writeItems(c.body, out, packet, values, cursor, env, modern);
			}
		}
	}

	// ------------------------------------------------------------ expressions

	/** Evaluates a layout expression against field values (used by packet remapping/proxies). */
	public static Object evalExpr(String expr, Map<String, Object> env) {
		return Expr.eval(expr, env);
	}

	public static long evalLongExpr(String expr, Map<String, Object> env) {
		return Expr.evalLong(expr, env);
	}

	public static boolean evalBoolExpr(String expr, Map<String, Object> env) {
		return Expr.evalBool(expr, env);
	}

	/** Tiny expression evaluator for repeat counts / conditions / switch subjects. */
	static final class Expr {

		static long evalLong(String expr, Map<String, Object> env) {
			return asLong(eval(expr, env));
		}

		static boolean evalBool(String expr, Map<String, Object> env) {
			return truthy(eval(expr, env));
		}

		static boolean truthy(Object v) {
			if (v == null) return false;
			if (v instanceof Boolean) return ((Boolean) v).booleanValue();
			if (v instanceof Number) return ((Number) v).longValue() != 0L;
			return true;
		}

		static long asLong(Object v) {
			if (v instanceof Boolean) return ((Boolean) v).booleanValue() ? 1 : 0;
			if (v instanceof Number) return ((Number) v).longValue();
			throw new IllegalArgumentException("Expected number in layout expression, got " + v);
		}

		static Object eval(String expr, Map<String, Object> env) {
			Lexer lx = new Lexer(expr, env);
			Object v = lx.parseOr();
			lx.skip();
			if (!lx.eof()) throw new IllegalArgumentException("Trailing '" + lx.peek() + "' in layout expression: " + expr);
			return v;
		}

		private static final class Lexer {
			final String s;
			final Map<String, Object> env;
			int pos;

			Lexer(String s, Map<String, Object> env) {
				this.s = s;
				this.env = env;
			}

			boolean eof() {
				return pos >= s.length();
			}

			char peek() {
				return s.charAt(pos);
			}

			void skip() {
				while (pos < s.length() && Character.isWhitespace(s.charAt(pos))) pos++;
			}

			boolean eat(String op) {
				skip();
				if (s.startsWith(op, pos)) {
					// don't let single-char operators consume two-char ones ("<" vs "<=" / "<<", "&" vs "&&", ...)
					if (op.length() == 1 && pos + 1 < s.length()) {
						char o = op.charAt(0);
						char next = s.charAt(pos + 1);
						boolean operatorChar = o == '<' || o == '>' || o == '!' || o == '=' || o == '&' || o == '|';
						if (operatorChar && next == '=') return false;
						if (next == o && (o == '<' || o == '>' || o == '&' || o == '|')) return false;
					}
					pos += op.length();
					return true;
				}
				return false;
			}

			Object parseOr() {
				Object left = parseAnd();
				while (eat("||")) {
					Object right = parseAnd();
					left = truthy(left) || truthy(right);
				}
				return left;
			}

			Object parseAnd() {
				Object left = parseBitOr();
				while (eat("&&")) {
					Object right = parseBitOr();
					left = truthy(left) && truthy(right);
				}
				return left;
			}

			Object parseBitOr() {
				Object left = parseBitAnd();
				while (eat("|")) {
					Object right = parseBitAnd();
					left = asLong(left) | asLong(right);
				}
				return left;
			}

			Object parseBitAnd() {
				Object left = parseEquality();
				while (eat("&")) {
					Object right = parseEquality();
					left = asLong(left) & asLong(right);
				}
				return left;
			}

			Object parseEquality() {
				Object left = parseRelational();
				while (true) {
					if (eat("==")) {
						Object right = parseRelational();
						left = equal(left, right) ? 1L : 0L;
					} else if (eat("!=")) {
						Object right = parseRelational();
						left = equal(left, right) ? 0L : 1L;
					} else {
						return left;
					}
				}
			}

			private boolean equal(Object a, Object b) {
				if (a instanceof Number && b instanceof Number) return ((Number) a).longValue() == ((Number) b).longValue();
				if (a instanceof Boolean || b instanceof Boolean) return truthy(a) == truthy(b);
				return a == null ? b == null : a.equals(b);
			}

			Object parseRelational() {
				Object left = parseShift();
				while (true) {
					if (eat("<=")) {
						left = asLong(left) <= asLong(parseShift()) ? 1L : 0L;
					} else if (eat(">=")) {
						left = asLong(left) >= asLong(parseShift()) ? 1L : 0L;
					} else if (eat("<")) {
						left = asLong(left) < asLong(parseShift()) ? 1L : 0L;
					} else if (eat(">")) {
						left = asLong(left) > asLong(parseShift()) ? 1L : 0L;
					} else {
						return left;
					}
				}
			}

			Object parseShift() {
				Object left = parseAdditive();
				while (true) {
					if (eat("<<")) {
						left = asLong(left) << asLong(parseAdditive());
					} else if (eat(">>")) {
						left = asLong(left) >> asLong(parseAdditive());
					} else {
						return left;
					}
				}
			}

			Object parseAdditive() {
				Object left = parseMultiplicative();
				while (true) {
					if (eat("+")) {
						left = asLong(left) + asLong(parseMultiplicative());
					} else if (eat("-")) {
						left = asLong(left) - asLong(parseMultiplicative());
					} else {
						return left;
					}
				}
			}

			Object parseMultiplicative() {
				Object left = parseUnary();
				while (true) {
					if (eat("*")) {
						left = asLong(left) * asLong(parseUnary());
					} else if (eat("/")) {
						left = asLong(left) / asLong(parseUnary());
					} else {
						return left;
					}
				}
			}

			Object parseUnary() {
				if (eat("!")) return truthy(parseUnary()) ? 0L : 1L;
				if (eat("-")) return -asLong(parseUnary());
				if (eat("~")) return ~asLong(parseUnary());
				if (eat("+")) return asLong(parseUnary());
				return parsePrimary();
			}

			Object parsePrimary() {
				skip();
				if (eof()) throw new IllegalArgumentException("Unexpected end of layout expression: " + s);
				char c = peek();
				if (c == '(') {
					pos++;
					Object v = parseOr();
					if (!eat(")")) throw new IllegalArgumentException("Missing ')' in layout expression: " + s);
					return v;
				}
				if (c == '"') {
					int end = s.indexOf('"', pos + 1);
					if (end < 0) throw new IllegalArgumentException("Unterminated string in layout expression: " + s);
					String v = s.substring(pos + 1, end);
					pos = end + 1;
					return v;
				}
				if (Character.isDigit(c)) {
					int start = pos;
					while (pos < s.length() && (Character.isLetterOrDigit(s.charAt(pos)))) pos++;
					String num = s.substring(start, pos);
					if (num.startsWith("0x") || num.startsWith("0X")) return Long.parseLong(num.substring(2), 16);
					return Long.parseLong(num);
				}
				if (Character.isLetter(c) || c == '_' || c == '$') {
					int start = pos;
					while (pos < s.length() && (Character.isLetterOrDigit(s.charAt(pos)) || s.charAt(pos) == '_' || s.charAt(pos) == '$')) pos++;
					String id = s.substring(start, pos);
					if (id.equals("true")) return 1L;
					if (id.equals("false")) return 0L;
					if (id.equals("null")) return null;
					if (!env.containsKey(id)) throw new IllegalArgumentException("Unknown field '" + id + "' in layout expression: " + s);
					return env.get(id);
				}
				throw new IllegalArgumentException("Unexpected '" + c + "' in layout expression: " + s);
			}
		}
	}
}
