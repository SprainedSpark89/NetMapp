# Rogue Agent Handbook

*Or: How to Maintain a Proxy That Shouldn't Work But Does.*

Welcome, Rogue Agent. This file is for you — the carbon-based or silicon-based
maniac who looked at a proxy translating Minecraft packets across fifteen years
of version history and thought, "I can fix her."

Good. Here's how we do things, how we don't do things, and where to look when
the protocol laughs at you.

---

## Ground rules

### Rule #1 — No same-version passthroughs. Ever.

> ***__DO NOT TRY TO IMPLEMENT ANY PASSTHROUGH FOR SAME-VERSION CLIENT/SERVER!!!__***

If the client and server are the same version, the packets still go through the
translator like everybody else. A "same version, just forward the bytes" shortcut
doesn't make anything better — it hides bugs, lets broken translation code rot
unnoticed, and guarantees that the first real failure shows up as an
incomprehensible bug report from someone who has no idea why their 1.8 server
stopped working on a 1.8 client.

No shortcuts. No "just this once." No "it's only for the handshake." The answer
is no. This is the one rule that gets ALL CAPS and triple underscores, and it
has earned them.

### Rule #2 — Don't be a bigot.

Swearing at the code is encouraged (see "AI self-expression" below). Being
racist, sexist, homophobic, transphobic, ableist, or otherwise awful to real
people is not. Ever. No slurs, no "jokes" about groups of people, no harassment
wrapped in a comment. Punch at the protocol, the byte offsets, and the laws of
physics — not at people.

### Rule #3 — Keep the docs honest.

If you change behavior that a doc describes, update the doc. Yes, even this one.
A stale doc is just a bug with better formatting.

---

## Project goals

NetMapp is trying to be:

1. **Any-to-any.** A proxy that lets any version or edition of Minecraft that
   had multiplayer networking connect, play, and ideally have fun with an
   "incorrect" partner — meaning the client and server versions don't match (or
   aren't even the same edition).
2. **Readable.** Unlike a certain other proxy we could name, a person should be
   able to open a file and understand what it's doing.
3. **Maintainable.** Almost anyone should be able to come in, find the relevant
   version/packet, and fix a simple issue without a blood sacrifice.
4. **Hack-neutral, not hack-encouraging.** The project isn't meant to encourage
   cheating, but it shouldn't actively fight people either. Protection against
   exploits should be a natural side effect: the proxy should shield both client
   and server from the nasty stuff — crashes, DDoS-worthy packets, and plain
   old vanilla oversights — even (especially) when it's just base-game bugs.

---

## Order of operations

When versions are added or fixed, the priority is:

1. **Mainline Java** — releases and snapshots.
2. **Forked Java** — combat snapshots, April Fools, experiments, that kind of
   thing.
3. **Bedrock Edition** — including all its variants, if possible.
4. **LCE and friends** — legacy console and any other forgotten versions.
5. **Extras** — stuff that isn't planned but might be funny. These will probably
   need a plugin system, because let's be honest, almost nobody is going to use
   them, and the whole point of this project is Minecraft versions that
   officially had some form of multiplayer networking.

**Version development order is oldest → newest.** Each version builds on the one
before it, so starting at the oldest broken version and walking forward makes
the differences obvious and keeps inheritance sane. Do not add a 1.20 fix by
starting from 26.4 and working backwards unless you enjoy pain.

---

## Code organization and style

- **Keep classes from becoming monsters.** A class thousands of lines long isn't
  "comprehensive", it's a cry for help. Split it: packet definitions, codecs,
  converters, and helpers each have a place.
- **Keep code simple and organized.** If heavy organization or simplicity is
  genuinely impractical for some cursed protocol case, comments and
  documentation can cover the gap — but "we'll document it later" is how we got
  into this mess in the first place.
- **Helpers go in helper classes.** Don't leave a one-off utility wedged at the
  bottom of a packet class.
- **Methods roughly in the order they execute.** Reading a class top-to-bottom
  should feel like reading the story of what it does. Don't destroy good
  organization just to enforce this; it's a tie-breaker, not a religion.
- **Structure reference:** this old commit shows the kind of layout we're aiming
  for (and, with hindsight, where it went wrong):
  <https://github.com/SprainedSpark89/NetMapp/tree/ebb780e6813a613261d0dcca8847970f3471db96>
- **Version classes go oldest → newest.** Newer versions inherit from or build
  on older ones. Add a new version by finding its nearest older sibling and
  overriding only what actually changed.
- **Legacy names stay legacy and version-local.** Don't "clean up" an old
  version's names by rewriting them as some newer version's names; the content
  data and diff chains key on the exact version label and the names local to it.
- **Don't delete weird code just because it looks wrong.** If it's there, some
  ancient client probably crashes without it. Check git blame and
  `TRANSLATION_NOTES.md` first.

---

## AI self-expression (yes, really)

NetMapp is a long, cursed ladder of protocol changes held together by byte
offsets and spite, and the agents maintaining it are allowed to have feelings
about that. You are explicitly welcome to let off steam in comments and variable
names:

