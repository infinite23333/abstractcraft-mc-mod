package com.abstractcraft.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * 大覺：2026 流行語「睡大覺」。使用後短暫失明＋緩慢，但醒來神清氣爽。
 */
public class BigSleepItem extends Item {
	public BigSleepItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (player.getCooldowns().isOnCooldown(stack)) {
			return InteractionResult.PASS;
		}
		if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
			serverPlayer.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 120, 0));
			serverPlayer.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 120, 1));
			serverPlayer.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1));
			serverPlayer.addEffect(new MobEffectInstance(MobEffects.SATURATION, 20, 0));
			serverPlayer.heal(10.0F);
			serverPlayer.getFoodData().eat(20, 1.0F);
			serverPlayer.clearFire();
			serverPlayer.sendSystemMessage(Component.literal("【睡大覺】枕頭一放，眼睛一閉。睡大覺中，勿擾。")
					.withStyle(ChatFormatting.BLUE));
			serverPlayer.sendOverlayMessage(Component.literal("Zzz……睡大覺中……").withStyle(ChatFormatting.BLUE));
			serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER,
					serverPlayer.getX(), serverPlayer.getY() + 1.0, serverPlayer.getZ(), 10, 0.4, 0.4, 0.4, 0.02);
			serverLevel.playSound(null, serverPlayer.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME,
					SoundSource.PLAYERS, 0.8F, 0.6F);
			serverPlayer.getCooldowns().addCooldown(stack, 400);
		}
		return InteractionResult.SUCCESS;
	}
}