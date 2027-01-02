package io.github.SprainedSpark89.netmapp.version.translation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketLayout;
import io.github.SprainedSpark89.netmapp.version.base.ParsedPacket;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

/** Maps packet values by canonical field name across flat and structured packet layouts. */
final class PacketFieldMapper {

	private static final Object ABSENT = new Object();
	private static final Set<String> KNOWN_RECIPE_SERIALIZERS = buildKnownRecipeSerializers();

	private PacketFieldMapper() {
	}

	static void collectFlat(Packet packet, List<Object> values, Map<String, List<Object>> out) {
		int count = Math.max(packet.args.size(), packet.argsDesc.size());
		for (int i = 0; i < count; i++) {
			String name = i < packet.argsDesc.size() ? packet.argsDesc.get(i) : null;
			if (name == null || name.isEmpty()) name = "arg" + i;
			addValue(out, name, i < values.size() ? values.get(i) : null);
		}
	}

	static void collectLayout(PacketLayout layout, List<Object> values, Map<String, List<Object>> out) {
		collectItems(layout.getItems(), values, new int[] { 0 }, new HashMap<String, Object>(), out);
	}

	private static void collectItems(List<PacketLayout.Item> items, List<Object> values, int[] cursor,
			Map<String, Object> env, Map<String, List<Object>> out) {
		int synthetic = 0;
		for (PacketLayout.Item item : items) {
			if (item instanceof PacketLayout.Field) {
				PacketLayout.Field field = (PacketLayout.Field) item;
				Object value = cursor[0] < values.size() ? values.get(cursor[0]++)
						: PacketValueCoercion.defaultValue(field.type);
				String name = field.name != null ? field.name : "field" + (synthetic++);
				addValue(out, name, value);
				env.put(name, value);
			} else if (item instanceof PacketLayout.Repeat) {
				PacketLayout.Repeat repeat = (PacketLayout.Repeat) item;
				long count = PacketLayout.evalLongExpr(repeat.countExpr, env);
				for (long i = 0; i < count; i++) collectItems(repeat.body, values, cursor, env, out);
			} else if (item instanceof PacketLayout.Cond) {
				PacketLayout.Cond condition = (PacketLayout.Cond) item;
				List<PacketLayout.Item> branch = PacketLayout.evalBoolExpr(condition.condition, env)
						? condition.thenItems : condition.elseItems;
				collectItems(branch, values, cursor, env, out);
			} else if (item instanceof PacketLayout.Switch) {
				PacketLayout.Switch selection = (PacketLayout.Switch) item;
				PacketLayout.Case selected = selectCase(selection, PacketLayout.evalExpr(selection.expr, env));
				if (selected != null) collectItems(selected.body, values, cursor, env, out);
			}
		}
	}

	private static void addValue(Map<String, List<Object>> map, String name, Object value) {
		List<Object> values = map.get(name);
		if (values == null) {
			values = new ArrayList<Object>();
			map.put(name, values);
		}
		values.add(value);
	}

	static void buildFlat(Packet packet, Map<String, List<Object>> fields, Map<String, Object> overrides,
			List<Object> out, Map<String, Integer> used) {
		for (int i = 0; i < packet.args.size(); i++) {
			String name = i < packet.argsDesc.size() ? packet.argsDesc.get(i) : null;
			if (name == null || name.isEmpty()) name = "arg" + i;
			Object raw = lookupValue(name, fields, overrides, used);
			Class<?> type = packet.args.get(i);
			if (raw == ABSENT && type == byte[].class && !name.toLowerCase().contains("nbt")) {
				out.add(new byte[0]);
			} else {
				out.add(raw == ABSENT ? PacketValueCoercion.defaultValue(type)
						: PacketValueCoercion.coerce(raw, type));
			}
		}
	}

	static void buildLayout(PacketLayout layout, Map<String, List<Object>> fields, Map<String, Object> overrides,
			List<Object> out, Map<String, Integer> used) {
		buildItems(layout.getItems(), fields, overrides, out, used, new HashMap<String, Object>());
	}

