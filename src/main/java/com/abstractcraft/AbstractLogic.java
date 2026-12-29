package com.abstractcraft;

import com.abstractcraft.registry.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;

import java.util.List;

/**
 * 抽象的腦袋：所有梗、評分、台詞與世界規則都集中在這裡。
 */
public final class AbstractLogic {
	private AbstractLogic() {
	}

	public static final String DIGITAL_EMPLOYEE_TAG = "abstractcraft.digital_employee";

	public static final String[] ABSTRACT_NAMES = {
			"詞元", "大結果", "夯", "NPC", "拉完了", "A8", "A9", "抽象本體",
			"短劇主角", "數字員工", "一人公司", "不燒心", "薄肌", "大水", "老己"
	};

	public static final String[] EMPLOYEE_LINES = {
			"收到。",
			"好的，已同步。",
			"這個需求我們拉齊一下顆粒度。",
			"我拉個群，會後對齊。",
			"結論：先拉齊認知。",
			"我已經把問題升級給老板了。",
			"這個月的 OKR 是：活著。",
			"N+1 是什麼？能吃嗎？",
			"不是，我不會，但我可以學。",
			"我這邊建議先手搓一個大結果。",
			"老板，你踩到我了。",
			"請問五險一金可以用詞元結算嗎？",
			"我沒有摸魚，我在等詞元到帳。",
			"這個鍋我不背，我是數字員工。",
			"已讀，不回。",
			"我感覺這個項目很抽象。",
			"一人公司，全員加班。"
	};

	public static final String[] SLOGANS = {
			"今天你手搓了嗎？",
			"不燒心，所以不燒。",
			"愛你老己，從一顆詞元開始。",
			"喝大水，睡大覺，練薄肌，拿大結果。",
			"你被評為 NPC，但你依然可以閃閃發光。",
			"一人公司，全員到齊。",
			"家人們，中國購物開箱！",
			"短劇三分鐘，反轉一百次。",
			"夯爆了！拉完了！NPC！",
			"詞元不是萬能的，但沒有詞元是萬萬不能的。",
			"A8 靠努力，A9 靠做夢。",
			"抽象不是一種風格，是一種生存方式。",
			"大結果已經在路上，大概吧。",
			"不燒心辣條，火屬性生物都說好。",
			"中國人能飛，抽象也能飛。",
			"China+：把抽象帶到全世界。",
			"本伺服器是抽象友好型。",
			"別人是 A9，我是抽象。",
			"新大眾文藝：手搓一行抽象語錄。"
	};

	public static final String[] ABSTRACT_WORDS = {
			"抽象", "詞元", "夯", "拉", "NPC", "大結果", "顆粒度", "對齊", "賦能", "閉環", "抓手", "組合拳", "頂層設計", "方法論"
	};

	public static final String[] NEWS_LINES = {
			"【抽象日報】今日詞元匯率：1 大結果 = 0.87 個大結果。",
			"【抽象日報】某玩家聲稱已練出薄肌，經查詢只是餓瘦了。",
			"【抽象日報】一人公司宣布完成 A9 輪融資，投資人是老板自己。",
			"【抽象日報】科學家發現：睡前喝大水再睡大覺，醒來還是很抽象。",
			"【抽象日報】昨晚短劇收視率爆表，結局是主角其實是數字員工。",
			"【抽象日報】伺服器抽象指數上升 3.14%，建議多手搓。",
			"【抽象日報】NPC 協會抗議：請不要再把「拉完了」當成問候語。",
			"【抽象日報】不燒心辣條銷量第一，火屬性生物表示情緒穩定。",
			"【抽象日報】A9 富豪榜出爐，榜首仍然是那個賣詞元的。",
			"【抽象日報】短劇協會宣布：每集不得超過 3 秒，否則算長劇。"
	};

	public static final String[][] DRAMAS = {
			{
					"《重生之我在麥塊手搓詞元》",
					"第 1 集：重生。",
					"霸總：這塊地，我要了。",
					"主角：可這是我的單人存檔。",
					"（全劇終）"
			},
			{
					"《帶球跑後我成了大結果》",
					"女主：我懷了你的大結果。",
					"男主：不，那是我的詞元。",
					"（本劇由一人公司獨家贊助）"
			},
			{
					"《戰神歸來之我是數字員工》",
					"老板：你被優化了。",
					"戰神：我本來就是 NPC。",
					"（全劇終）"
			},
			{
					"《A9 的誘惑》",
					"窮小子：我只有 A8。",
					"女主：沒關係，我愛的是你的大結果。",
					"（全劇終）"
			},
			{
					"《抽象王座》",
					"旁白：他來了，他帶著詞元來了。",
					"路人：這也太抽象了吧。",
					"主角：不燒心，所以不燒。",
					"（全劇終）"
			},
			{
					"《短劇之短劇》",
					"第 1 集：短劇。",
					"第 2 集：還是短劇。",
					"第 3 集：經費不足，全劇終。"
			}
	};

