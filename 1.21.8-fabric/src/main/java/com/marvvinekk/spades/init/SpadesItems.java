package com.marvvinekk.spades.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import java.util.function.Function;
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
	public static final Supplier<Item> ENHANCED_STICK = item("enhanced_stick", EnhancedStickItem::new);

	static {
		for (SpadeTier tier : SpadeTier.values())
			SPADES.put(tier, item(tier.id(), properties -> new SpadeItem(tier, properties)));
	}

	private SpadesItems() {
	}

	public static void register() {
	}

	private static Supplier<Item> item(String name, Function<Item.Properties, Item> factory) {
		Item item = Items.registerItem(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SpadesMod.MODID, name)), factory);
		return () -> item;
	}
}
