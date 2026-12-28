#!/usr/bin/env python3
"""Generate versioned Block/Item data for NetMapp and store it as compact diffs.

Sources:
  * classic c0.0.15a-c0.30: Feather-gen2 / Maxx MCP source (Tile/Block initializers)
  * alpha a1.0.5+ / beta / 1.0-1.12.2: decompiled source static fields or explicit
    registry registration lines (Feather / Maxx MCP)
  * 1.13.2+ (and 18w01a+): Mojang server `--reports` output (blocks.json + registries.json
    or items.json). Hardness/light/etc. are overlaid from Feather source where available.
  * 17w47a-17w50a (no data generator yet): Feather source registration order + nearest
    18w01a default-state ids for state ids.

Commands:
  python generate_content.py collect [--force] [--only v1,v2]
  python generate_content.py diff
  python generate_content.py all
"""
import argparse
import gzip
import json
import os
import re
import shutil
import sys
from collections import OrderedDict
from pathlib import Path

HERE = Path(__file__).resolve().parent
REPO = HERE.parents[1] if HERE.name == 'content' and HERE.parent.name == 'tools' else Path(r'D:\NetMapp')
FEATHER = Path(r'D:\feather-gen2\feather')
FG2 = Path(r'D:\feather-gen2\feather-gen2')
MAXX = Path(r'D:\decompiled mc\maxx mcp')
MANIFEST = Path(r'D:\NetMapp resources\Packet Gen\versions-modern.tsv')
TMP = Path(os.environ.get('NETMAPP_CONTENT_TMP', r'C:\Users\redbl\AppData\Local\Temp\opencode\content_build'))
REPORTS = TMP / 'reports'
SNAPSHOTS = TMP / 'snapshots'
VERSIONS = HERE / 'versions.tsv'
CONTENT_OUT = REPO / 'src' / 'io' / 'github' / 'SprainedSpark89' / 'netmapp' / 'content'

BLOCK_COLUMNS = [
    'blockId', 'blockIdString', 'blockName', 'internalId', 'damageValue',
    'lightValue', 'breakable', 'opacity', 'hasTransparency', 'hardness',
    'hasBlockEntity', 'blastResistance', 'canBeBroken', 'dropped', 'effectiveTools',
    'specialProps', 'averageColor', 'colorRange', 'innerquartileColorRange',
    'outerQuartileColorRange', 'upperQuartileColorRange', 'lowerQuartileColorRange',
    'mostUsedColor', 'leastUsedColor', 'animated', 'textureHasTransparency',
    'sourceVersion', 'sourceEdition'
]
ITEM_COLUMNS = [
    'itemId', 'itemIdString', 'itemName', 'internalId', 'amount', 'damage',
    'hasDurability', 'maxDurability', 'canBeBroken', 'specialProps',
    'averageColor', 'colorRange', 'innerquartileColorRange', 'outerQuartileColorRange',
    'upperQuartileColorRange', 'lowerQuartileColorRange', 'mostUsedColor', 'leastUsedColor',
    'animated', 'textureHasTransparency', 'sourceVersion', 'sourceEdition'
]
BLOCK_CONTENT_COLUMNS = [c for c in BLOCK_COLUMNS if c not in ('blockId', 'internalId', 'sourceVersion', 'sourceEdition')]
ITEM_CONTENT_COLUMNS = [c for c in ITEM_COLUMNS if c not in ('itemId', 'internalId', 'sourceVersion', 'sourceEdition')]

# ------------------------------------------------------------------ helpers

def norm_dir(s):
    return re.sub(r'[^a-z0-9]', '', s.lower())

def field_name(name):
    s = re.sub(r'([a-z0-9])([A-Z])', r'\1_\2', name)
    s = re.sub(r'[^A-Za-z0-9]+', '_', s).strip('_').lower()
    return s or 'unknown'

def is_local_field(field):
    if not field:
        return False
    if field.startswith('field_'):
        return False
    if re.fullmatch(r'[A-Za-z]\d*', field):
        return False
    return True

def key_name(key):
    key = str(key).strip().lower()
    if ':' in key:
        key = key.split(':', 1)[1]
    return re.sub(r'[^a-z0-9_/.-]', '_', key)

def qname(key):
    return 'minecraft:' + key_name(key)

def fnum(v, default=0.0):
    try:
        return float(v)
    except Exception:
        return default

def fbool(v):
    return 'true' if v else 'false'

def ffloat(v):
    return repr(round(float(v), 4))

def blank_block(name):
    return {
        'blockName': name, 'blockIdString': name, 'damageValue': '0',
        'lightValue': '0', 'breakable': 'true', 'opacity': '0', 'hasTransparency': 'false',
        'hardness': '0.0', 'hasBlockEntity': 'false', 'blastResistance': '0.0', 'canBeBroken': 'true',
        'dropped': '', 'effectiveTools': '', 'specialProps': '',
        'averageColor': '', 'colorRange': '', 'innerquartileColorRange': '',
        'outerQuartileColorRange': '', 'upperQuartileColorRange': '', 'lowerQuartileColorRange': '',
        'mostUsedColor': '', 'leastUsedColor': '', 'animated': '', 'textureHasTransparency': '',
        '_blockId': 0, '_internalId': 0,
    }

def blank_item(name):
    return {
        'itemName': name, 'itemIdString': name, 'amount': '1', 'damage': '0',
        'hasDurability': 'false', 'maxDurability': '', 'canBeBroken': 'false', 'specialProps': '',
        'averageColor': '', 'colorRange': '', 'innerquartileColorRange': '',
        'outerQuartileColorRange': '', 'upperQuartileColorRange': '', 'lowerQuartileColorRange': '',
        'mostUsedColor': '', 'leastUsedColor': '', 'animated': '', 'textureHasTransparency': '',
        '_itemId': 0, '_internalId': 0,
    }

BE_RE = re.compile(r'Chest|Furnace|Dispenser|Dropper|Sign|Spawner|Jukebox|Enchant|Brewing|Cauldron|CommandBlock|'
                   r'Beacon|Hopper|EndPortal|EndGateway|Structure|Skull|Banner|BedBlock|Shulker|FlowerPot|'
                   r'Lectern|Campfire|Beehive|BeeNest|Barrel|Conduit|Jigsaw|Bell|Comparator|DaylightDetector|'
                   r'ChiseledBookshelf|Crafter|TrialSpawner|Vault', re.I)
