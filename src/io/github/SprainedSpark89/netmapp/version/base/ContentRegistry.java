package io.github.SprainedSpark89.netmapp.version.base;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;

/**
 * Loads per-version {@link Block} and {@link Item} lists into {@link Versions#blocks} /
 * {@link Versions#items}.
 *
 * <p>Data is looked up for each version label:
 * <ul>
 * <li>first full TSV overrides {@code <netmapp.contentDir>/<version>/blocks.tsv} and
 * {@code items.tsv} when the {@code netmapp.contentDir} system property (or
 * {@code NETMAPP_CONTENT_DIR} environment variable) is set,</li>
 * <li>otherwise the bundled compact diff store ({@code content/index.tsv},
 * {@code content/blocks.diff.gz}, {@code content/items.diff.gz}) read by
 * {@link ContentDiffStore},</li>
 * <li>legacy fallback: classpath {@code content/<version>/blocks.tsv} and {@code items.tsv}.</li>
 * </ul>
 *
 * <p>Full TSV files are tab-separated text with a header row. Blank cells fall back to sensible
 * defaults, so a minimal block row is just {@code 1  minecraft:stone  minecraft:stone} and a
 * minimal item row is {@code 1  minecraft:stone  minecraft:stone}. Color cells accept
 * {@code #RRGGBB}, {@code #AARRGGBB}, {@code 0xRRGGBB}, or a decimal ARGB integer. Lists are
 * installed as lazy wrappers by {@link #installLazyLists()} so registering hundreds of versions
 * does not materialize every version's blocks/items at startup.
 */
public final class ContentRegistry {

	public static final String DIR_PROPERTY = "netmapp.contentDir";
	public static final String DIR_ENV = "NETMAPP_CONTENT_DIR";
	private static final String RESOURCE_ROOT = "/io/github/SprainedSpark89/netmapp/content/";

	public static final String[] BLOCK_COLUMNS = {
			"blockId", "blockIdString", "blockName", "internalId", "damageValue",
			"lightValue", "breakable", "opacity", "hasTransparency", "hardness",
			"hasBlockEntity", "blastResistance", "canBeBroken", "dropped", "effectiveTools",
			"specialProps", "averageColor", "colorRange", "innerquartileColorRange",
			"outerQuartileColorRange", "upperQuartileColorRange", "lowerQuartileColorRange",
			"mostUsedColor", "leastUsedColor", "animated", "textureHasTransparency",
			"sourceVersion", "sourceEdition"
	};

	public static final String[] ITEM_COLUMNS = {
			"itemId", "itemIdString", "itemName", "internalId", "amount", "damage",
			"hasDurability", "maxDurability", "canBeBroken", "specialProps",
			"averageColor", "colorRange", "innerquartileColorRange", "outerQuartileColorRange",
			"upperQuartileColorRange", "lowerQuartileColorRange", "mostUsedColor", "leastUsedColor",
			"animated", "textureHasTransparency", "sourceVersion", "sourceEdition"
	};

	private ContentRegistry() {
	}

	/** Loads content data for every registered version that has files available. */
	public static void loadAll() {
		for (Versions version : Utils.versionList) load(version);
	}

	/**
	 * Replaces empty version lists with lazy wrappers. Called once after version registration so
	 * direct {@code version.blocks}/{@code version.items} access works without loading every
	 * version at startup.
	 */
	public static void installLazyLists() {
		for (Versions version : Utils.versionList) {
			if (version.blocks == null) version.blocks = new ArrayList<Block>();
			if (version.items == null) version.items = new ArrayList<Item>();
			if (!(version.blocks instanceof LazyBlockList) && version.blocks.isEmpty() && !version.contentLoaded) {
				version.blocks = new LazyBlockList(version);
			}
			if (!(version.items instanceof LazyItemList) && version.items.isEmpty() && !version.contentLoaded) {
				version.items = new LazyItemList(version);
			}
		}
	}

