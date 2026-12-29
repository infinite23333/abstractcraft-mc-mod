package com.abstractcraft.item;

import net.minecraft.ChatFormatting;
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
 * NPC 證書：證明你是一個合法的 NPC。
 */
public class NpcCertificateItem extends Item {
	public NpcCertificateItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (player.getCooldowns().isOnCooldown(stack)) {
			return InteractionResult.PASS;
		}
		if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
			serverPlayer.sendSystemMessage(Component.literal("【NPC 證書】茲證明 " + serverPlayer.getName().getString()
					+ " 為本伺服器合法註冊之 NPC。").withStyle(ChatFormatting.GRAY));
			serverPlayer.sendSystemMessage(Component.literal("有效期限：直到你做出一個大結果。（也就是永遠）")
					.withStyle(ChatFormatting.DARK_GRAY));
			serverPlayer.sendOverlayMessage(Component.literal("你被評為 NPC。恭喜（？）").withStyle(ChatFormatting.GRAY));
			serverPlayer.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0));
			serverLevel.playSound(null, serverPlayer.blockPosition(), SoundEvents.VILLAGER_NO,
					SoundSource.PLAYERS, 1.0F, 1.0F);
			serverPlayer.getCooldowns().addCooldown(stack, 60);
		}
		return InteractionResult.SUCCESS;
	}
}