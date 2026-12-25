package com.marvvinekk.spades.area;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Config;

import com.marvvinekk.spades.SpadesMod;

@Config(modid = SpadesMod.MODID, name = "spades-common")
public final class SpadeConfig {
	@Config.Comment("The 3x3 area")
	public static final Area area = new Area();
	@Config.Comment("Landslide")
	public static final Landslide landslide = new Landslide();
	@Config.Comment("Quake")
	public static final Quake quake = new Quake();

	private SpadeConfig() {
	}

	public static final class Area {
		@Config.Comment("Spades dig a 3x3 (5x5 with Seismic Shift). Off = only the block you dig, and one path at a time. Landslide and Quake have their own switches.")
		public boolean enabled = true;
		@Config.Comment("Blocks the area never takes, by id (e.g. minecraft:clay). The block you hit still breaks.")
		public String[] blacklist = {};
	}

	public static final class Landslide {
		@Config.Comment("Landslide also takes the sand, gravel and other falling blocks stacked above the dig.")
		public boolean enabled = true;
		@Config.Comment("Most falling blocks one swing can take.")
		@Config.RangeInt(min = 1, max = 512)
		public int maxBlocks = 32;
	}

	public static final class Quake {
		@Config.Comment("Quake makes the ground erupt under the mob you right-click.")
		public boolean enabled = true;
		@Config.Comment("Damage to every mob in the eruption.")
		@Config.RangeDouble(min = 0.0D, max = 200.0D)
		public double damage = 12.0D;
		@Config.Comment("Radius of the eruption in blocks.")
		@Config.RangeDouble(min = 1.0D, max = 16.0D)
		public double radius = 3.0D;
		@Config.Comment("Cooldown in ticks (20 = 1 second).")
		@Config.RangeInt(min = 0, max = 1200)
		public int cooldown = 80;
		@Config.Comment("Durability used per quake.")
		@Config.RangeInt(min = 0, max = 100)
		public int durability = 6;
	}

	@Mod.EventBusSubscriber(modid = SpadesMod.MODID)
	public static final class Sync {
		private Sync() {
		}

		@SubscribeEvent
		public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
			if (SpadesMod.MODID.equals(event.getModID()))
				ConfigManager.sync(SpadesMod.MODID, Config.Type.INSTANCE);
		}
	}
}
