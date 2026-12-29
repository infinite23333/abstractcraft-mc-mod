package com.abstractcraft.registry;

import com.abstractcraft.AbstractCraft;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModCreativeTabs {
	public static final ResourceKey<CreativeModeTab> ABSTRACT_TAB_KEY = ResourceKey.create(
			Registries.CREATIVE_MODE_TAB, AbstractCraft.id("abstract"));

	public static final CreativeModeTab ABSTRACT_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ABSTRACT_TAB_KEY,
			FabricCreativeModeTab.builder()
					.title(Component.translatable("itemGroup.abstractcraft.abstract"))
					.icon(() -> new ItemStack(ModItems.TOKEN))
					.displayItems((parameters, output) -> ModItems.allItems().forEach(output::accept))
					.build());

	private ModCreativeTabs() {
	}

	public static void initialize() {
	}
}