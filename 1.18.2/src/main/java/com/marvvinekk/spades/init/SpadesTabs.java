package com.marvvinekk.spades.init;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.network.chat.Component;

import com.marvvinekk.spades.item.SpadeTier;
import com.marvvinekk.spades.area.Family;
import com.marvvinekk.spades.SpadesMod;

public final class SpadesTabs {
	public static CreativeModeTab TAB;

	private SpadesTabs() {
	}

	public static void load() {
		if (Family.isLead())
			TAB = new CreativeModeTab(SpadesMod.MODID + "." + SpadesMod.MODID) {
				@Override
				public ItemStack makeIcon() {
					return new ItemStack(SpadesItems.SPADES.get(SpadeTier.ENHANCED_IRON).get());
				}

				@Override
				public Component getDisplayName() {
					return new TranslatableComponent(Family.together() ? "item_group.spades.family" : "item_group.spades.spades");
				}
			};
	}

	public static boolean shows(CreativeModeTab tab) {
		return tab == CreativeModeTab.TAB_TOOLS || tab == CreativeModeTab.TAB_SEARCH || tab.getRecipeFolderName().equals(Family.lead() + "." + Family.lead());
	}
}