	/**
	 * Loads this version's block/item lists if they have not been loaded yet. Missing data leaves
	 * the lists empty. Safe to call repeatedly.
	 *
	 * @return true when at least one block or item list is non-empty after loading
	 */
	public static boolean load(Versions version) {
		if (version == null) return false;
		synchronized (version) {
			if (version.contentLoaded) {
				return !loadedBlocks(version.blocks).isEmpty() || !loadedItems(version.items).isEmpty();
			}
			String label = version.version;
			List<Block> blocks = null;
			List<Item> items = null;
			boolean external = false;
			String dir = contentDirectory();
			if (dir != null) {
				File blockFile = new File(new File(dir, label), "blocks.tsv");
				if (blockFile.isFile()) {
					blocks = parseFile(blockFile, ContentRegistry::parseBlocks, label);
					external = true;
				}
				File itemFile = new File(new File(dir, label), "items.tsv");
				if (itemFile.isFile()) {
					items = parseFile(itemFile, ContentRegistry::parseItems, label);
					external = true;
				}
			}
			if (!external) {
				ContentDiffStore.Result diff = ContentDiffStore.get().resolve(label);
				if (diff != null) {
					blocks = diff.blocks;
					items = diff.items;
				} else {
					// Legacy bundled full-TSV fallback (if present).
					blocks = readVersionFile(label, "blocks.tsv", ContentRegistry::parseBlocks);
					items = readVersionFile(label, "items.tsv", ContentRegistry::parseItems);
				}
			}
			if (blocks != null) setLoadedBlocks(version, blocks);
			if (items != null) setLoadedItems(version, items);
			version.contentLoaded = true;
			return (!loadedBlocks(version.blocks).isEmpty() || !loadedItems(version.items).isEmpty());
		}
	}

	private static <T> List<T> parseFile(File file, Parser<T> parser, String label) {
		try (InputStream in = new FileInputStream(file)) {
			return parser.parse(in, label);
		} catch (IOException e) {
			throw new IllegalStateException("Could not read content data " + file, e);
		}
	}

	private static List<Block> loadedBlocks(List<Block> list) {
		if (list instanceof LazyBlockList) return ((LazyBlockList) list).loaded();
		return list == null ? Collections.<Block>emptyList() : list;
	}

	private static List<Item> loadedItems(List<Item> list) {
		if (list instanceof LazyItemList) return ((LazyItemList) list).loaded();
		return list == null ? Collections.<Item>emptyList() : list;
	}

	private static void setLoadedBlocks(Versions version, List<Block> blocks) {
		if (version.blocks instanceof LazyBlockList) {
			((LazyBlockList) version.blocks).setDelegate(blocks);
		} else if (!(version.blocks != null && !version.blocks.isEmpty())) {
			version.blocks = blocks;
		}
	}

	private static void setLoadedItems(Versions version, List<Item> items) {
		if (version.items instanceof LazyItemList) {
			((LazyItemList) version.items).setDelegate(items);
		} else if (!(version.items != null && !version.items.isEmpty())) {
			version.items = items;
		}
	}

	/** Lazy {@code List<Block>} backed by {@link ContentRegistry#load(Versions)}. */
	private static final class LazyBlockList extends AbstractList<Block> implements RandomAccess {
		private final Versions version;
		private List<Block> delegate;

		LazyBlockList(Versions version) {
			this.version = version;
		}

		private List<Block> list() {
			if (delegate == null) {
				if (!version.contentLoaded) load(version);
				if (delegate == null) delegate = new ArrayList<Block>();
			}
			return delegate;
		}

		List<Block> loaded() {
			return delegate == null ? Collections.<Block>emptyList() : delegate;
		}

		void setDelegate(List<Block> list) {
			delegate = list == null ? new ArrayList<Block>() : list;
		}

		@Override public Block get(int index) { return list().get(index); }
		@Override public int size() { return list().size(); }
		@Override public Block set(int index, Block element) { return list().set(index, element); }
		@Override public void add(int index, Block element) { list().add(index, element); }
		@Override public Block remove(int index) { return list().remove(index); }
	}

	/** Lazy {@code List<Item>} backed by {@link ContentRegistry#load(Versions)}. */
	private static final class LazyItemList extends AbstractList<Item> implements RandomAccess {
		private final Versions version;
		private List<Item> delegate;

		LazyItemList(Versions version) {
			this.version = version;
		}

		private List<Item> list() {
			if (delegate == null) {
				if (!version.contentLoaded) load(version);
				if (delegate == null) delegate = new ArrayList<Item>();
			}
			return delegate;
		}

		List<Item> loaded() {
			return delegate == null ? Collections.<Item>emptyList() : delegate;
		}

