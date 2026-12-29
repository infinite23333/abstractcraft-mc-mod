package com.abstractcraft.item;

import com.abstractcraft.AbstractLogic;
import com.abstractcraft.registry.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * 開箱：家人們，中國購物開箱！抽到什麼全看命。
 */
public class OpenBoxItem extends Item {
	public OpenBoxItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (player.getCooldowns().isOnCooldown(stack)) {
			return InteractionResult.PASS;
		}
		if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
			if (!serverPlayer.isCreative()) {
				stack.shrink(1);
			}
			serverPlayer.sendSystemMessage(Component.literal("📦 家人們，中國購物開箱！").withStyle(ChatFormatting.GOLD));

			int rolls = 1 + serverLevel.getRandom().nextInt(3);
			for (int i = 0; i < rolls; i++) {
				Item lootItem = AbstractLogic.randomBoxLoot(serverLevel.getRandom());
				int count;
				if (lootItem == ModItems.BIG_RESULT) {
					count = 1;
				} else if (lootItem == ModItems.TOKEN) {
					count = 1 + serverLevel.getRandom().nextInt(4);
				} else {
					count = 1 + serverLevel.getRandom().nextInt(3);
				}

				ItemStack loot = new ItemStack(lootItem, count);
				String lootName = loot.getHoverName().getString();
				AbstractLogic.give(serverPlayer, loot);
				serverPlayer.sendSystemMessage(Component.literal("  ➤ 開出了 " + lootName + " x" + count)
						.withStyle(ChatFormatting.WHITE));

				if (lootItem == ModItems.BIG_RESULT) {
					serverPlayer.sendSystemMessage(Component.literal("  ？！家人們，竟然開出了大結果！！！")
							.withStyle(ChatFormatting.LIGHT_PURPLE));
					serverLevel.playSound(null, serverPlayer.blockPosition(), SoundEvents.VILLAGER_YES,
							SoundSource.PLAYERS, 1.0F, 0.7F);
				}
			}

			serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER,
					serverPlayer.getX(), serverPlayer.getY() + 1.0, serverPlayer.getZ(), 20, 0.5, 0.5, 0.5, 0.1);
			serverLevel.playSound(null, serverPlayer.blockPosition(), SoundEvents.EXPERIENCE_ORB_PICKUP,
					SoundSource.PLAYERS, 1.0F, 1.4F);
			serverPlayer.getCooldowns().addCooldown(stack, 10);
		}
		return InteractionResult.SUCCESS;
	}
}