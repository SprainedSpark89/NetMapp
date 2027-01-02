Welcome Rogue Agent to the MD file specifically for you!
So, ground rules, ***__DO NOT TRY TO IMPLEMENT ANY PASSTHROUGHS FOR SAME VERSION CLIENT/SERVERS!!! THAT WILL ONLY HIDE BUGS!!!!!!!!!!!!!!!__***.
that's about all of the rules, lets get into how the project should be maintained.
Keep the code organized/simple (can be substituted for documentation/comments if organization and simplicity is seen to be impractical), make sure that the class files aren't extremely long, use this old commit as a reference to how the code should and shouldn't be structured: https://github.com/SprainedSpark89/NetMapp/tree/ebb780e6813a613261d0dcca8847970f3471db96 try to make methods in the order they're executed in, but also without ruining organization
Basic instructions if you're just looking for stuff to improve:
The project's goals are to mainly to be:
1. A proxy that can make any version/edition of Minecraft with networking/multiplayer capabilities to be able to connect, play, and even be fun to use with the "incorrect" server/client versions, aka not matching.
2. The project aims to be readable unlike a certain proxy that's similar.
3. The project tries to be easy to maintain, where almost anyone can come in and be able to know how to fix a simple issue.
4. The project is not meant to encourage any hacking but shouldn't really prevent it directly, so things that can prevent hacking should be a natural side-effect of the proxy, as it should protect both client and server from exploits that can be fatal to one, the other, or both, even if they're completely vanilla exploits (like crashing, ddos exploits, or just oversights by the original developers of Minecraft).

So, order of operations of the project is:
Mainline Java first, releases and snapshots.
Forked Java 2nd, combat snapshots, april fools, etc.
3rd Bedrock Edition, including all variants if possible.
4th, LCE and other versions that may have not been listed/forgotten
5th, possible extras that are currently not planned, but might be funny. these would likely require some plugin system as like no one would use them and the main thing about the project is that it targets minecraft, specifically versions that officially had any piece of networking for playing on server.

All development of the versions will go from Oldest version to Newest version since all versions build off of each other, so it'll make it easier.

So, guide:
look at the code, if it doesn't fit the goals, fix it, like thousands of lines in a class isn't good, that should likely be split into multiple classes, and the methods should be sorted by function in all of the classes, like helpers go into a helper class, etc.
this project is not clean room at all, it's like the complete opposite. Recommended resources is minecraft's code, use MCPHackers/RetroMCP-Java, BlizzardfurMeow/RetroMCP-Java-Unofficial, OrnitheMC/feather, and FabricMC/mcsrc for java edition, most if not all of these projects use mappings which can be useful for solving client/server crashing bugs, you just need to know where to look.
For other editions/versions, use decompilations, unofficial server software, and even leaked source (DO NOT DIRECTLY COPY FROM THE LEAKED SOURCE, ONLY USE IT FOR REFERENCE).
For examples of decompilations: https://github.com/nbcraft-org/mcped https://github.com/MCPE-RE/0.1.3j-core https://github.com/mschiller890/mcpe64 https://github.com/oldminecraftcommunity/MCPE-0.8.1 https://github.com/hanijanaty2006/minecraft-decompiled-0.8-alpha https://github.com/r4k5O/mcpi-recompiled https://github.com/granimated/MinecraftLCE https://github.com/LCERD/Minecraft-Xbox-360-Decompilation
Not going to give examples of where to get leaked source code, should be easy to find if it's needed, after all it's probably **archive**d somewhere.
Examples of unofficial software include PocketMineMP, Nukkit, and others that are on github.
other references that might be useful: https://legacyminecraftpe.github.io/ https://github.com/MCPI-Revival
