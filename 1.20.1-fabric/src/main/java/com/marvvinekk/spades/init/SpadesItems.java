package com.marvvinekk.spades.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import java.util.function.Supplier;

import net.minecraft.world.item.Item;

import java.util.Map;
import java.util.EnumMap;

import com.marvvinekk.spades.item.EnhancedStickItem;
import com.marvvinekk.spades.item.SpadeTier;
import com.marvvinekk.spades.item.SpadeItem;
import com.marvvinekk.spades.SpadesMod;

public final class SpadesItems {
	public static final Map<SpadeTier, Supplier<Item>> SPADES = new EnumMap<>(SpadeTier.class);
	public static final Supplier<Item> ENHANCED_STICK = register(BuiltInRegistries.ITEM, "enhanced_stick", EnhancedStickItem::new);

	static {
		for (SpadeTier tier : SpadeTier.values())
			SPADES.put(tier, register(BuiltInRegistries.ITEM, tier.id(), () -> new SpadeItem(tier)));
	}

	private SpadesItems() {
	}

	public static void register() {
	}

	private static <V, T extends V> Supplier<T> register(Registry<V> registry, String name, Supplier<T> factory) {
		T value = Registry.register(registry, new ResourceLocation(SpadesMod.MODID, name), factory.get());
		return () -> value;
	}
}
