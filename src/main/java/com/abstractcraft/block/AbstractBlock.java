package com.abstractcraft.block;

import com.abstractcraft.AbstractLogic;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/**
 * 抽象方塊：破壞時，周圍的方塊會隨機變成其他方塊。世界從此更抽象了一點。
 */
public class AbstractBlock extends Block {
	private static final Block[] PALETTE = {
			Blocks.DIAMOND_BLOCK, Blocks.GOLD_BLOCK, Blocks.EMERALD_BLOCK, Blocks.LAPIS_BLOCK,
			Blocks.IRON_BLOCK, Blocks.REDSTONE_BLOCK, Blocks.QUARTZ_BLOCK, Blocks.PURPUR_BLOCK,
			Blocks.PRISMARINE, Blocks.COAL_BLOCK, Blocks.MELON, Blocks.PUMPKIN,
			Blocks.SLIME_BLOCK, Blocks.HONEY_BLOCK, Blocks.SCULK, Blocks.CAKE,
			Blocks.BOOKSHELF, Blocks.CRAFTING_TABLE, Blocks.MAGMA_BLOCK, Blocks.SHROOMLIGHT,
			Blocks.NOTE_BLOCK, Blocks.JUKEBOX, Blocks.OAK_PLANKS, Blocks.COBBLESTONE,
			Blocks.STONE, Blocks.ICE, Blocks.OBSIDIAN, Blocks.SPONGE,
			Blocks.HAY_BLOCK, Blocks.JACK_O_LANTERN
	};

	public AbstractBlock(Properties properties) {
		super(properties);
	}

	@Override
	public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
		if (level instanceof ServerLevel serverLevel) {
			abstractifyNeighbors(serverLevel, pos);
		}
		return super.playerWillDestroy(level, pos, state, player);
	}

	private void abstractifyNeighbors(ServerLevel level, BlockPos pos) {
		int changed = 0;
		for (int attempt = 0; attempt < 12 && changed < 5; attempt++) {
			BlockPos target = pos.offset(level.getRandom().nextInt(3) - 1,
					level.getRandom().nextInt(3) - 1, level.getRandom().nextInt(3) - 1);
			if (target.equals(pos)) {
				continue;
			}

			BlockState current = level.getBlockState(target);
			if (current.isAir() || current.hasBlockEntity() || !current.getFluidState().isEmpty()) {
				continue;
			}
			if (current.getDestroySpeed(level, target) < 0.0F) {
				continue;
			}

			Block replacement = PALETTE[level.getRandom().nextInt(PALETTE.length)];
			level.setBlock(target, replacement.defaultBlockState(), 3);
			level.sendParticles(ParticleTypes.ENCHANT, target.getX() + 0.5, target.getY() + 0.5,
					target.getZ() + 0.5, 8, 0.3, 0.3, 0.3, 0.1);
			changed++;
		}

		level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.BLOCKS, 1.0F, 0.5F);
		AbstractLogic.notifyNearby(level, pos,
				"【抽象方塊】方塊碎了，周圍的世界也變得抽象了一點（" + changed + " 個方塊被抽象化）。",
				ChatFormatting.LIGHT_PURPLE, 16.0);
	}
}