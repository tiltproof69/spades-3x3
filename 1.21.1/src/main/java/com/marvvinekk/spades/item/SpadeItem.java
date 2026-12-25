package com.marvvinekk.spades.item;

import net.neoforged.neoforge.common.ItemAbilities;

import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.DiggerItem;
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
		super(tier.tier(), properties(tier));
	}

	private static Item.Properties properties(SpadeTier tier) {
		Item.Properties properties = new Item.Properties().attributes(DiggerItem.createAttributes(tier.tier(), tier.attackDamage(), tier.attackSpeed()));
		return tier.fireResistant() ? properties.fireResistant() : properties;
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
				&& level.getBlockState(origin).getToolModifiedState(context, ItemAbilities.SHOVEL_FLATTEN, true) != null;
		InteractionResult result = super.useOn(context);
		if (flatten && SpadeConfig.AREA.get() && result.consumesAction() && !level.isClientSide() && context.getPlayer() instanceof ServerPlayer player && !player.isShiftKeyDown()) {
			for (BlockPos pos : SpadeArea.plane(origin, Direction.UP, SpadeArea.radius(context.getItemInHand()))) {
				if (pos.equals(origin))
					continue;
				Radiance.makeRoom(level, pos.above());
				UseOnContext at = new UseOnContext(level, player, context.getHand(), context.getItemInHand(), new BlockHitResult(pos.getCenter(), Direction.UP, pos, false));
				if (!level.getBlockState(pos.above()).isAir() || level.getBlockState(pos).getToolModifiedState(at, ItemAbilities.SHOVEL_FLATTEN, true) == null
						|| !AreaUse.allowed(player, level, context.getHand(), pos, Direction.UP, context.getItemInHand()))
					continue;
				BlockState path = level.getBlockState(pos).getToolModifiedState(at, ItemAbilities.SHOVEL_FLATTEN, false);
				if (path != null)
					level.setBlock(pos, path, 11);
			}
		}
		return result;
	}

	public static boolean makesPath(UseOnContext context) {
		BlockState state = context.getLevel().getBlockState(context.getClickedPos());
		return state.is(Blocks.DIRT_PATH) || state.getToolModifiedState(context, ItemAbilities.SHOVEL_FLATTEN, true) != null;
	}

	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
		super.appendHoverText(stack, context, tooltip, flag);
		tooltip.add(Component.translatable("tooltip.spades.sneak"));
		tooltip.add(Component.translatable("tooltip.spades.preview"));
	}
}