TRANS_RE = re.compile(r'glass|leaves|leaf|sapling|flower|plant|mushroom|crop|torch|fire|portal|web|rail|'
                      r'redstonewire|ladder|reed|sign|door|pane|water|lava|ice|snow|vine|carpet|tallgrass|'
                      r'deadbush|sugarcane|tripwire|button|lever|pressure|cake|cactus|cocoa|lily|wart|seeds|'
                      r'stem|kelp|bubble|coral|banner|fence|slab|stairs|piston|skull|head|anvil|chest|bed|'
                      r'flowerpot|bush', re.I)

def parse_props(expr, name, kind='modern'):
    p = {
        'lightValue': 0, 'breakable': True, 'opacity': 0, 'hasTransparency': False,
        'hardness': 0.0, 'hasBlockEntity': False, 'blastResistance': 0.0, 'canBeBroken': True,
    }
    if not expr:
        return p
    s = str(expr)
    m = re.search(r'\.setHardness\(\s*(-?[0-9.]+)[fF]?\s*\)', s)
    if not m:
        m = re.search(r'\.setStrength\(\s*(-?[0-9.]+)[fF]?\s*\)', s)
    if m:
        p['hardness'] = fnum(m.group(1))
    if '.setUnbreakable()' in s:
        p['hardness'] = -1.0
    m = re.search(r'\.setBlastResistance\(\s*(-?[0-9.]+)[fF]?\s*\)', s)
    if m:
        p['blastResistance'] = fnum(m.group(1))
    else:
        m = re.search(r'\.setResistance\(\s*(-?[0-9.]+)[fF]?\s*\)', s)
        if m:
            p['blastResistance'] = fnum(m.group(1)) * 3.0
        elif p['hardness'] > 0:
            p['blastResistance'] = p['hardness'] * 5.0 if kind == 'modern' else p['hardness']
    # Modern 1.14+ Properties: strength(h) / strength(h, r)
    m = re.search(r'\.strength\(\s*(-?[0-9.]+)[fF]?\s*(?:,\s*(-?[0-9.]+)[fF]?\s*)?\)', s)
    if m:
        p['hardness'] = fnum(m.group(1))
        p['blastResistance'] = fnum(m.group(2)) if m.group(2) is not None else p['hardness']
    m = re.search(r'\.setLightValue\(\s*(-?[0-9.]+)[fF]?\s*\)', s) or \
        re.search(r'\.setLightLevel\(\s*(-?[0-9.]+)[fF]?\s*\)', s) or \
        re.search(r'\.lightLevel\(\s*(-?[0-9.]+)\s*\)', s)
    if m:
        val = fnum(m.group(1))
        p['lightValue'] = int(round(val * 15.0)) if val <= 1.0 and 'lightLevel(' not in m.group(0) else int(round(val))
        p['lightValue'] = max(0, min(15, p['lightValue']))
    m = re.search(r'\.setLightOpacity\(\s*(\d+)\s*\)', s) or re.search(r'\.setOpacity\(\s*(\d+)\s*\)', s)
    if m:
        p['opacity'] = max(0, min(15, int(m.group(1))))
    if '.noCollision()' in s or '.noOcclusion()' in s or '.nonOpaque()' in s:
        p['hasTransparency'] = True
    if re.search(r'Glass|Leaves|Leaf|Flower|Plant|Mushroom|Sapling|Crop|Torch|Fire|Portal|Web|Rail|Ladder|'
                 r'Reed|Sign|Door|Pane|Liquid|Water|Lava|Ice|Snow|Vine|Carpet|TallPlant|DeadBush|SugarCane|'
                 r'Tripwire|Button|Lever|Pressure|Cake|Cactus|Cocoa|Lily|Wart|Stem|Kelp|Bubble|Coral|Banner|'
                 r'Fence|Slab|Stair|Skull|Bed|FlowerPot', name + ' ' + s, re.I):
        p['hasTransparency'] = True
    p['hasBlockEntity'] = bool(BE_RE.search(name + ' ' + s))
    p['breakable'] = p['hardness'] >= 0.0
    p['canBeBroken'] = p['breakable']
    return p

def apply_props(row, p):
    row['lightValue'] = str(int(p['lightValue']))
    row['breakable'] = fbool(p['breakable'])
    row['opacity'] = str(int(p['opacity']))
    row['hasTransparency'] = fbool(p['hasTransparency'])
    row['hardness'] = ffloat(p['hardness'])
    row['hasBlockEntity'] = fbool(p['hasBlockEntity'])
    row['blastResistance'] = ffloat(p['blastResistance'])
    row['canBeBroken'] = fbool(p['canBeBroken'])

ITEM_DURABILITY = {
    'wood': 59, 'wooden': 59, 'stone': 131, 'iron': 250, 'diamond': 1561, 'gold': 32,
    'golden': 32, 'netherite': 2037
}
ARMOR_DURABILITY = {
    'leather': {'helmet': 55, 'chestplate': 80, 'leggings': 75, 'boots': 65},
    'chainmail': {'helmet': 165, 'chestplate': 240, 'leggings': 225, 'boots': 195},
    'iron': {'helmet': 165, 'chestplate': 240, 'leggings': 225, 'boots': 195},
    'diamond': {'helmet': 363, 'chestplate': 528, 'leggings': 495, 'boots': 429},
    'golden': {'helmet': 77, 'chestplate': 112, 'leggings': 105, 'boots': 91},
    'gold': {'helmet': 77, 'chestplate': 112, 'leggings': 105, 'boots': 91},
    'netherite': {'helmet': 407, 'chestplate': 592, 'leggings': 555, 'boots': 481},
    'turtle': {'helmet': 275}
}
SPECIAL_DURABILITY = {
    'bow': 384, 'crossbow': 465, 'fishing_rod': 64, 'flint_and_steel': 64, 'shears': 238,
    'shield': 336, 'elytra': 432, 'trident': 250, 'brush': 64, 'mace': 500,
    'carrot_on_a_stick': 25, 'warped_fungus_on_a_stick': 100
}

def item_durability(name):
    name = key_name(name)
    if name in SPECIAL_DURABILITY:
        return SPECIAL_DURABILITY[name]
    for mat, table in ARMOR_DURABILITY.items():
        for piece, dur in table.items():
            if name == f'{mat}_{piece}':
                return dur
    for mat in sorted(ITEM_DURABILITY, key=len, reverse=True):
        for kind in ('sword', 'shovel', 'pickaxe', 'axe', 'hoe'):
            if name == f'{mat}_{kind}':
                return ITEM_DURABILITY[mat]
    return None

