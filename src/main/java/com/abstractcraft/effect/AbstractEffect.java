package com.abstractcraft.effect;

import com.abstractcraft.AbstractLogic;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

/**
 * 抽象：中了的生物會開始散發抽象粒子，玩家則會看到隨機抽象詞。
 */
public class AbstractEffect extends MobEffect {
	public AbstractEffect() {
		super(MobEffectCategory.NEUTRAL, 0xB36BFF);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return duration % 20 == 0;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		level.sendParticles(ParticleTypes.ENCHANT, entity.getX(), entity.getY() + 1.0, entity.getZ(),
				4, 0.4, 0.6, 0.4, 0.2);

		if (entity instanceof ServerPlayer player) {
			if (level.getRandom().nextInt(3) == 0) {
				player.sendOverlayMessage(Component.literal("抽象指數上升：" + AbstractLogic.randomAbstractWord(level.getRandom()))
						.withStyle(ChatFormatting.LIGHT_PURPLE));
			}
			if (level.getRandom().nextInt(40) == 0) {
				level.playSound(null, player.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME,
						SoundSource.PLAYERS, 0.6F, 1.6F);
			}
		}
		return true;
	}
}