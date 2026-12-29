package com.abstractcraft.client;

import com.abstractcraft.registry.ModItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class AbstractCraftClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ItemTooltipCallback.EVENT.register((stack, context, flag, lines) -> addTooltips(stack, lines));
	}

	private static void addTooltips(ItemStack stack, List<Component> lines) {
		Item item = stack.getItem();

		if (item == ModItems.TOKEN) {
			add(lines, "右鍵：手搓。50% 沒事、25% 大結果、15% 詞元通膨、7% NPC 證書、3% 暴擊。", ChatFormatting.GRAY);
		} else if (item == ModItems.BIG_RESULT) {
			add(lines, "可食用。吞下去，然後呢？沒有然後了。", ChatFormatting.GOLD);
		} else if (item == ModItems.NOT_HEARTBURN_LATIAO) {
			add(lines, "吃下後獲得「不燒心」：免疫火焰，還會在岩漿裡往上飄。", ChatFormatting.RED);
		} else if (item == ModItems.BIG_WATER) {
			add(lines, "喝下後獲得大水之力：水下呼吸＋移動加速。", ChatFormatting.AQUA);
		} else if (item == ModItems.BIG_SLEEP) {
			add(lines, "右鍵：睡大覺。短暫失明與緩慢，但醒來神清氣爽。", ChatFormatting.BLUE);
		} else if (item == ModItems.THIN_MUSCLE) {
			add(lines, "吃下後獲得速度與力量。但你真的有薄肌嗎？", ChatFormatting.GREEN);
		} else if (item == ModItems.SELF_LOVE) {
			add(lines, "右鍵：愛你老己。治療自己，並獲得一點自我肯定。", ChatFormatting.LIGHT_PURPLE);
		} else if (item == ModItems.ABSTRACTIFIER) {
			add(lines, "對生物右鍵：把牠的名字與氣質一起抽象化。", ChatFormatting.LIGHT_PURPLE);
		} else if (item == ModItems.SHORT_DRAMA) {
			add(lines, "右鍵：播放一齣 3 秒鐘的霸總短劇，附近生物也會一起變抽象。", ChatFormatting.YELLOW);
		} else if (item == ModItems.OPEN_BOX) {
			add(lines, "右鍵：家人們，中國購物開箱！抽到什麼全看命。", ChatFormatting.GOLD);
		} else if (item == ModItems.NPC_CERTIFICATE) {
			add(lines, "右鍵：領取你的 NPC 認證。有效期限：永遠。", ChatFormatting.GRAY);
		} else if (item == ModItems.ONE_MAN_COMPANY) {
			add(lines, "右鍵：招募一名數字員工（最多 5 名）。", ChatFormatting.AQUA);
		} else if (item == ModItems.TOKEN_BLOCK) {
			add(lines, "9 個詞元壓縮而成，可拆回 9 個詞元。", ChatFormatting.YELLOW);
		} else if (item == ModItems.BIG_RESULT_BLOCK) {
			add(lines, "大結果的紀念碑。它會發光，但不會告訴你然後呢。", ChatFormatting.GOLD);
		} else if (item == ModItems.ABSTRACT_BLOCK) {
			add(lines, "破壞時會把周圍方塊一起抽象化。請小心使用。", ChatFormatting.LIGHT_PURPLE);
		}
	}

	private static void add(List<Component> lines, String text, ChatFormatting color) {
		lines.add(Component.literal(text).withStyle(color));
	}
}