package com.marvvinekk.spades.item;

import net.minecraftforge.common.ToolType;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.world.World;
import net.minecraft.item.ItemUseContext;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.Item;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.ActionResultType;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;

import java.util.List;

import com.marvvinekk.spades.init.SpadesTabs;
import com.marvvinekk.spades.area.SpadeConfig;
import com.marvvinekk.spades.area.SpadeBreaking;
import com.marvvinekk.spades.area.SpadeArea;
import com.marvvinekk.spades.area.Radiance;
import com.marvvinekk.spades.area.AreaUse;

public class SpadeItem extends ShovelItem {
	public SpadeItem(SpadeTier tier) {
		super(tier.tier(), tier.attackDamage(), tier.attackSpeed(), tier.fireResistant() ? new Item.Properties().isImmuneToFire() : new Item.Properties());
	}

	@Override
	protected boolean isInGroup(ItemGroup tab) {
		return SpadesTabs.shows(tab);
	}

	@Override
	public boolean onBlockDestroyed(ItemStack stack, World level, BlockState state, BlockPos pos, LivingEntity entity) {
		boolean result = super.onBlockDestroyed(stack, level, state, pos, entity);
		SpadeBreaking.afterMine(level, pos, entity, stack);
		return result;
	}

	@Override
	public ActionResultType onItemUse(ItemUseContext context) {
		World level = context.getWorld();
		BlockPos origin = context.getPos();
		if (context.getFace() != Direction.DOWN && makesPath(context))
			Radiance.makeRoom(level, origin.up());
		boolean flatten = context.getFace() != Direction.DOWN && level.getBlockState(origin.up()).isAir()
				&& level.getBlockState(origin).getToolModifiedState(level, origin, context.getPlayer(), context.getItem(), ToolType.SHOVEL) != null;
		ActionResultType result = super.onItemUse(context);
		if (flatten && SpadeConfig.AREA.get() && result.isSuccessOrConsume() && !level.isRemote() && context.getPlayer() instanceof ServerPlayerEntity && !((ServerPlayerEntity) context.getPlayer()).isSneaking()) {
			ServerPlayerEntity player = (ServerPlayerEntity) context.getPlayer();
			for (BlockPos pos : SpadeArea.plane(origin, Direction.UP, SpadeArea.radius(context.getItem()))) {
				if (pos.equals(origin))
					continue;
				Radiance.makeRoom(level, pos.up());
				if (!level.getBlockState(pos.up()).isAir())
					continue;
				BlockState path = level.getBlockState(pos).getToolModifiedState(level, pos, player, context.getItem(), ToolType.SHOVEL);
				if (path != null && AreaUse.allowed(player, level, context.getHand(), pos, Direction.UP, context.getItem()))
					level.setBlockState(pos, path, 11);
			}
		}
		return result;
	}

	public static boolean makesPath(ItemUseContext context) {
		BlockState state = context.getWorld().getBlockState(context.getPos());
		return state.getBlock() == Blocks.GRASS_PATH || state.getToolModifiedState(context.getWorld(), context.getPos(), context.getPlayer(), context.getItem(), ToolType.SHOVEL) != null;
	}

	@Override
	public void addInformation(ItemStack stack, World level, List<ITextComponent> tooltip, ITooltipFlag flag) {
		super.addInformation(stack, level, tooltip, flag);
		tooltip.add(new TranslationTextComponent("tooltip.spades.sneak"));
		tooltip.add(new TranslationTextComponent("tooltip.spades.preview"));
	}
}
