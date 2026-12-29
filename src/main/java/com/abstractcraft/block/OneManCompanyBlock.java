package com.abstractcraft.block;

import com.abstractcraft.AbstractLogic;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * 一人公司：右鍵招募一名數字員工（最多 5 名）。全員到齊，也就是你一個人。
 */
public class OneManCompanyBlock extends Block {
	public OneManCompanyBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
		super.onPlace(state, level, pos, oldState, movedByPiston);
		if (level instanceof ServerLevel serverLevel && oldState.getBlock() != this) {
			AbstractLogic.notifyNearby(serverLevel, pos,
					"【一人公司】公司已註冊。法定代表人：你。員工：待招聘。",
					ChatFormatting.AQUA, 16.0);
		}
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		if (level.isClientSide()) {
			return InteractionResult.SUCCESS;
		}
		if (!(level instanceof ServerLevel serverLevel) || !(player instanceof ServerPlayer serverPlayer)) {
			return InteractionResult.PASS;
		}

		Villager employee = AbstractLogic.spawnDigitalEmployee(serverLevel, pos.above());
		if (employee != null) {
			serverPlayer.sendSystemMessage(Component.literal(
					"【一人公司】數字員工已入職。面試？不存在的，你才是自己的面試官。").withStyle(ChatFormatting.AQUA));
			serverPlayer.sendOverlayMessage(Component.literal("員工 +1，老板還是你。").withStyle(ChatFormatting.AQUA));
		} else {
			serverPlayer.sendSystemMessage(Component.literal(
					"【一人公司】員工人數已達上限（5 人）。再招就要上市了。").withStyle(ChatFormatting.GRAY));
			serverPlayer.sendOverlayMessage(Component.literal("公司已經很扁平了。").withStyle(ChatFormatting.GRAY));
		}
		return InteractionResult.SUCCESS;
	}
}