package com.marvvinekk.spades;

import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.eventbus.api.IEventBus;

import com.marvvinekk.spades.area.SpadeArea;
import com.marvvinekk.spades.init.SpadesTabs;
import com.marvvinekk.spades.init.SpadesEnchantments;
import com.marvvinekk.spades.init.SpadesItems;
import com.marvvinekk.spades.init.SpadesBlocks;
import com.marvvinekk.spades.area.SpadeConfig;

@Mod(SpadesMod.MODID)
public class SpadesMod {
	public static final String MODID = "spades";

	public SpadesMod() {
		IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
		SpadeArea.init();
		SpadesTabs.load();
		SpadesItems.REGISTRY.register(modEventBus);
		SpadesBlocks.REGISTRY.register(modEventBus);
		SpadesEnchantments.REGISTRY.register(modEventBus);
		ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SpadeConfig.SPEC, "spades-common.toml");
	}
}
