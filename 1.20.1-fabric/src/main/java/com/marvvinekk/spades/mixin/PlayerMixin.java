package com.marvvinekk.spades.mixin;

import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.entity.player.Player;

import com.marvvinekk.spades.area.SpadeBalance;

@Mixin(Player.class)
public abstract class PlayerMixin {
	@ModifyVariable(method = "getDestroySpeed", at = @At(value = "RETURN", shift = At.Shift.BEFORE), ordinal = 0)
	private float spades$slowestBlock(float speed) {
		return SpadeBalance.apply((Player) (Object) this, speed);
	}
}
