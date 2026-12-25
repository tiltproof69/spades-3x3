package com.marvvinekk.spades.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.event.RegistryEvent;

import net.minecraft.item.Item;

import java.util.Map;
import java.util.EnumMap;

import com.marvvinekk.spades.item.EnhancedStickItem;
import com.marvvinekk.spades.item.SpadeTier;
import com.marvvinekk.spades.item.SpadeItem;
import com.marvvinekk.spades.SpadesMod;

@Mod.EventBusSubscriber(modid = SpadesMod.MODID)
public final class SpadesItems {
	public static final Map<SpadeTier, Item> SPADES = new EnumMap<>(SpadeTier.class);
	public static Item ENHANCED_STICK;

	private SpadesItems() {
	}

	@SubscribeEvent
	public static void registerItems(RegistryEvent.Register<Item> event) {
		SpadesTabs.load();
		ENHANCED_STICK = new EnhancedStickItem();
		event.getRegistry().register(ENHANCED_STICK);
		for (SpadeTier tier : SpadeTier.values()) {
			Item spade = new SpadeItem(tier);
			SPADES.put(tier, spade);
			event.getRegistry().register(spade);
		}
	}
}