		void setDelegate(List<Item> list) {
			delegate = list == null ? new ArrayList<Item>() : list;
		}

		@Override public Item get(int index) { return list().get(index); }
		@Override public int size() { return list().size(); }
		@Override public Item set(int index, Item element) { return list().set(index, element); }
		@Override public void add(int index, Item element) { list().add(index, element); }
		@Override public Item remove(int index) { return list().remove(index); }
	}

	private interface Parser<T> {
		List<T> parse(InputStream in, String versionLabel) throws IOException;
	}

	private static <T> List<T> readVersionFile(String versionLabel, String fileName, Parser<T> parser) {
		String dir = contentDirectory();
		if (dir != null) {
			File file = new File(new File(dir, versionLabel), fileName);
			if (file.isFile()) {
				try (InputStream in = new FileInputStream(file)) {
					return parser.parse(in, versionLabel);
				} catch (IOException e) {
					throw new IllegalStateException("Could not read content data " + file, e);
				}
			}
		}
		String resource = RESOURCE_ROOT + versionLabel + "/" + fileName;
		InputStream in = ContentRegistry.class.getResourceAsStream(resource);
		if (in == null) return null;
		try (InputStream stream = in) {
			return parser.parse(stream, versionLabel);
		} catch (IOException e) {
			throw new IllegalStateException("Could not read content resource " + resource, e);
		}
	}

	private static String contentDirectory() {
		String dir = System.getProperty(DIR_PROPERTY);
		if (dir == null || dir.trim().isEmpty()) dir = System.getenv(DIR_ENV);
		return dir == null || dir.trim().isEmpty() ? null : dir.trim();
	}

	/** Parses a blocks.tsv stream. Exposed for loading data from anywhere, not just the resources. */
	public static List<Block> parseBlocks(InputStream in, String versionLabel) throws IOException {
		return parseBlocks(in, versionLabel, null);
	}

	/**
	 * Parses a blocks.tsv stream and optionally leaves each version's lists populated in
	 * {@code version} (used by tests and by the registry loader).
	 */
	static List<Block> parseBlocks(InputStream in, String versionLabel, Versions target) throws IOException {
		Table table = readTable(in);
		List<Block> out = new ArrayList<Block>(table.rows.size());
		Map<Long, String> namesById = new HashMap<Long, String>();
		for (int rowIndex = 0; rowIndex < table.rows.size(); rowIndex++) {
			Row row = table.rows.get(rowIndex);
			String name = row.get("blockName");
			if (name.isEmpty()) name = row.get("blockIdString");
			if (name.isEmpty()) continue;
			name = qualify(name);
			namesById.put(Long.valueOf(row.longValue("blockId", rowIndex)), name);
		}
		for (int rowIndex = 0; rowIndex < table.rows.size(); rowIndex++) {
			Row row = table.rows.get(rowIndex);
			String name = row.get("blockName");
			if (name.isEmpty()) name = row.get("blockIdString");
			if (name.isEmpty()) continue;
			name = qualify(name);
			Block block = new Block();
			block.blockId = row.longValue("blockId", rowIndex);
			block.blockIdString = qualify(row.get("blockIdString").isEmpty() ? name : row.get("blockIdString"));
			block.blockName = qualify(row.get("blockName").isEmpty() ? name : row.get("blockName"));
			block.internalId = row.longValue("internalId", block.blockId);
			block.damageValue = row.longValue("damageValue", 0L);
			block.props = new Block.BlockProperties();
			block.props.lightValue = row.intValue("lightValue", 0);
			block.props.breakable = row.boolValue("breakable", true);
			block.props.opacity = row.intValue("opacity", 0);
			block.props.hasTransparency = row.boolValue("hasTransparency", false);
			block.props.hardness = row.floatValue("hardness", 0.0f);
			block.props.hasBlockEntity = row.boolValue("hasBlockEntity", false);
			block.props.blastResistance = row.floatValue("blastResistance", 0.0f);
			block.props.canBeBroken = row.boolValue("canBeBroken", block.props.breakable);
			String dropped = row.get("dropped");
			if (!dropped.isEmpty()) {
				String[] tokens = dropped.split(";");
				for (String token : tokens) {
					IDable ref = parseIDable(token, namesById);
					if (ref != null) {
						block.props.dropped = ref;
						break;
					}
				}
			}
			List<IDable> tools = parseIDables(row.get("effectiveTools"), namesById);
			if (!tools.isEmpty()) block.props.effectiveTools = tools.toArray(new IDable[tools.size()]);
			block.props.specialProps = emptyToNull(row.get("specialProps"));
			block.props.sourceVersion = row.getOrDefault("sourceVersion", versionLabel);
			block.props.sourceEdition = emptyToNull(row.get("sourceEdition"));
			block.textureInfo = parseBlockTexture(row);
			out.add(block);
		}
		if (target != null) {
			target.blocks = out;
			target.contentLoaded = true;
		}
		return out;
	}

