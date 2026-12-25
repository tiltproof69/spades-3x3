package com.marvvinekk.spades.area;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.stats.Stats;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.BlockPos;

import org.jetbrains.annotations.Nullable;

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
	public static LivingEntity target(Player player) {
		Vec3 eye = player.getEyePosition(1.0F);
		Vec3 look = player.getViewVector(1.0F);
		Vec3 end = eye.add(look.scale(RANGE));
		BlockHitResult blocks = player.level().clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
		if (blocks.getType() != HitResult.Type.MISS)
			end = blocks.getLocation();
		AABB search = player.getBoundingBox().expandTowards(look.scale(RANGE)).inflate(1.0D);
		EntityHitResult hit = ProjectileUtil.getEntityHitResult(player, eye, end, search, e -> canHit(player, e), eye.distanceToSqr(end));
		return hit == null ? null : (LivingEntity) hit.getEntity();
	}

	static boolean canHit(Player owner, Entity e) {
		return e instanceof LivingEntity living && living != owner && living.isAlive() && !e.isSpectator() && e.isPickable() && !(e instanceof ArmorStand)
				&& !(e instanceof TamableAnimal pet && pet.isOwnedBy(owner)) && !(e instanceof Player other && !owner.canHarmPlayer(other))
				&& e.getRootVehicle() != owner.getRootVehicle() && !(e instanceof OwnableEntity owned && owned.getOwner() == owner);
	}

	public static boolean tryQuake(ServerPlayer player, ItemStack stack) {
		if (!hasIt(stack) || player.getCooldowns().isOnCooldown(stack))
			return false;
		LivingEntity target = target(player);
		if (target == null)
			return false;
		ServerLevel level = player.level();
		boolean magma = SpadeArea.level(stack, "radiance") > 0;
		double radius = SpadeConfig.QUAKE_RADIUS.get();
		float damage = SpadeConfig.QUAKE_DAMAGE.get().floatValue();
		Vec3 center = target.position();
		for (LivingEntity victim : level.getEntitiesOfClass(LivingEntity.class, new AABB(center, center).inflate(radius, 2.0D, radius), e -> canHit(player, e) && e.distanceToSqr(center) <= radius * radius)) {
			boolean landed = victim.hurtServer(level, level.damageSources().playerAttack(player), damage);
			if (!landed && damage > 0.0F)
				continue;
			Vec3 motion = victim.getDeltaMovement();
			victim.setDeltaMovement(motion.x, Math.max(motion.y, 0.8D), motion.z);
			victim.needsSync = true;
			victim.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1), player);
			if (magma)
				victim.igniteForSeconds(5);
		}
		erupt(level, center, radius, magma);
		for (Supplier<Item> spade : SpadesItems.SPADES.values())
			player.getCooldowns().addCooldown(new ItemStack(spade.get()), SpadeConfig.QUAKE_COOLDOWN.get());
		player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
		stack.hurtAndBreak(SpadeConfig.QUAKE_COST.get(), player, EquipmentSlot.MAINHAND);
		player.swing(InteractionHand.MAIN_HAND, stack.getOrDefault(DataComponents.INTERACT_ANIMATION, SwingAnimation.DEFAULT), true);
		return true;
	}

	private static void erupt(ServerLevel level, Vec3 center, double radius, boolean magma) {
		BlockPos ground = BlockPos.containing(center).below();
		BlockState state = level.getBlockState(ground);
		if (state.isAir())
			state = Blocks.DIRT.defaultBlockState();
		BlockParticleOption dust = new BlockParticleOption(ParticleTypes.BLOCK, state);
		for (int i = 0; i < 32; i++) {
			double a = Math.PI * 2.0D * i / 32.0D;
			for (double r = 0.6D; r <= radius; r += 0.8D)
				level.sendParticles(dust, center.x + Math.cos(a) * r, center.y + 0.1D, center.z + Math.sin(a) * r, 2, 0.1D, 0.3D, 0.1D, 0.15D);
		}
		level.sendParticles(ParticleTypes.EXPLOSION, center.x, center.y + 0.3D, center.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
		level.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, center.x, center.y + 0.2D, center.z, 8, radius * 0.4D, 0.1D, radius * 0.4D, 0.01D);
		if (magma) {
			level.sendParticles(ParticleTypes.LAVA, center.x, center.y + 0.3D, center.z, 16, radius * 0.4D, 0.2D, radius * 0.4D, 0.0D);
			level.sendParticles(ParticleTypes.FLAME, center.x, center.y + 0.3D, center.z, 40, radius * 0.5D, 0.3D, radius * 0.5D, 0.04D);
		}
		level.playSound(null, center.x, center.y, center.z, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 0.6F, 0.6F);
		level.playSound(null, center.x, center.y, center.z, SoundEvents.ROOTED_DIRT.breakSound().orElseThrow(), SoundSource.PLAYERS, 1.0F, 0.6F);
		if (magma)
			level.playSound(null, center.x, center.y, center.z, SoundEvents.LAVA_POP, SoundSource.PLAYERS, 1.0F, 0.8F);
	}
}
