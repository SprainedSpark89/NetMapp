package io.github.SprainedSpark89.netmapp.version.base;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;

/**
 * Reads the compact versioned content store written by {@code tools/content/generate_content.py}:
 * <ul>
 * <li>{@code content/index.tsv}: {@code version<TAB>parent} lines, where {@code -} marks a base
 * checkpoint section,</li>
 * <li>{@code content/blocks.diff.gz} and {@code content/items.diff.gz}: sections headed by
 * {@code === version} followed by row/identity delta lines:</li>
 * </ul>
 * <pre>
 * A / U / D  add, update or delete one content row (keyed by blockName / itemName)
 * O          comma-separated name order for the version
 * B          comma-separated numeric ids aligned with O (blockId / itemId)
 * I          comma-separated internal ids aligned with O (default block state id / item internal id)
 * </pre>
 *
 * <p>The same store is also written to {@code netmapp.contentDir} when present, after per-version
 * full TSV overrides are checked. Each section only stores what changed from its parent; load a
 * version by walking its parent chain to a {@code -} checkpoint and replaying the sections.
 */
final class ContentDiffStore {

	private static final String RESOURCE_ROOT = "/io/github/SprainedSpark89/netmapp/content/";
	private static volatile ContentDiffStore instance;
	private static final ContentDiffStore EMPTY = new ContentDiffStore();

	private final Map<String, String> parents = new HashMap<String, String>();
	private final Map<String, Section> blockSections = new HashMap<String, Section>();
	private final Map<String, Section> itemSections = new HashMap<String, Section>();

	static final class Result {
		final List<Block> blocks;
		final List<Item> items;

		Result(List<Block> blocks, List<Item> items) {
			this.blocks = blocks;
			this.items = items;
		}
	}

	private static final class RowOp {
		final char kind;
		final String[] fields;

		RowOp(char kind, String[] fields) {
			this.kind = kind;
			this.fields = fields;
		}
	}

	private static final class Section {
		final List<RowOp> rows = new ArrayList<RowOp>();
		String order;   // null = inherit, "" = empty
		String ids;     // null = inherit
		String iids;    // null = inherit
	}

	static ContentDiffStore get() {
		ContentDiffStore local = instance;
		if (local == null) {
			synchronized (ContentDiffStore.class) {
				local = instance;
				if (local == null) {
					local = load(ContentDiffStore.class);
					if (local == null) local = EMPTY;
					instance = local;
				}
			}
		}
		return local;
	}

