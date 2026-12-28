package io.github.SprainedSpark89.netmapp.version.translation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import io.github.SprainedSpark89.netmapp.version.base.Block;
import io.github.SprainedSpark89.netmapp.version.base.ContentRegistry;
import io.github.SprainedSpark89.netmapp.version.base.IDable;
import io.github.SprainedSpark89.netmapp.version.base.Item;
import io.github.SprainedSpark89.netmapp.version.base.Versions;

/**
 * Similarity-based block/item remapper driven by the per-version {@link Versions#blocks} and
 * {@link Versions#items} lists.
 *
 * <p>Matching order for both blocks and items:
 * <ol>
 * <li><b>Exact name</b> (highest priority): normalized {@code blockName}/{@code itemName}; the
 * id strings ({@code blockIdString}/{@code itemIdString}) are accepted as aliases if no primary
 * name matched.</li>
 * <li><b>Same id + properties</b>: candidates with the same numeric id are compared using their
 * {@code props}. They are accepted only when their property similarity reaches the configured
 * threshold <em>and</em> at least one side actually has informative (non-default) property data;
 * otherwise matching falls through to all entries. This guard is important because legacy and
 * flattened numeric ids are reused for different content across versions (for example 13w16a's
 * horse saddle uses wire id 416, which later belongs to armor stands), and unrelated entries
 * whose properties are both empty/default must not be treated as a match.</li>
 * <li><b>All entries</b>: each target is scored from property similarity (55%), id similarity
 * (15%, including damage/metadata) and name-token overlap (30%, helpful for renamed entries such
 * as {@code grass_path} -> {@code dirt_path}).</li>
 * </ol>
 * Whenever multiple candidates have the same similarity score, the texture/color data in
 * {@code textureInfo} is used as the tie-breaker (closest average/most/least-used color and
 * color-range spread). Remaining ties keep target list order.
 *
 * <p>This class does no packet/proxy work by itself; {@link Proxy} calls it in full-translation
 * mode, while it can also be used directly for previews, tests or custom mappings.
 */
public final class ContentRemapper {

	public static final double DEFAULT_ID_MIN_PROPERTY_SIMILARITY = 0.75D;
	private static final double EPSILON = 1.0e-9D;

	public enum MatchKind {
		/** Exact normalized name match. */
		NAME,
		/** Same numeric id and sufficiently similar properties. */
		ID_AND_PROPERTIES,
		/** Closest match across all target entries by similarity score. */
		SIMILARITY,
		/** No target list / no target entry. */
		UNMAPPED
	}

	/** Result of matching one source block/item. */
	public static final class Match<T> {
		public final T target;
		/** Overall similarity in [0, 1]; 1 for exact name matches. */
		public final double score;
		/** Property-only similarity in [0, 1]. */
		public final double propertyScore;
		/** Id (+damage) similarity in [0, 1]. */
		public final double idScore;
		/** Texture color distance (0 = identical); positive infinity when color data is unavailable. */
		public final double colorDistance;
		public final MatchKind kind;
		/** True when color data selected this target over another candidate with the same score. */
		public final boolean colorTieBreak;

		Match(T target, double score, double propertyScore, double idScore, double colorDistance,
				MatchKind kind, boolean colorTieBreak) {
			this.target = target;
			this.score = score;
			this.propertyScore = propertyScore;
			this.idScore = idScore;
			this.colorDistance = colorDistance;
			this.kind = kind;
			this.colorTieBreak = colorTieBreak;
		}

		public boolean isMapped() {
			return target != null;
		}

		@Override
		public String toString() {
			if (target == null) return "UNMAPPED";
			return kind + " score=" + format(score) + " props=" + format(propertyScore)
					+ " id=" + format(idScore) + " color=" + (Double.isInfinite(colorDistance)
							? "n/a" : format(colorDistance))
					+ (colorTieBreak ? " (color tie-break)" : "");
		}

		private static String format(double value) {
			return String.format(Locale.ROOT, "%.3f", Double.valueOf(value));
		}
	}

	/** Cached block matching table for one source -> target version/list pair. */
	public static final class BlockTable {
		public final List<Block> sources;
		public final List<Block> targets;
		private final ContentRemapper owner;
		private final Map<Block, Match<Block>> cache = new ConcurrentHashMap<Block, Match<Block>>();
		private final Map<Long, List<Block>> sourceByInternalId = new HashMap<Long, List<Block>>();
		private final Map<Long, List<Block>> sourceByBlockId = new HashMap<Long, List<Block>>();
		private final Map<Long, List<Block>> targetByInternalId = new HashMap<Long, List<Block>>();
		private final Map<Long, List<Block>> targetByBlockId = new HashMap<Long, List<Block>>();