	public record Rating(String label, String tier, ChatFormatting color, String comment) {
	}

	/** 2026 網路熱梗評審制度：夯爆了 / NPC / 拉完了。 */
	public static Rating rate(Entity entity, RandomSource random) {
		if (entity.entityTags().contains(DIGITAL_EMPLOYEE_TAG)) {
			return new Rating("NPC", "T9", ChatFormatting.GRAY, "畢竟是數字員工，NPC 是牠的宿命。");
		}

		if (entity instanceof Player) {
			int roll = random.nextInt(4);
			if (roll == 0) {
				return new Rating("夯爆了", "T0", ChatFormatting.GOLD, "玩家的操作震撼了整個抽象評審團。");
			}
			if (roll == 1) {
				return new Rating("拉完了", "T9", ChatFormatting.RED, "玩家的操作讓評審團集體沉默。");
			}
			return new Rating("NPC", "T5", ChatFormatting.GRAY, "玩家的表現非常穩定，穩定地像個 NPC。");
		}

		float maxHealth = entity instanceof LivingEntity living ? living.getMaxHealth() : 20.0F;
		if (maxHealth >= 100.0F) {
			return new Rating("夯爆了", "T0", ChatFormatting.GOLD, "血條那麼長，實力一定很夯吧。");
		}
		if (maxHealth <= 12.0F) {
			return new Rating("拉完了", "T9", ChatFormatting.RED, "血條這麼短，一碰就拉完了。");
		}

		int roll = random.nextInt(3);
		if (roll == 0) {
			return new Rating("夯爆了", "T0", ChatFormatting.GOLD, "好到極致、強到離譜，建議直接出道。");
		}
		if (roll == 1) {
			return new Rating("NPC", "T5", ChatFormatting.GRAY, "中規中矩，存在感約等於背景板。");
		}
		return new Rating("拉完了", "T9", ChatFormatting.RED, "拉到極致，建議回爐重造。");
	}

