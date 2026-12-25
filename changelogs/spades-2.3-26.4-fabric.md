# Spades 3x3! 2.3 - Minecraft 26.4 and 26.4.1 (Fabric)

First version for Minecraft 26.4 and 26.4.1 on Fabric.

Rebuilt from the ground up, and now called **Spades 3x3!** Your old spades and Seismic Shift stay.

**New**
- **21 versions** in one go: Minecraft 1.12.2 to 26.4.1, on Forge, NeoForge and Fabric.
- **Copper Spade** and **Enhanced Copper Spade**.
- **Area preview**: an outline shows every block your next swing takes. It's on from the start, right-click in the air turns it off and on.
- **3x3 paths**: right-click grass and you get nine path blocks at once. Sneak for just one.
- **Landslide**: the sand and gravel stacked above your dig come down with it, up to 32 blocks.
- **Quake**: right-click a mob and the ground erupts under it. With Radiance on the same spade it burns too.
- **Tunneler, Magnetism, Molten Core and Radiance**: dig deeper, drops fly to you, drops come out smelted, light around you.
- **Five advancements**.
- **A settings file** to switch the 3x3, Landslide and Quake on or off and to change their numbers. It's read when the game starts.
- **Works together with Hammers, Double Axes and Spaxers 3x3!** (2.3 or newer): shared books, one creative tab, one preview switch.

**Changed**
- A swing is as slow as the hardest block in it. No more digging clay at the speed of sand.
- Stone, golden, iron, diamond and netherite spades dig a bit slower than before, the Enhanced Stone Spade a bit faster.
- All spades hit a bit harder and swing faster.
- The 3x3 leaves farmland, chests, beehives, suspicious sand, waystones and the like alone. The block you hit yourself still breaks.
- Servers can protect any block with the `spades:blacklist` block tag.

**Fixed**
- The 3x3 ignored claims, spawn protection and other mods that protect blocks. Now every single block gets asked for, paths too.
- Turn fast and dig, and the 3x3 could go the wrong way. It now follows the side you clicked.
- Seismic Shift and Curse of Vanishing couldn't be on the same spade.
- The Enhanced Stone Spade had no recipe with deepslate.
