package com.marvvinekk.spades;

import net.fabricmc.api.ModInitializer;

import com.marvvinekk.spades.init.SpadesTabs;
import com.marvvinekk.spades.init.SpadesItems;
import com.marvvinekk.spades.init.SpadesEnchantments;
import com.marvvinekk.spades.init.SpadesBlocks;
import com.marvvinekk.spades.area.Family;
import com.marvvinekk.spades.area.SpadeEvents;
import com.marvvinekk.spades.area.SpadeConfig;

public class SpadesMod implements ModInitializer {
	public static final String MODID = "spades";

	@Override
	public void onInitialize() {
		SpadeConfig.load();
		SpadesItems.register();
		SpadesBlocks.register();
		SpadesTabs.register();
		SpadesEnchantments.register();
		Family.addPacks();
		SpadeEvents.init();
	}
}
