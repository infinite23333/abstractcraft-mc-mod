package com.abstractcraft.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * 大結果：吃下去會變強，但也僅此而已。然後呢？沒有然後了。
 */
public class BigResultItem extends Item {
	public BigResultItem(Properties properties) {
		super(properties);
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
		ItemStack result = super.finishUsingItem(stack, level, entity);
		if (level instanceof ServerLevel serverLevel && entity instanceof ServerPlayer player) {
			player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 20 * 30, 1));
			player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 30, 1));
			player.sendSystemMessage(Component.literal("【大結果】你吞下了大結果。然後呢？沒有然後了。")
					.withStyle(ChatFormatting.GOLD));
			player.sendOverlayMessage(Component.literal("大結果已消化（大概）").withStyle(ChatFormatting.GOLD));
			serverLevel.sendParticles(ParticleTypes.TOTEM_OF_UNDYING, player.getX(), player.getY() + 1.0, player.getZ(),
					30, 0.5, 0.7, 0.5, 0.15);
			serverLevel.playSound(null, player.blockPosition(), SoundEvents.EXPERIENCE_ORB_PICKUP,
					SoundSource.PLAYERS, 1.0F, 0.8F);
		}
		return result;
	}

	@Override
	public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, EquipmentSlot slot) {
		if (entity instanceof ServerPlayer player && level.getGameTime() % 200L == 0L && level.getRandom().nextInt(4) == 0) {
			player.sendOverlayMessage(Component.literal("你拿到了大結果，然後呢？").withStyle(ChatFormatting.GOLD));
		}
	}
}