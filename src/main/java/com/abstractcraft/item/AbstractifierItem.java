package com.abstractcraft.item;

import com.abstractcraft.AbstractLogic;
import com.abstractcraft.registry.ModEffects;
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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * 抽象化器：把生物的名字與氣質一起抽象化。
 */
public class AbstractifierItem extends Item {
	public AbstractifierItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
		if (!(player.level() instanceof ServerLevel level) || !(player instanceof ServerPlayer serverPlayer)) {
			return InteractionResult.SUCCESS;
		}
		if (serverPlayer.getCooldowns().isOnCooldown(stack)) {
			return InteractionResult.PASS;
		}

		String originalName = target.getName().getString();
		String abstractName = AbstractLogic.ABSTRACT_NAMES[level.getRandom().nextInt(AbstractLogic.ABSTRACT_NAMES.length)];
		target.setCustomName(Component.literal(abstractName).withStyle(ChatFormatting.LIGHT_PURPLE));
		target.setCustomNameVisible(true);
		target.addEffect(new MobEffectInstance(ModEffects.ABSTRACT, 20 * 15, 0));

		serverPlayer.sendSystemMessage(Component.literal("【抽象化】" + originalName + " 已被抽象化為「" + abstractName + "」。")
				.withStyle(ChatFormatting.LIGHT_PURPLE));
		serverPlayer.sendOverlayMessage(Component.literal("抽象指數 +" + (level.getRandom().nextInt(90) + 10) + "%")
				.withStyle(ChatFormatting.LIGHT_PURPLE));
		level.sendParticles(ParticleTypes.ENCHANT, target.getX(), target.getY() + 1.0, target.getZ(),
				40, 0.6, 0.8, 0.6, 0.2);
		level.playSound(null, target.blockPosition(), SoundEvents.AMETHYST_BLOCK_RESONATE,
				SoundSource.PLAYERS, 1.0F, 0.6F);
		serverPlayer.getCooldowns().addCooldown(stack, 30);
		return InteractionResult.SUCCESS;
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		if (level instanceof ServerLevel && player instanceof ServerPlayer serverPlayer) {
			serverPlayer.sendSystemMessage(Component.literal("【抽象化器】對著一隻生物右鍵，把牠變成抽象本體。")
					.withStyle(ChatFormatting.GRAY));
		}
		return InteractionResult.SUCCESS;
	}
}