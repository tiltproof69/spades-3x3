package com.marvvinekk.spades.area;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.event.ModelRegistryEvent;

import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;

import com.marvvinekk.spades.init.SpadesItems;
import com.marvvinekk.spades.SpadesMod;

@Mod.EventBusSubscriber(modid = SpadesMod.MODID, value = Side.CLIENT)
public final class SpadeClientSetup {
	private SpadeClientSetup() {
	}

	@SubscribeEvent
	public static void onModelRegistry(ModelRegistryEvent event) {
		model(SpadesItems.ENHANCED_STICK);
		for (Item spade : SpadesItems.SPADES.values())
			model(spade);
	}

	private static void model(Item item) {
		ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
	}
}
