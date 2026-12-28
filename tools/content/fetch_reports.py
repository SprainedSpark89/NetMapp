import concurrent.futures, gzip, json, os, shutil, subprocess, sys, time, urllib.request, zipfile

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.environ.get('NETMAPP_CONTENT_TMP', r'C:\Users\redbl\AppData\Local\Temp\opencode\content_build')
OUT = os.path.join(ROOT, 'reports')
VDIR = os.path.join(ROOT, 'version_json')
RUNS = os.path.join(ROOT, 'report_runs')
JARS = os.path.join(ROOT, 'server_jars')
LOG = os.path.join(ROOT, 'report_errors.log')
VERLIST = os.path.join(HERE, 'versions.tsv')
MANIFEST = r'D:\decompiled mc\mcsrc-cli\cache\version_manifest_v2.json'
if not os.path.isfile(MANIFEST):
    os.makedirs(ROOT, exist_ok=True)
    MANIFEST = os.path.join(ROOT, 'version_manifest_v2.json')
    if not os.path.isfile(MANIFEST):
        urllib.request.urlretrieve('https://piston-meta.mojang.com/mc/game/version_manifest_v2.json', MANIFEST)
LOCAL_JARS = r'C:\Users\redbl\AppData\Local\Temp\opencode\randomtest\jars'
JAVA = {
    '8': r'C:\Program Files\Zulu\zulu-8\bin\java.exe',
    '17': r'C:\Users\redbl\.gradle\jdks\eclipse_adoptium-17-amd64-windows.2\bin\java.exe',
    '21': r'C:\Users\redbl\.gradle\jdks\eclipse_adoptium-21-amd64-windows.2\bin\java.exe',
    '25': r'C:\Users\redbl\.gradle\jdks\eclipse_adoptium-25-amd64-windows.2\bin\java.exe',
}
WORKERS = 12
os.makedirs(OUT, exist_ok=True)
os.makedirs(VDIR, exist_ok=True)
os.makedirs(RUNS, exist_ok=True)
os.makedirs(JARS, exist_ok=True)

manifest = {v['id']: v for v in json.load(open(MANIFEST, encoding='utf-8'))['versions']}
versions = []
for line in open(VERLIST, encoding='utf-8'):
    f = line.rstrip('\n').split('\t')
    v, nt, p = f[0], f[1], int(f[2])
    # flattened block-state registry starts 17w47a (proto 346); built-in data generator exists from 18w01a (352).
    if p >= 352:
        versions.append((v, p))

def report_path(v):
    return os.path.join(OUT, v + '.json.gz')

def java_key(p):
    if p <= 754: return '8'
    if p <= 763: return '17'
    if p <= 769: return '21'
    return '25'

def error(v, msg):
    with open(LOG, 'a', encoding='utf-8') as f:
        f.write('%s\t%s\n' % (v, msg.replace('\n', ' ')[:1000]))

def fetch_version_json(v):
    cache = os.path.join(VDIR, v + '.json')
    if os.path.isfile(cache):
        return json.load(open(cache, encoding='utf-8'))
    import re as _re
    alias = _re.sub(r'^(1\.14(?:\.1|\.2)?)-pre(\d+)$', lambda m: m.group(1) + ' Pre-Release ' + m.group(2), v)
    entry = manifest.get(v) or manifest.get(alias)
    if not entry:
        raise RuntimeError('not in Mojang manifest')
    url = entry['url']
    last = None
    for attempt in range(4):
        try:
            req = urllib.request.Request(url, headers={'User-Agent': 'NetMapp-content-gen/1.0'})
            data = urllib.request.urlopen(req, timeout=30).read()
            open(cache, 'wb').write(data)
            return json.loads(data.decode('utf-8'))
        except Exception as e:
            last = e
            time.sleep(1 + attempt)
    raise RuntimeError('version json: %s' % last)

def download(url, dest):
    last = None
    for attempt in range(4):
        try:
            req = urllib.request.Request(url, headers={'User-Agent': 'NetMapp-content-gen/1.0'})
            with urllib.request.urlopen(req, timeout=90) as r, open(dest, 'wb') as f:
                shutil.copyfileobj(r, f, 1 << 20)
            return
        except Exception as e:
            last = e
            try: os.remove(dest)
            except OSError: pass
            time.sleep(1 + attempt)
    raise RuntimeError('download: %s' % last)

