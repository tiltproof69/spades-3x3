package com.marvvinekk.spades.area;

public final class SpadeConfig {
	private static final ConfigFile FILE = new ConfigFile("spades-common.toml");
	public static final ConfigFile.Bool AREA = FILE.define("area", "enabled", true, "Spades dig a 3x3 (5x5 with Seismic Shift). Off = only the block you dig, and one path at a time. Landslide and Quake have their own switches.");
	public static final ConfigFile.Bool LANDSLIDE = FILE.define("landslide", "enabled", true, "Landslide also takes the sand, gravel and other falling blocks stacked above the dig.");
	public static final ConfigFile.Int LANDSLIDE_LIMIT = FILE.defineInRange("landslide", "maxBlocks", 32, 1, 512, "Most falling blocks one swing can take.");
	public static final ConfigFile.Bool QUAKE = FILE.define("quake", "enabled", true, "Quake makes the ground erupt under the mob you right-click.");
	public static final ConfigFile.Dbl QUAKE_DAMAGE = FILE.defineInRange("quake", "damage", 12.0D, 0.0D, 200.0D, "Damage to every mob in the eruption.");
	public static final ConfigFile.Dbl QUAKE_RADIUS = FILE.defineInRange("quake", "radius", 3.0D, 1.0D, 16.0D, "Radius of the eruption in blocks.");
	public static final ConfigFile.Int QUAKE_COOLDOWN = FILE.defineInRange("quake", "cooldown", 80, 0, 1200, "Cooldown in ticks (20 = 1 second).");
	public static final ConfigFile.Int QUAKE_COST = FILE.defineInRange("quake", "durability", 6, 0, 100, "Durability used per quake.");

	private SpadeConfig() {
	}

	public static void load() {
		FILE.load();
	}
}