	/** Parses an items.tsv stream. Exposed for loading data from anywhere, not just the resources. */
	public static List<Item> parseItems(InputStream in, String versionLabel) throws IOException {
		return parseItems(in, versionLabel, null);
	}

	static List<Item> parseItems(InputStream in, String versionLabel, Versions target) throws IOException {
		Table table = readTable(in);
		List<Item> out = new ArrayList<Item>(table.rows.size());
		for (int rowIndex = 0; rowIndex < table.rows.size(); rowIndex++) {
			Row row = table.rows.get(rowIndex);
			String name = row.get("itemName");
			if (name.isEmpty()) name = row.get("itemIdString");
			if (name.isEmpty()) continue;
			name = qualify(name);
			Item item = new Item();
			item.itemId = row.longValue("itemId", rowIndex);
			item.itemIdString = qualify(row.get("itemIdString").isEmpty() ? name : row.get("itemIdString"));
			item.itemName = qualify(row.get("itemName").isEmpty() ? name : row.get("itemName"));
			item.internalId = row.longValue("internalId", item.itemId);
			item.amount = row.intValue("amount", 1);
			item.damage = row.intValue("damage", 0);
			item.props = new Item.ItemProperties();
			item.props.hasDurability = row.boolValue("hasDurability", false);
			item.props.maxDurability = row.intValue("maxDurability", 0);
			item.props.canBeBroken = row.boolValue("canBeBroken", item.props.hasDurability);
			item.props.specialProps = emptyToNull(row.get("specialProps"));
			item.props.sourceVersion = row.getOrDefault("sourceVersion", versionLabel);
			item.props.sourceEdition = emptyToNull(row.get("sourceEdition"));
			item.textureInfo = parseItemTexture(row);
			out.add(item);
		}
		if (target != null) {
			target.items = out;
			target.contentLoaded = true;
		}
		return out;
	}

	/** Rebuilds a block from one content row of the compact diff store. */
	static Block blockFromContent(String[] f, long blockId, long internalId, String versionLabel) {
		Block block = new Block();
		block.blockId = blockId;
		block.internalId = internalId;
		block.blockIdString = qualify(cell(f, 0));
		block.blockName = qualify(cell(f, 1));
		block.damageValue = longCell(f, 2, 0L);
		block.props = new Block.BlockProperties();
		block.props.lightValue = intCell(f, 3, 0);
		block.props.breakable = boolCell(f, 4, true);
		block.props.opacity = intCell(f, 5, 0);
		block.props.hasTransparency = boolCell(f, 6, false);
		block.props.hardness = floatCell(f, 7, 0.0f);
		block.props.hasBlockEntity = boolCell(f, 8, false);
		block.props.blastResistance = floatCell(f, 9, 0.0f);
		block.props.canBeBroken = boolCell(f, 10, block.props.breakable);
		String dropped = cell(f, 11);
		if (!dropped.isEmpty()) {
			Map<Long, String> noNames = Collections.emptyMap();
			for (String token : dropped.split(";")) {
				IDable ref = parseIDable(token, noNames);
				if (ref != null) {
					block.props.dropped = ref;
					break;
				}
			}
		}
		List<IDable> tools = parseIDables(cell(f, 12), Collections.<Long, String>emptyMap());
		if (!tools.isEmpty()) block.props.effectiveTools = tools.toArray(new IDable[tools.size()]);
		block.props.specialProps = emptyToNull(cell(f, 13));
		block.props.sourceVersion = versionLabel;
		block.props.sourceEdition = "java";
		if (hasTextureCells(f, 14)) {
			Block.BlockTexture texture = new Block.BlockTexture();
			texture.averageColor = colorCell(f, 14, 0);
			texture.colorRange = intCell(f, 15, 0);
			texture.innerquartileColorRange = intCell(f, 16, 0);
			texture.outerQuartileColorRange = intCell(f, 17, 0);
			texture.upperQuartileColorRange = intCell(f, 18, 0);
			texture.lowerQuartileColorRange = intCell(f, 19, 0);
			texture.mostUsedColor = colorCell(f, 20, 0);
			texture.leastUsedColor = colorCell(f, 21, 0);
			texture.animated = boolCell(f, 22, false);
			texture.hasTransparency = boolCell(f, 23, false);
			block.textureInfo = texture;
		}
		return block;
	}