def work(item):
    v, p = item
    if os.path.isfile(report_path(v)):
        return (v, 'cached', 0)
    if v in ('19w04b', '19w05a'):
        return (v, 'skip-no-datagen', 0)
    t0 = time.time()
    wd = os.path.join(RUNS, v.replace('/', '_'))
    try:
        vj = fetch_version_json(v)
        srv = vj.get('downloads', {}).get('server')
        if not srv:
            return (v, 'no-server', time.time() - t0)
        local = os.path.join(LOCAL_JARS, v + '.jar')
        cached_jar = os.path.join(JARS, v + '.jar')
        shutil.rmtree(wd, ignore_errors=True)
        os.makedirs(wd, exist_ok=True)
        if os.path.isfile(local):
            jar = local
            downloaded = False
        elif os.path.isfile(cached_jar) and os.path.getsize(cached_jar) > 1000000:
            jar = cached_jar
            downloaded = False
        else:
            jar = cached_jar
            download(srv['url'], jar)
            downloaded = True
        try:
            with zipfile.ZipFile(jar) as z:
                bundler = 'META-INF/versions.list' in z.namelist()
        except Exception:
            bundler = False
        jk = java_key(p)
        cmd = [JAVA[jk], '-Djava.awt.headless=true']
        if bundler:
            cmd += ['-DbundlerMainClass=net.minecraft.data.Main', '-jar', jar, '--reports']
        else:
            cmd += ['-cp', jar, 'net.minecraft.data.Main', '--reports']
        logf = open(os.path.join(wd, 'log.txt'), 'wb')
        try:
            rc = subprocess.call(cmd, cwd=wd, stdout=logf, stderr=subprocess.STDOUT, timeout=120)
        finally:
            logf.close()
        repdir = os.path.join(wd, 'generated', 'reports')
        blocks = os.path.join(repdir, 'blocks.json')
        regs = os.path.join(repdir, 'registries.json')
        items = os.path.join(repdir, 'items.json')
        if rc != 0 or not os.path.isfile(blocks) or not (os.path.isfile(regs) or os.path.isfile(items)):
            tail = open(os.path.join(wd, 'log.txt'), 'rb').read().decode('utf-8', 'ignore')[-500:]
            error(v, 'rc=%s bundler=%s jdk=%s files=%s %s' % (rc, bundler, jk, os.listdir(repdir) if os.path.isdir(repdir) else [], tail))
            return (v, 'FAIL rc=%s' % rc, time.time() - t0)
        data = {
            'version': v,
            'blocks': json.load(open(blocks, encoding='utf-8')),
            'registries': json.load(open(regs, encoding='utf-8')) if os.path.isfile(regs) else None,
            'items': json.load(open(items, encoding='utf-8')) if os.path.isfile(items) else None,
        }
        tmp = report_path(v) + '.tmp'
        with gzip.open(tmp, 'wt', encoding='utf-8', compresslevel=6) as g:
            json.dump(data, g, separators=(',', ':'))
        os.replace(tmp, report_path(v))
        if downloaded:
            try: os.remove(cached_jar)
            except OSError: pass
        return (v, 'ok', time.time() - t0)
    except Exception as e:
        error(v, repr(e))
        return (v, 'ERR %s' % e, time.time() - t0)
    finally:
        shutil.rmtree(wd, ignore_errors=True)

print('versions to fetch:', len(versions), 'workers:', WORKERS, flush=True)
done = 0
fails = 0
with concurrent.futures.ThreadPoolExecutor(max_workers=WORKERS) as ex:
    futs = {ex.submit(work, it): it for it in versions}
    for fut in concurrent.futures.as_completed(futs):
        v, status, sec = fut.result()
        done += 1
        if status not in ('ok', 'cached'):
            fails += 1
        if done % 10 == 0 or status not in ('ok', 'cached'):
            print('%d/%d %-16s %-20s %.1fs fails=%d' % (done, len(versions), v, status, sec, fails), flush=True)
print('DONE total=%d fails=%d' % (len(versions), fails), flush=True)
