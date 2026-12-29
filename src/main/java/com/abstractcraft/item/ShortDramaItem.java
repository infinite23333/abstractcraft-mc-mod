package com.abstractcraft.item;

import com.abstractcraft.AbstractLogic;
import com.abstractcraft.registry.ModEffects;
import net.minecraft.ChatFormatting;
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

import java.util.List;

/**
 * 短劇：3 秒一集，反轉 100 次，霸總永遠在搶別人的存檔。
 */
public class ShortDramaItem extends Item {
	public ShortDramaItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (player.getCooldowns().isOnCooldown(stack)) {
			return InteractionResult.PASS;
		}
		if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
			String[] script = AbstractLogic.DRAMAS[serverLevel.getRandom().nextInt(AbstractLogic.DRAMAS.length)];
			serverPlayer.sendSystemMessage(Component.literal("📺 短劇播放中……（獨家贊助：一人公司）")
					.withStyle(ChatFormatting.GOLD));
			for (String line : script) {
				serverPlayer.sendSystemMessage(Component.literal(line).withStyle(ChatFormatting.WHITE));
			}
			serverPlayer.sendOverlayMessage(Component.literal("本劇已完結，用時 3 秒。").withStyle(ChatFormatting.YELLOW));

			List<LivingEntity> viewers = serverLevel.getEntitiesOfClass(LivingEntity.class,
					serverPlayer.getBoundingBox().inflate(8.0), e -> !(e instanceof Player));
			for (LivingEntity viewer : viewers) {
				viewer.addEffect(new MobEffectInstance(ModEffects.ABSTRACT, 100, 0));
			}

			serverLevel.playSound(null, serverPlayer.blockPosition(), SoundEvents.NOTE_BLOCK_BELL.value(),
					SoundSource.PLAYERS, 1.0F, 1.2F);
			serverPlayer.getCooldowns().addCooldown(stack, 200);
		}
		return InteractionResult.SUCCESS;
	}
}