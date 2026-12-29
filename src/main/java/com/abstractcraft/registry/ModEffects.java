package com.abstractcraft.registry;

import com.abstractcraft.AbstractCraft;
import com.abstractcraft.effect.AbstractEffect;
import com.abstractcraft.effect.NotHeartburnEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;

public final class ModEffects {
	public static final ResourceKey<MobEffect> NOT_HEARTBURN_KEY = ResourceKey.create(Registries.MOB_EFFECT, AbstractCraft.id("not_heartburn"));
	public static final ResourceKey<MobEffect> ABSTRACT_KEY = ResourceKey.create(Registries.MOB_EFFECT, AbstractCraft.id("abstract"));

	public static final Holder<MobEffect> NOT_HEARTBURN = Registry.registerForHolder(
			BuiltInRegistries.MOB_EFFECT, NOT_HEARTBURN_KEY, new NotHeartburnEffect());
	public static final Holder<MobEffect> ABSTRACT = Registry.registerForHolder(
			BuiltInRegistries.MOB_EFFECT, ABSTRACT_KEY, new AbstractEffect());

	private ModEffects() {
	}

	public static void initialize() {
	}
}