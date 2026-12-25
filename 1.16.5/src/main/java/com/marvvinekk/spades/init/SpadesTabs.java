package com.marvvinekk.spades.init;

import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.util.text.ITextComponent;

import com.marvvinekk.spades.item.SpadeTier;
import com.marvvinekk.spades.area.Family;
import com.marvvinekk.spades.SpadesMod;

public final class SpadesTabs {
	public static ItemGroup TAB;

	private SpadesTabs() {
	}

	public static void load() {
		if (Family.isLead())
			TAB = new ItemGroup(SpadesMod.MODID + "." + SpadesMod.MODID) {
				@Override
				public ItemStack createIcon() {
					return new ItemStack(SpadesItems.SPADES.get(SpadeTier.ENHANCED_IRON).get());
				}

				@Override
				public ITextComponent getGroupName() {
					return new TranslationTextComponent(Family.together() ? "item_group.spades.family" : "item_group.spades.spades");
				}
			};
	}

	public static boolean shows(ItemGroup tab) {
		return tab == ItemGroup.TOOLS || tab == ItemGroup.SEARCH || tab.getPath().equals(Family.lead() + "." + Family.lead());
	}
}
