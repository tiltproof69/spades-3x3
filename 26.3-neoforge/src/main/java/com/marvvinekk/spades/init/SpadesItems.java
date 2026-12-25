package com.marvvinekk.spades.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import java.util.Map;
import java.util.EnumMap;

import com.marvvinekk.spades.item.EnhancedStickItem;
import com.marvvinekk.spades.item.SpadeTier;
import com.marvvinekk.spades.item.SpadeItem;
import com.marvvinekk.spades.SpadesMod;

public final class SpadesItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(SpadesMod.MODID);
	public static final Map<SpadeTier, DeferredItem<Item>> SPADES = new EnumMap<>(SpadeTier.class);
	public static final DeferredItem<Item> ENHANCED_STICK = REGISTRY.registerItem("enhanced_stick", EnhancedStickItem::new);

	static {
		for (SpadeTier tier : SpadeTier.values())
			SPADES.put(tier, REGISTRY.registerItem(tier.id(), properties -> new SpadeItem(tier, properties)));
	}

	private SpadesItems() {
	}
}
