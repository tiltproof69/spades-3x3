package com.marvvinekk.spades.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import java.util.function.Supplier;

import net.minecraft.world.level.block.Block;

import com.marvvinekk.spades.area.SpadeLightBlock;
import com.marvvinekk.spades.SpadesMod;

public final class SpadesBlocks {
	public static final Supplier<Block> SPADE_LIGHT = register(BuiltInRegistries.BLOCK, "spade_light", SpadeLightBlock::new);

	private SpadesBlocks() {
	}

	public static void register() {
	}

	private static <V, T extends V> Supplier<T> register(Registry<V> registry, String name, Supplier<T> factory) {
		T value = Registry.register(registry, ResourceLocation.fromNamespaceAndPath(SpadesMod.MODID, name), factory.get());
		return () -> value;
	}
}
