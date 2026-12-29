package com.abstractcraft.registry;

import com.abstractcraft.AbstractCraft;
import com.abstractcraft.item.AbstractifierItem;
import com.abstractcraft.item.BigResultItem;
import com.abstractcraft.item.BigSleepItem;
import com.abstractcraft.item.GimmickFoodItem;
import com.abstractcraft.item.NpcCertificateItem;
import com.abstractcraft.item.OpenBoxItem;
import com.abstractcraft.item.SelfLoveItem;
import com.abstractcraft.item.ShortDramaItem;
import com.abstractcraft.item.TokenItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public final class ModItems {
	public static final Item TOKEN = Registry.register(BuiltInRegistries.ITEM, key("token"),
			new TokenItem(props("token").stacksTo(64)));

	public static final Item BIG_RESULT = Registry.register(BuiltInRegistries.ITEM, key("big_result"),
			new BigResultItem(props("big_result").stacksTo(16).food(new FoodProperties(20, 1.0F, true))));

	public static final Item NOT_HEARTBURN_LATIAO = Registry.register(BuiltInRegistries.ITEM, key("not_heartburn_latiao"),
			new GimmickFoodItem(props("not_heartburn_latiao").stacksTo(64).food(new FoodProperties(5, 0.6F, true)),
					GimmickFoodItem.Kind.NOT_HEARTBURN));

	public static final Item BIG_WATER = Registry.register(BuiltInRegistries.ITEM, key("big_water"),
			new GimmickFoodItem(props("big_water").stacksTo(16).food(new FoodProperties(2, 0.2F, true)),
					GimmickFoodItem.Kind.BIG_WATER));

	public static final Item BIG_SLEEP = Registry.register(BuiltInRegistries.ITEM, key("big_sleep"),
			new BigSleepItem(props("big_sleep").stacksTo(1)));

	public static final Item THIN_MUSCLE = Registry.register(BuiltInRegistries.ITEM, key("thin_muscle"),
			new GimmickFoodItem(props("thin_muscle").stacksTo(64).food(new FoodProperties(3, 0.5F, true)),
					GimmickFoodItem.Kind.THIN_MUSCLE));

	public static final Item SELF_LOVE = Registry.register(BuiltInRegistries.ITEM, key("self_love"),
			new SelfLoveItem(props("self_love").stacksTo(1)));

	public static final Item ABSTRACTIFIER = Registry.register(BuiltInRegistries.ITEM, key("abstractifier"),
			new AbstractifierItem(props("abstractifier").stacksTo(1)));

	public static final Item SHORT_DRAMA = Registry.register(BuiltInRegistries.ITEM, key("short_drama"),
			new ShortDramaItem(props("short_drama").stacksTo(1)));

	public static final Item OPEN_BOX = Registry.register(BuiltInRegistries.ITEM, key("open_box"),
			new OpenBoxItem(props("open_box").stacksTo(16)));

	public static final Item NPC_CERTIFICATE = Registry.register(BuiltInRegistries.ITEM, key("npc_certificate"),
			new NpcCertificateItem(props("npc_certificate").stacksTo(16)));

	public static final Item ONE_MAN_COMPANY = Registry.register(BuiltInRegistries.ITEM, key("one_man_company"),
			new BlockItem(ModBlocks.ONE_MAN_COMPANY, props("one_man_company").useBlockDescriptionPrefix().stacksTo(64)));

	public static final Item TOKEN_BLOCK = Registry.register(BuiltInRegistries.ITEM, key("token_block"),
			new BlockItem(ModBlocks.TOKEN_BLOCK, props("token_block").useBlockDescriptionPrefix().stacksTo(64)));

	public static final Item BIG_RESULT_BLOCK = Registry.register(BuiltInRegistries.ITEM, key("big_result_block"),
			new BlockItem(ModBlocks.BIG_RESULT_BLOCK, props("big_result_block").useBlockDescriptionPrefix().stacksTo(64)));

	public static final Item ABSTRACT_BLOCK = Registry.register(BuiltInRegistries.ITEM, key("abstract_block"),
			new BlockItem(ModBlocks.ABSTRACT_BLOCK, props("abstract_block").useBlockDescriptionPrefix().stacksTo(64)));

	private ModItems() {
	}

	private static ResourceKey<Item> key(String name) {
		return ResourceKey.create(Registries.ITEM, AbstractCraft.id(name));
	}

	private static Item.Properties props(String name) {
		return new Item.Properties().setId(key(name));
	}

	public static List<Item> allItems() {
		return List.of(
				TOKEN, BIG_RESULT, NOT_HEARTBURN_LATIAO, BIG_WATER, BIG_SLEEP, THIN_MUSCLE,
				SELF_LOVE, ABSTRACTIFIER, SHORT_DRAMA, OPEN_BOX, NPC_CERTIFICATE,
				ONE_MAN_COMPANY, TOKEN_BLOCK, BIG_RESULT_BLOCK, ABSTRACT_BLOCK
		);
	}

	public static List<ItemStack> displayStacks() {
		return allItems().stream().map(ItemStack::new).toList();
	}

	public static void initialize() {
	}
}