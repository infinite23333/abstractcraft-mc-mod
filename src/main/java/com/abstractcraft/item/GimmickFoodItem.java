package com.abstractcraft.item;

import com.abstractcraft.registry.ModEffects;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * 2026 流行語三連發：不燒心、喝大水、練薄肌。
 */
public class GimmickFoodItem extends Item {
	public enum Kind {
		NOT_HEARTBURN,
		BIG_WATER,
		THIN_MUSCLE
	}

	private final Kind kind;

	public GimmickFoodItem(Properties properties, Kind kind) {
		super(properties);
		this.kind = kind;
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
		ItemStack result = super.finishUsingItem(stack, level, entity);
		if (level instanceof ServerLevel serverLevel && entity instanceof ServerPlayer player) {
			switch (kind) {
				case NOT_HEARTBURN -> {
					player.addEffect(new MobEffectInstance(ModEffects.NOT_HEARTBURN, 20 * 60, 0));
					player.clearFire();
					player.sendSystemMessage(Component.literal("【不燒心】辣條下肚，火氣全無。你現在是真的不燒心。")
							.withStyle(ChatFormatting.RED));
					serverLevel.sendParticles(ParticleTypes.SOUL_FIRE_FLAME,
							player.getX(), player.getY() + 1.0, player.getZ(), 15, 0.4, 0.5, 0.4, 0.05);
				}
				case BIG_WATER -> {
					player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 20 * 30, 0));
					player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 30, 0));
					player.sendSystemMessage(Component.literal("【喝大水】咕嚕咕嚕。你喝了 16 公升大水，感覺整個人都水水的。")
							.withStyle(ChatFormatting.AQUA));
					serverLevel.playSound(null, player.blockPosition(), SoundEvents.PLAYER_BURP,
							SoundSource.PLAYERS, 1.0F, 0.9F);
				}
				case THIN_MUSCLE -> {
					player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 30, 1));
					player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 20 * 30, 0));
					player.sendSystemMessage(Component.literal("【練薄肌】線條出來了！但你的背包好像變薄了？（並沒有）")
							.withStyle(ChatFormatting.GREEN));
					serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER,
							player.getX(), player.getY() + 1.0, player.getZ(), 12, 0.4, 0.5, 0.4, 0.05);
				}
			}
		}
		return result;
	}
}