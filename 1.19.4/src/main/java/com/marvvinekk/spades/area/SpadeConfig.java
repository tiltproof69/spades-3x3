package com.marvvinekk.spades.area;

import net.minecraftforge.common.ForgeConfigSpec;

public final class SpadeConfig {
	public static final ForgeConfigSpec SPEC;
	public static final ForgeConfigSpec.BooleanValue AREA;
	public static final ForgeConfigSpec.BooleanValue LANDSLIDE;
	public static final ForgeConfigSpec.IntValue LANDSLIDE_LIMIT;
	public static final ForgeConfigSpec.BooleanValue QUAKE;
	public static final ForgeConfigSpec.DoubleValue QUAKE_DAMAGE;
	public static final ForgeConfigSpec.DoubleValue QUAKE_RADIUS;
	public static final ForgeConfigSpec.IntValue QUAKE_COOLDOWN;
	public static final ForgeConfigSpec.IntValue QUAKE_COST;

	static {
		ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
		builder.push("area");
		AREA = builder.comment("Spades dig a 3x3 (5x5 with Seismic Shift). Off = only the block you dig, and one path at a time. Landslide and Quake have their own switches.").define("enabled", true);
		builder.pop().push("landslide");
		LANDSLIDE = builder.comment("Landslide also takes the sand, gravel and other falling blocks stacked above the dig.").define("enabled", true);
		LANDSLIDE_LIMIT = builder.comment("Most falling blocks one swing can take.").defineInRange("maxBlocks", 32, 1, 512);
		builder.pop().push("quake");
		QUAKE = builder.comment("Quake makes the ground erupt under the mob you right-click.").define("enabled", true);
		QUAKE_DAMAGE = builder.comment("Damage to every mob in the eruption.").defineInRange("damage", 12.0D, 0.0D, 200.0D);
		QUAKE_RADIUS = builder.comment("Radius of the eruption in blocks.").defineInRange("radius", 3.0D, 1.0D, 16.0D);
		QUAKE_COOLDOWN = builder.comment("Cooldown in ticks (20 = 1 second).").defineInRange("cooldown", 80, 0, 1200);
		QUAKE_COST = builder.comment("Durability used per quake.").defineInRange("durability", 6, 0, 100);
		builder.pop();
		SPEC = builder.build();
	}

	private SpadeConfig() {
	}
}