def fill_item_durability(row):
    d = item_durability(row['itemName'])
    if d is not None:
        row['hasDurability'] = 'true'
        row['maxDurability'] = str(d)
        row['canBeBroken'] = 'true'

# ------------------------------------------------------------------ legacy parsing

def read_text(path):
    return Path(path).read_text(encoding='utf-8', errors='ignore')

CANON = None

def canonical_legacy():
    global CANON
    if CANON is not None:
        return CANON
    bt = read_text(FEATHER / '1.12.2-decompiledSrc/net/minecraft/block/Block.java')
    it = read_text(FEATHER / '1.12.2-decompiledSrc/net/minecraft/item/Item.java')
    blocks = {0: 'air'}
    for i, k in re.findall(r'(?:Block\.)?register\(\s*(\d+)\s*,\s*"([^"]+)"', bt):
        blocks[int(i)] = key_name(k)
    items = {}
    for i, k in re.findall(r'(?:Item\.)?register\(\s*(\d+)\s*,\s*"([^"]+)"', it):
        items[int(i)] = key_name(k)
    CANON = (blocks, items)
    return CANON

SOURCE_INDEX = None

def source_indexes():
    global SOURCE_INDEX
    if SOURCE_INDEX is not None:
        return SOURCE_INDEX
    def index(root, suffix):
        out = {}
        if root.is_dir():
            for entry in os.listdir(root):
                if suffix and not entry.endswith(suffix):
                    continue
                name = entry[:-len(suffix)] if suffix else entry
                out[norm_dir(name)] = (name, root / entry)
        return out
    SOURCE_INDEX = {
        'feather': index(FEATHER, '-decompiledSrc'),
        'fg2': index(FG2, '-decompiledSrc'),
        'maxx': index(MAXX, ''),
    }
    return SOURCE_INDEX

LEGACY_OVERRIDES = {
    'c0.0.16a': [('fg2', 'c0.0.16a_02')],
    'c0.0.19a': [('maxx', 'c0.0.19a_06')],
    'c0.0.20a': [('maxx', 'c0.27')],
    'c0.30': [('maxx', 'c0.30-c')],
    'a1.0.17': [('maxx', 'a1.0.17_04')],
    'a1.2.2': [('feather', 'a1.2.2-1624&a0.2.4'), ('maxx', 'a1.2.1_01')],
    'a1.2.3': [('feather', 'a1.2.3_04&a0.2.5_02'), ('maxx', 'a1.2.3_04')],
    'a1.2.3_05': [('maxx', 'a1.2.6'), ('feather', 'a1.2.6&a0.2.8')],
    'b1.2': [('feather', 'b1.2_02'), ('feather', 'b1.2_01')],
    'b1.5': [('feather', 'b1.5_01'), ('feather', 'b1.5_02')],
    'b1.6-preview': [('feather', 'b1.6-tb3')],
    'b1.7-preview': [('feather', 'b1.7')],
    '11w49': [('feather', '11w49a')],
}

def resolve_dir(label, aliases=''):
    idx = source_indexes()
    for kind, name in LEGACY_OVERRIDES.get(label, []):
        if kind in ('feather', 'fg2'):
            ent = idx[kind].get(norm_dir(name))
        else:
            ent = idx[kind].get(norm_dir(name))
        if ent:
            return kind, ent[0], ent[1]
    cands = [label] + [a.strip() for a in (aliases or '').split(',') if a.strip()]
    for cand in cands:
        n = norm_dir(cand)
        for kind in ('feather', 'fg2', 'maxx'):
            ent = idx[kind].get(n)
            if ent:
                return kind, ent[0], ent[1]
    return None

def find_src(root, candidates):
    for rel in candidates:
        p = root / rel
        if p.is_file():
            return p
    return None

def parse_field_blocks(text, version):
    canon_blocks, _ = canonical_legacy()
    rows = {}
    pat = re.compile(r'public\s+static\s+(?:final\s+)?[\w.$<>\[\]]+\s+(\w+)\s*=\s*([^;]+);', re.S)
    for field, expr in pat.findall(text):
        if 'new ' not in expr or expr.strip() == 'null':
            continue
        m = re.search(r'new\s+(\w+)\s*\(\s*(\d+)', expr)
        if not m:
            continue
        bid = int(m.group(2))
        # Local source name first: legacy numeric IDs are reused across versions, so a later
        # version's ID->name table must not rename this version's blocks/items.
        key = field_name(field) if is_local_field(field) else canon_blocks.get(bid)
        if not key:
            key = 'block_%d' % bid
        name = qname(key)
        row = blank_block(name)
        row['_blockId'] = bid
        row['_internalId'] = bid
        apply_props(row, parse_props(expr, m.group(1) + ' ' + field, 'legacy'))
        rows[name] = row
    return list(rows.values())

def parse_registry_blocks(text, version):
    rows = {}
    pat = re.compile(r'(?:Block\.)?(?:REGISTRY\.)?register\(\s*(\d+)\s*,\s*"([^"]+)"\s*,\s*(.*?)\);', re.S)
    for sid, key, expr in pat.findall(text):
        bid = int(sid)
        name = qname(key)
        # Skip helper-method false positives if any.
        if bid < 0 or bid > 4095:
            continue
        row = blank_block(name)
        row['_blockId'] = bid
        row['_internalId'] = bid
        apply_props(row, parse_props(expr, key + ' ' + expr, 'modern'))
        rows[name] = row
    return list(rows.values())

def parse_registry_items(text, version):
    rows = {}
    pat = re.compile(r'(?:Item\.)?(?:REGISTRY\.)?register\(\s*(\d+)\s*,\s*"([^"]+)"\s*,\s*(.*?)\);', re.S)
    for sid, key, expr in pat.findall(text):
        iid = int(sid)
        if iid < 0 or iid > 65535:
            continue
        name = qname(key)
        row = blank_item(name)
        row['_itemId'] = iid
        row['_internalId'] = iid
        m = re.search(r'\.setMaxDamage\(\s*(\d+)\s*\)', expr)
        if m:
            row['hasDurability'] = 'true'
            row['maxDurability'] = m.group(1)
            row['canBeBroken'] = 'true'
        else:
            fill_item_durability(row)
        rows[name] = row
    return list(rows.values())

