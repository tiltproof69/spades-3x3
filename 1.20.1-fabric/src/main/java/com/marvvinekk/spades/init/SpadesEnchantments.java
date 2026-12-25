package com.marvvinekk.spades.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import java.util.function.Supplier;

import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import com.marvvinekk.spades.enchantment.FamilyEnchantment;
import com.marvvinekk.spades.SpadesMod;

public final class SpadesEnchantments {
	private static final TagKey<Item> AREA_TOOLS = tag("area_tools");

	static {
		shared("seismic_shift", true, 1, 5, 2);
		shared("tunneler", false, 2, 5, 2);
		shared("magnetism", false, 1, 5, 2);
		shared("molten_core", false, 1, 2, 4);
		shared("radiance", false, 1, 5, 2);
		own("landslide", false, 1, 2, 4);
		own("quake", true, 1, 1, 8);
	}

	private SpadesEnchantments() {
	}

	public static void register() {
	}

	private static <V, T extends V> Supplier<T> register(Registry<V> registry, String name, Supplier<T> factory) {
		T value = Registry.register(registry, new ResourceLocation(SpadesMod.MODID, name), factory.get());
		return () -> value;
	}

	private static void shared(String name, boolean treasure, int maxLevel, int weight, int anvilCost) {
		register(BuiltInRegistries.ENCHANTMENT, name, () -> new FamilyEnchantment(name, true, treasure, maxLevel, weight, anvilCost, AREA_TOOLS));
	}

	private static void own(String name, boolean treasure, int maxLevel, int weight, int anvilCost) {
		register(BuiltInRegistries.ENCHANTMENT, name, () -> new FamilyEnchantment(name, false, treasure, maxLevel, weight, anvilCost, tag("enchantable/" + name)));
	}

	private static TagKey<Item> tag(String path) {
		return TagKey.create(Registries.ITEM, new ResourceLocation("marvvinekk", path));
	}
}
