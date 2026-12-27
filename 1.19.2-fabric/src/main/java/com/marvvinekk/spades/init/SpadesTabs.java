package com.marvvinekk.spades.init;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.resources.ResourceLocation;

import net.fabricmc.fabric.api.client.itemgroup.FabricItemGroupBuilder;

import com.marvvinekk.spades.item.SpadeTier;
import com.marvvinekk.spades.area.Family;
import com.marvvinekk.spades.SpadesMod;

public final class SpadesTabs {
	public static CreativeModeTab TAB;

	private SpadesTabs() {
	}

	public static void register() {
		if (Family.isLead())
			TAB = FabricItemGroupBuilder.build(new ResourceLocation(SpadesMod.MODID, Family.together() ? "family" : SpadesMod.MODID), () -> new ItemStack(SpadesItems.SPADES.get(SpadeTier.ENHANCED_IRON).get()));
	}

	public static boolean shows(CreativeModeTab tab) {
		String name = tab.getRecipeFolderName();
		return tab == CreativeModeTab.TAB_TOOLS || tab == CreativeModeTab.TAB_SEARCH || name.equals(Family.lead() + "." + Family.lead()) || name.equals(Family.lead() + ".family");
	}
}
