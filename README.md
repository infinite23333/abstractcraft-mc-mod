# 抽象詞元 Abstract Token

# 被網際網路上的東西污染的ai做的麥塊mod

> 一個極其不抽象的 Minecraft 26.4 Fabric 模組：手搓詞元、拿下大結果、喝大水、睡大覺、不燒心、愛你老己、開箱、看短劇，還有 2026 網路熱梗評審系統（夯爆了／NPC／拉完了）。

玩著非常燒心

![抽象詞元材質總覽](docs/textures.png)

## 版本需求

| 項目 | 版本 |
|---|---|
| Minecraft | 26.4.x（以 26.4.1 建置與實測） |
| Fabric Loader | ≥ 0.20.1 |
| Fabric API | 0.170.1+26.4.1（`fabric.mod.json` 宣告 `*`） |
| Java | 25 |
| 建置工具 | Fabric Loom 1.20.2、Gradle 9.9.4 |

## 安裝

1. 安裝 Fabric Loader 0.20.1 以上，對應 Minecraft 26.4.1（26.4 系列）。
2. 將 Fabric API 與 `abstractcraft-1.0.0.jar` 放進 `.minecraft/mods/`。
3. 啟動遊戲。創造模式物品欄翻到第 2 頁即可看到金幣圖示的「抽象詞元」分頁。

## 內容一覽

### 物品

delete

### 方塊

| 方塊 | 用途 |
|---|---|


delete

### 指令

| 指令 | 說明 |
|---|---|
| `/abstract judge` | 評審你視線瞄準的實體：**夯爆了（T0）／NPC（T5）／拉完了（T9）**，並附上一句無情講評。 |
| `/abstract handcraft` | 不消耗物品，直接手搓一次。 |
| `/abstract selflove` | 治療自己並獲得「抽象」效果。 |
| `/abstract status` | 顯示你的抽象指數（0～100%，毫無科學依據）。 |
| `/abstract slogan` | 隨機一句 2026 抽象語錄。 |
| `/abstract summon` | 當場錄取一名數字員工。 |

### 被動效果

delete

| 2026 熱梗 | 在模組裡的樣子 |

delete

## 合成配方

| 產物 | 配方（無序） |
|---|---|
| 大結果 ×1 | 詞元 ×3 ＋ 紙 ×1 |
| 不燒心辣條 ×2 | 詞元 ×1 ＋ 小麥 ×1 ＋ 火藥 ×1 |
| 大水 ×2 | 詞元 ×1 ＋ 水桶 ×1 |
| 大覺 ×1 | 詞元 ×1 ＋ 任意羊毛（`#minecraft:wool`） |
| 薄肌 ×2 | 詞元 ×1 ＋ 糖 ×1 ＋ 小麥 ×1 |
| 愛你老己 ×1 | 詞元 ×1 ＋ 玻璃 ×1 ＋ 金錠 ×1 |
| 抽象化器 ×1 | 詞元 ×2 ＋ 木棍 ×1 ＋ 紫水晶碎片 ×1 |
| 短劇 ×1 | 詞元 ×1 ＋ 書 ×1 |
| 開箱 ×1 | 詞元 ×1 ＋ 箱子 ×1 |
| NPC 證書 ×1 | 詞元 ×1 ＋ 紙 ×1 ＋ 灰色染料 ×1 |
| 抽象方塊 ×1 | 詞元 ×4 ＋ 鵝卵石 ×1 |
| 一人公司 ×1 | 工作台置中，外圍 8 個詞元（有序 3×3） |
| 詞元方塊 ×1 | 9 個詞元排滿 3×3；方塊可無序拆回 9 個詞元 |
| 大結果方塊 ×1 | 9 個大結果排滿 3×3；方塊可無序拆回 9 個大結果 |

## 截圖

![創造模式分頁](docs/screenshots/creative_tab.png)

![抽象化器把豬變成 A9](docs/screenshots/abstractifier.png)

![自訂效果圖示](docs/screenshots/effects.png)

## 從原始碼建置

需要 JDK 25（本專案以 Temurin 25.0.5 建置）：

```bash
export JAVA_HOME=/path/to/jdk-25
./gradlew build
# 產物：build/libs/abstractcraft-1.0.0.jar
```

Windows 使用 `gradlew.bat build`。材質與 JSON 可用 `python3 tools/generate_assets.py` 重新生成（需要 Pillow）。

## 專案結構

```
src/main/java/com/abstractcraft/
  AbstractCraft.java       模組入口、事件註冊
  AbstractLogic.java       梗、評審、手搓、數字員工與抽象日報
  registry/                物品、方塊、效果、創造分頁註冊
  item/                    11 個自訂物品
  block/                   一人公司、抽象方塊
  effect/                  不燒心、抽象效果
  command/                 /abstract 指令
src/main/resources/        模型、物品定義、方塊狀態、掉落表、配方、三語系檔
src/client/java/           客戶端工具提示
tools/generate_assets.py   材質與 JSON 生成腳本
```

## 驗證紀錄

- `./gradlew build` 通過（Gradle 9.9.4、JDK 25、Loom 1.20.2、MC 26.4.1、Fabric API 0.170.1+26.4.1）。
- 專用伺服器 26.4.1 實際啟動成功：`Done (1.962s)!`，日誌顯示 `abstractcraft 1.0.0` 與「抽象詞元已載入」。
- 客戶端 26.4.1（Xvfb＋Mesa 軟體渲染）實際啟動到主選單並進入世界：
  - 創造模式「抽象詞元」分頁與 15 個物品圖示正常；
  - 詞元手搓、短劇、一人公司／數字員工、抽象化器、開箱、不燒心辣條、大覺、愛你老己、薄肌、大水、大結果皆實際使用並確認聊天欄／效果圖示；
  - `/abstract slogan`、`/abstract status`、`/abstract judge`、`/abstract handcraft`、`/abstract selflove`、`/abstract summon` 皆實際執行成功；
  - 抽象方塊破壞後確認周圍方塊被替換並顯示訊息。
- 測試機沒有音訊裝置，因此聲音僅確認呼叫與編譯，未做聽覺驗證。