	private static void buildItems(List<PacketLayout.Item> items, Map<String, List<Object>> fields,
			Map<String, Object> overrides, List<Object> out, Map<String, Integer> used, Map<String, Object> env) {
		int synthetic = 0;
		for (PacketLayout.Item item : items) {
			if (item instanceof PacketLayout.Field) {
				PacketLayout.Field field = (PacketLayout.Field) item;
				String name = field.name != null ? field.name : "field" + (synthetic++);
				Object raw = lookupValue(name, fields, overrides, used);
				Object value;
				if (raw == ABSENT) {
					value = field.lengthExpr != null || (field.type == byte[].class
							&& (name == null || !name.toLowerCase().contains("nbt")))
							? new byte[0] : PacketValueCoercion.defaultValue(field.type);
				} else if (field.lengthExpr != null) {
					int length = (int) PacketLayout.evalLongExpr(field.lengthExpr, env);
					value = PacketValueCoercion.toBytes(raw, length);
				} else {
					value = PacketValueCoercion.coerce(raw, field.type);
				}
				out.add(value);
				env.put(name, value);
			} else if (item instanceof PacketLayout.Repeat) {
				PacketLayout.Repeat repeat = (PacketLayout.Repeat) item;
				long count = PacketLayout.evalLongExpr(repeat.countExpr, env);
				for (long i = 0; i < count; i++) buildItems(repeat.body, fields, overrides, out, used, env);
			} else if (item instanceof PacketLayout.Cond) {
				PacketLayout.Cond condition = (PacketLayout.Cond) item;
				List<PacketLayout.Item> branch = PacketLayout.evalBoolExpr(condition.condition, env)
						? condition.thenItems : condition.elseItems;
				buildItems(branch, fields, overrides, out, used, env);
			} else if (item instanceof PacketLayout.Switch) {
				PacketLayout.Switch selection = (PacketLayout.Switch) item;
				PacketLayout.Case selected = selectCase(selection, PacketLayout.evalExpr(selection.expr, env));
				if (selected != null) buildItems(selected.body, fields, overrides, out, used, env);
			}
		}
	}

	/** Rebuilds variable-shaped recipe records and omits serializers unsupported by the target. */
	static List<Object> translateRecipeValues(List<Object> sourceValues, PacketLayout sourceLayout,
			PacketLayout targetLayout, Versions targetVer) {
		if (sourceValues == null || sourceValues.isEmpty()) return null;
		List<PacketLayout.Item> sourceItems = sourceLayout.getItems();
		List<PacketLayout.Item> targetItems = targetLayout.getItems();
		if (sourceItems.size() != 2 || targetItems.size() != 2
				|| !(sourceItems.get(0) instanceof PacketLayout.Field)
				|| !(sourceItems.get(1) instanceof PacketLayout.Repeat)
				|| !(targetItems.get(0) instanceof PacketLayout.Field)
				|| !(targetItems.get(1) instanceof PacketLayout.Repeat)) return null;
		PacketLayout.Repeat sourceRepeat = (PacketLayout.Repeat) sourceItems.get(1);
		PacketLayout.Repeat targetRepeat = (PacketLayout.Repeat) targetItems.get(1);
		Object countValue = sourceValues.get(0);
		if (!(countValue instanceof Number)) return null;
		int count = ((Number) countValue).intValue();
		int cursor = 1;
		List<Map<String, List<Object>>> kept = new ArrayList<Map<String, List<Object>>>();
		for (int i = 0; i < count; i++) {
			int start = cursor;
			cursor = skipLayoutItems(sourceRepeat.body, sourceValues, cursor, new HashMap<String, Object>());
			if (cursor <= start || cursor > sourceValues.size()) return null;
			Map<String, List<Object>> record = new LinkedHashMap<String, List<Object>>();
			collectItems(sourceRepeat.body, sourceValues.subList(start, cursor), new int[] { 0 },
					new HashMap<String, Object>(), record);
			String serializer = firstString(record.get("serializer"));
			if (recipeSerializerSupported(targetVer, bareRecipeSerializer(serializer))) {
				if (serializer != null) {
					List<Object> serializerValues = record.get("serializer");
					if (serializerValues != null && !serializerValues.isEmpty()) {
						serializerValues.set(0, formatRecipeSerializer(serializer, targetVer == null ? 0 : targetVer.protocolNumber));
					}
				}
				kept.add(record);
			}
		}
		if (cursor != sourceValues.size()) return null;
		List<Object> out = new ArrayList<Object>();
		out.add(Integer.valueOf(kept.size()));
		for (Map<String, List<Object>> record : kept) {
			buildItems(targetRepeat.body, record, new LinkedHashMap<String, Object>(), out,
					new HashMap<String, Integer>(), new HashMap<String, Object>());
		}
		return out;
	}

