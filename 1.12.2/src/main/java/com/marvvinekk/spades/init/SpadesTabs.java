package com.marvvinekk.spades.init;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;

import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

import com.marvvinekk.spades.item.SpadeTier;
import com.marvvinekk.spades.area.Family;
import com.marvvinekk.spades.SpadesMod;

public final class SpadesTabs {
	public static CreativeTabs TAB;

	private SpadesTabs() {
	}

	public static void load() {
		if (TAB == null && Family.isLead())
			TAB = new CreativeTabs(Family.tabLabel(SpadesMod.MODID)) {
				@Override
				@SideOnly(Side.CLIENT)
				public ItemStack getTabIconItem() {
					return new ItemStack(SpadesItems.SPADES.get(SpadeTier.ENHANCED_IRON));
				}

				@Override
				@SideOnly(Side.CLIENT)
				public String getTranslatedTabLabel() {
					return Family.together() ? "item_group.spades.family" : super.getTranslatedTabLabel();
				}
			};
	}

	public static boolean shows(CreativeTabs tab) {
		return tab == CreativeTabs.TOOLS || tab == CreativeTabs.SEARCH || tab.getTabLabel().equals(Family.tabLabel(Family.lead()));
	}
}