		BlockTable(ContentRemapper owner, List<Block> sources, List<Block> targets) {
			this.owner = owner;
			this.sources = sources == null ? Collections.<Block>emptyList() : new ArrayList<Block>(sources);
			this.targets = targets == null ? Collections.<Block>emptyList() : new ArrayList<Block>(targets);
			index(this.sources, sourceByInternalId, sourceByBlockId);
			index(this.targets, targetByInternalId, targetByBlockId);
		}

		private static void index(List<Block> list, Map<Long, List<Block>> byInternal,
				Map<Long, List<Block>> byBlock) {
			for (Block block : list) {
				add(byInternal, block.internalId, block);
				add(byBlock, block.blockId, block);
			}
		}

		private static void add(Map<Long, List<Block>> map, long key, Block block) {
			Long boxed = Long.valueOf(key);
			List<Block> values = map.get(boxed);
			if (values == null) {
				values = new ArrayList<Block>();
				map.put(boxed, values);
			}
			values.add(block);
		}

		public List<Block> getSources() {
			return Collections.unmodifiableList(sources);
		}

		public List<Block> getTargets() {
			return Collections.unmodifiableList(targets);
		}

		/** Matches a block object against this table's targets (cached per source object). */
		public Match<Block> match(Block source) {
			if (source == null) return unmapped();
			Match<Block> cached = cache.get(source);
			if (cached != null) return cached;
			Match<Block> computed = matchBlock(source, targets, owner.idMinPropertySimilarity);
			if (computed.target == null && targets.isEmpty()) return computed;
			Match<Block> existing = cache.putIfAbsent(source, computed);
			return existing != null ? existing : computed;
		}

		/** Matches every source block in list order (useful to preview a whole mapping table). */
		public Map<Block, Match<Block>> matchAll() {
			Map<Block, Match<Block>> out = new LinkedHashMap<Block, Match<Block>>();
			for (Block source : sources) out.put(source, match(source));
			return out;
		}

		/** Finds the source entry for a wire id (flattened state id or legacy id) and matches it. */
		public Match<Block> matchByWireId(long wireId, long damageValue) {
			Block source = findSourceByWireId(wireId, damageValue);
			return source == null ? unmapped() : match(source);
		}

		public Block findSourceByWireId(long wireId, long damageValue) {
			return findByWireId(sourceByInternalId, sourceByBlockId, wireId, damageValue);
		}

		public Block findTargetByWireId(long wireId, long damageValue) {
			return findByWireId(targetByInternalId, targetByBlockId, wireId, damageValue);
		}

		private static Block findByWireId(Map<Long, List<Block>> byInternal, Map<Long, List<Block>> byBlock,
				long wireId, long damageValue) {
			Block found = pick(byInternal.get(Long.valueOf(wireId)), damageValue);
			if (found != null) return found;
			return pick(byBlock.get(Long.valueOf(wireId)), damageValue);
		}

		private static Block pick(List<Block> candidates, long damageValue) {
			if (candidates == null || candidates.isEmpty()) return null;
			Block first = null;
			for (Block block : candidates) {
				if (block.damageValue == damageValue) return block;
				if (first == null && block.damageValue == 0L) first = block;
			}
			return first != null ? first : candidates.get(0);
		}
	}

	/** Cached item matching table for one source -> target version/list pair. */
	public static final class ItemTable {
		public final List<Item> sources;
		public final List<Item> targets;
		private final ContentRemapper owner;
		private final Map<Item, Match<Item>> cache = new ConcurrentHashMap<Item, Match<Item>>();
		private final Map<Long, List<Item>> sourceByInternalId = new HashMap<Long, List<Item>>();
		private final Map<Long, List<Item>> sourceByItemId = new HashMap<Long, List<Item>>();
		private final Map<Long, List<Item>> targetByInternalId = new HashMap<Long, List<Item>>();
		private final Map<Long, List<Item>> targetByItemId = new HashMap<Long, List<Item>>();

		ItemTable(ContentRemapper owner, List<Item> sources, List<Item> targets) {
			this.owner = owner;
			this.sources = sources == null ? Collections.<Item>emptyList() : new ArrayList<Item>(sources);
			this.targets = targets == null ? Collections.<Item>emptyList() : new ArrayList<Item>(targets);
			index(this.sources, sourceByInternalId, sourceByItemId);
			index(this.targets, targetByInternalId, targetByItemId);
		}

		private static void index(List<Item> list, Map<Long, List<Item>> byInternal, Map<Long, List<Item>> byItem) {
			for (Item item : list) {
				add(byInternal, item.internalId, item);
				add(byItem, item.itemId, item);
			}
		}

		private static void add(Map<Long, List<Item>> map, long key, Item item) {
			Long boxed = Long.valueOf(key);
			List<Item> values = map.get(boxed);
			if (values == null) {
				values = new ArrayList<Item>();
				map.put(boxed, values);
			}
			values.add(item);
		}

