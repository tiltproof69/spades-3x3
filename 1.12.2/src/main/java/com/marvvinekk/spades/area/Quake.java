package com.marvvinekk.spades.area;

import net.minecraft.world.WorldServer;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.DamageSource;
import net.minecraft.stats.StatList;
import net.minecraft.potion.PotionEffect;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.init.SoundEvents;
import net.minecraft.init.MobEffects;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;

import javax.annotation.Nullable;

import com.marvvinekk.spades.init.SpadesItems;

public final class Quake {
	public static final double RANGE = 12.0D;

	private Quake() {
	}

	public static boolean hasIt(ItemStack stack) {
		return SpadeConfig.quake.enabled && SpadeArea.isSpade(stack) && SpadeArea.level(stack, "quake") > 0;
	}

	@Nullable
	public static EntityLivingBase target(EntityPlayer player) {
		World world = player.world;
		Vec3d eye = SpadeArea.eyes(player);
		Vec3d look = player.getLook(1.0F);
		Vec3d end = eye.add(look.scale(RANGE));
		RayTraceResult blocks = world.rayTraceBlocks(eye, end, false, true, false);
		if (blocks != null && blocks.hitVec != null)
			end = blocks.hitVec;
		AxisAlignedBB search = player.getEntityBoundingBox().expand(look.x * RANGE, look.y * RANGE, look.z * RANGE).grow(1.0D);
		EntityLivingBase best = null;
		double bestDistance = eye.squareDistanceTo(end);
		for (Entity e : world.getEntitiesInAABBexcluding(player, search, e -> canHit(player, e))) {
			AxisAlignedBB box = e.getEntityBoundingBox().grow(e.getCollisionBorderSize());
			RayTraceResult hit = box.calculateIntercept(eye, end);
			double distance;
			if (box.contains(eye))
				distance = 0.0D;
			else if (hit != null)
				distance = eye.squareDistanceTo(hit.hitVec);
			else
				continue;
			if (distance < bestDistance) {
				best = (EntityLivingBase) e;
				bestDistance = distance;
			}
		}
		return best;
	}

	static boolean canHit(EntityPlayer owner, @Nullable Entity e) {
		return e instanceof EntityLivingBase && e != owner && e.isEntityAlive() && e.canBeCollidedWith() && !(e instanceof EntityArmorStand)
				&& !(e instanceof EntityTameable && ((EntityTameable) e).isOwner(owner)) && !(e instanceof EntityPlayer && (((EntityPlayer) e).isSpectator() || !owner.canAttackPlayer((EntityPlayer) e)))
				&& e.getLowestRidingEntity() != owner.getLowestRidingEntity() && !(e instanceof IEntityOwnable && ((IEntityOwnable) e).getOwner() == owner)
				&& !(e instanceof AbstractHorse && owner.getUniqueID().equals(((AbstractHorse) e).getOwnerUniqueId()));
	}

	public static boolean tryQuake(EntityPlayerMP player, ItemStack stack) {
		if (!hasIt(stack) || player.getCooldownTracker().hasCooldown(stack.getItem()))
			return false;
		EntityLivingBase target = target(player);
		if (target == null)
			return false;
		WorldServer world = player.getServerWorld();
		boolean magma = SpadeArea.level(stack, "radiance") > 0;
		double radius = SpadeConfig.quake.radius;
		float damage = (float) SpadeConfig.quake.damage;
		Vec3d center = target.getPositionVector();
		for (EntityLivingBase victim : world.getEntitiesWithinAABB(EntityLivingBase.class, new AxisAlignedBB(center, center).grow(radius, 2.0D, radius),
				e -> canHit(player, e) && e.getDistanceSq(center.x, center.y, center.z) <= radius * radius)) {
			boolean landed = victim.attackEntityFrom(DamageSource.causePlayerDamage(player), damage);
			if (!landed && damage > 0.0F)
				continue;
			victim.motionY = Math.max(victim.motionY, 0.8D);
			victim.velocityChanged = true;
			victim.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, 60, 1));
			if (magma)
				victim.setFire(5);
		}
		erupt(world, center, radius, magma);
		for (Item spade : SpadesItems.SPADES.values())
			player.getCooldownTracker().setCooldown(spade, SpadeConfig.quake.cooldown);
		player.addStat(StatList.getObjectUseStats(stack.getItem()));
		stack.damageItem(SpadeConfig.quake.durability, player);
		return true;
	}

	private static void erupt(WorldServer world, Vec3d center, double radius, boolean magma) {
		BlockPos ground = new BlockPos(center).down();
		IBlockState state = world.getBlockState(ground);
		if (world.isAirBlock(ground))
			state = Blocks.DIRT.getDefaultState();
		int dust = Block.getStateId(state);
		for (int i = 0; i < 32; i++) {
			double a = Math.PI * 2.0D * i / 32.0D;
			for (double r = 0.6D; r <= radius; r += 0.8D)
				world.spawnParticle(EnumParticleTypes.BLOCK_CRACK, center.x + Math.cos(a) * r, center.y + 0.1D, center.z + Math.sin(a) * r, 2, 0.1D, 0.3D, 0.1D, 0.15D, dust);
		}
		world.spawnParticle(EnumParticleTypes.EXPLOSION_LARGE, center.x, center.y + 0.3D, center.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
		world.spawnParticle(EnumParticleTypes.SMOKE_LARGE, center.x, center.y + 0.2D, center.z, 8, radius * 0.4D, 0.1D, radius * 0.4D, 0.01D);
		if (magma) {
			world.spawnParticle(EnumParticleTypes.LAVA, center.x, center.y + 0.3D, center.z, 16, radius * 0.4D, 0.2D, radius * 0.4D, 0.0D);
			world.spawnParticle(EnumParticleTypes.FLAME, center.x, center.y + 0.3D, center.z, 40, radius * 0.5D, 0.3D, radius * 0.5D, 0.04D);
		}
		world.playSound(null, center.x, center.y, center.z, SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.PLAYERS, 0.6F, 0.6F);
		world.playSound(null, center.x, center.y, center.z, SoundEvents.BLOCK_GRAVEL_BREAK, SoundCategory.PLAYERS, 1.0F, 0.6F);
		if (magma)
			world.playSound(null, center.x, center.y, center.z, SoundEvents.BLOCK_LAVA_POP, SoundCategory.PLAYERS, 1.0F, 0.8F);
	}
}
