package com.marvvinekk.spades.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.CreativeModeTabEvent;
import net.minecraftforge.common.CreativeModeTabRegistry;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

import com.marvvinekk.spades.item.SpadeTier;
import com.marvvinekk.spades.area.Family;
import com.marvvinekk.spades.SpadesMod;

@Mod.EventBusSubscriber(modid = SpadesMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class SpadesTabs {
	private SpadesTabs() {
	}

	@SubscribeEvent
	public static void register(CreativeModeTabEvent.Register event) {
		if (Family.isLead())
			event.registerCreativeModeTab(new ResourceLocation(SpadesMod.MODID, SpadesMod.MODID), builder -> builder
					.title(Component.translatable(Family.together() ? "item_group.spades.family" : "item_group.spades.spades"))
					.icon(() -> new ItemStack(SpadesItems.SPADES.get(SpadeTier.ENHANCED_IRON).get()))
					.displayItems((parameters, output) -> {
						for (SpadeTier tier : SpadeTier.values()) {
							if (tier == SpadeTier.ENHANCED_WOODEN && !Family.higherLoaded())
								output.accept(SpadesItems.ENHANCED_STICK.get());
							output.accept(SpadesItems.SPADES.get(tier).get());
						}
					}));
	}

	@SubscribeEvent
	public static void buildContents(CreativeModeTabEvent.BuildContents event) {
		ResourceLocation lead = new ResourceLocation(Family.lead(), Family.lead());
		if (event.getTab() == CreativeModeTabs.TOOLS_AND_UTILITIES || (!Family.isLead() && lead.equals(CreativeModeTabRegistry.getName(event.getTab()))))
			for (SpadeTier tier : SpadeTier.values())
				event.accept(SpadesItems.SPADES.get(tier).get());
	}
}
