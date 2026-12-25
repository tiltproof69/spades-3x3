package com.marvvinekk.spades.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import com.marvvinekk.spades.item.SpadeTier;
import com.marvvinekk.spades.area.Family;
import com.marvvinekk.spades.SpadesMod;

@EventBusSubscriber(modid = SpadesMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public final class SpadesTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SpadesMod.MODID);

	static {
		if (Family.isLead())
			REGISTRY.register(SpadesMod.MODID, () -> CreativeModeTab.builder()
					.title(Component.translatable(Family.together() ? "item_group.spades.family" : "item_group.spades.spades"))
					.icon(() -> new ItemStack(SpadesItems.SPADES.get(SpadeTier.ENHANCED_IRON).get()))
					.displayItems((parameters, output) -> {
						for (SpadeTier tier : SpadeTier.values()) {
							if (tier == SpadeTier.ENHANCED_WOODEN && !Family.higherLoaded())
								output.accept(SpadesItems.ENHANCED_STICK.get());
							output.accept(SpadesItems.SPADES.get(tier).get());
						}
					}).build());
	}

	private SpadesTabs() {
	}

	@SubscribeEvent
	public static void buildContents(BuildCreativeModeTabContentsEvent event) {
		ResourceKey<CreativeModeTab> lead = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(Family.lead(), Family.lead()));
		if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES || (!Family.isLead() && event.getTabKey().equals(lead)))
			for (SpadeTier tier : SpadeTier.values())
				event.accept(SpadesItems.SPADES.get(tier).get());
	}
}
