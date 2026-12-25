package com.marvvinekk.spades.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Map;
import java.util.EnumMap;

import com.marvvinekk.spades.item.EnhancedStickItem;
import com.marvvinekk.spades.item.SpadeTier;
import com.marvvinekk.spades.item.SpadeItem;
import com.marvvinekk.spades.SpadesMod;

public final class SpadesItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, SpadesMod.MODID);
	public static final Map<SpadeTier, RegistryObject<Item>> SPADES = new EnumMap<>(SpadeTier.class);
	public static final RegistryObject<Item> ENHANCED_STICK = REGISTRY.register("enhanced_stick", EnhancedStickItem::new);

	static {
		for (SpadeTier tier : SpadeTier.values())
			SPADES.put(tier, REGISTRY.register(tier.id(), () -> new SpadeItem(tier)));
	}

	private SpadesItems() {
	}
}
