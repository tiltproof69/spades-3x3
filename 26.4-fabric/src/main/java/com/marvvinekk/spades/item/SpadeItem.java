package com.marvvinekk.spades.item;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.tags.BlockTags;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.core.Holder;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import java.util.function.Consumer;

import com.marvvinekk.spades.area.ToolTransforms;
import com.marvvinekk.spades.area.SpadeConfig;
import com.marvvinekk.spades.area.SpadeBreaking;
import com.marvvinekk.spades.area.SpadeArea;
import com.marvvinekk.spades.area.Radiance;
import com.marvvinekk.spades.area.AreaUse;

public class SpadeItem extends Item {
	public SpadeItem(SpadeTier tier, Item.Properties properties) {
		super((tier.fireResistant() ? properties.fireResistant() : properties).shovel(tier.tier(), tier.attackDamage(), tier.attackSpeed()));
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
		Holder<BlockTransformer> transformer = context.getItemInHand().get(DataComponents.BLOCK_TRANSFORMER);
		boolean flatten = ToolTransforms.result(level, origin, context.getClickedFace(), transformer, SoundEvents.SHOVEL_FLATTEN.unwrapKey().orElseThrow()) != null;
		InteractionResult result = super.useOn(context);
		if (flatten && SpadeConfig.AREA.get() && result.consumesAction() && !level.isClientSide() && context.getPlayer() instanceof ServerPlayer player && !player.isShiftKeyDown()) {
			for (BlockPos pos : SpadeArea.plane(origin, Direction.UP, SpadeArea.radius(context.getItemInHand()))) {
				if (pos.equals(origin))
					continue;
				Radiance.makeRoom(level, pos.above());
				BlockState path = ToolTransforms.result(level, pos, Direction.UP, transformer, SoundEvents.SHOVEL_FLATTEN.unwrapKey().orElseThrow());
				if (path != null && AreaUse.allowed(player, level, context.getHand(), pos, Direction.UP, context.getItemInHand()))
					level.setBlock(pos, path, 11);
			}
		}
		return result;
	}

	public static boolean makesPath(UseOnContext context) {
		BlockState state = context.getLevel().getBlockState(context.getClickedPos());
		return state.is(Blocks.DIRT_PATH) || state.is(BlockTags.TURNS_INTO_DIRT_PATH);
	}

	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
		super.appendHoverText(stack, context, display, tooltip, flag);
		tooltip.accept(Component.translatable("tooltip.spades.sneak"));
		tooltip.accept(Component.translatable("tooltip.spades.preview"));
	}
}
