# NetMapp
A proxy that aims to support all versions and editions of minecraft, allowing any version to connect to any other version

## License
MIT — see [LICENSE](LICENSE).

## Notes
Known cross-version compatibility issues and mapping TODO list: [TRANSLATION_NOTES.md](TRANSLATION_NOTES.md).

## Packet inspection, dump, and queueing

`PacketInspector` (in `version.base`) turns a `ParsedPacket` into named fields or a readable dump:

```java
ParsedPacket parsed = session.read(buffer, Packet.CLIENTBOUND);
Map<String, List<Object>> fields = PacketInspector.fields(parsed);
String summary = PacketInspector.describe(parsed); // one line, e.g. blockUpdate#11 [1.16.2] pos=..., blockState=...
String dump = PacketInspector.dump(parsed);       // multi-line fields + raw bytes + follow-ups
```

To dump live proxy traffic, set `dumpPackets=true` (globally or per listener with
`listener.<name>.dumpPackets=true`) or pass `--dump-packets true`; the pump logs the source
packet and the translated packet using `PacketInspector.dump`.

Extra packets can be injected through the per-connection `PacketQueue` exposed by `Proxy`:

```java
ParsedPacket packet = new ParsedPacket();
packet.packet = targetVersion.getPacket(PacketType.chatMessage, PacketSession.PLAY, Packet.CLIENTBOUND);
packet.values.add("\"hello\"");
proxy.queueToClient(packet);   // or proxy.queueToServer(packet) / proxy.getPacketQueue()
```

The S2C pump drains clientbound packets, the C2S pump drains serverbound packets, and each is
encoded with that side's `PacketSession` (including compression/state). Queued packets must
already match the destination session's version/state schema.

## Per-connection world/session framework

`Proxy` is created once per connection and owns a `WorldSession` (`proxy.getWorldSession()`)
shared by both pumps. It provides the cross-packet state needed for finite/classic world bridging:

- **Coordinate offsets.** `clientCoord = serverCoord + offset` (`WorldSession.setOffset(x, y, z)`).
  Serverbound movement subtracts the offset, clientbound movement adds it. Absolute block
  coordinates (`blockUpdate`, `playerUse`/`playerUseBlock`, `blockEntityUpdate`, `signUpdate`,
  `spawnPoint`, etc.), world positions (`entityTeleport`, `addMob`/`addPlayer`/`addEntity`, ...)
  and chunk coordinates shift automatically; relative entity move deltas do not. Integral
  spawn/teleport coordinates are treated as 1/32-block fixed point where those formats use them.
  Chunk packets (`preChunk`, `worldChunk`, `forgetWorldChunk`) are only shifted when the X/Z offsets
  are exact multiples of 16 (`WorldSession.isChunkAligned()`); use the `serverToClientBlockX/Y/Z`,
  `serverToClientChunkX/Z` and `clientToServer*` helpers when generating/moving chunks yourself.
- **World limits.** `setLimits(minX, minY, minZ, maxX, maxY, maxZ)` (or `setClassicLimits(width,
  height, depth)`) defines a server-space box. Serverbound player movement is clamped into it and
  a clientbound teleport resync is queued when the client steps outside; disable with
  `setClampPlayerToLimits(false)`. Limits are not a real client-side world border.
- **Player state.** The last server-space feet position, yaw/pitch and on-ground flag are tracked
  from movement/teleport packets (`WorldSession.getPlayerState()`, `getLastX()`, `getLastFeetY()`,
  ...).
- **Movement fallbacks.** When the target lacks a movement variant, `Proxy.findTarget` falls back
  to its combined position+angles packet and fills missing position/angles/on-ground from the last
  known player state. This also covers legacy `minY`/`y` stance layouts, the 1.7 `minY` naming and
  modern specs with unnamed fields (`double, double, double, float, float, onGround`).
- **Consumed packets.** `ParsedPacket.consumed()` returns a marker with no target packet for
  packets that are intentionally handled locally (proxy commands, buffered classic level packets);
  `NetMapp.pumpProxy` skips the "no target packet" warning for them.

### Classic finite world -> alpha+ world

Classic servers send `startWorldData`, then gzip-compressed `worldChunk` payloads, then
`worldDataEnd` carrying width/height/depth. For a non-classic target, the proxy buffers those three
packet types in `WorldSession` (`getClassicLevel()` exposes the raw payload stream and dimensions)
and calls the hook on `worldDataEnd`:

```java
protected List<ParsedPacket> buildClassicLevelPackets(WorldSession.ClassicLevel level, Versions sourceVer,
        Versions targetVer, String targetState, String flow)
```