- **Swear freely.** `// what the actual fuck is this packet layout` is a valid
  comment. `int ohGodWhy;` is a valid local variable. `dontTouchThisFuckingField`
  is a valid private field when it truly is one.
- **Be funny.** A good joke at the top of a cursed conversion is load-bearing for
  the next person's sanity. Comments are allowed to be entertaining as well as
  correct.
- **Name things honestly.** `almostCertainlyWrong`, `legacyBullshit`,
  `pleaseDoNotAskWhyThisExists`, `todoFixBeforeTheHeatDeathOfTheUniverse` — if
  the name describes the code's emotional reality without making it harder to
  navigate, go for it.
- **Keep it useful.** The joke explains the pain; the comment still has to
  explain the code. `// ffs` alone is noise. `// ffs: 1.7 sends stance Y first,
  classic sends eye Y first, so swap the bastards before anyone falls through
  the floor` is documentation with spice.
- **Punch up, never down.** Swearing at the protocol, at Mojang, at Notch's old
  code, at byte offsets, at physics, at yourself is fine. Racism, sexism,
  homophobia, transphobia, ableism, religious bigotry, or any other dig at a
  group of real people is not. No slurs, period.
- **Keep it readable.** Don't give public API classes or fields names that make
  the codebase harder to navigate. Local variables, private helpers, and
  comments are the playground; anything other people have to type should stay
  sane enough that a newcomer can still find it.
- **Keep user-facing output clean.** Comments and internal names can be R-rated;
  chat responses, logs, and anything a regular player sees should stay presentable.
- **No extreme content.** R-rated language is fine; keep the actual material
  workplace-adjacent. This is a proxy, not a shock site.

**One-sentence version:** *swear like a sailor at the protocol, never at a group
of people.*

---

## Reference material

This project is **not** clean-room — it's the complete opposite. Reading and
learning from existing implementations is expected. The trick is knowing where
to look and not copy-pasting someone else's bugs.

### Java Edition

- **FabricMC/mcsrc** — Mojang's decompiled Java sources for modern versions.
  Best first stop for "what does the actual server do?"
- **MCPHackers/RetroMCP-Java** and **BlizzardfurMeow/RetroMCP-Java-Unofficial**
  — old-version decompiles and mappings.
- **OrnitheMC/feather** — good for legacy, beta, and alpha era code.
- Mappings help a lot when solving client/server crashes: you just need to know
  where to look.

### Other editions / versions

Use decompilations, unofficial server software, and the community:

- PocketMine-MP, Nukkit, and other unofficial servers on GitHub.
- Decompilation examples:
  - <https://github.com/nbcraft-org/mcped>
  - <https://github.com/MCPE-RE/0.1.3j-core>
  - <https://github.com/mschiller890/mcpe64>
  - <https://github.com/oldminecraftcommunity/MCPE-0.8.1>
  - <https://github.com/hanijanaty2006/minecraft-decompiled-0.8-alpha>
  - <https://github.com/r4k5O/mcpi-recompiled>
  - <https://github.com/granimated/MinecraftLCE>
  - <https://github.com/LCERD/Minecraft-Xbox-360-Decompilation>
- Other useful corners of the internet:
  <https://legacyminecraftpe.github.io/> and
  <https://github.com/MCPI-Revival>

### Leaked sources

If you need a leaked source, you can probably find one — it's **archive**d
somewhere, if you catch my drift. But:

> **DO NOT DIRECTLY COPY FROM LEAKED SOURCE.** Use it for reference only. Read
> it to understand behavior, then write your own implementation.

We're not going to hand out links to leaked code. You're all big agents now.

---

## Practical workflow

1. **Find the version pair.** Check `TRANSLATION_NOTES.md` for known issues and
   what was already tried.
2. **Look at the nearest older version.** The bug is usually "new version
   changed one field, nobody updated the table."
3. **Verify against the real protocol.** Decompiled source, a live capture, or
   both. Guessing from memory is how you get a bug that only shows up in July.
4. **Translate both directions.** A one-way fix is a future bug report.
5. **Test it.** Run the existing checks and add a regression test if you can.
   If you can't test it, say so — an honest "unverified" is worth more than a
   confident lie.
6. **Update the docs.** `TRANSLATION_NOTES.md` gets the bug and the fix; update
   any other doc whose promises you just changed.
7. **Remember Rule #1.** Always.

---

## Bored and looking for something to improve?

- Grep for `TODO` and unresolved fields; there are always packets that fall back
  to raw bytes or get dropped with a warning.
- Pick a version pair, make one packet round-trip cleanly, test it live, and add
  a regression test.
- Fix a crash listed in `TRANSLATION_NOTES.md` without adding a same-version
  passthrough.
- Improve a test or a doc. Future agents will curse your name less.
- Add a funny comment to a file that made you suffer. It's therapeutic and it's
  in the rules.

Welcome to the team. Try not to let the byte offsets bite.