def parse_alpha_beta_items(text, version, block_rows):
    canon_blocks, canon_items = canonical_legacy()
    rows = {}
    pat = re.compile(r'public\s+static\s+(?:final\s+)?[\w.$<>\[\]]+\s+(\w+)\s*=\s*([^;]+);', re.S)
    for field, expr in pat.findall(text):
        if 'new ' not in expr or expr.strip() == 'null':
            continue
        m = re.search(r'new\s+(\w+)\s*\(\s*(\d+)\s*(?:,|\))', expr)
        if not m:
            continue
        # ItemBlock fields are not in Item.java; only real items here.
        local_id = int(m.group(2))
        wire = 256 + local_id
        # Prefer this version's own field name. Using a later replacement's ID->name table
        # would turn e.g. 13w16a's HORSE_SADDLE (wire 416) into armor_stand.
        key = field_name(field) if is_local_field(field) else canon_items.get(wire)
        if not key:
            continue
        name = qname(key)
        row = blank_item(name)
        row['_itemId'] = wire
        row['_internalId'] = wire
        maxd = re.search(r'\.setMaxDamage\(\s*(\d+)\s*\)', expr)
        if maxd:
            row['hasDurability'] = 'true'
            row['maxDurability'] = maxd.group(1)
            row['canBeBroken'] = 'true'
        else:
            fill_item_durability(row)
        rows[name] = row
    # Block items are stored at the unshifted block id. If a block's local name collides with
    # a different explicit item (e.g. b1.8 crops block vs wheat item), keep both by giving the
    # block-item entry a disambiguated name instead of dropping it.
    for b in block_rows:
        bid = b['_blockId']
        if bid <= 0 or bid >= 256:
            continue
        name = b['blockName']
        if name in rows:
            alt = canon_blocks.get(bid)
            if alt and qname(alt) not in rows:
                name = qname(alt)
            else:
                base = str(b['blockName']).split(':', 1)[-1]
                n = 1
                while True:
                    candidate = qname(base + '_block' + (str(n) if n > 1 else ''))
                    if candidate not in rows:
                        name = candidate
                        break
                    n += 1
        row = blank_item(name)
        row['_itemId'] = bid
        row['_internalId'] = bid
        rows[name] = row
    return list(rows.values())

def parse_modern_block_items(item_text, block_rows, version):
    """Add block items for 1.7-1.12 from Item.register(Blocks.X...) lines."""
    rows = {}
    used_names = set()
    # Map Blocks field names -> block key from Blocks.java if available.
    # The caller passes block_rows; derive by order/key not field; Item.java may reference Blocks.X.
    return rows

def parse_legacy_source(kind, root, version):
    canon_blocks, canon_items = canonical_legacy()
    # Classic sources
    tile = find_src(root, ['com/mojang/minecraft/level/tile/Tile.java',
                           'src/minecraft/com/mojang/minecraft/level/tile/Tile.java'])
    if version.startswith('c0.') and tile is not None:
        blocks, items = parse_classic(tile, version)
        return blocks, items
    # 1.7-1.12 explicit registries
    block_java = find_src(root, ['net/minecraft/block/Block.java', 'src/minecraft/net/minecraft/src/Block.java',
                                 'src/minecraft/net/minecraft/block/Block.java', 'net/minecraft/src/Block.java'])
    item_java = find_src(root, ['net/minecraft/item/Item.java', 'src/minecraft/net/minecraft/src/Item.java',
                                'src/minecraft/net/minecraft/item/Item.java', 'net/minecraft/src/Item.java'])
    blocks_java = find_src(root, ['net/minecraft/block/Blocks.java', 'src/minecraft/net/minecraft/block/Blocks.java'])
    items_java = find_src(root, ['net/minecraft/item/Items.java', 'src/minecraft/net/minecraft/item/Items.java'])
    if block_java and item_java:
        btext = read_text(block_java)
        itext = read_text(item_java)
        if re.search(r'register\(\s*\d+\s*,\s*(?:"|[A-Z_]+_KEY)', btext):
            blocks = parse_registry_blocks(btext, version)
            if not any(r['_blockId'] == 0 for r in blocks):
                air = blank_block(qname('air'))
                blocks.insert(0, air)
            items = parse_registry_items(itext, version)
            # Explicit block items: Item.register(Blocks.X ...) / register(Blocks.X ...)
            field_to_key = {}
            if blocks_java:
                bt = read_text(blocks_java)
                for field, key in re.findall(r'(\w+)\s*=\s*(?:\([^)]*\))?\s*(?:Blocks\.)?getOrThrow\("([^"]+)"\)', bt):
                    field_to_key[field] = key
            block_by_key = {r['blockName']: r for r in blocks}
            existing_ids = {r['_itemId'] for r in items}
            existing_names = {r['itemName'] for r in items}
            seen = set()
            for field in re.findall(r'register\(\s*Blocks\.(\w+)', itext):
                if field in seen:
                    continue
                seen.add(field)
                key = field_to_key.get(field)
                if not key:
                    continue
                name = qname(key)
                b = block_by_key.get(name)
                if b is None or name in existing_names:
                    continue
                iid = b['_blockId']
                row = blank_item(name)
                row['_itemId'] = iid
                row['_internalId'] = iid
                items.append(row)
                existing_ids.add(iid)
                existing_names.add(name)
            # 1.6/1.7-era Item.java registers block items in a loop over Block.REGISTRY.
            if re.search(r'Block\.REGISTRY|REGISTRY\.register\(\s*Block\.getId\(block\)', itext) and not re.search(r'register\(\s*Blocks\.', itext):
                for b in blocks:
                    bid = b['_blockId']
                    if bid < 0 or bid >= 256:
                        continue
                    name = b['blockName']
                    if bid in existing_ids or name in existing_names:
                        continue
                    row = blank_item(name)
                    row['_itemId'] = bid
                    row['_internalId'] = bid
                    items.append(row)
                    existing_ids.add(bid)
                    existing_names.add(name)
            blocks.sort(key=lambda r: (r['_blockId'], r['blockName']))
            items.sort(key=lambda r: (r['_itemId'], r['itemName']))
            return blocks, items
        # 1.0-1.6 style static fields in Block.java / Item.java
        blocks = parse_field_blocks(btext, version)
        items = parse_alpha_beta_items(itext, version, blocks)
        blocks.sort(key=lambda r: (r['_blockId'], r['blockName']))
        items.sort(key=lambda r: (r['_itemId'], r['itemName']))
        return blocks, items
    raise RuntimeError('could not locate legacy block/item source under %s' % root)

