package com.marvvinekk.spades.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.Registries;

import com.marvvinekk.spades.area.SpadeLightBlock;
import com.marvvinekk.spades.SpadesMod;

public final class SpadesBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(Registries.BLOCK, SpadesMod.MODID);
	public static final DeferredHolder<Block, Block> SPADE_LIGHT = REGISTRY.register("spade_light", SpadeLightBlock::new);

	private SpadesBlocks() {
	}
}
