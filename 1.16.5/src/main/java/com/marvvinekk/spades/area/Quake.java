package com.marvvinekk.spades.area;

import net.minecraft.util.DamageSource;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.EntityRayTraceResult;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.RayTraceContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.entity.projectile.ProjectileHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.item.ArmorStandEntity;
import net.minecraft.entity.passive.horse.AbstractHorseEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.entity.Entity;
import net.minecraft.potion.Effects;
import net.minecraft.potion.EffectInstance;
import net.minecraft.util.Hand;
import net.minecraft.stats.Stats;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvents;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.world.server.ServerWorld;
import net.minecraft.particles.ParticleTypes;
import net.minecraft.particles.BlockParticleData;
import net.minecraft.util.math.BlockPos;

import javax.annotation.Nullable;

import java.util.function.Supplier;

import com.marvvinekk.spades.init.SpadesItems;

public final class Quake {
	public static final double RANGE = 12.0D;

	private Quake() {
	}

	public static boolean hasIt(ItemStack stack) {
		return SpadeConfig.QUAKE.get() && SpadeArea.isSpade(stack) && SpadeArea.level(stack, "quake") > 0;
	}

	@Nullable
	public static LivingEntity target(PlayerEntity player) {
		Vector3d eye = SpadeArea.eyes(player);
		Vector3d look = player.getLook(1.0F);
		Vector3d end = eye.add(look.scale(RANGE));
		BlockRayTraceResult blocks = player.world.rayTraceBlocks(new RayTraceContext(eye, end, RayTraceContext.BlockMode.COLLIDER, RayTraceContext.FluidMode.NONE, player));
		if (blocks.getType() != RayTraceResult.Type.MISS)
			end = blocks.getHitVec();
		AxisAlignedBB search = player.getBoundingBox().expand(look.scale(RANGE)).grow(1.0D);
		EntityRayTraceResult hit = ProjectileHelper.rayTraceEntities(player.world, player, eye, end, search, e -> canHit(player, e));
		return hit == null ? null : (LivingEntity) hit.getEntity();
	}

	static boolean canHit(PlayerEntity owner, Entity e) {
		return e instanceof LivingEntity && ((LivingEntity) e) != owner && ((LivingEntity) e).isAlive() && !e.isSpectator() && e.canBeCollidedWith() && !(e instanceof ArmorStandEntity)
				&& !(e instanceof TameableEntity && ((TameableEntity) e).isOwner(owner)) && !(e instanceof PlayerEntity && !owner.canAttackPlayer(((PlayerEntity) e)))
				&& e.getLowestRidingEntity() != owner.getLowestRidingEntity() && !(e instanceof AbstractHorseEntity && owner.getUniqueID().equals(((AbstractHorseEntity) e).getOwnerUniqueId()));
	}

	public static boolean tryQuake(ServerPlayerEntity player, ItemStack stack) {
		if (!hasIt(stack) || player.getCooldownTracker().hasCooldown(stack.getItem()))
			return false;
		LivingEntity target = target(player);
		if (target == null)
			return false;
		ServerWorld level = player.getServerWorld();
		boolean magma = SpadeArea.level(stack, "radiance") > 0;
		double radius = SpadeConfig.QUAKE_RADIUS.get();
		float damage = SpadeConfig.QUAKE_DAMAGE.get().floatValue();
		Vector3d center = target.getPositionVec();
		for (LivingEntity victim : level.getEntitiesWithinAABB(LivingEntity.class, new AxisAlignedBB(center, center).grow(radius, 2.0D, radius), e -> canHit(player, e) && e.getDistanceSq(center) <= radius * radius)) {
			boolean landed = victim.attackEntityFrom(DamageSource.causePlayerDamage(player), damage);
			if (!landed && damage > 0.0F)
				continue;
			Vector3d motion = victim.getMotion();
			victim.setMotion(motion.x, Math.max(motion.y, 0.8D), motion.z);
			victim.velocityChanged = true;
			victim.addPotionEffect(new EffectInstance(Effects.SLOWNESS, 60, 1));
			if (magma)
				victim.setFire(5);
		}
		erupt(level, center, radius, magma);
		for (Supplier<Item> spade : SpadesItems.SPADES.values())
			player.getCooldownTracker().setCooldown(spade.get(), SpadeConfig.QUAKE_COOLDOWN.get());
		player.addStat(Stats.ITEM_USED.get(stack.getItem()));
		stack.damageItem(SpadeConfig.QUAKE_COST.get(), player, p -> p.sendBreakAnimation(EquipmentSlotType.MAINHAND));
		player.swing(Hand.MAIN_HAND, true);
		return true;
	}

	private static void erupt(ServerWorld level, Vector3d center, double radius, boolean magma) {
		BlockPos ground = new BlockPos(center).down();
		BlockState state = level.getBlockState(ground);
		if (state.isAir())
			state = Blocks.DIRT.getDefaultState();
		BlockParticleData dust = new BlockParticleData(ParticleTypes.BLOCK, state);
		for (int i = 0; i < 32; i++) {
			double a = Math.PI * 2.0D * i / 32.0D;
			for (double r = 0.6D; r <= radius; r += 0.8D)
				level.spawnParticle(dust, center.x + Math.cos(a) * r, center.y + 0.1D, center.z + Math.sin(a) * r, 2, 0.1D, 0.3D, 0.1D, 0.15D);
		}
		level.spawnParticle(ParticleTypes.EXPLOSION, center.x, center.y + 0.3D, center.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
		level.spawnParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, center.x, center.y + 0.2D, center.z, 8, radius * 0.4D, 0.1D, radius * 0.4D, 0.01D);
		if (magma) {
			level.spawnParticle(ParticleTypes.LAVA, center.x, center.y + 0.3D, center.z, 16, radius * 0.4D, 0.2D, radius * 0.4D, 0.0D);
			level.spawnParticle(ParticleTypes.FLAME, center.x, center.y + 0.3D, center.z, 40, radius * 0.5D, 0.3D, radius * 0.5D, 0.04D);
		}
		level.playSound(null, center.x, center.y, center.z, SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.PLAYERS, 0.6F, 0.6F);
		level.playSound(null, center.x, center.y, center.z, SoundEvents.BLOCK_GRAVEL_BREAK, SoundCategory.PLAYERS, 1.0F, 0.6F);
		if (magma)
			level.playSound(null, center.x, center.y, center.z, SoundEvents.BLOCK_LAVA_POP, SoundCategory.PLAYERS, 1.0F, 0.8F);
	}
}