	/** Rebuilds an item from one content row of the compact diff store. */
	static Item itemFromContent(String[] f, long itemId, long internalId, String versionLabel) {
		Item item = new Item();
		item.itemId = itemId;
		item.internalId = internalId;
		item.itemIdString = qualify(cell(f, 0));
		item.itemName = qualify(cell(f, 1));
		item.amount = intCell(f, 2, 1);
		item.damage = intCell(f, 3, 0);
		item.props = new Item.ItemProperties();
		item.props.hasDurability = boolCell(f, 4, false);
		item.props.maxDurability = intCell(f, 5, 0);
		item.props.canBeBroken = boolCell(f, 6, item.props.hasDurability);
		item.props.specialProps = emptyToNull(cell(f, 7));
		item.props.sourceVersion = versionLabel;
		item.props.sourceEdition = "java";
		if (hasTextureCells(f, 8)) {
			Item.ItemTexture texture = new Item.ItemTexture();
			texture.averageColor = colorCell(f, 8, 0);
			texture.colorRange = intCell(f, 9, 0);
			texture.innerquartileColorRange = intCell(f, 10, 0);
			texture.outerQuartileColorRange = intCell(f, 11, 0);
			texture.upperQuartileColorRange = intCell(f, 12, 0);
			texture.lowerQuartileColorRange = intCell(f, 13, 0);
			texture.mostUsedColor = colorCell(f, 14, 0);
			texture.leastUsedColor = colorCell(f, 15, 0);
			texture.animated = boolCell(f, 16, false);
			texture.hasTransparency = boolCell(f, 17, false);
			item.textureInfo = texture;
		}
		return item;
	}

	private static String cell(String[] f, int index) {
		return f != null && index >= 0 && index < f.length ? f[index] : "";
	}

	private static long longCell(String[] f, int index, long fallback) {
		String value = cell(f, index).trim();
		if (value.isEmpty()) return fallback;
		try {
			return Long.parseLong(value);
		} catch (NumberFormatException e) {
			return fallback;
		}
	}

	private static int intCell(String[] f, int index, int fallback) {
		String value = cell(f, index).trim();
		if (value.isEmpty()) return fallback;
		try {
			return Integer.parseInt(value);
		} catch (NumberFormatException e) {
			return fallback;
		}
	}

	private static float floatCell(String[] f, int index, float fallback) {
		String value = cell(f, index).trim();
		if (value.isEmpty()) return fallback;
		try {
			return Float.parseFloat(value);
		} catch (NumberFormatException e) {
			return fallback;
		}
	}

	private static boolean boolCell(String[] f, int index, boolean fallback) {
		String value = cell(f, index).trim();
		if (value.isEmpty()) return fallback;
		if ("true".equalsIgnoreCase(value) || "1".equals(value)) return true;
		if ("false".equalsIgnoreCase(value) || "0".equals(value)) return false;
		return fallback;
	}

	private static int colorCell(String[] f, int index, int fallback) {
		String value = cell(f, index).trim();
		return value.isEmpty() ? fallback : parseColor(value);
	}

	private static boolean hasTextureCells(String[] f, int start) {
		if (f == null) return false;
		for (int i = start; i < f.length && i < start + 10; i++) {
			if (!cell(f, i).trim().isEmpty()) return true;
		}
		return false;
	}

	/** Converts a raw name to the canonical {@code minecraft:<path>} form (leaving other namespaces alone). */
	public static String qualify(String name) {
		if (name == null) return "";
		String trimmed = name.trim();
		if (trimmed.isEmpty()) return "";
		return trimmed.indexOf(':') >= 0 ? trimmed : "minecraft:" + trimmed;
	}

