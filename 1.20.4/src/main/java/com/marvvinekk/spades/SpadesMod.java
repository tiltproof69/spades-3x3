package com.marvvinekk.spades;

import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.bus.api.IEventBus;

import com.marvvinekk.spades.init.SpadesTabs;
import com.marvvinekk.spades.init.SpadesEnchantments;
import com.marvvinekk.spades.init.SpadesItems;
import com.marvvinekk.spades.init.SpadesBlocks;
import com.marvvinekk.spades.area.SpadeConfig;

@Mod(SpadesMod.MODID)
public class SpadesMod {
	public static final String MODID = "spades";

	public SpadesMod(IEventBus modEventBus) {
		SpadesItems.REGISTRY.register(modEventBus);
		SpadesBlocks.REGISTRY.register(modEventBus);
		SpadesTabs.REGISTRY.register(modEventBus);
		SpadesEnchantments.REGISTRY.register(modEventBus);
		ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SpadeConfig.SPEC, "spades-common.toml");
	}
}