def parse_classic(tile_path, version):
    """Parse classic Tile.java static initializer sequentially (fields/new/aliases)."""
    text = read_text(tile_path)
    canon_blocks, _ = canonical_legacy()
    declared = set(re.findall(r'public\s+static\s+(?:final\s+)?Tile\s+(\w+)\s*;', text))
    if not declared:
        declared = set(re.findall(r'public\s+static\s+(?:final\s+)?\w+\s+(\w+)\s*;', text))
    m = re.search(r'(static\s*\{.*)', text, re.S)
    body = m.group(1) if m else text
    var_to_id = {}
    field_to_id = OrderedDict()
    seen_ids = set()
    for line in body.splitlines():
        line = line.strip()
        if not line or line.startswith('//'):
            continue
        # Any constructor call defines an id (including anonymous/helper instances).
        nm = re.search(r'new\s+(\w+)\s*\(\s*(\d+)\s*(?:,|\))', line)
        if nm:
            sid = int(nm.group(2))
            seen_ids.add(sid)
            lhs = line.split('=', 1)[0].strip() if '=' in line else ''
            # strip modifiers/type to get the assigned variable/field name
            vm = re.search(r'(\w+)\s*$', lhs)
            if vm:
                var = vm.group(1)
                var_to_id[var] = sid
                if var in declared:
                    field_to_id[var] = sid
            continue
        am = re.match(r'(?:[\w.$<>\[\]]+\s+)?(\w+)\s*=\s*(?:\([^)]*\)\s*)?(\w+)\s*;', line)
        if am:
            lhs, rhs = am.group(1), am.group(2)
            if rhs in var_to_id:
                var_to_id[lhs] = var_to_id[rhs]
                if lhs in declared:
                    field_to_id[lhs] = var_to_id[lhs]
    # Also catch field declarations initialized inline / direct static field assignments.
    for field, sid in re.findall(r'(\w+)\s*=\s*\(?[^;]*?new\s+\w*(?:Tile|Block)\s*\(\s*(\d+)\s*(?:,|\))', body):
        if field in declared:
            field_to_id[field] = int(sid)
            seen_ids.add(int(sid))
    id_to_field = {}
    for field, sid in field_to_id.items():
        id_to_field.setdefault(sid, field)
    rows = []
    for sid in sorted(seen_ids):
        if sid <= 0:
            continue
        field = id_to_field.get(sid)
        # Classic shares only IDs 1..20 with later legacy registries; from 21 onward the ID
        # space is classic-specific (cloth colors, flowers, slabs, ...) and must use local names.
        key = canon_blocks.get(sid) if sid <= 20 else None
        if not key:
            key = field_name(field) if field else 'block_%d' % sid
        name = qname(key)
        row = blank_block(name)
        row['_blockId'] = sid
        row['_internalId'] = sid
        low = name.lower()
        if any(x in low for x in ('torch', 'glow', 'lamp', 'fire')):
            row['lightValue'] = '14' if 'fire' not in low else '15'
        if any(x in low for x in ('glass', 'leaf', 'leaves', 'sapling', 'water', 'lava', 'ice', 'flower', 'mushroom', 'cloth', 'sponge')):
            row['hasTransparency'] = 'true'
        rows.append(row)
    return rows, []

def parse_classic_block(block_java, version):
    text = read_text(block_java)
    body = text
    m = re.search(r'static\s*\{(.*)\}\s*$', text, re.S)
    if m:
        body = m.group(1)
    var_to_id = {}
    field_to_id = {}
    for line in body.splitlines():
        line = line.strip()
        m = re.match(r'(?:[\w.$<>\[\]]+\s+)?(\w+)\s*=\s*new\s+(\w+)\s*\(\s*(\d+)', line)
        if m:
            var_to_id[m.group(1)] = int(m.group(3))
            continue
        m = re.match(r'([A-Za-z_]\w*)\s*=\s*(?:\([^)]*\)\s*)?(\w+)\s*;', line)
        if m and m.group(2) in var_to_id:
            field_to_id[m.group(1)] = var_to_id[m.group(2)]
    # IDs directly from static block/field expressions
    ids = {int(x) for x in re.findall(r'new\s+\w+Block\s*\(\s*(\d+)', body)}
    ids |= set(field_to_id.values())
    ids |= set(var_to_id.values())
    canon_blocks, _ = canonical_legacy()
    rows = []
    for sid in sorted(ids):
        if sid == 0:
            continue
        key = canon_blocks.get(sid) or ('block_%d' % sid)
        name = qname(key)
        row = blank_block(name)
        row['_blockId'] = sid
        row['_internalId'] = sid
        rows.append(row)
    return rows, []

# ------------------------------------------------------------------ reports / flattened

def load_report(version):
    p = REPORTS / (version + '.json.gz')
    if not p.is_file():
        return None
    with gzip.open(p, 'rt', encoding='utf-8') as f:
        return json.load(f)

def nearest_report_states(label):
    # Walk the registered version order to find the closest cached report and borrow its default state ids.
    allv = read_versions()
    idx = next((i for i, v in enumerate(allv) if v['version'] == label), None)
    if idx is None:
        return {}
    order = list(range(idx - 1, -1, -1)) + list(range(idx + 1, len(allv)))
    for i in order:
        rep = load_report(allv[i]['version'])
        if not rep:
            continue
        out = {}
        for bname, info in rep['blocks'].items():
            for st in info.get('states') or []:
                if st.get('default'):
                    out[key_name(bname)] = int(st['id'])
                    break
        return out
    return {}

