package io.github.SprainedSpark89.netmapp.version.base;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * Config-driven protocol capability flags. Replaces version-class {@code instanceof} checks in
 * protocol handlers with named features resolved per {@link Versions}.
 *
 * <p>Rules are loaded from {@code protocol.feature.<name>.*} entries in the server config:
 * <ul>
 * <li>{@code .from=<version>} — true for that version and every version registered after it in
 * {@link Utils#versionList} (chronological order),</li>
 * <li>{@code .versions=<v1,v2,...>} — true for those versions/aliases,</li>
 * <li>{@code .networkTypes=<pattern,...>} — true for matching {@link Versions#networkType}s,</li>
 * <li>{@code .default=true|false} — constant value.</li>
 * </ul>
 */
public class ProtocolFeatures {
	/** Chunk packets carry block light + sky light arrays in addition to blocks + metadata (alpha a1.0.10 and everything after). */
	public static final String CHUNK_LIGHT = "chunkLight";

	/**
	 * The target client's item registry only knows the blocks/items that existed in Beta 1.8
	 * (blocks 0-109, items 256-368, plus records 2256/2257). Modern item stacks with ids outside
	 * that range must be dropped to empty slots instead of crashing the legacy client when it
	 * ticks its inventory.
	 */
	public static final String BETA_1_8_ITEM_IDS = "beta18ItemIds";

	/**
	 * The target client's EntityList only knows the entity types registered in Beta 1.8
	 * (mobs 48-60 and 90-95, plus item/orb/painting/arrow/snowball/tnt/falling/minecart/boat).
	 * Modern spawn-mob packets for newer entity types (e.g. Bat 65) make Beta's handler
	 * dereference a null entity, so those packets are dropped for such targets.
	 */
	public static final String BETA_1_8_ENTITY_IDS = "beta18EntityIds";

	/**
	 * Target is a 1.8.x client whose DataWatcher registry uses 1.8 types (player id 17 Float
	 * absorption, wolf id 18 Float health, enderman id 16 Short carried block). Beta 1.8 uses
	 * different types at those slots; full-translation mode adapts/drops the conflicting entries.
	 */
	public static final String MODERN_1_8_METADATA = "modern18Metadata";

	/** One feature rule. Only one of the selectors is expected to be set; default wins if present. */
	public static class Rule {
		public String fromVersion;
		public Set<String> versions = new LinkedHashSet<String>();
		public Set<String> networkTypes = new LinkedHashSet<String>();
		public Boolean defaultValue;

		public void clear() {
			fromVersion = null;
			versions.clear();
			networkTypes.clear();
			defaultValue = null;
		}
	}

	private final Map<String, Rule> rules = new LinkedHashMap<String, Rule>();

	/** Fallback defaults matching the previous legacy simulator behavior when no config file is present. */
	public static ProtocolFeatures defaults() {
		ProtocolFeatures features = new ProtocolFeatures();
		features.rule(CHUNK_LIGHT).fromVersion = "a1.0.10";
		Rule beta18Items = features.rule(BETA_1_8_ITEM_IDS);
		beta18Items.versions.add("b1.8");
		beta18Items.versions.add("b1.8.1");
		beta18Items.versions.add("b1.8-pre1");
		beta18Items.versions.add("b1.8-pre2");
		Rule beta18Entities = features.rule(BETA_1_8_ENTITY_IDS);
		beta18Entities.versions.add("b1.8");
		beta18Entities.versions.add("b1.8.1");
		beta18Entities.versions.add("b1.8-pre1");
		beta18Entities.versions.add("b1.8-pre2");
		Rule modern18Metadata = features.rule(MODERN_1_8_METADATA);
		modern18Metadata.versions.add("1.8");
		modern18Metadata.versions.add("1.8.9");
		modern18Metadata.versions.add("1.7.2");
		modern18Metadata.versions.add("1.7.6");
		modern18Metadata.versions.add("1.7.10");
		// 1.9.x keeps the same entity DataWatcher slot/type layout as 1.8 for the adapted
		// legacy slots (id 7/8/12/16/17/18/19); 1.9.4 is 1.9.3 protocol 110.
		modern18Metadata.versions.add("1.9-pre1");
		modern18Metadata.versions.add("1.9-pre2");
		modern18Metadata.versions.add("1.9-pre3");
		modern18Metadata.versions.add("1.9-pre4");
		modern18Metadata.versions.add("1.9");
		modern18Metadata.versions.add("1.9.1");
		modern18Metadata.versions.add("1.9.2");
		modern18Metadata.versions.add("1.9.3");
		// 1.10.2 (1.10, protocol 210) added Entity id 5 NO_GRAVITY so LivingEntity-and-below
		// slots shift +1; 1.11.x and 1.12.x keep the same layout. See encodeModernMetadata19.
		modern18Metadata.versions.add("1.10");
		modern18Metadata.versions.add("1.11");
		modern18Metadata.versions.add("1.11.1"); // 1.11.2 alias, protocol 316
		modern18Metadata.versions.add("1.12");
		modern18Metadata.versions.add("1.12.1");
		modern18Metadata.versions.add("1.12.2");
		// 1.13.x keeps the 1.9 SyncedData/chunk wire shapes for login/join (same slots +1,
		// metadata serializer ids >= 5 shifted +1, paletted chunk with int[256] biomes);
		// block state ids are flattened so direct mode will render wrong content, but login works.
		modern18Metadata.versions.add("1.13");
		modern18Metadata.versions.add("1.13.1");
		modern18Metadata.versions.add("1.13.2");
		return features;
	}

	/** Returns the mutable rule for a feature, creating it if needed. */
	public Rule rule(String feature) {
		Rule rule = rules.get(feature);
		if (rule == null) {
			rule = new Rule();
			rules.put(feature, rule);
		}
		return rule;
	}

	public Rule getRule(String feature) {
		return rules.get(feature);
	}

	public boolean has(Versions version, String feature) {
		if (version == null) return false;
		Rule rule = rules.get(feature);
		if (rule == null) return false;
		if (rule.defaultValue != null) return rule.defaultValue.booleanValue();
		if (rule.fromVersion != null) {
			int fromIndex = indexOfVersion(rule.fromVersion);
			int versionIndex = Utils.versionList.indexOf(version);
			return fromIndex >= 0 && versionIndex >= fromIndex;
		}
		if (!rule.versions.isEmpty()) {
			for (String name : rule.versions) {
				if (version.matches(name) || name.equalsIgnoreCase(version.networkType)) return true;
			}
			return false;
		}
		if (!rule.networkTypes.isEmpty()) {
			return VersionDetector.allows(rule.networkTypes, version.networkType);
		}
		return false;
	}

	private static int indexOfVersion(String name) {
		if (name == null) return -1;
		for (int i = 0; i < Utils.versionList.size(); i++) {
			Versions v = Utils.versionList.get(i);
			if (v.matches(name) || name.equals(v.version) || name.equalsIgnoreCase(v.networkType)) return i;
		}
		return -1;
	}
}
