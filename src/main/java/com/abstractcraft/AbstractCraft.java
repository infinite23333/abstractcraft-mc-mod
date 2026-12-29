package com.abstractcraft;

import com.abstractcraft.command.AbstractCommand;
import com.abstractcraft.registry.ModBlocks;
import com.abstractcraft.registry.ModCreativeTabs;
import com.abstractcraft.registry.ModEffects;
import com.abstractcraft.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AbstractCraft implements ModInitializer {
	public static final String MOD_ID = "abstractcraft";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		ModEffects.initialize();
		ModBlocks.initialize();
		ModItems.initialize();
		ModCreativeTabs.initialize();

		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> AbstractCommand.register(dispatcher));
		ServerLivingEntityEvents.AFTER_DEATH.register(AbstractCraft::onLivingDeath);
		ServerTickEvents.END_LEVEL_TICK.register(level -> {
			AbstractLogic.employeeTick(level);
			AbstractLogic.newsTick(level);
		});

		LOGGER.info("抽象詞元已載入：萬物皆可抽象，包含這個世界。");
	}

	private static void onLivingDeath(LivingEntity entity, DamageSource source) {
		if (!(entity.level() instanceof ServerLevel level)) {
			return;
		}

		if (entity instanceof ServerPlayer dead) {
			AbstractLogic.broadcast(level,
					"【抽象評審】" + dead.getName().getString() + " 倒下了，評級：NPC（因為死了）。",
					ChatFormatting.GRAY);
			return;
		}

		if (!(source.getEntity() instanceof ServerPlayer killer)) {
			return;
		}

		if (entity.entityTags().contains(AbstractLogic.DIGITAL_EMPLOYEE_TAG)) {
			killer.sendSystemMessage(Component.literal("💼 數字員工已離職。N+1 賠償：1 個詞元。").withStyle(ChatFormatting.AQUA));
			AbstractLogic.give(killer, new ItemStack(ModItems.TOKEN));
			return;
		}

		AbstractLogic.Rating rating = AbstractLogic.rate(entity, killer.getRandom());
		killer.sendSystemMessage(Component.literal("【抽象評審】你擊殺了 " + entity.getName().getString()
				+ "，評級：" + rating.label() + "（" + rating.tier() + "）— " + rating.comment())
				.withStyle(rating.color()));
		AbstractLogic.give(killer, new ItemStack(ModItems.TOKEN));

		if (rating.label().equals("夯爆了")) {
			AbstractLogic.give(killer, new ItemStack(ModItems.TOKEN, 2));
			killer.sendOverlayMessage(Component.literal("夯爆了！額外獲得 2 個詞元。").withStyle(ChatFormatting.GOLD));
		} else if (rating.label().equals("拉完了") && killer.getRandom().nextInt(4) == 0) {
			killer.sendOverlayMessage(Component.literal("拉完了……連評審都看不下去了。").withStyle(ChatFormatting.RED));
		}

		if (killer.getRandom().nextInt(25) == 0) {
			AbstractLogic.give(killer, new ItemStack(ModItems.BIG_RESULT));
			AbstractLogic.broadcast(level,
					"【抽象快訊】" + killer.getName().getString() + " 從 " + entity.getName().getString()
							+ " 身上摸到了一個大結果。然後呢？",
					ChatFormatting.GOLD);
		}
	}
}