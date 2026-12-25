package com.marvvinekk.spades.init;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import com.marvvinekk.spades.item.SpadeTier;
import com.marvvinekk.spades.area.Family;
import com.marvvinekk.spades.SpadesMod;

public final class SpadesTabs {
	private SpadesTabs() {
	}

	public static void register() {
		if (Family.isLead())
			Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(SpadesMod.MODID, SpadesMod.MODID), CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
					.title(Component.translatable(Family.together() ? "item_group.spades.family" : "item_group.spades.spades"))
					.icon(() -> new ItemStack(SpadesItems.SPADES.get(SpadeTier.ENHANCED_IRON).get()))
					.displayItems((parameters, output) -> {
						for (SpadeTier tier : SpadeTier.values()) {
							if (tier == SpadeTier.ENHANCED_WOODEN && !Family.higherLoaded())
								output.accept(SpadesItems.ENHANCED_STICK.get());
							output.accept(SpadesItems.SPADES.get(tier).get());
						}
					}).build());
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
			for (SpadeTier tier : SpadeTier.values())
				entries.accept(SpadesItems.SPADES.get(tier).get());
		});
		if (!Family.isLead())
			CreativeModeTabEvents.modifyOutputEvent(ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(Family.lead(), Family.lead()))).register(entries -> {
				for (SpadeTier tier : SpadeTier.values())
					entries.accept(SpadesItems.SPADES.get(tier).get());
			});
	}
}
