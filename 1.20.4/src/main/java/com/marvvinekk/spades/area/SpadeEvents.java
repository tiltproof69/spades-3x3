package com.marvvinekk.spades.area;

import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.TickEvent;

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
		if (event.getAction() != PlayerInteractEvent.LeftClickBlock.Action.ABORT)
			DigSide.clicked(event.getEntity(), event.getPos(), event.getFace());
	}

	@SubscribeEvent(priority = EventPriority.LOW)
	public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
		event.getPosition().ifPresent(pos -> event.setNewSpeed(SpadeArea.balancedSpeed(event.getEntity(), event.getEntity().level(), pos, event.getState(), event.getNewSpeed())));
	}

	@SubscribeEvent
	public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
		if (event.getHand() == InteractionHand.MAIN_HAND && event.getEntity() instanceof ServerPlayer player && Quake.tryQuake(player, event.getItemStack())) {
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
