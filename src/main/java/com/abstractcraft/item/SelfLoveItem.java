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
 * 愛你老己：對自己好一點，反正也沒別人會對你好（開玩笑的）。
 */
public class SelfLoveItem extends Item {
	public SelfLoveItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (player.getCooldowns().isOnCooldown(stack)) {
			return InteractionResult.PASS;
		}
		if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
			serverPlayer.heal(8.0F);
			serverPlayer.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 1));
			serverPlayer.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 200, 0));
			serverPlayer.sendSystemMessage(Component.literal("【愛你老己】愛你老己，老己也愛你。")
					.withStyle(ChatFormatting.LIGHT_PURPLE));
			serverPlayer.sendOverlayMessage(Component.literal("愛你老己 ♥").withStyle(ChatFormatting.LIGHT_PURPLE));
			serverLevel.sendParticles(ParticleTypes.HEART,
					serverPlayer.getX(), serverPlayer.getY() + 1.2, serverPlayer.getZ(), 16, 0.5, 0.6, 0.5, 0.05);
			serverLevel.playSound(null, serverPlayer.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME,
					SoundSource.PLAYERS, 1.0F, 1.5F);
			serverPlayer.getCooldowns().addCooldown(stack, 300);
		}
		return InteractionResult.SUCCESS;
	}
}