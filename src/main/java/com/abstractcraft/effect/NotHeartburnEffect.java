package com.abstractcraft.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/**
 * 不燒心：免疫火焰，而且在岩漿裡會慢慢往上飄。
 */
public class NotHeartburnEffect extends MobEffect {
	public NotHeartburnEffect() {
		super(MobEffectCategory.BENEFICIAL, 0xFF6B6B);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		entity.clearFire();
		if (entity.isInLava()) {
			Vec3 movement = entity.getDeltaMovement();
			entity.setDeltaMovement(movement.x, Math.min(movement.y + 0.035, 0.25), movement.z);
			if (level.getGameTime() % 10L == 0L) {
				level.sendParticles(net.minecraft.core.particles.ParticleTypes.SOUL_FIRE_FLAME,
						entity.getX(), entity.getY() + 0.5, entity.getZ(), 2, 0.3, 0.3, 0.3, 0.01);
			}
		}

		if (entity instanceof net.minecraft.server.level.ServerPlayer player && level.getGameTime() % 100L == 0L) {
			player.sendOverlayMessage(net.minecraft.network.chat.Component.literal("不燒心，所以不燒。")
					.withStyle(net.minecraft.ChatFormatting.RED));
		}
		return true;
	}
}