def parse_source_props_flat(root, version):
    """Return ({key: props}, [keys in registry order] or None, all block registry keys incl air)."""
    # 1.13: Block.java init(), 1.14+: Blocks.java register statements.
    block_java = find_src(root, ['net/minecraft/block/Block.java', 'src/minecraft/net/minecraft/block/Block.java'])
    blocks_java = find_src(root, ['net/minecraft/block/Blocks.java', 'src/minecraft/net/minecraft/block/Blocks.java'])
    props = {}
    order = None
    names = []
    # local variable expressions in Block.java init
    local_exprs = {}
    if block_java:
        t = read_text(block_java)
        for var, expr in re.findall(r'[\w.$<>\[\]]+\s+(\w+)\s*=\s*new\s+\w+\(([^;]+)\);', t):
            local_exprs[var] = expr
        regs = re.findall(r'(?:Block\.)?register\(\s*"([^"]+)"\s*,\s*([^;]+)\);', t)
        if regs:
            order = ['air'] + [key_name(k) for k, _ in regs]
            for k, expr in regs:
                key = key_name(k)
                e = expr
                mv = re.search(r'\(\s*\w+\s*\)\s*(\w+)|^\s*(\w+)\s*$', expr.strip())
                if mv and not re.search(r'new\s', expr):
                    v = mv.group(1) or mv.group(2)
                    e = local_exprs.get(v, expr)
                props[key] = parse_props(e, key + ' ' + e, 'modern')
    if blocks_java and not props:
        t = read_text(blocks_java)
        regs = re.findall(r'(?:Blocks\.)?register\(\s*"([^"]+)"\s*,\s*(.*?)\);', t, re.S)
        if regs:
            order = ['air'] + [key_name(k) for k, _ in regs]
            for k, expr in regs:
                key = key_name(k)
                e = expr
                if 'Properties.copy(' in e:
                    m = re.search(r'Properties\.copy\((\w+)\)', e)
                    if m:
                        target = key_name(m.group(1))
                        # May resolve in second pass; defaults are fine if not.
                        props.setdefault(key, None)
                        continue
                props[key] = parse_props(e, key + ' ' + e, 'modern')
            # Resolve Properties.copy via order/field names (rough).
            for key, val in list(props.items()):
                if val is None:
                    props[key] = parse_props('', key, 'modern')
    return props, order

def parse_flat_source(version, root, fallback_state_ids=None):
    props, order = parse_source_props_flat(root, version)
    if not order:
        raise RuntimeError('no flattened block registrations in %s' % root)
    # unique order names
    seen = set()
    order = [x for x in order if not (x in seen or seen.add(x))]
    blocks = []
    for idx, key in enumerate(order):
        name = qname(key)
        row = blank_block(name)
        row['_blockId'] = idx
        sid = None
        if fallback_state_ids:
            sid = fallback_state_ids.get(key)
        row['_internalId'] = sid if sid is not None else idx
        apply_props(row, props.get(key) or parse_props('', key, 'modern'))
        blocks.append(row)
    # Item registration order from Item.java init()
    item_java = find_src(root, ['net/minecraft/item/Item.java', 'src/minecraft/net/minecraft/item/Item.java'])
    blocks_java = find_src(root, ['net/minecraft/block/Blocks.java', 'src/minecraft/net/minecraft/block/Blocks.java'])
    field_to_key = {'AIR': 'air'}
    if blocks_java:
        bt = read_text(blocks_java)
        for field, key in re.findall(r'(\w+)\s*=\s*(?:\([^)]*\))?\s*(?:Blocks\.)?(?:getOrThrow|register)\(\s*"([^"]+)"', bt):
            field_to_key[field] = key_name(key)
    item_order = []
    if item_java:
        it = read_text(item_java)
        for line in it.splitlines():
            if 'private static void register' in line or 'protected static void register' in line or 'public static void register' in line:
                break
            m = re.search(r'(?:Item\.)?register\(\s*Blocks\.(\w+)', line)
            if m:
                key = field_to_key.get(m.group(1))
                if key:
                    item_order.append(key)
                continue
            m = re.search(r'(?:Item\.)?register\(\s*"([^"]+)"', line)
            if m:
                item_order.append(key_name(m.group(1)))
    # 1.14+ moved item registrations into Items.java static field initializers.
    if not item_order:
        items_java = find_src(root, ['net/minecraft/item/Items.java', 'src/minecraft/net/minecraft/item/Items.java'])
        if items_java:
            it = read_text(items_java)
            for line in it.splitlines():
                if 'private static Item register(' in line or 'protected static Item register(' in line or 'public static Item register(' in line:
                    break
                m = re.search(r'Items\.register\(\s*Blocks\.(\w+)', line)
                if m:
                    field = m.group(1)
                    key = field_to_key.get(field) or field_name(field)
                    item_order.append(key)
                    continue
                m = re.search(r'Items\.register\(\s*"([^"]+)"', line)
                if m:
                    item_order.append(key_name(m.group(1)))
                    continue
                m = re.match(r'\s*public\s+static\s+final\s+Item\s+(\w+)\s*=\s*Items\.register\(', line)
                if m:
                    item_order.append(field_name(m.group(1)))
    # unique preserving order
    seen = set()
    item_order = [x for x in item_order if not (x in seen or seen.add(x))]
    items = []
    for idx, key in enumerate(item_order):
        name = qname(key)
        row = blank_item(name)
        row['_itemId'] = idx
        row['_internalId'] = idx
        fill_item_durability(row)
        items.append(row)
    return blocks, items

def md_props(version):
    p = TMP / 'md' / version / 'blocks.json'
    if not p.is_file():
        return {}
    out = {}
    try:
        entries = json.load(open(p, encoding='utf-8'))
    except Exception:
        return {}
    for e in entries:
        name = key_name(e.get('name', ''))
        if not name:
            continue
        hardness = fnum(e.get('hardness', 0.0))
        diggable = bool(e.get('diggable', True))
        breakable = diggable and hardness >= 0.0
        out[name] = {
            'lightValue': max(0, min(15, int(e.get('emitLight', 0) or 0))),
            'breakable': breakable,
            'opacity': max(0, min(15, int(e.get('filterLight', 0) or 0))),
            'hasTransparency': bool(e.get('transparent', False)),
            'hardness': hardness,
            'hasBlockEntity': bool(BE_RE.search(name)),
            'blastResistance': fnum(e.get('resistance', 0.0)),
            'canBeBroken': breakable,
        }
    return out