The default implementation now does the full conversion:

- concatenates the level payloads, gzip-decompresses the classic `int blockCount + blocks` array
  (`index = x + z*width + y*width*depth`) and splits it into client-space 16x16 chunk columns at
  `classic + offset`;
- adds a bedrock **border wall** one block outside the classic map bounds (extending a couple blocks
  above the map top) so infinite-world clients cannot walk off the converted finite map, and sets
  `WorldSession` server-space limits to the classic dimensions;
- for alpha/beta/1.0-1.2 full-column targets writes native `preChunk` + `worldChunk` packets
  (with sky light; block light 0; no light arrays before a1.0.10), using the legacy MapChunk
  block-space `chunkX/chunkZ` origins;
- for 12w07a+/modern targets builds a synthetic 1.3.2 section chunk and runs it through the normal
  Proxy chunk translators (1.7/1.8/1.9-1.12.2 work directly; 1.14+ converts in full mode, subject to
  the existing chunk-payload-range limitations); world height is capped at 128 for full-column
  targets and 256 for section-format targets;
- in full mode maps classic cloth ids 21-36 to wool id 35 + colour metadata (classic numeric ids
  are passed through unchanged in direct mode).

Classic self `addPlayer`/`entityTeleport` (id -1) packets become a client teleport packet for the
alpha+ client. Classic -> classic streams pass through normally. Override `buildClassicLevelPackets`
to customise the conversion; the first returned packet becomes the translation result and the rest
become `followUps`.

### Infinite alpha/beta world -> classic finite view

For a legacy (alpha/beta/1.0-1.2 full-column) server feeding a classic client, the proxy:

- buffers/decodes the server's full-column `worldChunk` payloads and drops `preChunk`;
- builds a finite classic level (`startWorldData` + `worldChunk` data chunks + `worldDataEnd` +
  self `addPlayer`) around the player's chunk when the server teleports the player;
- sets the session offset to `-viewOrigin` so block updates, commands and the classic client's own
  `Position and Orientation` packets map between world coordinates and classic level-local
  coordinates;
- translates in-view single/multi block updates to classic `SetBlock` packets, maps classic self
  movement (id -1) to the server's player-move packet with fixed-point/centre-height and angle
  conversion, and recenters/resends the level when the player leaves the central chunk band;
- resends the level (debounced 250 ms) when a new source chunk arrives inside an already-built view.

The finite view defaults to radius 3 chunks (7x7 chunks = 112x112 blocks) and height 64, changeable
with `\view` (or `WorldSession.setClassicViewRadius/setClassicViewHeight`; radius 0-8 chunks,
height 16-128 in steps of 16). Modern 1.7+ source chunks are not decoded into classic levels yet
(they are dropped rather than corrupting the classic client), and classic entity/player id mapping
beyond self placement is minimal.

To plug a custom proxy into the server, subclass `NetMapp` and override
`createProxy(boolean directTranslation)` to return it.

### Local proxy commands

