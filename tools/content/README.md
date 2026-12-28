# NetMapp content data generator

These tools build the per-version `Block` / `Item` data loaded into `Versions.blocks` and
`Versions.items`. The generated store (`src/io/github/SprainedSpark89/netmapp/content/`) is a
compact **diff chain keyed by exact version label**, not by protocol number, because snapshots and
releases that share a protocol can have different content.

## Files

- `versions.tsv`: registered versions in NetMapp order (`version`, `networkType`, `protocol`,
  `aliases`).
- `generate_content.py`: collects a snapshot per version, then compresses the chain into
  `content/index.tsv`, `content/blocks.diff.gz`, and `content/items.diff.gz`.
- `fetch_reports.py`: downloads Mojang server jars and caches their `--reports` output
  (`blocks.json` + `registries.json` / `items.json`) for flattened (1.13.2+ / 18w01a+) versions.

## Source extraction

| Era | Source |
|---|---|
| classic `c0.0.15a`–`c0.30` | Feather-gen2 / Maxx MCP `Tile` / `Block` initializers |
| alpha `a1.0.5`+, beta, 1.0–1.12.2 | Feather / Maxx MCP decompiled `Block.java` / `Item.java` (static fields or explicit registry calls); names are local to each version (1.12.2 ID->name fallback only for obfuscated `field_*` names) so reused IDs keep their original content, e.g. 13w16a `horse_saddle` at id 416 |
| 1.13.2+ / 18w01a+ | Mojang server data-generator reports: exact protocol ids, block-state ids, default states |
| `17w47a`–`17w50a`, `19w04b`, `19w05a` | Feather source registration order + nearest report's default-state ids |

Hardness/resistance/light/transparency are parsed from Feather source for 1.13–1.14.4 and overlaid
from PrismarineJS/minecraft-data `blocks.json` where cached under `md/<version>/blocks.json`.
Other 1.15+ snapshots use conservative behavior-property defaults; names, protocol ids, and
default block-state ids still come from the reports.

Missing full Feather sources (`*-decompiledSrc` directories that only contain `network/`) can be
fully decompiled with a Feather worker:

```bash
python feather.py <version> decompileWithCfr
```

or by running `gradlew mapMinecraftToNamed` and CFR on the resulting processed named jar. The
generator reads extra full source trees from
`%TEMP%/opencode/content_build/sources_full/<version>`.

## Usage

Default temp cache: `C:\Users\redbl\AppData\Local\Temp\opencode\content_build` (override with
`NETMAPP_CONTENT_TMP`).

```bash
# Fetch/update Mojang --reports data for flattened versions (optional if cache exists)
python tools/content/fetch_reports.py

# Build/refresh per-version snapshots under <tmp>/snapshots
python tools/content/generate_content.py collect --force

# Compress snapshots into the bundled diff store
python tools/content/generate_content.py diff
```

`collect` accepts `--only v1,v2,...` (quote labels containing spaces, e.g. `"b1.8 pre1"`), and
`diff` accepts `--out <dir>` for testing.

## Diff-store format

`index.tsv` maps each version to its parent; `-` marks a base checkpoint. A section in
`blocks.diff.gz` / `items.diff.gz` is headed by `=== <version>` and contains:

- `A<TAB><row>` add, `U<TAB><row>` update, `D<TAB><name>` delete a content row (fixed column order;
  keyed by `blockName` / `itemName` inside the row).
- `O<TAB>name,name,...` registry order; `B<TAB>id,id,...` numeric ids aligned with `O`;
  `I<TAB>id,id,...` internal ids aligned with `O` (default block-state ids for flattened versions).

Numeric id arrays are stored separately from row content. Flattened 1.13+ block-state ids are
assigned in registry order and shift whenever an earlier block/state changes, so keeping those
arrays in dedicated `B`/`I` lines avoids rewriting every block row when only ids move. A checkpoint
is emitted every 20 versions or when a delta would be large; loading a version replays at most one
checkpoint segment. The Java reader is
`version/base/ContentDiffStore.java`; external full-TSV overrides still take precedence via
`-Dnetmapp.contentDir`.