def parse_report(version, report):
    blocks_report = report['blocks']
    regs = report.get('registries') or {}
    block_reg = regs.get('minecraft:block', {}).get('entries', {}) if regs else {}
    item_reg = regs.get('minecraft:item', {}).get('entries', {}) if regs else None
    items_legacy = report.get('items') or {}
    # Source overlay (if Feather/Maxx source exists)
    source_dir = None
    mrow = MODERN_MANIFEST.get(version)
    if mrow and mrow['sourceRoot'] in ('feather', 'feather-gen2') and mrow['sourceVersion']:
        base = FEATHER if mrow['sourceRoot'] == 'feather' else FG2
        cand = base / (mrow['sourceVersion'] + '-decompiledSrc')
        if cand.is_dir():
            source_dir = cand
    props = {}
    source_order = None
    if source_dir is not None:
        try:
            props, source_order = parse_source_props_flat(source_dir, version)
        except Exception:
            props, source_order = {}, None
    data_props = md_props(version)
    blocks = []
    # Determine numeric block ids.
    keys = list(blocks_report.keys())
    if block_reg:
        key_to_id = {k: int(v.get('protocol_id', i)) for i, (k, v) in enumerate(block_reg.items())}
    elif source_order:
        order_map = {qname(k): i for i, k in enumerate(source_order)}
        key_to_id = {k: order_map.get(k, i) for i, k in enumerate(keys)}
        # keys missing from source order (should be none) get the next available ids
    else:
        key_to_id = {k: i for i, k in enumerate(keys)}
    for name in keys:
        info = blocks_report[name]
        states = info.get('states') or []
        default_id = None
        for st in states:
            if st.get('default'):
                default_id = int(st.get('id', 0))
                break
        if default_id is None and states:
            default_id = int(states[0].get('id', 0))
        key = key_name(name)
        row = blank_block(qname(key))
        row['_blockId'] = key_to_id.get(name, 0)
        row['_internalId'] = default_id if default_id is not None else row['_blockId']
        p = data_props.get(key)
        if p is None:
            p = props.get(key)
        if p is None:
            p = parse_props('', key, 'modern')
            # air / light from state names if possible
            if key in ('air', 'cave_air', 'void_air'):
                p['hasTransparency'] = True; p['breakable'] = False; p['canBeBroken'] = False
        apply_props(row, p)
        blocks.append(row)
    blocks.sort(key=lambda r: (r['_blockId'], r['blockName']))
    # Items
    items = []
    if item_reg:
        key_to_iid = {}
        for name, info in item_reg.items():
            key_to_iid[name] = int(info.get('protocol_id', 0))
    elif items_legacy:
        key_to_iid = {name: int(info.get('protocol_id', 0)) for name, info in items_legacy.items()}
    else:
        key_to_iid = {}
    for name, iid in key_to_iid.items():
        key = key_name(name)
        row = blank_item(qname(key))
        row['_itemId'] = iid
        row['_internalId'] = iid
        fill_item_durability(row)
        items.append(row)
    items.sort(key=lambda r: (r['_itemId'], r['itemName']))
    return blocks, items

MODERN_MANIFEST = {}

def load_manifest():
    if not MANIFEST.is_file():
        return
    for line in open(MANIFEST, encoding='utf-8'):
        if line.startswith('#') or not line.strip():
            continue
        f = line.rstrip('\n').split('\t')
        while len(f) < 6:
            f.append('')
        MODERN_MANIFEST[f[0]] = {'class': f[1], 'protocol': f[2], 'sourceRoot': f[3],
                                 'aliases': f[4], 'sourceVersion': f[5] or f[0]}

def read_versions():
    out = []
    for line in open(VERSIONS, encoding='utf-8'):
        if line.startswith('#') or not line.strip():
            continue
        f = line.rstrip('\n').split('\t')
        while len(f) < 4:
            f.append('')
        out.append({'version': f[0], 'networkType': f[1], 'protocol': int(f[2]), 'aliases': f[3]})
    return out

def source_dir_for(v):
    row = MODERN_MANIFEST.get(v['version'])
    for cand in [v['version']] + ([row['sourceVersion']] if row and row.get('sourceVersion') else []):
        full = TMP / 'sources_full' / cand
        if full.is_dir() and (find_src(full, ['net/minecraft/block/Block.java', 'net/minecraft/block/Blocks.java']) is not None):
            return 'full', cand, full
    if row and row['sourceRoot'] in ('feather', 'feather-gen2') and row['sourceVersion']:
        base = FEATHER if row['sourceRoot'] == 'feather' else FG2
        p = base / (row['sourceVersion'] + '-decompiledSrc')
        if p.is_dir():
            return ('feather' if row['sourceRoot'] == 'feather' else 'fg2'), row['sourceVersion'], p
    r = resolve_dir(v['version'], v['aliases'])
    return r

def collect_version(v, force=False):
    label = v['version']
    out_path = SNAPSHOTS / (label + '.json')
    if out_path.is_file() and not force:
        return 'cached'
    blocks = items = None
    src = None
    report = load_report(label)
    if report is not None:
        blocks, items = parse_report(label, report)
        src = 'report'
    elif v['protocol'] >= 346:
        # 17w47a-17w50a: no data generator; parse Feather flat source and borrow 18w01a default state ids.
        src_info = source_dir_for(v)
        if not src_info:
            raise RuntimeError('no source for flattened version %s' % label)
        kind, name, root = src_info
        fallback_states = nearest_report_states(label)
        blocks, items = parse_flat_source(label, root, fallback_states)
        src = 'flat-source:' + name
    else:
        src_info = source_dir_for(v)
        if not src_info:
            raise RuntimeError('no source for legacy version %s' % label)
        kind, name, root = src_info
        # Very early named Feather classic sources use net/minecraft/block/Block.java.
        if label.startswith('c0.') and find_src(root, ['com/mojang/minecraft/level/tile/Tile.java',
                                                       'src/minecraft/com/mojang/minecraft/level/tile/Tile.java']) is None:
            bj = find_src(root, ['net/minecraft/block/Block.java'])
            if bj is not None:
                blocks, items = parse_classic_block(bj, label)
            else:
                blocks, items = parse_legacy_source(kind, root, label)
        else:
            blocks, items = parse_legacy_source(kind, root, label)
        src = kind + ':' + name
    if not blocks:
        raise RuntimeError('no blocks parsed for %s' % label)
    # sanitize rows for JSON
    for r in blocks:
        for k, val in list(r.items()):
            if val is None:
                r[k] = ''
            elif not k.startswith('_'):
                r[k] = str(val).replace('\t', ' ').replace('\n', ' ').replace('\r', ' ')
    for r in items:
        for k, val in list(r.items()):
            if val is None:
                r[k] = ''
            elif not k.startswith('_'):
                r[k] = str(val).replace('\t', ' ').replace('\n', ' ').replace('\r', ' ')
    snap = {'version': label, 'source': src, 'blocks': blocks, 'items': items}
    SNAPSHOTS.mkdir(parents=True, exist_ok=True)
    tmp = out_path.with_suffix('.json.tmp')
    with open(tmp, 'w', encoding='utf-8') as f:
        json.dump(snap, f, separators=(',', ':'))
    os.replace(tmp, out_path)
    return '%s blocks=%d items=%d src=%s' % (label, len(blocks), len(items), src)

# ------------------------------------------------------------------ diff generation