Client chat messages starting with `\` are handled inside `Proxy` and never forwarded to the server
(`proxy.setCommandsEnabled(false)` disables this; override `handleProxyCommand(...)` to add commands):

| Command | Effect |
|---|---|
| `\help` | List commands |
| `\where` | Show server/client position, yaw/pitch, offset, limits and classic level state |
| `\offset [x y z \| reset]` | Show/set/reset the server-to-client offset |
| `\limit [minX minY minZ maxX maxY maxZ \| clear]` | Show/set/clear server-space limits |
| `\view [radius [height] \| reset]` | Finite view radius (chunks) / height for limited (classic) clients; resizes/rebuilds a live classic view |
| `\center` | Teleport to the center of the current limits |
| `\tp <x> <y> <z> [yaw pitch]` | Teleport to server-space coordinates (offset applied for the client) |

Responses use the client's own chat format (plain legacy `chatMessage`, JSON `chatMessage`, or
1.19+ `systemChat`). Changing offset/limits calls `onWorldTransformChanged(...)` so a subclass can
resend chunks or move entities; existing packets are not retroactively shifted.

## Versioned block/item data and automated remapping

`Versions.blocks` and `Versions.items` are lazy `List<Block>` / `List<Item>` views backed by a
compact **per-version diff store** under `src/io/github/SprainedSpark89/netmapp/content/`
(`index.tsv`, `blocks.diff.gz`, `items.diff.gz`). Data covers every registered version from
`c0.0.15a` through `c0.30`, then skips to `a1.0.5` and continues through the latest registered
snapshot (`26.4.1` at time of writing). Versions are keyed by exact version label, not protocol
number, so same-protocol snapshots can carry different content. A base checkpoint is stored every
20 versions and large deltas become checkpoints; content rows are keyed by block/item name, while
the numeric id arrays (`blockId` / `internalId` / `itemId`) are stored separately per version.
That keeps the diffs small even though flattened 1.13+ default block-state ids and item ids
shift whenever an earlier registry entry or block state changes.

Bundled data comes from:

- classic/alpha/beta/1.0-1.12.2: Feather / MCP decompiled source (`Tile`/`Block` initializers or
  explicit registry lines); legacy numeric ids are used and each version keeps its **own** source
  keys/field names (falling back to 1.12.2 keys only for obfuscated `field_*` fields). This keeps
  reused ids distinct, e.g. `13w16a`'s `horse_saddle` at wire id 416 stays separate from the
  `armor_stand` that later reuses id 416. Metadata/damage variants are represented by one block
  type; colliding block-item names are disambiguated instead of dropped.
- 1.13.2+ (and 18w01a+): Mojang server `--reports` output (`blocks.json` gives state ids and default
  states; `registries.json`/`items.json` gives protocol ids).
- `17w47a`-`17w50a` and `19w04b`/`19w05a` (no data-generator report available): Feather source
  registration order, with default-state ids borrowed from the nearest cached report.
- Hardness/resistance/light/etc. are parsed from Feather source for 1.13-1.14.4 and overlaid from
  PrismarineJS/minecraft-data for available releases (MIT). Other 1.15+ snapshots currently use
  conservative behavior-property defaults; names, numeric ids, and default states are exact.

To use your own full lists, point `-Dnetmapp.contentDir=<dir>` (or `NETMAPP_CONTENT_DIR`) at a
directory containing `<version>/blocks.tsv` and `<version>/items.tsv`; these per-version full TSV
files take precedence over the bundled diff store and can be generated/edited with
`tools/content/generate_content.py` (see [tools/content/README.md](tools/content/README.md)).
Blank optional cells get defaults, and colors accept `#RRGGBB`, `#AARRGGBB`, `0xRRGGBB`, or decimal
ARGB. Example minimal rows:

```text
blockId	blockIdString	blockName	internalId	...	texture columns ...
1	minecraft:stone	minecraft:stone	1	...	...
```

```java
Block stone = version.getBlockByName("stone"); // ContentRegistry loads this version on demand
ContentRegistry.load(version);                 // explicit, idempotent
```

`ContentRemapper` (in `version.translation`) compares a source block/item against a target list
in this order:

1. **Exact name** (`blockName`/`itemName`; `blockIdString`/`itemIdString` is an alias fallback).
2. **Same numeric id + properties** (accepted only when property similarity reaches
   `DEFAULT_ID_MIN_PROPERTY_SIMILARITY = 0.75`; otherwise matching falls through).
3. **All entries**, scored as 55% property similarity, 15% id/damage similarity, and 30%
   name-token overlap (this handles renames such as `grass_path` -> `dirt_path`).

When candidates tie on similarity score, texture colors (`textureInfo`: average/most/least-used
color and range spread; see `BlockTexture`/`ItemTexture`) break the tie; remaining ties keep target
list order. Matching returns a `Match<T>` with `target`, `score`, `kind`, `colorDistance`, and
`colorTieBreak`:

```java
ContentRemapper remapper = new ContentRemapper();
Block source = sourceVersion.getBlockByName("grass_path");
ContentRemapper.Match<Block> match = remapper.remapBlock(source, sourceVersion, targetVersion);
Block replacement = match.target;
```

`Proxy` runs this remapper only in full translation mode (`directTranslation=false`) for block
updates/blocks updates, item stacks (including embedded metadata item stacks), and the
1.13.2 -> 1.14+ paletted chunk conversion (palette state ids are rewritten to target state ids).
Mappings are always **direct**: each source-version entry is compared against the target-version
list, with no intermediate/transitive version mapping. The same-id tier requires informative
(non-default) property evidence, so unrelated entries that merely reuse an old numeric id are not
forced together; legacy `BlockRemapper` rules are only a fallback when the direct content map has
no target and are never applied on top of an automatic mapping. Direct mode never runs content
remapping. Bundled data currently has no texture colors, so supply colors in your TSV files for the
final color tie-breaker; block-state lookup maps default states from the lists. For snapshots
without full source/property data, behavior-property similarity is correspondingly weaker than
name/id matching.
