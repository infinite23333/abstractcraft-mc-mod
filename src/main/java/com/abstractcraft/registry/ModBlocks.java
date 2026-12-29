package com.abstractcraft.registry;

import com.abstractcraft.AbstractCraft;
import com.abstractcraft.block.AbstractBlock;
import com.abstractcraft.block.OneManCompanyBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModBlocks {
	public static final ResourceKey<Block> ONE_MAN_COMPANY_KEY = key("one_man_company");
	public static final ResourceKey<Block> TOKEN_BLOCK_KEY = key("token_block");
	public static final ResourceKey<Block> BIG_RESULT_BLOCK_KEY = key("big_result_block");
	public static final ResourceKey<Block> ABSTRACT_BLOCK_KEY = key("abstract_block");

	public static final Block ONE_MAN_COMPANY = Registry.register(BuiltInRegistries.BLOCK, ONE_MAN_COMPANY_KEY,
			new OneManCompanyBlock(BlockBehaviour.Properties.of().setId(ONE_MAN_COMPANY_KEY).strength(2.0F)));
	public static final Block TOKEN_BLOCK = Registry.register(BuiltInRegistries.BLOCK, TOKEN_BLOCK_KEY,
			new Block(BlockBehaviour.Properties.of().setId(TOKEN_BLOCK_KEY).strength(2.0F)));
	public static final Block BIG_RESULT_BLOCK = Registry.register(BuiltInRegistries.BLOCK, BIG_RESULT_BLOCK_KEY,
			new Block(BlockBehaviour.Properties.of().setId(BIG_RESULT_BLOCK_KEY).strength(3.0F).lightLevel(state -> 15)));
	public static final Block ABSTRACT_BLOCK = Registry.register(BuiltInRegistries.BLOCK, ABSTRACT_BLOCK_KEY,
			new AbstractBlock(BlockBehaviour.Properties.of().setId(ABSTRACT_BLOCK_KEY).strength(1.5F)));

	private ModBlocks() {
	}

	private static ResourceKey<Block> key(String name) {
		return ResourceKey.create(Registries.BLOCK, AbstractCraft.id(name));
	}

	public static void initialize() {
	}
}