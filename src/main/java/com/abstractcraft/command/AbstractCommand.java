package com.abstractcraft.command;

import com.abstractcraft.AbstractLogic;
import com.abstractcraft.registry.ModEffects;
import com.abstractcraft.registry.ModItems;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public final class AbstractCommand {
	private AbstractCommand() {
	}

	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("abstract")
				.then(Commands.literal("judge").executes(ctx -> judge(ctx.getSource())))
				.then(Commands.literal("handcraft").executes(ctx -> handcraft(ctx.getSource())))
				.then(Commands.literal("selflove").executes(ctx -> selfLove(ctx.getSource())))
				.then(Commands.literal("status").executes(ctx -> status(ctx.getSource())))
				.then(Commands.literal("slogan").executes(ctx -> slogan(ctx.getSource())))
				.then(Commands.literal("summon").executes(ctx -> summon(ctx.getSource())))
		);
	}

	private static int judge(CommandSourceStack source) throws CommandSyntaxException {
		ServerPlayer player = source.getPlayerOrException();
		HitResult hit = net.minecraft.world.entity.projectile.ProjectileUtil.getHitResultOnViewVector(
				player, entity -> !entity.isSpectator() && entity.isPickable(), 12.0);
		if (!(hit instanceof EntityHitResult entityHit)) {
			source.sendFailure(Component.literal("【抽象評審】你什麼都沒瞄準到。請對著一個實體再說一次。"));
			return 0;
		}

		Entity target = entityHit.getEntity();
		AbstractLogic.Rating rating = AbstractLogic.rate(target, player.getRandom());
		Component msg = Component.literal("【抽象評審】" + target.getName().getString() + " → "
				+ rating.label() + "（" + rating.tier() + "）：" + rating.comment()).withStyle(rating.color());
		source.sendSuccess(() -> msg, false);

		if (target instanceof ServerPlayer targetPlayer && targetPlayer != player
				&& player.level() instanceof ServerLevel serverLevel) {
			AbstractLogic.broadcast(serverLevel,
					"【抽象評審】" + targetPlayer.getName().getString() + " 被 " + player.getName().getString()
							+ " 評為：" + rating.label() + "（" + rating.tier() + "）",
					rating.color());
		}
		return 1;
	}

	private static int handcraft(CommandSourceStack source) throws CommandSyntaxException {
		ServerPlayer player = source.getPlayerOrException();
		AbstractLogic.handcraft(player, new ItemStack(ModItems.TOKEN));
		return 1;
	}

	private static int selfLove(CommandSourceStack source) throws CommandSyntaxException {
		ServerPlayer player = source.getPlayerOrException();
		player.heal(8.0F);
		player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 1));
		player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 200, 0));
		player.addEffect(new MobEffectInstance(ModEffects.ABSTRACT, 100, 0));
		source.sendSuccess(() -> Component.literal("【愛你老己】愛你老己，老己也愛你。").withStyle(ChatFormatting.LIGHT_PURPLE), false);
		return 1;
	}

	private static int status(CommandSourceStack source) throws CommandSyntaxException {
		ServerPlayer player = source.getPlayerOrException();
		int index = Math.floorMod(player.getUUID().hashCode(), 101);
		source.sendSuccess(() -> Component.literal("【抽象指數】" + player.getName().getString() + "：" + index
				+ "%（此數據毫無科學依據，但非常抽象）").withStyle(ChatFormatting.LIGHT_PURPLE), false);
		return 1;
	}

	private static int slogan(CommandSourceStack source) {
		ServerLevel level = source.getLevel();
		String line = AbstractLogic.SLOGANS[level.getRandom().nextInt(AbstractLogic.SLOGANS.length)];
		source.sendSuccess(() -> Component.literal("【抽象語錄】" + line).withStyle(ChatFormatting.GOLD), false);
		return 1;
	}

	private static int summon(CommandSourceStack source) throws CommandSyntaxException {
		ServerPlayer player = source.getPlayerOrException();
		if (!(player.level() instanceof ServerLevel serverLevel)) {
			return 0;
		}
		var employee = AbstractLogic.spawnDigitalEmployee(serverLevel, player.blockPosition());
		if (employee == null) {
			source.sendFailure(Component.literal("【一人公司】員工人數已達上限（5 人），請先開除幾位。"));
			return 0;
		}
		source.sendSuccess(() -> Component.literal("【一人公司】已錄取一名數字員工。祝你管理愉快。")
				.withStyle(ChatFormatting.AQUA), false);
		return 1;
	}
}