	private static int skipLayoutItems(List<PacketLayout.Item> items, List<Object> values, int cursor,
			Map<String, Object> env) {
		for (PacketLayout.Item item : items) {
			if (item instanceof PacketLayout.Field) {
				if (cursor >= values.size()) return -1;
				PacketLayout.Field field = (PacketLayout.Field) item;
				Object value = values.get(cursor++);
				if (field.name != null) env.put(field.name, value);
			} else if (item instanceof PacketLayout.Repeat) {
				PacketLayout.Repeat repeat = (PacketLayout.Repeat) item;
				long count = PacketLayout.evalLongExpr(repeat.countExpr, env);
				if (count < 0 || count > 1000000L) return -1;
				for (long i = 0; i < count; i++) {
					cursor = skipLayoutItems(repeat.body, values, cursor, env);
					if (cursor < 0) return -1;
				}
			} else if (item instanceof PacketLayout.Cond) {
				PacketLayout.Cond condition = (PacketLayout.Cond) item;
				List<PacketLayout.Item> branch = PacketLayout.evalBoolExpr(condition.condition, env)
						? condition.thenItems : condition.elseItems;
				cursor = skipLayoutItems(branch, values, cursor, env);
				if (cursor < 0) return -1;
			} else if (item instanceof PacketLayout.Switch) {
				PacketLayout.Switch selection = (PacketLayout.Switch) item;
				PacketLayout.Case selected = selectCase(selection, PacketLayout.evalExpr(selection.expr, env));
				if (selected != null) {
					cursor = skipLayoutItems(selected.body, values, cursor, env);
					if (cursor < 0) return -1;
				}
			}
		}
		return cursor;
	}

	private static String firstString(List<Object> values) {
		return values == null || values.isEmpty() || values.get(0) == null ? null : String.valueOf(values.get(0));
	}

	private static String bareRecipeSerializer(String serializer) {
		return serializer == null ? null : serializer.startsWith("minecraft:") ? serializer.substring(10) : serializer;
	}

	private static String formatRecipeSerializer(String serializer, int targetProtocol) {
		if (serializer == null) return null;
		String bare = bareRecipeSerializer(serializer);
		return targetProtocol >= 453 ? (bare.indexOf(':') >= 0 ? bare : "minecraft:" + bare) : bare;
	}

	private static boolean recipeSerializerSupported(Versions target, String serializer) {
		if (serializer == null || target.protocolNumber > 498) return true;
		if (recipeSerializerSet(target.protocolNumber).contains(serializer)) return true;
		// Preserve custom names; only known vanilla ids can be rejected as unavailable.
		return !KNOWN_RECIPE_SERIALIZERS.contains(serializer);
	}

	private static Set<String> buildKnownRecipeSerializers() {
		Set<String> all = new HashSet<String>();
		for (int protocol : new int[] { 404, 440, 448, 451, 453, 456, 490 }) all.addAll(recipeSerializerSet(protocol));
		return all;
	}

	private static Set<String> recipeSerializerSet(int protocol) {
		Set<String> serializers = new HashSet<String>();
		serializers.add("crafting_shaped");
		serializers.add("crafting_shapeless");
		serializers.add("smelting");
		serializers.add("crafting_special_armordye");
		serializers.add("crafting_special_bannerduplicate");
		serializers.add("crafting_special_bookcloning");
		serializers.add("crafting_special_firework_rocket");
		serializers.add("crafting_special_firework_star");
		serializers.add("crafting_special_firework_star_fade");
		serializers.add("crafting_special_mapcloning");
		serializers.add("crafting_special_mapextending");
		serializers.add("crafting_special_shielddecoration");
		serializers.add("crafting_special_shulkerboxcoloring");
		serializers.add("crafting_special_tippedarrow");
		if (protocol < 440) {
			serializers.add("crafting_special_banneraddpattern");
			serializers.add("crafting_special_repairitem");
			return serializers;
		}
		serializers.add("crafting_special_suspiciousstew");
		if (protocol <= 447 || protocol >= 490) serializers.add("crafting_special_repairitem");
		if (protocol >= 451) {
			serializers.add("blasting");
			serializers.add("smoking");
		}
		if (protocol >= 453) serializers.add("campfire_cooking");
		if (protocol >= 456) serializers.add("stonecutting");
		return serializers;
	}

	private static Object lookupValue(String name, Map<String, List<Object>> fields, Map<String, Object> overrides,
			Map<String, Integer> used) {
		if (overrides.containsKey(name)) return overrides.get(name);
		List<Object> values = fields.get(name);
		if (values == null) return ABSENT;
		int index = used.containsKey(name) ? used.get(name) : 0;
		if (index >= values.size()) return ABSENT;
		used.put(name, index + 1);
		return values.get(index);
	}

	static PacketLayout.Case selectCase(PacketLayout.Switch selection, Object value) {
		PacketLayout.Case defaultCase = null;
		for (PacketLayout.Case candidate : selection.cases) {
			if (candidate.label == null) {
				defaultCase = candidate;
			} else if (value instanceof Number) {
				try {
					if (Long.parseLong(candidate.label.trim()) == ((Number) value).longValue()) return candidate;
				} catch (NumberFormatException ignored) {
				}
			} else if (PacketLayout.matchesLabel(candidate.label, value)) {
				return candidate;
			}
		}
		return defaultCase;
	}
}
