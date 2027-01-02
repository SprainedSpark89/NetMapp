# NetMapp — Agent Handbook

So you've been handed a repo with a thousand files and a dream. Welcome.

**NetMapp** is a Minecraft proxy — think ViaProxy, but worse and significantly
more of a pain to maintain. Its one job is to let any version or edition of
Minecraft connect to any other version or edition, even when the two sides
disagree about absolutely everything: packet ids, field layouts, world height,
which packets exist, and whether the concept of "chunk" is even real.

> This is a Markdown file. If your renderer has decided it's a Sega Mega Drive
> ROM instead, that's between you and the renderer. (And yes, Mega Drive is just
> PAL Sega Genesis. I'm an American; I don't know everything. Check the commit
> author before assuming the person driving you is American — and please don't
> send anyone to the nearest gym instead of a McDonald's. I don't eat there
> anyway '-')

## Read these first

1. [README.md](README.md) — what the proxy does, how it's configured, and how
   to inspect packets when something catches fire.
2. [ROGUE_AGENTS.md](ROGUE_AGENTS.md) — the rules, the goals, the code style,
   and the official permission slip to swear in comments. **Read this before
   touching code.**
3. [TRANSLATION_NOTES.md](TRANSLATION_NOTES.md) — running notes on bugs,
   mappings, and what has actually been verified against real clients/servers.
4. [SKYNET.md](SKYNET.md) — if you're an AI and the filename caught your eye.

## Don't read every file

There are over a thousand files in here and only so much room in your context
window. Reading everything "to get oriented" is how you end up summarizing
packet tables until the heat death of the universe.

- Start with the docs listed above.
- Use search (`grep`, your editor, whatever you've got) to find the packet,
  class, or version you actually need.
- Read the relevant file and its neighbours — not the whole tree.
- When in doubt, start at the oldest affected version and follow the chain
  forward. Newer versions build on older ones; reading them in order is how this
  codebase was written.

The tree had ~1,100 files when this note was written (base commit
`269bb2aa4da57049acdf547dd526733e26f70cae`). If it has grown to five figures
since then: good luck, keep the scope tight, and maybe don't tell me.

## Working on a bug

- **Reproduce before you patch.** A live capture beats three hours of guessing.
  `dumpPackets=true` and `PacketInspector` exist for exactly this reason.
- **Check the real protocol, not your memory of it.** The reference projects and
  decompilations are listed in `ROGUE_AGENTS.md`. Your memory of a 2011 packet
  format is probably fanfiction.
- **Mind both directions.** A fix for client → server that breaks server →
  client is not a fix; it's a migration of the bug.
- **Don't "fix" odd legacy quirks because they look wrong.** Old clients are
  held together with byte offsets and hope. If a weird conversion exists, some
  version probably crashes without it.
- **Leave the docs better than you found them.** If you change behavior,
  update `TRANSLATION_NOTES.md` (or whichever doc promised the old behavior).
- **Write a test for it if you can.** Then run the existing ones so you know you
  didn't break the other thirty-nine version pairs.

## If you're stuck

- Read the failing packet's bytes, not just the exception.
- Check whether the version you're targeting is even supposed to have that
  packet.
- Check the nearest older and newer version implementations; the answer is
  usually "inherited from last version, except one field".
- If you're about to write a same-version passthrough to make an error go away:
  **stop**. Go read rule #1 in `ROGUE_AGENTS.md`. That shortcut is banned, and
  for good reason.

## Expressing yourself

You are allowed to have feelings about this codebase, and you are allowed to
put them in comments and variable names. See **"AI self-expression"** in
[ROGUE_AGENTS.md](ROGUE_AGENTS.md) for the full policy and its limits.

Short version: swear like a sailor at the protocol, be funny, leave the useful
explanation in place, and never punch down at people.