		public List<Item> getSources() {
			return Collections.unmodifiableList(sources);
		}

		public List<Item> getTargets() {
			return Collections.unmodifiableList(targets);
		}

		public Match<Item> match(Item source) {
			if (source == null) return unmapped();
			Match<Item> cached = cache.get(source);
			if (cached != null) return cached;
			Match<Item> computed = matchItem(source, targets, owner.idMinPropertySimilarity);
			if (computed.target == null && targets.isEmpty()) return computed;
			Match<Item> existing = cache.putIfAbsent(source, computed);
			return existing != null ? existing : computed;
		}

		/** Matches every source item in list order (useful to preview a whole mapping table). */
		public Map<Item, Match<Item>> matchAll() {
			Map<Item, Match<Item>> out = new LinkedHashMap<Item, Match<Item>>();
			for (Item source : sources) out.put(source, match(source));
			return out;
		}

		public Match<Item> matchByWireId(long wireId, long damageValue) {
			Item source = findSourceByWireId(wireId, damageValue);
			return source == null ? unmapped() : match(source);
		}

		public Item findSourceByWireId(long wireId, long damageValue) {
			return findByWireId(sourceByInternalId, sourceByItemId, wireId, damageValue);
		}

		public Item findTargetByWireId(long wireId, long damageValue) {
			return findByWireId(targetByInternalId, targetByItemId, wireId, damageValue);
		}

		private static Item findByWireId(Map<Long, List<Item>> byInternal, Map<Long, List<Item>> byItem,
				long wireId, long damageValue) {
			Item found = pick(byInternal.get(Long.valueOf(wireId)), damageValue);
			if (found != null) return found;
			return pick(byItem.get(Long.valueOf(wireId)), damageValue);
		}

		private static Item pick(List<Item> candidates, long damageValue) {
			if (candidates == null || candidates.isEmpty()) return null;
			Item first = null;
			for (Item item : candidates) {
				if (item.damage == damageValue) return item;
				if (first == null && item.damage == 0) first = item;
			}
			return first != null ? first : candidates.get(0);
		}
	}

	private final double idMinPropertySimilarity;
	private final ConcurrentHashMap<String, BlockTable> blockTables = new ConcurrentHashMap<String, BlockTable>();
	private final ConcurrentHashMap<String, ItemTable> itemTables = new ConcurrentHashMap<String, ItemTable>();

	public ContentRemapper() {
		this(DEFAULT_ID_MIN_PROPERTY_SIMILARITY);
	}

	public ContentRemapper(double idMinPropertySimilarity) {
		if (idMinPropertySimilarity < 0.0D || idMinPropertySimilarity > 1.0D) {
			throw new IllegalArgumentException("idMinPropertySimilarity must be in [0, 1]");
		}
		this.idMinPropertySimilarity = idMinPropertySimilarity;
	}

	public double getIdMinPropertySimilarity() {
		return idMinPropertySimilarity;
	}

	/** Drops cached version-pair tables (call after replacing a version's block/item lists). */
	public void clearCaches() {
		blockTables.clear();
		itemTables.clear();
	}

	/** Returns (and builds on first use) the matching table for a source -> target version pair. */
	public BlockTable blockTable(Versions source, Versions target) {
		if (source == null || target == null) return new BlockTable(this, null, null);
		ContentRegistry.load(source);
		ContentRegistry.load(target);
		String key = source.version + "->" + target.version + ":" + System.identityHashCode(source.blocks)
				+ ":" + source.blocks.size() + ":" + System.identityHashCode(target.blocks) + ":" + target.blocks.size();
		BlockTable table = blockTables.get(key);
		if (table == null) {
			table = new BlockTable(this, source.blocks, target.blocks);
			BlockTable existing = blockTables.putIfAbsent(key, table);
			if (existing != null) table = existing;
		}
		return table;
	}

	/** Returns (and builds on first use) the item matching table for a source -> target version pair. */
	public ItemTable itemTable(Versions source, Versions target) {
		if (source == null || target == null) return new ItemTable(this, null, null);
		ContentRegistry.load(source);
		ContentRegistry.load(target);
		String key = source.version + "->" + target.version + ":" + System.identityHashCode(source.items)
				+ ":" + source.items.size() + ":" + System.identityHashCode(target.items) + ":" + target.items.size();
		ItemTable table = itemTables.get(key);
		if (table == null) {
			table = new ItemTable(this, source.items, target.items);
			ItemTable existing = itemTables.putIfAbsent(key, table);
			if (existing != null) table = existing;
		}
		return table;
	}

	/** Remaps one block instance using the per-version lists. */
	public Match<Block> remapBlock(Block source, Versions sourceVer, Versions targetVer) {
		if (source == null) return unmapped();
		return blockTable(sourceVer, targetVer).match(source);
	}