	/** Lowercase, namespace-stripped name used for all name comparisons. */
	public static String normalizeName(String name) {
		if (name == null) return "";
		String s = name.trim().toLowerCase(Locale.ROOT);
		if (s.startsWith("minecraft:")) s = s.substring("minecraft:".length());
		return s.replace(' ', '_').replace('-', '_');
	}

	private static Block.BlockTexture parseBlockTexture(Row row) {
		if (!row.hasAnyTexture()) return null;
		Block.BlockTexture texture = new Block.BlockTexture();
		texture.averageColor = row.colorValue("averageColor", 0);
		texture.colorRange = row.intValue("colorRange", 0);
		texture.innerquartileColorRange = row.intValue("innerquartileColorRange", 0);
		texture.outerQuartileColorRange = row.intValue("outerQuartileColorRange", 0);
		texture.upperQuartileColorRange = row.intValue("upperQuartileColorRange", 0);
		texture.lowerQuartileColorRange = row.intValue("lowerQuartileColorRange", 0);
		texture.mostUsedColor = row.colorValue("mostUsedColor", 0);
		texture.leastUsedColor = row.colorValue("leastUsedColor", 0);
		texture.animated = row.boolValue("animated", false);
		texture.hasTransparency = row.boolValue("textureHasTransparency", false);
		return texture;
	}

	private static Item.ItemTexture parseItemTexture(Row row) {
		if (!row.hasAnyTexture()) return null;
		Item.ItemTexture texture = new Item.ItemTexture();
		texture.averageColor = row.colorValue("averageColor", 0);
		texture.colorRange = row.intValue("colorRange", 0);
		texture.innerquartileColorRange = row.intValue("innerquartileColorRange", 0);
		texture.outerQuartileColorRange = row.intValue("outerQuartileColorRange", 0);
		texture.upperQuartileColorRange = row.intValue("upperQuartileColorRange", 0);
		texture.lowerQuartileColorRange = row.intValue("lowerQuartileColorRange", 0);
		texture.mostUsedColor = row.colorValue("mostUsedColor", 0);
		texture.leastUsedColor = row.colorValue("leastUsedColor", 0);
		texture.animated = row.boolValue("animated", false);
		texture.hasTransparency = row.boolValue("textureHasTransparency", false);
		return texture;
	}

	private static IDable parseIDable(String token, Map<Long, String> namesById) {
		if (token == null) return null;
		String s = token.trim();
		if (s.isEmpty()) return null;
		IDable ref = new IDable();
		if (s.indexOf('|') >= 0) {
			String[] parts = s.split("\\|", -1);
			String a = parts[0].trim();
			String b = parts.length > 1 ? parts[1].trim() : "";
			if (isLong(a)) {
				ref.numID = Long.parseLong(a);
				ref.stringID = b.isEmpty() ? null : qualify(b);
			} else {
				ref.stringID = a.isEmpty() ? null : qualify(a);
				ref.numID = isLong(b) ? Long.parseLong(b) : 0L;
			}
		} else if (isLong(s)) {
			ref.numID = Long.parseLong(s);
			ref.stringID = namesById.get(Long.valueOf(ref.numID));
		} else {
			ref.stringID = qualify(s);
			ref.numID = 0L;
		}
		return ref;
	}

	private static List<IDable> parseIDables(String value, Map<Long, String> namesById) {
		List<IDable> out = new ArrayList<IDable>();
		if (value == null || value.trim().isEmpty()) return out;
		for (String token : value.split(";")) {
			IDable ref = parseIDable(token, namesById);
			if (ref != null) out.add(ref);
		}
		return out;
	}

	private static boolean isLong(String value) {
		if (value == null || value.isEmpty()) return false;
		int i = value.charAt(0) == '-' ? 1 : 0;
		if (i == value.length()) return false;
		for (; i < value.length(); i++) {
			if (!Character.isDigit(value.charAt(i))) return false;
		}
		return true;
	}

	private static String emptyToNull(String value) {
		return value == null || value.trim().isEmpty() ? null : value.trim();
	}