def row_content_block(r):
    return '\t'.join(str(r.get(c, '')) for c in BLOCK_CONTENT_COLUMNS)

def row_content_item(r):
    return '\t'.join(str(r.get(c, '')) for c in ITEM_CONTENT_COLUMNS)

def ids_line(items):
    return ','.join(str(x) for x in items)

def make_snapshot_state(snap, is_block):
    if is_block:
        content = OrderedDict((r['blockName'], row_content_block(r)) for r in snap['blocks'])
        order = [r['blockName'] for r in snap['blocks']]
        ids = [int(r['_blockId']) for r in snap['blocks']]
        iids = [int(r['_internalId']) for r in snap['blocks']]
    else:
        content = OrderedDict((r['itemName'], row_content_item(r)) for r in snap['items'])
        order = [r['itemName'] for r in snap['items']]
        ids = [int(r['_itemId']) for r in snap['items']]
        iids = [int(r['_internalId']) for r in snap['items']]
    return {'content': content, 'order': order, 'ids': ids, 'iids': iids}

def emit_section(version, parent, cur, prev, is_block):
    lines = []
    if prev is None:
        lines.append('A\t' + '\t'.join(version for _ in [])) if False else None
        # base checkpoint: full content
        lines = []
        for name in cur['order']:
            lines.append('A\t' + cur['content'][name])
        lines.append('O\t' + ','.join(cur['order']))
        lines.append('B\t' + ids_line(cur['ids']))
        lines.append('I\t' + ids_line(cur['iids']))
        return lines
    for name in prev['content']:
        if name not in cur['content']:
            lines.append('D\t' + name)
    for name, row in cur['content'].items():
        if name not in prev['content']:
            lines.append('A\t' + row)
        elif prev['content'][name] != row:
            lines.append('U\t' + row)
    if cur['order'] != prev['order']:
        lines.append('O\t' + ','.join(cur['order']))
    if cur['ids'] != prev['ids']:
        lines.append('B\t' + ids_line(cur['ids']))
    if cur['iids'] != prev['iids']:
        lines.append('I\t' + ids_line(cur['iids']))
    return lines

def build_diff(out_dir=None):
    versions = read_versions()
    total = len(versions)
    snaps = []
    missing = []
    for v in versions:
        p = SNAPSHOTS / (v['version'] + '.json')
        if not p.is_file():
            missing.append(v['version'])
            continue
        snap = json.load(open(p, encoding='utf-8'))
        snaps.append((v, snap))
    if missing:
        print('WARNING missing snapshots:', len(missing), missing[:20])
    # Checkpoints every 20 versions and at format-era changes.
    CHECKPOINT_EVERY = 20
    since_checkpoint = CHECKPOINT_EVERY
    prev_era = None
    prev_b = prev_i = None
    index_lines = ['# version\tparent']
    block_sections = []
    item_sections = []
    for n, (v, snap) in enumerate(snaps):
        label = v['version']
        era = 'classic' if v['networkType'] == 'classic' else ('flat' if v['protocol'] >= 346 else 'legacy')
        bstate = make_snapshot_state(snap, True)
        istate = make_snapshot_state(snap, False)
        force_base = (prev_b is None or era != prev_era or since_checkpoint >= CHECKPOINT_EVERY)
        # Also checkpoint if delta is large.
        if not force_base:
            bd = emit_section(label, '', bstate, prev_b, True)
            idelta = emit_section(label, '', istate, prev_i, False)
            maxrows = max(len(bstate['content']), len(istate['content']), 1)
            est = (len(bd) + len(idelta)) / maxrows
            if est > 0.65:
                force_base = True
        parent = '-' if force_base else prev_label
        if force_base:
            bs = emit_section(label, '-', bstate, None, True)
            it = emit_section(label, '-', istate, None, False)
            since_checkpoint = 0
        else:
            bs = emit_section(label, parent, bstate, prev_b, True)
            it = emit_section(label, parent, istate, prev_i, False)
            since_checkpoint += 1
        index_lines.append('%s\t%s' % (label, parent))
        block_sections.append('%s\n%s\n' % ('=== ' + label, '\n'.join(bs)))
        item_sections.append('%s\n%s\n' % ('=== ' + label, '\n'.join(it)))
        prev_b, prev_i, prev_label, prev_era = bstate, istate, label, era
    # Write output atomically (remove old per-version dirs).
    out_dir = Path(out_dir) if out_dir else CONTENT_OUT
    out_dir.mkdir(parents=True, exist_ok=True)
    for entry in list(out_dir.iterdir()):
        if entry.is_dir():
            shutil.rmtree(entry)
        elif entry.name in ('index.tsv', 'blocks.diff.gz', 'items.diff.gz'):
            entry.unlink()
    (out_dir / 'index.tsv').write_text('\n'.join(index_lines) + '\n', encoding='utf-8', newline='\n')
    with gzip.open(out_dir / 'blocks.diff.gz', 'wt', encoding='utf-8', compresslevel=9, newline='\n') as f:
        f.write('\n'.join(block_sections))
    with gzip.open(out_dir / 'items.diff.gz', 'wt', encoding='utf-8', compresslevel=9, newline='\n') as f:
        f.write('\n'.join(item_sections))
    print('wrote %d versions, %d checkpoints' % (len(snaps), sum(1 for l in index_lines[1:] if l.endswith('\t-'))))
    sizes = [(p.name, p.stat().st_size) for p in out_dir.iterdir() if p.is_file()]
    print('files:', sizes)

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('command', choices=['collect', 'diff', 'all'])
    ap.add_argument('--force', action='store_true')
    ap.add_argument('--only', default='')
    ap.add_argument('--out', default='')
    args = ap.parse_args()
    load_manifest()
    if args.command in ('collect', 'all'):
        versions = read_versions()
        only = set(x for x in args.only.split(',') if x)
        errs = []
        for i, v in enumerate(versions):
            if only and v['version'] not in only:
                continue
            try:
                res = collect_version(v, args.force)
                if res != 'cached':
                    print('[%d/%d] %s' % (i + 1, len(versions), res), flush=True)
            except Exception as e:
                errs.append((v['version'], str(e)))
                print('[%d/%d] ERROR %s: %s' % (i + 1, len(versions), v['version'], e), flush=True)
        if errs:
            print('COLLECT ERRORS:', len(errs))
            for x in errs[:50]:
                print(' ', x)
    if args.command in ('diff', 'all'):
        build_diff(args.out or None)

if __name__ == '__main__':
    main()