	/** Remaps one item instance using the per-version lists. */
	public Match<Item> remapItem(Item source, Versions sourceVer, Versions targetVer) {
		if (source == null) return unmapped();
		return itemTable(sourceVer, targetVer).match(source);
	}

	/** Convenience bulk helper: matches every source block against a target list. */
	public static List<Match<Block>> matchBlocks(List<Block> sources, List<Block> targets, double idMinPropertySimilarity) {
		List<Match<Block>> out = new ArrayList<Match<Block>>();
		if (sources == null) return out;
		for (Block source : sources) out.add(matchBlock(source, targets, idMinPropertySimilarity));
		return out;
	}

	/** Convenience bulk helper: matches every source item against a target list. */
	public static List<Match<Item>> matchItems(List<Item> sources, List<Item> targets, double idMinPropertySimilarity) {
		List<Match<Item>> out = new ArrayList<Match<Item>>();
		if (sources == null) return out;
		for (Item source : sources) out.add(matchItem(source, targets, idMinPropertySimilarity));
		return out;
	}

	/** Remaps a source block wire id (flattened state id or legacy block id/damage) to the target index. */
	public Match<Block> remapBlockWireId(long wireId, long damageValue, Versions sourceVer, Versions targetVer) {
		return blockTable(sourceVer, targetVer).matchByWireId(wireId, damageValue);
	}

	/** Remaps a source item wire id/damage to the target index. */
	public Match<Item> remapItemWireId(long wireId, long damageValue, Versions sourceVer, Versions targetVer) {
		return itemTable(sourceVer, targetVer).matchByWireId(wireId, damageValue);
	}

	/**
	 * Wire id a target block uses: flattened versions (17w47a / protocol 346+) address chunks and
	 * block updates by block-state id, stored in {@link Block#internalId} by the bundled data;
	 * older versions use the legacy numeric {@link Block#blockId}.
	 */
	public static long blockWireId(Block block, Versions targetVer) {
		if (block == null) return -1L;
		if (targetVer != null && targetVer.protocolNumber >= 346 && block.internalId >= 0L) return block.internalId;
		return block.blockId;
	}

	/** Wire id a target item uses. */
	public static long itemWireId(Item item, Versions targetVer) {
		if (item == null) return -1L;
		return item.itemId >= 0L ? item.itemId : item.internalId;
	}

	/** Converts a block wire id to the legacy 4-bit metadata form used by pre-flattening clients. */
	public static int legacyMetadata(Block block) {
		if (block == null) return 0;
		return (int) (block.damageValue & 0xFL);
	}

	private static <T> Match<T> unmapped() {
		return new Match<T>(null, 0.0D, 0.0D, 0.0D, Double.POSITIVE_INFINITY, MatchKind.UNMAPPED, false);
	}

	// ------------------------------------------------------------------ matching core

	public static Match<Block> matchBlock(Block source, List<Block> targets) {
		return matchBlock(source, targets, DEFAULT_ID_MIN_PROPERTY_SIMILARITY);
	}

	public static Match<Block> matchBlock(Block source, List<Block> targets, double idMinPropertySimilarity) {
		if (source == null || targets == null || targets.isEmpty()) return unmapped();
		List<Block> list = targets;
		// 1. Exact name match (blockName first, then id-string aliases).
		List<Block> exact = new ArrayList<Block>();
		String sourceName = normalize(source.blockName);
		if (!sourceName.isEmpty()) {
			for (Block target : list) {
				if (sourceName.equals(normalize(target.blockName))) exact.add(target);
			}
		}
		if (exact.isEmpty()) {
			Set<String> sourceNames = names(source.blockName, source.blockIdString);
			for (Block target : list) {
				if (sharesName(sourceNames, target.blockName, target.blockIdString)) exact.add(target);
			}
		}
		if (!exact.isEmpty()) return pickBlock(source, exact, list, 1.0D, true, MatchKind.NAME);

		// 2. Same numeric id + property similarity.
		List<Block> sameId = new ArrayList<Block>();
		for (Block target : list) {
			if (target.blockId == source.blockId) sameId.add(target);
		}
		if (!sameId.isEmpty() && blockPropertiesInformative(source.props)) {
			Candidate<Block> best = null;
			for (Block target : sameId) {
				double prop = blockPropertySimilarity(source.props, target.props);
				double dmg = damageSimilarity(source.damageValue, target.damageValue, 15.0D);
				double score = 0.85D * prop + 0.15D * dmg;
				if (prop + EPSILON >= idMinPropertySimilarity) {
					best = betterBlock(best, new Candidate<Block>(target, score, prop, dmg,
							colorDistance(source.textureInfo, target.textureInfo), list.indexOf(target)), list);
				}
			}
			if (best != null) return toMatch(best, MatchKind.ID_AND_PROPERTIES);
		}

		// 3. Compare against every target using properties (55%), id/damage closeness (15%)
		// and name-token overlap (30%).
		Candidate<Block> best = null;
		for (int i = 0; i < list.size(); i++) {
			Block target = list.get(i);
			double prop = blockPropertySimilarity(source.props, target.props);
			double id = idSimilarity(source.blockId, source.damageValue, target.blockId, target.damageValue);
			double tokens = nameTokenSimilarity(source.blockName, target.blockName);
			double score = 0.55D * prop + 0.15D * id + 0.30D * tokens;
			best = betterBlock(best, new Candidate<Block>(target, score, prop, id,
					colorDistance(source.textureInfo, target.textureInfo), i), list);
		}
		Match<Block> result = toMatch(best, MatchKind.SIMILARITY);
		return result;
	}

