package com.marvvinekk.spades.area;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.TickEvent;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.server.level.ServerPlayer;

import com.marvvinekk.spades.SpadesMod;

@Mod.EventBusSubscriber(modid = SpadesMod.MODID)
public final class SpadeEvents {
	private SpadeEvents() {
	}

	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
		DigSide.clicked(event.getPlayer(), event.getPos(), event.getFace());
	}

	@SubscribeEvent(priority = EventPriority.LOW)
	public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
		if (event.getPos() != null)
			event.setNewSpeed(SpadeArea.balancedSpeed(event.getPlayer(), event.getPlayer().level, event.getPos(), event.getState(), event.getNewSpeed()));
	}

	@SubscribeEvent
	public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
		if (event.getHand() == InteractionHand.MAIN_HAND && event.getPlayer() instanceof ServerPlayer player && Quake.tryQuake(player, event.getItemStack())) {
			event.setCancellationResult(InteractionResult.SUCCESS);
			event.setCanceled(true);
		}
	}

	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase == TickEvent.Phase.END && event.player instanceof ServerPlayer player)
			Radiance.tick(player);
	}
}
