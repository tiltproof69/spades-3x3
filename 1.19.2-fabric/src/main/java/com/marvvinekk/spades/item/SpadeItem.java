package com.marvvinekk.spades.item;

import net.minecraft.world.item.CreativeModeTab;
import com.marvvinekk.spades.init.SpadesTabs;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import java.util.List;

import com.marvvinekk.spades.area.SpadeConfig;
import com.marvvinekk.spades.area.SpadeBreaking;
import com.marvvinekk.spades.area.SpadeArea;
import com.marvvinekk.spades.area.Radiance;
import com.marvvinekk.spades.area.AreaUse;

public class SpadeItem extends ShovelItem {
	public SpadeItem(SpadeTier tier) {
		super(tier.tier(), tier.attackDamage(), tier.attackSpeed(), tier.fireResistant() ? new Item.Properties().fireResistant() : new Item.Properties());
	}

	@Override
	protected boolean allowedIn(CreativeModeTab tab) {
		return SpadesTabs.shows(tab);
	}

	@Override
	public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity) {
		boolean result = super.mineBlock(stack, level, state, pos, entity);
		SpadeBreaking.afterMine(level, pos, entity, stack);
		return result;
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		Level level = context.getLevel();
		BlockPos origin = context.getClickedPos();
		if (context.getClickedFace() != Direction.DOWN && makesPath(context))
			Radiance.makeRoom(level, origin.above());
		boolean flatten = context.getClickedFace() != Direction.DOWN && level.getBlockState(origin.above()).isAir()
				&& FLATTENABLES.get(level.getBlockState(origin).getBlock()) != null;
		InteractionResult result = super.useOn(context);
		if (flatten && SpadeConfig.AREA.get() && result.consumesAction() && !level.isClientSide() && context.getPlayer() instanceof ServerPlayer player && !player.isShiftKeyDown()) {
			for (BlockPos pos : SpadeArea.plane(origin, Direction.UP, SpadeArea.radius(context.getItemInHand()))) {
				if (pos.equals(origin))
					continue;
				Radiance.makeRoom(level, pos.above());
				if (!level.getBlockState(pos.above()).isAir())
					continue;
				BlockState path = FLATTENABLES.get(level.getBlockState(pos).getBlock());
				if (path != null && AreaUse.allowed(player, level, context.getHand(), pos, Direction.UP, context.getItemInHand()))
					level.setBlock(pos, path, 11);
			}
		}
		return result;
	}

	public static boolean makesPath(UseOnContext context) {
		BlockState state = context.getLevel().getBlockState(context.getClickedPos());
		return state.is(Blocks.DIRT_PATH) || FLATTENABLES.containsKey(state.getBlock());
	}

	@Override
	public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
		super.appendHoverText(stack, level, tooltip, flag);
		tooltip.add(Component.translatable("tooltip.spades.sneak"));
		tooltip.add(Component.translatable("tooltip.spades.preview"));
	}
}