	public static Match<Item> matchItem(Item source, List<Item> targets) {
		return matchItem(source, targets, DEFAULT_ID_MIN_PROPERTY_SIMILARITY);
	}

	public static Match<Item> matchItem(Item source, List<Item> targets, double idMinPropertySimilarity) {
		if (source == null || targets == null || targets.isEmpty()) return unmapped();
		List<Item> list = targets;
		// 1. Exact itemName, then id-string alias.
		List<Item> exact = new ArrayList<Item>();
		String sourceName = normalize(source.itemName);
		if (!sourceName.isEmpty()) {
			for (Item target : list) {
				if (sourceName.equals(normalize(target.itemName))) exact.add(target);
			}
		}
		if (exact.isEmpty()) {
			Set<String> sourceNames = names(source.itemName, source.itemIdString);
			for (Item target : list) {
				if (sharesName(sourceNames, target.itemName, target.itemIdString)) exact.add(target);
			}
		}
		if (!exact.isEmpty()) return pickItem(source, exact, list, 1.0D, true, MatchKind.NAME);

		// 2. Same numeric id + properties.
		List<Item> sameId = new ArrayList<Item>();
		for (Item target : list) {
			if (target.itemId == source.itemId) sameId.add(target);
		}
		if (!sameId.isEmpty() && itemPropertiesInformative(source.props)) {
			Candidate<Item> best = null;
			for (int i = 0; i < sameId.size(); i++) {
				Item target = sameId.get(i);
				double prop = itemPropertySimilarity(source.props, target.props);
				double dmg = damageSimilarity(source.damage, target.damage, 15.0D);
				double score = 0.85D * prop + 0.15D * dmg;
				if (prop + EPSILON >= idMinPropertySimilarity) {
					best = betterItem(best, new Candidate<Item>(target, score, prop, dmg,
							colorDistance(source.textureInfo, target.textureInfo), list.indexOf(target)), list);
				}
			}
			if (best != null) return toMatch(best, MatchKind.ID_AND_PROPERTIES);
		}

		// 3. Compare against every target using properties (55%), id/damage closeness (15%)
		// and name-token overlap (30%).
		Candidate<Item> best = null;
		for (int i = 0; i < list.size(); i++) {
			Item target = list.get(i);
			double prop = itemPropertySimilarity(source.props, target.props);
			double id = idSimilarity(source.itemId, source.damage, target.itemId, target.damage);
			double tokens = nameTokenSimilarity(source.itemName, target.itemName);
			double score = 0.55D * prop + 0.15D * id + 0.30D * tokens;
			best = betterItem(best, new Candidate<Item>(target, score, prop, id,
					colorDistance(source.textureInfo, target.textureInfo), i), list);
		}
		return toMatch(best, MatchKind.SIMILARITY);
	}

	private static final class Candidate<T> {
		final T target;
		final double score;
		final double propertyScore;
		final double idScore;
		final double colorDistance;
		final int order;
		boolean colorTieBreak;

		Candidate(T target, double score, double propertyScore, double idScore, double colorDistance, int order) {
			this.target = target;
			this.score = score;
			this.propertyScore = propertyScore;
			this.idScore = idScore;
			this.colorDistance = colorDistance;
			this.order = order;
		}
	}

	private static Match<Block> pickBlock(Block source, List<Block> exact, List<Block> all, double score,
			boolean name, MatchKind kind) {
		// Multiple entries can share a name across variants/states; use color then order.
		Candidate<Block> best = null;
		for (Block target : exact) {
			double prop = blockPropertySimilarity(source.props, target.props);
			double id = idSimilarity(source.blockId, source.damageValue, target.blockId, target.damageValue);
			double color = colorDistance(source.textureInfo, target.textureInfo);
			best = betterBlock(best, new Candidate<Block>(target, score, prop, id, color, all.indexOf(target)), all);
		}
		return toMatch(best, kind);
	}

