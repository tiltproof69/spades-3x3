package com.marvvinekk.spades.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;

import com.marvvinekk.spades.area.SpadeLightBlock;
import com.marvvinekk.spades.SpadesMod;

public final class SpadesBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, SpadesMod.MODID);
	public static final RegistryObject<Block> SPADE_LIGHT = REGISTRY.register("spade_light", SpadeLightBlock::new);

	private SpadesBlocks() {
	}
}