	private static ContentDiffStore load(Class<?> anchor) {
		InputStream index = anchor.getResourceAsStream(RESOURCE_ROOT + "index.tsv");
		if (index == null) return null;
		ContentDiffStore store = new ContentDiffStore();
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(index, StandardCharsets.UTF_8))) {
			String line;
			while ((line = reader.readLine()) != null) {
				String trimmed = line.trim();
				if (trimmed.isEmpty() || trimmed.startsWith("#")) continue;
				String[] parts = line.split("\t", -1);
				if (parts.length < 2) continue;
				store.parents.put(parts[0].trim(), parts[1].trim());
			}
		} catch (IOException e) {
			throw new IllegalStateException("Could not read content/index.tsv", e);
		}
		readDiff(anchor, "blocks.diff.gz", store.blockSections);
		readDiff(anchor, "items.diff.gz", store.itemSections);
		return store;
	}

	private static void readDiff(Class<?> anchor, String file, Map<String, Section> out) {
		InputStream raw = anchor.getResourceAsStream(RESOURCE_ROOT + file);
		if (raw == null) return;
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(new GZIPInputStream(raw), StandardCharsets.UTF_8))) {
			Section current = null;
			String line;
			while ((line = reader.readLine()) != null) {
				if (line.isEmpty()) continue;
				if (line.startsWith("=== ")) {
					String version = line.substring(4).trim();
					current = new Section();
					out.put(version, current);
					continue;
				}
				if (current == null) continue;
				int tab = line.indexOf('\t');
				char kind = line.charAt(0);
				String rest = tab < 0 ? "" : line.substring(tab + 1);
				if (kind == 'O') current.order = rest;
				else if (kind == 'B') current.ids = rest;
				else if (kind == 'I') current.iids = rest;
				else if (kind == 'A' || kind == 'U') current.rows.add(new RowOp(kind, rest.split("\t", -1)));
				else if (kind == 'D') current.rows.add(new RowOp('D', new String[] { rest }));
			}
		} catch (IOException e) {
			throw new IllegalStateException("Could not read content/" + file, e);
		}
	}

	boolean hasVersion(String version) {
		return parents.containsKey(version);
	}

	Result resolve(String version) {
		if (!parents.containsKey(version)) return null;
		List<String> chain = new ArrayList<String>();
		Set<String> seen = new HashSet<String>();
		String cur = version;
		while (cur != null && !"-".equals(cur) && parents.containsKey(cur)) {
			if (!seen.add(cur)) break;
			chain.add(cur);
			cur = parents.get(cur);
		}
		if (chain.isEmpty()) return null;
		// The root of the chain must be a checkpoint (parent '-').
		String root = chain.get(chain.size() - 1);
		if (!"-".equals(parents.get(root))) return null;

		Map<String, String[]> blockRows = new LinkedHashMap<String, String[]>();
		List<String> blockOrder = null;
		long[] blockIds = null;
		long[] blockInternalIds = null;
		Map<String, String[]> itemRows = new LinkedHashMap<String, String[]>();
		List<String> itemOrder = null;
		long[] itemIds = null;
		long[] itemInternalIds = null;

		for (int i = chain.size() - 1; i >= 0; i--) {
			String step = chain.get(i);
			Section bs = blockSections.get(step);
			if (bs != null) {
				if (bs.order != null) blockOrder = splitNames(bs.order);
				if (bs.ids != null) blockIds = splitLongs(bs.ids);
				if (bs.iids != null) blockInternalIds = splitLongs(bs.iids);
				applyRows(bs, blockRows);
			}
			Section is = itemSections.get(step);
			if (is != null) {
				if (is.order != null) itemOrder = splitNames(is.order);
				if (is.ids != null) itemIds = splitLongs(is.ids);
				if (is.iids != null) itemInternalIds = splitLongs(is.iids);
				applyRows(is, itemRows);
			}
		}
		List<Block> blocks = new ArrayList<Block>();
		buildBlocks(blocks, blockRows, blockOrder, blockIds, blockInternalIds, version);
		List<Item> items = new ArrayList<Item>();
		buildItems(items, itemRows, itemOrder, itemIds, itemInternalIds, version);
		return new Result(blocks, items);
	}

	private static void applyRows(Section section, Map<String, String[]> rows) {
		for (RowOp op : section.rows) {
			if (op.kind == 'D') {
				rows.remove(op.fields[0]);
			} else if (op.fields.length > 1) {
				rows.put(op.fields[1], op.fields);
			}
		}
	}

	private static List<String> splitNames(String value) {
		List<String> out = new ArrayList<String>();
		if (value == null || value.isEmpty()) return out;
		for (String name : value.split(",")) {
			String trimmed = name.trim();
			if (!trimmed.isEmpty()) out.add(trimmed);
		}
		return out;
	}

	private static long[] splitLongs(String value) {
		if (value == null || value.isEmpty()) return new long[0];
		String[] parts = value.split(",");
		long[] out = new long[parts.length];
		for (int i = 0; i < parts.length; i++) {
			try {
				out[i] = Long.parseLong(parts[i].trim());
			} catch (NumberFormatException e) {
				out[i] = 0L;
			}
		}
		return out;
	}

	private static void buildBlocks(List<Block> out, Map<String, String[]> rows, List<String> order,
			long[] ids, long[] internalIds, String version) {
		Set<String> used = new HashSet<String>();
		if (order != null) {
			for (int i = 0; i < order.size(); i++) {
				String name = order.get(i);
				String[] fields = rows.get(name);
				if (fields == null || fields.length < 24) continue;
				long blockId = ids != null && i < ids.length ? ids[i] : i;
				long internalId = internalIds != null && i < internalIds.length ? internalIds[i] : blockId;
				out.add(ContentRegistry.blockFromContent(fields, blockId, internalId, version));
				used.add(name);
			}
		}
		// Defensive fallback if a section ever misses a row from its order list.
		if (used.size() < rows.size()) {
			for (Map.Entry<String, String[]> entry : rows.entrySet()) {
				if (used.contains(entry.getKey())) continue;
				String[] fields = entry.getValue();
				if (fields.length < 24) continue;
				out.add(ContentRegistry.blockFromContent(fields, 0L, 0L, version));
			}
		}
	}

	private static void buildItems(List<Item> out, Map<String, String[]> rows, List<String> order,
			long[] ids, long[] internalIds, String version) {
		Set<String> used = new HashSet<String>();
		if (order != null) {
			for (int i = 0; i < order.size(); i++) {
				String name = order.get(i);
				String[] fields = rows.get(name);
				if (fields == null || fields.length < 18) continue;
				long itemId = ids != null && i < ids.length ? ids[i] : i;
				long internalId = internalIds != null && i < internalIds.length ? internalIds[i] : itemId;
				out.add(ContentRegistry.itemFromContent(fields, itemId, internalId, version));
				used.add(name);
			}
		}
		if (used.size() < rows.size()) {
			for (Map.Entry<String, String[]> entry : rows.entrySet()) {
				if (used.contains(entry.getKey())) continue;
				String[] fields = entry.getValue();
				if (fields.length < 18) continue;
				out.add(ContentRegistry.itemFromContent(fields, 0L, 0L, version));
			}
		}
	}
}