	private static Match<Item> pickItem(Item source, List<Item> exact, List<Item> all, double score,
			boolean name, MatchKind kind) {
		Candidate<Item> best = null;
		for (Item target : exact) {
			double prop = itemPropertySimilarity(source.props, target.props);
			double id = idSimilarity(source.itemId, source.damage, target.itemId, target.damage);
			double color = colorDistance(source.textureInfo, target.textureInfo);
			best = betterItem(best, new Candidate<Item>(target, score, prop, id, color, all.indexOf(target)), all);
		}
		return toMatch(best, kind);
	}

	private static <T> Match<T> toMatch(Candidate<T> candidate, MatchKind kind) {
		if (candidate == null) return unmapped();
		return new Match<T>(candidate.target, candidate.score, candidate.propertyScore, candidate.idScore,
				candidate.colorDistance, kind, candidate.colorTieBreak);
	}

	/**
	 * Picks the better candidate: higher score wins; equal scores (within epsilon) are broken by
	 * lower texture color distance, then by original target list order. The returned Match is
	 * rebuilt by callers when the color tie-break flag matters.
	 */
	private static Candidate<Block> betterBlock(Candidate<Block> best, Candidate<Block> next, List<Block> all) {
		if (best == null) return next;
		if (next.score > best.score + EPSILON) return next;
		if (next.score + EPSILON < best.score) return best;
		// Equal similarity: compare color data.
		if (next.colorDistance + EPSILON < best.colorDistance) {
			next.colorTieBreak = true;
			return next;
		}
		if (best.colorDistance + EPSILON < next.colorDistance) return best;
		return next.order < best.order ? next : best;
	}

	private static Candidate<Item> betterItem(Candidate<Item> best, Candidate<Item> next, List<Item> all) {
		if (best == null) return next;
		if (next.score > best.score + EPSILON) return next;
		if (next.score + EPSILON < best.score) return best;
		if (next.colorDistance + EPSILON < best.colorDistance) {
			next.colorTieBreak = true;
			return next;
		}
		if (best.colorDistance + EPSILON < next.colorDistance) return best;
		return next.order < best.order ? next : best;
	}

	// ------------------------------------------------------------------ similarity details

	private static String normalize(String name) {
		return ContentRegistry.normalizeName(name);
	}

	private static Set<String> names(String primary, String secondary) {
		Set<String> out = new LinkedHashSet<String>();
		String a = normalize(primary);
		String b = normalize(secondary);
		if (!a.isEmpty()) out.add(a);
		if (!b.isEmpty()) out.add(b);
		return out;
	}

	private static boolean sharesName(Set<String> sourceNames, String targetPrimary, String targetSecondary) {
		if (sourceNames.isEmpty()) return false;
		for (String name : names(targetPrimary, targetSecondary)) {
			if (sourceNames.contains(name)) return true;
		}
		return false;
	}

	private static double damageSimilarity(long a, long b, double maxSpread) {
		if (a == b) return 1.0D;
		double diff = Math.abs(a - b);
		double spread = maxSpread <= 0.0D ? 15.0D : maxSpread;
		return Math.max(0.0D, 1.0D - diff / spread);
	}

	static double idSimilarity(long aId, long aDamage, long bId, long bDamage) {
		double id = aId == bId ? 1.0D : 1.0D / (1.0D + Math.abs(aId - bId) / 64.0D);
		double damage = aDamage == bDamage ? 1.0D : 1.0D / (1.0D + Math.abs(aDamage - bDamage) / 16.0D);
		return 0.85D * id + 0.15D * damage;
	}

	/** True when block properties contain any non-default evidence usable for id matching. */
	public static boolean blockPropertiesInformative(Block.BlockProperties p) {
		if (p == null) return false;
		return p.lightValue != 0 || p.opacity != 0 || !p.breakable || !p.canBeBroken
				|| p.hasTransparency || p.hardness != 0.0F || p.hasBlockEntity || p.blastResistance != 0.0F
				|| p.dropped != null || (p.effectiveTools != null && p.effectiveTools.length > 0)
				|| !isBlank(p.specialProps);
	}

	/** True when item properties contain any non-default evidence usable for id matching. */
	public static boolean itemPropertiesInformative(Item.ItemProperties p) {
		if (p == null) return false;
		return p.hasDurability || p.maxDurability != 0 || p.canBeBroken || !isBlank(p.specialProps);
	}