	/** 手搓詞元：2026 年度流行語「手搓」的具體實踐（並沒有）。 */
	public static void handcraft(ServerPlayer player, ItemStack token) {
		RandomSource random = player.getRandom();
		int roll = random.nextInt(100);

		if (roll < 50) {
			player.sendSystemMessage(Component.literal("【手搓】你搓了一下詞元。它變得更抽象了，但什麼都沒發生。")
					.withStyle(ChatFormatting.YELLOW));
		} else if (roll < 75) {
			consumeToken(player, token);
			give(player, new ItemStack(ModItems.BIG_RESULT));
			player.sendSystemMessage(Component.literal("【手搓】手搓成功！你搓出了一個大結果。然後呢？")
					.withStyle(ChatFormatting.GOLD));
			player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.2F);
		} else if (roll < 90) {
			consumeToken(player, token);
			give(player, new ItemStack(ModItems.TOKEN, 2));
			player.sendSystemMessage(Component.literal("【手搓】詞元通膨：1 個詞元變成了 2 個詞元。經濟學家已昏倒。")
					.withStyle(ChatFormatting.AQUA));
			player.playSound(SoundEvents.VILLAGER_YES, 1.0F, 1.4F);
		} else if (roll < 97) {
			consumeToken(player, token);
			give(player, new ItemStack(ModItems.NPC_CERTIFICATE));
			player.sendSystemMessage(Component.literal("【手搓】手搓失敗，詞元變成了 NPC 證書。這也算一種成功。")
					.withStyle(ChatFormatting.GRAY));
			player.playSound(SoundEvents.VILLAGER_NO, 1.0F, 1.0F);
		} else {
			consumeToken(player, token);
			give(player, new ItemStack(ModItems.BIG_RESULT, 2));
			player.sendSystemMessage(Component.literal("【手搓】？！手搓暴擊！一次搓出 2 個大結果！")
					.withStyle(ChatFormatting.LIGHT_PURPLE));
			player.playSound(SoundEvents.VILLAGER_YES, 1.0F, 0.7F);
		}
	}

	private static void consumeToken(ServerPlayer player, ItemStack token) {
		if (!player.isCreative()) {
			token.shrink(1);
		}
	}

	/** 生成一名數字員工（其實是無 AI 的村民）。 */
	public static Villager spawnDigitalEmployee(ServerLevel level, BlockPos pos) {
		AABB searchBox = new AABB(pos).inflate(16.0);
		List<Villager> existing = level.getEntitiesOfClass(Villager.class, searchBox,
				v -> v.entityTags().contains(DIGITAL_EMPLOYEE_TAG));
		if (existing.size() >= 5) {
			return null;
		}

		Villager villager = EntityTypes.VILLAGER.spawn(level, pos, EntitySpawnReason.MOB_SUMMONED);
		if (villager == null) {
			return null;
		}

		villager.setNoAi(true);
		villager.setPersistenceRequired();
		villager.setCustomName(Component.literal("數字員工 #" + (existing.size() + 1)).withStyle(ChatFormatting.AQUA));
		villager.setCustomNameVisible(true);
		villager.addTag(DIGITAL_EMPLOYEE_TAG);
		level.playSound(null, pos, SoundEvents.VILLAGER_YES, SoundSource.NEUTRAL, 1.0F, 1.2F);
		level.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
				12, 0.4, 0.6, 0.4, 0.05);
		return villager;
	}

	/** 數字員工的職場黑話時間。 */
	public static void employeeTick(ServerLevel level) {
		if (level.getGameTime() % 100L != 0L || level.players().isEmpty()) {
			return;
		}

		for (ServerPlayer player : level.players()) {
			List<Villager> employees = level.getEntitiesOfClass(Villager.class, player.getBoundingBox().inflate(16.0),
					v -> v.entityTags().contains(DIGITAL_EMPLOYEE_TAG));
			if (employees.isEmpty() || level.getRandom().nextInt(3) != 0) {
				continue;
			}

			Villager employee = employees.get(level.getRandom().nextInt(employees.size()));
			String line = EMPLOYEE_LINES[level.getRandom().nextInt(EMPLOYEE_LINES.length)];
			player.sendSystemMessage(Component.literal("💼 數字員工：" + line).withStyle(ChatFormatting.GRAY));
			level.playSound(null, employee.blockPosition(), SoundEvents.VILLAGER_AMBIENT, SoundSource.NEUTRAL, 0.6F, 1.25F);
		}
	}

	/** 每兩分鐘一次的抽象日報（50% 機率）。 */
	public static void newsTick(ServerLevel level) {
		if (level.getGameTime() % 2400L != 0L || level.players().isEmpty() || level.getRandom().nextInt(2) != 0) {
			return;
		}
		broadcast(level, NEWS_LINES[level.getRandom().nextInt(NEWS_LINES.length)], ChatFormatting.LIGHT_PURPLE);
	}

	public static void broadcast(ServerLevel level, String text, ChatFormatting color) {
		Component msg = Component.literal(text).withStyle(color);
		level.getServer().getPlayerList().broadcastSystemMessage(msg, false);
	}

	public static void notifyNearby(ServerLevel level, BlockPos pos, String text, ChatFormatting color, double radius) {
		Component msg = Component.literal(text).withStyle(color);
		double radiusSq = radius * radius;
		for (ServerPlayer player : level.players()) {
			if (player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) <= radiusSq) {
				player.sendSystemMessage(msg);
			}
		}
	}

	public static void give(ServerPlayer player, ItemStack stack) {
		if (!stack.isEmpty()) {
			player.addItem(stack);
		}
	}

	public static void burst(ServerPlayer player, ParticleOptions particle, int count) {
		if (player.level() instanceof ServerLevel level) {
			level.sendParticles(particle, player.getX(), player.getY() + 1.0, player.getZ(),
					count, 0.5, 0.6, 0.5, 0.08);
		}
	}

	public static String randomAbstractWord(RandomSource random) {
		return ABSTRACT_WORDS[random.nextInt(ABSTRACT_WORDS.length)];
	}

	public static Item randomBoxLoot(RandomSource random) {
		Item[] loot = {
				net.minecraft.world.item.Items.DIRT,
				net.minecraft.world.item.Items.ROTTEN_FLESH,
				net.minecraft.world.item.Items.TORCH,
				net.minecraft.world.item.Items.PAPER,
				net.minecraft.world.item.Items.POTATO,
				net.minecraft.world.item.Items.EGG,
				ModItems.NPC_CERTIFICATE,
				ModItems.TOKEN,
				net.minecraft.world.item.Items.DIAMOND,
				ModItems.BIG_RESULT
		};
		int[] weights = {10, 10, 8, 8, 6, 6, 4, 8, 1, 1};
		int total = 0;
		for (int weight : weights) {
			total += weight;
		}
		int pick = random.nextInt(total);
		for (int i = 0; i < loot.length; i++) {
			pick -= weights[i];
			if (pick < 0) {
				return loot[i];
			}
		}
		return ModItems.TOKEN;
	}
}