	/** Parses #RRGGBB, #AARRGGBB, 0xRRGGBB or a decimal ARGB integer; blanks become 0. */
	public static int parseColor(String value) {
		if (value == null) return 0;
		String s = value.trim();
		if (s.isEmpty()) return 0;
		s = s.replace("\"", "").replace("'", "");
		boolean prefixed = false;
		if (s.startsWith("#")) {
			s = s.substring(1);
			prefixed = true;
		} else if (s.startsWith("0x") || s.startsWith("0X")) {
			s = s.substring(2);
			prefixed = true;
		}
		try {
			if (prefixed && s.length() == 6) return 0xFF000000 | Integer.parseInt(s, 16);
			if (prefixed) return (int) Long.parseLong(s, 16);
			return (int) Long.parseLong(s);
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	// ------------------------------------------------------------------ table parsing

	private static Table readTable(InputStream in) throws IOException {
		BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
		List<String> header = null;
		Map<String, Integer> index = new HashMap<String, Integer>();
		List<Row> rows = new ArrayList<Row>();
		String line;
		int lineNumber = 0;
		while ((line = reader.readLine()) != null) {
			lineNumber++;
			if (lineNumber == 1 && line.startsWith("\uFEFF")) line = line.substring(1);
			String trimmed = line.trim();
			if (trimmed.isEmpty() || trimmed.startsWith("#")) continue;
			String[] cells = line.split("\t", -1);
			if (header == null) {
				header = new ArrayList<String>();
				for (int i = 0; i < cells.length; i++) {
					String name = cells[i].trim().toLowerCase(Locale.ROOT);
					if (name.isEmpty()) name = "column" + i;
					if (index.containsKey(name)) {
						throw new IllegalArgumentException("Duplicate column '" + name + "' in content TSV header");
					}
					header.add(name);
					index.put(name, Integer.valueOf(i));
				}
				continue;
			}
			if (cells.length > header.size() + 1) {
				throw new IllegalArgumentException("Row " + lineNumber + " has " + cells.length
						+ " columns but header only has " + header.size());
			}
			rows.add(new Row(index, cells));
		}
		if (header == null) return new Table(Collections.<Row>emptyList());
		return new Table(rows);
	}

	private static final class Table {
		final List<Row> rows;

		Table(List<Row> rows) {
			this.rows = rows;
		}
	}

	private static final class Row {
		private final Map<String, Integer> index;
		private final String[] cells;

		Row(Map<String, Integer> index, String[] cells) {
			this.index = index;
			this.cells = cells;
		}

		String get(String column) {
			Integer i = index.get(column.toLowerCase(Locale.ROOT));
			if (i == null || i.intValue() >= cells.length) return "";
			return cells[i.intValue()].trim();
		}

		String getOrDefault(String column, String fallback) {
			String value = get(column);
			if (!value.isEmpty()) return value;
			return fallback == null ? "" : fallback;
		}

		long longValue(String column, long fallback) {
			String value = get(column);
			if (value.isEmpty()) return fallback;
			try {
				return Long.parseLong(value);
			} catch (NumberFormatException e) {
				return fallback;
			}
		}

		int intValue(String column, int fallback) {
			String value = get(column);
			if (value.isEmpty()) return fallback;
			try {
				return Integer.parseInt(value);
			} catch (NumberFormatException e) {
				return fallback;
			}
		}

		int colorValue(String column, int fallback) {
			String value = get(column);
			return value.isEmpty() ? fallback : parseColor(value);
		}

		float floatValue(String column, float fallback) {
			String value = get(column);
			if (value.isEmpty()) return fallback;
			try {
				return Float.parseFloat(value);
			} catch (NumberFormatException e) {
				return fallback;
			}
		}

		boolean boolValue(String column, boolean fallback) {
			String value = get(column);
			if (value.isEmpty()) return fallback;
			if ("true".equalsIgnoreCase(value) || "1".equals(value) || "yes".equalsIgnoreCase(value)) return true;
			if ("false".equalsIgnoreCase(value) || "0".equals(value) || "no".equalsIgnoreCase(value)) return false;
			return fallback;
		}

		boolean hasAnyTexture() {
			return !get("averageColor").isEmpty() || !get("colorRange").isEmpty()
					|| !get("innerquartileColorRange").isEmpty() || !get("outerQuartileColorRange").isEmpty()
					|| !get("upperQuartileColorRange").isEmpty() || !get("lowerQuartileColorRange").isEmpty()
					|| !get("mostUsedColor").isEmpty() || !get("leastUsedColor").isEmpty()
					|| !get("animated").isEmpty() || !get("textureHasTransparency").isEmpty();
		}
	}
}