	/** Weighted property similarity for blocks; null properties are treated as unknown (0). */
	public static double blockPropertySimilarity(Block.BlockProperties a, Block.BlockProperties b) {
		if (a == null || b == null) return 0.0D;
		double sum = 0.0D;
		double weight = 0.0D;

		double w = 1.0D;
		sum += w * ratio(a.lightValue, b.lightValue, 0.0D, 15.0D);
		weight += w;

		w = 1.0D;
		sum += w * ratio(a.opacity, b.opacity, 0.0D, 15.0D);
		weight += w;

		w = 2.0D;
		sum += w * bool(a.breakable, b.breakable);
		weight += w;

		w = 1.0D;
		sum += w * bool(a.canBeBroken, b.canBeBroken);
		weight += w;

		w = 1.5D;
		sum += w * bool(a.hasTransparency, b.hasTransparency);
		weight += w;

		w = 2.0D;
		sum += w * nonNegativeRatio(a.hardness, b.hardness);
		weight += w;

		w = 1.5D;
		sum += w * bool(a.hasBlockEntity, b.hasBlockEntity);
		weight += w;

		w = 1.5D;
		sum += w * nonNegativeRatio(a.blastResistance, b.blastResistance);
		weight += w;

		if (a.dropped != null || b.dropped != null) {
			w = 1.5D;
			sum += w * idableSimilarity(a.dropped, b.dropped);
			weight += w;
		}

		if ((a.effectiveTools != null && a.effectiveTools.length > 0)
				|| (b.effectiveTools != null && b.effectiveTools.length > 0)) {
			w = 1.0D;
			sum += w * toolsSimilarity(a.effectiveTools, b.effectiveTools);
			weight += w;
		}

		if (!isBlank(a.specialProps) || !isBlank(b.specialProps)) {
			w = 1.0D;
			sum += w * (sameText(a.specialProps, b.specialProps) ? 1.0D : 0.0D);
			weight += w;
		}

		return weight == 0.0D ? 0.0D : sum / weight;
	}

	/** Weighted property similarity for items; null properties are treated as unknown (0). */
	public static double itemPropertySimilarity(Item.ItemProperties a, Item.ItemProperties b) {
		if (a == null || b == null) return 0.0D;
		double sum = 0.0D;
		double weight = 0.0D;

		double w = 2.0D;
		sum += w * bool(a.hasDurability, b.hasDurability);
		weight += w;

		w = 2.0D;
		if (a.maxDurability == 0 && b.maxDurability == 0) {
			sum += w;
		} else if (a.maxDurability <= 0 || b.maxDurability <= 0) {
			// one is not durabile / unknown
		} else {
			sum += w * (Math.min(a.maxDurability, b.maxDurability) / (double) Math.max(a.maxDurability, b.maxDurability));
		}
		weight += w;

		w = 1.0D;
		sum += w * bool(a.canBeBroken, b.canBeBroken);
		weight += w;

		if (!isBlank(a.specialProps) || !isBlank(b.specialProps)) {
			w = 1.5D;
			sum += w * (sameText(a.specialProps, b.specialProps) ? 1.0D : 0.0D);
			weight += w;
		}

		return weight == 0.0D ? 0.0D : sum / weight;
	}

	private static double nameTokenSimilarity(String a, String b) {
		Set<String> as = nameTokens(a);
		Set<String> bs = nameTokens(b);
		if (as.isEmpty() || bs.isEmpty()) return 0.0D;
		int common = 0;
		for (String token : as) {
			if (bs.contains(token)) common++;
		}
		int union = as.size() + bs.size() - common;
		return union == 0 ? 0.0D : common / (double) union;
	}

	private static Set<String> nameTokens(String name) {
		Set<String> out = new LinkedHashSet<String>();
		String normalized = normalize(name);
		if (normalized.isEmpty()) return out;
		for (String token : normalized.split("_")) {
			if (!token.isEmpty()) out.add(token);
		}
		return out;
	}

	private static double bool(boolean a, boolean b) {
		return a == b ? 1.0D : 0.0D;
	}

	private static double ratio(double a, double b, double min, double max) {
		if (Double.isNaN(a) || Double.isNaN(b)) return 0.0D;
		double range = max - min;
		if (range <= 0.0D) return a == b ? 1.0D : 0.0D;
		return Math.max(0.0D, 1.0D - Math.abs(a - b) / range);
	}

	private static double nonNegativeRatio(float a, float b) {
		if (a == b) return 1.0D;
		// Negative hardness/resistance means "unbreakable / special" rather than a numeric distance.
		if (a < 0.0F || b < 0.0F) return 0.0D;
		double max = Math.max(a, b);
		if (max <= 0.0D) return 1.0D;
		return Math.min(a, b) / max;
	}

	private static double idableSimilarity(IDable a, IDable b) {
		if (a == null || b == null) return 0.0D;
		String an = normalize(a.stringID);
		String bn = normalize(b.stringID);
		if (!an.isEmpty() && !bn.isEmpty()) return an.equals(bn) ? 1.0D : 0.0D;
		return a.numID == b.numID ? 1.0D : 0.0D;
	}

