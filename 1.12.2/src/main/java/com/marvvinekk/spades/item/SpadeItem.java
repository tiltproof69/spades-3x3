package com.marvvinekk.spades.item;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSpade;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.resources.I18n;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;

import javax.annotation.Nullable;

import java.util.List;

import com.marvvinekk.spades.init.SpadesTabs;
import com.marvvinekk.spades.area.SpadeConfig;
import com.marvvinekk.spades.area.SpadeBreaking;
import com.marvvinekk.spades.area.SpadeArea;
import com.marvvinekk.spades.area.AreaUse;
import com.marvvinekk.spades.area.Radiance;
import com.marvvinekk.spades.SpadesMod;

public class SpadeItem extends ItemSpade {
	public SpadeItem(SpadeTier tier) {
		super(tier.tier());
		this.attackDamage = tier.attackDamage();
		this.attackSpeed = tier.attackSpeed();
		setUnlocalizedName(SpadesMod.MODID + "." + tier.id());
		setRegistryName(SpadesMod.MODID, tier.id());
		setCreativeTab(CreativeTabs.TOOLS);
	}

	@Override
	protected boolean isInCreativeTab(CreativeTabs tab) {
		return SpadesTabs.shows(tab);
	}

	@Override
	public boolean onBlockDestroyed(ItemStack stack, World world, IBlockState state, BlockPos pos, EntityLivingBase entity) {
		boolean result = super.onBlockDestroyed(stack, world, state, pos, entity);
		SpadeBreaking.afterMine(world, pos, entity, stack);
		return result;
	}

	@Override
	public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos origin, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
		if (facing != EnumFacing.DOWN && makesPath(world, origin))
			Radiance.makeRoom(world, origin.up());
		boolean flatten = facing != EnumFacing.DOWN && world.isAirBlock(origin.up()) && world.getBlockState(origin).getBlock() == Blocks.GRASS;
		EnumActionResult result = super.onItemUse(player, world, origin, hand, facing, hitX, hitY, hitZ);
		if (flatten && SpadeConfig.area.enabled && result == EnumActionResult.SUCCESS && player instanceof EntityPlayerMP && !world.isRemote && !player.isSneaking()) {
			ItemStack stack = player.getHeldItem(hand);
			for (BlockPos pos : SpadeArea.plane(origin, EnumFacing.UP, SpadeArea.radius(stack))) {
				if (pos.equals(origin) || !world.isAirBlock(pos.up()) || world.getBlockState(pos).getBlock() != Blocks.GRASS || !AreaUse.allowed((EntityPlayerMP) player, world, hand, pos, EnumFacing.UP, stack))
					continue;
				world.setBlockState(pos, Blocks.GRASS_PATH.getDefaultState(), 11);
			}
		}
		return result;
	}

	public static boolean makesPath(World world, BlockPos pos) {
		Block block = world.getBlockState(pos).getBlock();
		return block == Blocks.GRASS || block == Blocks.GRASS_PATH;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
		super.addInformation(stack, world, tooltip, flag);
		tooltip.add(I18n.format("tooltip.spades.sneak"));
		tooltip.add(I18n.format("tooltip.spades.preview"));
	}
}