	private static double toolsSimilarity(IDable[] a, IDable[] b) {
		Set<String> as = idableSet(a);
		Set<String> bs = idableSet(b);
		if (as.isEmpty() && bs.isEmpty()) return 1.0D;
		if (as.isEmpty() || bs.isEmpty()) return 0.0D;
		int common = 0;
		for (String value : as) {
			if (bs.contains(value)) common++;
		}
		int union = as.size() + bs.size() - common;
		return union == 0 ? 1.0D : common / (double) union;
	}

	private static Set<String> idableSet(IDable[] values) {
		Set<String> out = new LinkedHashSet<String>();
		if (values == null) return out;
		for (IDable value : values) {
			if (value == null) continue;
			String name = normalize(value.stringID);
			if (!name.isEmpty()) out.add(name);
			else out.add(Long.toString(value.numID));
		}
		return out;
	}

	private static boolean isBlank(Object value) {
		return value == null || String.valueOf(value).trim().isEmpty();
	}

	private static boolean sameText(Object a, Object b) {
		if (isBlank(a) && isBlank(b)) return true;
		if (isBlank(a) || isBlank(b)) return false;
		return String.valueOf(a).trim().equalsIgnoreCase(String.valueOf(b).trim());
	}

	// ------------------------------------------------------------------ color tie-breaker

	/** Color distance for blocks; infinity when either side has no texture info. */
	public static double colorDistance(Block.BlockTexture a, Block.BlockTexture b) {
		if (a == null || b == null) return Double.POSITIVE_INFINITY;
		return colorDistance(a.averageColor, a.mostUsedColor, a.leastUsedColor, a.colorRange,
				a.innerquartileColorRange, a.outerQuartileColorRange, a.upperQuartileColorRange,
				a.lowerQuartileColorRange, b.averageColor, b.mostUsedColor, b.leastUsedColor, b.colorRange,
				b.innerquartileColorRange, b.outerQuartileColorRange, b.upperQuartileColorRange,
				b.lowerQuartileColorRange);
	}

	/** Color distance for items; infinity when either side has no texture info. */
	public static double colorDistance(Item.ItemTexture a, Item.ItemTexture b) {
		if (a == null || b == null) return Double.POSITIVE_INFINITY;
		return colorDistance(a.averageColor, a.mostUsedColor, a.leastUsedColor, a.colorRange,
				a.innerquartileColorRange, a.outerQuartileColorRange, a.upperQuartileColorRange,
				a.lowerQuartileColorRange, b.averageColor, b.mostUsedColor, b.leastUsedColor, b.colorRange,
				b.innerquartileColorRange, b.outerQuartileColorRange, b.upperQuartileColorRange,
				b.lowerQuartileColorRange);
	}

	private static double colorDistance(int aAvg, int aMost, int aLeast, int aRange, int aInner, int aOuter,
			int aUpper, int aLower, int bAvg, int bMost, int bLeast, int bRange, int bInner, int bOuter,
			int bUpper, int bLower) {
		double sum = 0.0D;
		double weight = 0.0D;
		sum += rgbDistance(aAvg, bAvg);
		weight += 1.0D;
		if (aMost != 0 || bMost != 0) {
			sum += 0.5D * rgbDistance(aMost, bMost);
			weight += 0.5D;
		}
		if (aLeast != 0 || bLeast != 0) {
			sum += 0.25D * rgbDistance(aLeast, bLeast);
			weight += 0.25D;
		}
		int aRangeAvg = (aRange + aInner + aOuter + aUpper + aLower) / 5;
		int bRangeAvg = (bRange + bInner + bOuter + bUpper + bLower) / 5;
		if (aRangeAvg != 0 || bRangeAvg != 0) {
			sum += 0.25D * Math.min(1.0D, Math.abs(aRangeAvg - bRangeAvg) / 255.0D);
			weight += 0.25D;
		}
		return weight == 0.0D ? 0.0D : sum / weight;
	}

	/** Perceptual-ish color distance in [0, 1] (0 = identical, 1 = black vs white-ish). */
	private static double rgbDistance(int a, int b) {
		int ar = (a >> 16) & 0xFF;
		int ag = (a >> 8) & 0xFF;
		int ab = a & 0xFF;
		int br = (b >> 16) & 0xFF;
		int bg = (b >> 8) & 0xFF;
		int bb = b & 0xFF;
		int rmean = (ar + br) / 2;
		double dr = ar - br;
		double dg = ag - bg;
		double db = ab - bb;
		double squared = (2.0D + rmean / 256.0D) * dr * dr + 4.0D * dg * dg
				+ (2.0D + (255.0D - rmean) / 256.0D) * db * db;
		// Maximum of the redmean formula over the RGB cube is below 6*255^2; clamp to [0,1].
		return Math.min(1.0D, Math.sqrt(squared) / (Math.sqrt(6.0D) * 255.0D));
	}
}
