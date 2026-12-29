#!/usr/bin/env python3
"""Generate all textures and JSON assets for the AbstractCraft mod."""
import json
import math
import os
import random

from PIL import Image, ImageDraw, ImageFont

ROOT = "/home/user/Doubao/chats/38462756542588674/abstractcraft/src/main/resources/assets/abstractcraft"
DATA = "/home/user/Doubao/chats/38462756542588674/abstractcraft/src/main/resources/data/abstractcraft"

ITEMS = [
    "token", "big_result", "not_heartburn_latiao", "big_water", "big_sleep",
    "thin_muscle", "self_love", "abstractifier", "short_drama", "open_box",
    "npc_certificate",
]
BLOCKS = ["one_man_company", "token_block", "big_result_block", "abstract_block"]
MODID = "abstractcraft"


def save(img, *parts):
    path = os.path.join(ROOT, *parts)
    os.makedirs(os.path.dirname(path), exist_ok=True)
    img.save(path)


def write_json(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        json.dump(obj, f, ensure_ascii=False, indent=2)
        f.write("\n")


def new_img(size=16):
    return Image.new("RGBA", (size, size), (0, 0, 0, 0))


# ---------------------------------------------------------------------------
# Item textures
# ---------------------------------------------------------------------------

def tex_token():
    img = new_img()
    d = ImageDraw.Draw(img)
    d.ellipse([1, 1, 14, 14], fill=(140, 80, 10, 255))
    d.ellipse([2, 2, 13, 13], fill=(255, 200, 50, 255))
    d.ellipse([4, 4, 11, 11], fill=(255, 236, 140, 255))
    d.rectangle([5, 5, 10, 6], fill=(110, 40, 160, 255))
    d.rectangle([7, 7, 8, 11], fill=(110, 40, 160, 255))
    d.point((4, 3), fill=(255, 255, 255, 255))
    d.point((5, 3), fill=(255, 255, 255, 255))
    save(img, "textures", "item", "token.png")


def tex_big_result():
    img = new_img()
    d = ImageDraw.Draw(img)
    d.polygon([(8, 0), (15, 7), (8, 14), (1, 7)], fill=(60, 20, 80, 255))
    d.polygon([(8, 1), (14, 7), (8, 13), (2, 7)], fill=(255, 210, 60, 255))
    d.polygon([(8, 2), (12, 7), (8, 12), (4, 7)], fill=(255, 120, 200, 255))
    d.polygon([(8, 4), (10, 7), (8, 10), (6, 7)], fill=(120, 230, 255, 255))
    for x, y in [(3, 3), (12, 3), (3, 11), (12, 11), (8, 0), (15, 7), (0, 7), (8, 15)]:
        d.point((x, y), fill=(255, 255, 255, 255))
    save(img, "textures", "item", "big_result.png")


def tex_latiao():
    img = new_img()
    d = ImageDraw.Draw(img)
    d.rectangle([4, 2, 11, 13], fill=(110, 10, 20, 255))
    d.rectangle([5, 3, 10, 12], fill=(235, 50, 45, 255))
    d.rectangle([5, 5, 10, 6], fill=(255, 220, 80, 255))
    d.line([(8, 7), (8, 11)], fill=(120, 230, 255, 255))
    d.line([(6, 8), (10, 8)], fill=(120, 230, 255, 255))
    d.point((7, 7), fill=(255, 255, 255, 255))
    d.point((9, 11), fill=(255, 255, 255, 255))
    save(img, "textures", "item", "not_heartburn_latiao.png")


def tex_big_water():
    img = new_img()
    d = ImageDraw.Draw(img)
    d.rectangle([6, 1, 9, 2], fill=(220, 230, 240, 255))
    d.rectangle([5, 3, 10, 4], fill=(120, 180, 230, 255))
    d.rectangle([2, 5, 13, 14], fill=(11, 61, 145, 255))
    d.rectangle([3, 5, 12, 13], fill=(30, 136, 229, 255))
    d.rectangle([4, 6, 5, 12], fill=(144, 202, 249, 255))
    d.line([(3, 10), (12, 10)], fill=(255, 255, 255, 255))
    d.point((9, 9), fill=(255, 255, 255, 255))
    d.point((10, 11), fill=(144, 202, 249, 255))
    save(img, "textures", "item", "big_water.png")


def draw_z(d, x, y, color):
    d.point((x, y), fill=color)
    d.point((x + 1, y), fill=color)
    d.point((x + 2, y), fill=color)
    d.point((x + 1, y + 1), fill=color)
    d.point((x, y + 2), fill=color)
    d.point((x + 1, y + 2), fill=color)
    d.point((x + 2, y + 2), fill=color)


def tex_big_sleep():
    img = new_img()
    d = ImageDraw.Draw(img)
    d.rounded_rectangle([1, 4, 14, 12], radius=3, fill=(70, 80, 160, 255))
    d.rounded_rectangle([2, 5, 13, 11], radius=2, fill=(245, 245, 255, 255))
    d.point((4, 7), fill=(255, 255, 255, 255))
    d.point((5, 7), fill=(255, 255, 255, 255))
    draw_z(d, 9, 1, (100, 130, 255, 255))
    draw_z(d, 12, 3, (150, 170, 255, 255))
    save(img, "textures", "item", "big_sleep.png")


def tex_thin_muscle():
    img = new_img()
    d = ImageDraw.Draw(img)
    d.rectangle([5, 7, 10, 8], fill=(180, 180, 190, 255))
    d.rectangle([2, 4, 4, 11], fill=(60, 60, 70, 255))
    d.rectangle([11, 4, 13, 11], fill=(60, 60, 70, 255))
    d.rectangle([3, 5, 3, 10], fill=(200, 200, 210, 255))
    d.rectangle([12, 5, 12, 10], fill=(200, 200, 210, 255))
    d.point((7, 5), fill=(140, 255, 80, 255))
    d.point((8, 10), fill=(140, 255, 80, 255))
    save(img, "textures", "item", "thin_muscle.png")


def tex_self_love():
    img = new_img()
    d = ImageDraw.Draw(img)
    pink = (255, 105, 180, 255)
    dark = (160, 40, 110, 255)
    light = (255, 220, 240, 255)
    d.ellipse([2, 2, 9, 9], fill=dark)
    d.ellipse([7, 2, 14, 9], fill=dark)
    d.polygon([(2, 7), (14, 7), (8, 14)], fill=dark)
    d.ellipse([3, 3, 8, 8], fill=pink)
    d.ellipse([8, 3, 13, 8], fill=pink)
    d.polygon([(3, 7), (13, 7), (8, 13)], fill=pink)
    d.point((5, 4), fill=light)
    d.point((4, 5), fill=light)
    save(img, "textures", "item", "self_love.png")


def tex_abstractifier():
    img = new_img()
    d = ImageDraw.Draw(img)
    colors = [(255, 80, 80), (255, 170, 60), (255, 240, 80), (100, 230, 100), (80, 180, 255), (160, 100, 255)]
    for i, (x, y) in enumerate([(2, 13), (3, 12), (4, 11), (5, 10), (6, 9), (7, 8), (8, 7)]):
        c = colors[i % len(colors)]
        d.rectangle([x, y, x + 1, y + 1], fill=c + (255,))
    d.ellipse([9, 2, 14, 7], fill=(255, 255, 255, 255))
    d.ellipse([10, 3, 13, 6], fill=(160, 100, 255, 255))
    d.point((11, 4), fill=(80, 230, 255, 255))
    d.point((13, 1), fill=(255, 240, 80, 255))
    d.point((8, 2), fill=(80, 230, 255, 255))
    save(img, "textures", "item", "abstractifier.png")


def tex_short_drama():
    img = new_img()
    d = ImageDraw.Draw(img)
    d.rectangle([1, 2, 14, 14], fill=(30, 30, 40, 255))
    d.rectangle([3, 4, 12, 12], fill=(66, 165, 245, 255))
    d.polygon([(6, 5), (6, 11), (11, 8)], fill=(255, 255, 255, 255))
    d.rectangle([1, 1, 4, 3], fill=(255, 80, 120, 255))
    d.point((2, 2), fill=(255, 255, 255, 255))
    save(img, "textures", "item", "short_drama.png")


def tex_open_box():
    img = new_img()
    d = ImageDraw.Draw(img)
    d.polygon([(2, 7), (5, 4), (8, 7)], fill=(141, 110, 99, 255))
    d.polygon([(8, 7), (11, 4), (14, 7)], fill=(141, 110, 99, 255))
    d.rectangle([3, 7, 12, 14], fill=(93, 64, 55, 255))
    d.rectangle([4, 8, 11, 13], fill=(161, 136, 127, 255))
    d.rectangle([7, 7, 8, 14], fill=(80, 230, 255, 255))
    for x, y in [(2, 2), (13, 2), (8, 1), (1, 5), (14, 5)]:
        d.point((x, y), fill=(255, 240, 100, 255))
    save(img, "textures", "item", "open_box.png")


def tex_npc_certificate():
    img = new_img()
    d = ImageDraw.Draw(img)
    d.rectangle([2, 1, 13, 14], fill=(120, 100, 80, 255))
    d.rectangle([3, 2, 12, 13], fill=(255, 248, 225, 255))
    for y in (4, 6, 8):
        d.line([(4, y), (11, y)], fill=(180, 170, 150, 255))
    d.ellipse([9, 9, 13, 13], fill=(220, 60, 60, 255))
    d.point((11, 11), fill=(255, 220, 220, 255))
    d.rectangle([4, 10, 6, 12], fill=(255, 200, 60, 255))
    save(img, "textures", "item", "npc_certificate.png")


# ---------------------------------------------------------------------------
# Block textures
# ---------------------------------------------------------------------------

def tex_one_man_company():
    img = Image.new("RGBA", (16, 16), (55, 71, 79, 255))
    d = ImageDraw.Draw(img)
    for row in range(3):
        for col in range(3):
            x = 2 + col * 4
            y = 1 + row * 3
            color = (255, 235, 130, 255) if (row + col) % 2 == 0 else (120, 220, 255, 255)
            d.rectangle([x, y, x + 2, y + 1], fill=color)
    d.rectangle([7, 11, 9, 15], fill=(20, 30, 40, 255))
    d.point((8, 13), fill=(255, 220, 80, 255))
    d.rectangle([5, 0, 10, 0], fill=(255, 90, 90, 255))
    save(img, "textures", "block", "one_man_company.png")


def tex_token_block():
    img = Image.new("RGBA", (16, 16), (200, 150, 30, 255))
    d = ImageDraw.Draw(img)
    for cy in (4, 12):
        for cx in (4, 12):
            d.ellipse([cx - 3, cy - 3, cx + 3, cy + 3], fill=(140, 80, 10, 255))
            d.ellipse([cx - 2, cy - 2, cx + 2, cy + 2], fill=(255, 220, 90, 255))
            d.point((cx, cy), fill=(110, 40, 160, 255))
    d.rectangle([0, 0, 15, 15], outline=(110, 60, 10, 255))
    save(img, "textures", "block", "token_block.png")


def tex_big_result_block():
    img = Image.new("RGBA", (16, 16), (255, 230, 250, 255))
    d = ImageDraw.Draw(img)
    d.polygon([(8, 2), (14, 8), (8, 14), (2, 8)], fill=(255, 210, 60, 255))
    d.polygon([(8, 4), (12, 8), (8, 12), (4, 8)], fill=(255, 120, 200, 255))
    d.polygon([(8, 6), (10, 8), (8, 10), (6, 8)], fill=(120, 230, 255, 255))
    for x, y in [(2, 2), (13, 2), (2, 13), (13, 13)]:
        d.point((x, y), fill=(255, 255, 255, 255))
    rainbow = [(255, 90, 90), (255, 180, 60), (255, 240, 90), (120, 230, 120), (90, 180, 255), (180, 120, 255)]
    for i in range(16):
        c = rainbow[i % len(rainbow)] + (255,)
        d.point((i, 0), fill=c)
        d.point((i, 15), fill=c)
        d.point((0, i), fill=c)
        d.point((15, i), fill=c)
    save(img, "textures", "block", "big_result_block.png")


def tex_abstract_block():
    random.seed(2026)
    palette = [
        (255, 90, 120), (255, 200, 60), (90, 220, 255), (160, 110, 255),
        (90, 240, 150), (255, 140, 60), (240, 240, 255),
    ]
    img = Image.new("RGBA", (16, 16))
    px = img.load()
    for y in range(16):
        for x in range(16):
            idx = ((x // 2) * 3 + (y // 2) * 5 + (x * y) % 3) % len(palette)
            if (x + y) % 7 == 0:
                idx = random.randrange(len(palette))
            px[x, y] = palette[idx] + (255,)
    d = ImageDraw.Draw(img)
    for _ in range(8):
        x = random.randrange(16)
        y = random.randrange(16)
        d.point((x, y), fill=(255, 255, 255, 255))
    save(img, "textures", "block", "abstract_block.png")


# ---------------------------------------------------------------------------
# Mob effect icons
# ---------------------------------------------------------------------------

def tex_effect_icons():
    img = new_img(18)
    d = ImageDraw.Draw(img)
    d.polygon([(9, 1), (13, 7), (12, 12), (9, 16), (6, 12), (5, 7)], fill=(255, 90, 60, 255))
    d.polygon([(9, 5), (11, 9), (10, 13), (9, 14), (8, 13), (7, 9)], fill=(255, 200, 80, 255))
    d.line([(3, 9), (15, 9)], fill=(90, 220, 255, 255), width=2)
    d.line([(9, 3), (9, 15)], fill=(90, 220, 255, 255), width=2)
    save(img, "textures", "mob_effect", "not_heartburn.png")

    img = new_img(18)
    d = ImageDraw.Draw(img)
    d.ellipse([1, 1, 16, 16], outline=(180, 110, 255, 255), width=2)
    d.arc([3, 3, 14, 14], 0, 270, fill=(90, 220, 255, 255), width=2)
    d.arc([6, 6, 11, 11], 90, 360, fill=(255, 120, 200, 255), width=2)
    d.point((9, 9), fill=(255, 255, 255, 255))
    save(img, "textures", "mob_effect", "abstract.png")


def hsv_to_rgb(h, s, v):
    i = int(h * 6)
    f = h * 6 - i
    p = v * (1 - s)
    q = v * (1 - f * s)
    t = v * (1 - (1 - f) * s)
    i %= 6
    if i == 0:
        r, g, b = v, t, p
    elif i == 1:
        r, g, b = q, v, p
    elif i == 2:
        r, g, b = p, v, t
    elif i == 3:
        r, g, b = p, q, v
    elif i == 4:
        r, g, b = t, p, v
    else:
        r, g, b = v, p, q
    return int(r * 255), int(g * 255), int(b * 255)


def tex_icon():
    size = 128
    img = Image.new("RGBA", (size, size))
    px = img.load()
    for y in range(size):
        for x in range(size):
            dx = x - size / 2
            dy = y - size / 2
            r = math.hypot(dx, dy)
            a = math.atan2(dy, dx)
            h = (a / (2 * math.pi) + r / 150.0) % 1.0
            s = 0.85 if r < 60 else 0.7
            v = 1.0 - min(r / 160.0, 0.45)
            px[x, y] = hsv_to_rgb(h, s, v) + (255,)
    # dark vignette border
    d = ImageDraw.Draw(img)
    for i in range(4):
        d.rectangle([i, i, size - 1 - i, size - 1 - i], outline=(40, 10, 60, 255))
    # sparkles
    random.seed(7)
    for _ in range(40):
        x = random.randrange(4, size - 4)
        y = random.randrange(4, size - 4)
        d.point((x, y), fill=(255, 255, 255, 255))
    font_path = "/usr/share/fonts/opentype/noto/NotoSansCJK-Black.ttc"
    font_big = ImageFont.truetype(font_path, 54, index=3) if os.path.exists(font_path) else ImageFont.load_default()
    font_small = ImageFont.truetype(font_path, 11, index=3) if os.path.exists(font_path) else ImageFont.load_default()
    d.text((64, 54), "抽象", font=font_big, anchor="mm", fill=(255, 255, 255, 255),
           stroke_width=4, stroke_fill=(40, 10, 60, 255))
    d.text((64, 107), "ABSTRACT TOKEN", font=font_small, anchor="mm", fill=(255, 255, 255, 255),
           stroke_width=2, stroke_fill=(40, 10, 60, 255))
    save(img, "icon.png")


# ---------------------------------------------------------------------------
# Models / item definitions / blockstates / loot / lang
# ---------------------------------------------------------------------------

def gen_models():
    for item in ITEMS:
        write_json(os.path.join(ROOT, "models", "item", f"{item}.json"), {
            "parent": "minecraft:item/generated",
            "textures": {"layer0": f"{MODID}:item/{item}"},
        })
        write_json(os.path.join(ROOT, "items", f"{item}.json"), {
            "model": {"type": "minecraft:model", "model": f"{MODID}:item/{item}"},
        })

    for block in BLOCKS:
        write_json(os.path.join(ROOT, "models", "block", f"{block}.json"), {
            "parent": "minecraft:block/cube_all",
            "textures": {"all": f"{MODID}:block/{block}"},
        })
        write_json(os.path.join(ROOT, "items", f"{block}.json"), {
            "model": {"type": "minecraft:model", "model": f"{MODID}:block/{block}"},
        })
        write_json(os.path.join(ROOT, "blockstates", f"{block}.json"), {
            "variants": {"": {"model": f"{MODID}:block/{block}"}},
        })
        write_json(os.path.join(DATA, "loot_table", "blocks", f"{block}.json"), {
            "type": "minecraft:block",
            "pools": [{
                "condition": {"type": "minecraft:survives_explosion"},
                "entries": [{"type": "minecraft:item", "name": f"{MODID}:{block}"}],
                "rolls": 1,
            }],
            "random_sequence": f"{MODID}:blocks/{block}",
        })


def gen_recipes():
    def shapeless(name, ingredients, result, count=1):
        write_json(os.path.join(DATA, "recipe", f"{name}.json"), {
            "type": "minecraft:crafting_shapeless",
            "category": "misc",
            "ingredients": ingredients,
            "result": {"id": f"{MODID}:{result}", "count": count},
        })

    def shaped(name, pattern, key, result, count=1, category="building"):
        write_json(os.path.join(DATA, "recipe", f"{name}.json"), {
            "type": "minecraft:crafting_shaped",
            "category": category,
            "key": key,
            "pattern": pattern,
            "result": {"id": f"{MODID}:{result}", "count": count},
        })

    shapeless("big_result", [f"{MODID}:token", f"{MODID}:token", f"{MODID}:token", "minecraft:paper"], "big_result")
    shapeless("not_heartburn_latiao", [f"{MODID}:token", "minecraft:wheat", "minecraft:gunpowder"], "not_heartburn_latiao", 2)
    shapeless("big_water", [f"{MODID}:token", "minecraft:water_bucket"], "big_water", 2)
    shapeless("big_sleep", [f"{MODID}:token", "#minecraft:wool"], "big_sleep")
    shapeless("thin_muscle", [f"{MODID}:token", "minecraft:sugar", "minecraft:wheat"], "thin_muscle", 2)
    shapeless("self_love", [f"{MODID}:token", "minecraft:glass", "minecraft:gold_ingot"], "self_love")
    shapeless("abstractifier", [f"{MODID}:token", f"{MODID}:token", "minecraft:stick", "minecraft:amethyst_shard"], "abstractifier")
    shapeless("short_drama", [f"{MODID}:token", "minecraft:book"], "short_drama")
    shapeless("open_box", [f"{MODID}:token", "minecraft:chest"], "open_box")
    shapeless("npc_certificate", [f"{MODID}:token", "minecraft:paper", "minecraft:gray_dye"], "npc_certificate")
    shapeless("abstract_block", [f"{MODID}:token", f"{MODID}:token", f"{MODID}:token", f"{MODID}:token", "minecraft:cobblestone"], "abstract_block")

    shaped("one_man_company", ["TTT", "TCT", "TTT"],
           {"T": f"{MODID}:token", "C": "minecraft:crafting_table"}, "one_man_company")
    shaped("token_block", ["TTT", "TTT", "TTT"], {"T": f"{MODID}:token"}, "token_block", category="building")
    shapeless("token_from_block", [f"{MODID}:token_block"], "token", 9)
    shaped("big_result_block", ["RRR", "RRR", "RRR"], {"R": f"{MODID}:big_result"}, "big_result_block")
    shapeless("big_result_from_block", [f"{MODID}:big_result_block"], "big_result", 9)


LANG = {
    "zh_tw": {
        "itemGroup.abstractcraft.abstract": "抽象詞元",
        "item.abstractcraft.token": "詞元",
        "item.abstractcraft.big_result": "大結果",
        "item.abstractcraft.not_heartburn_latiao": "不燒心辣條",
        "item.abstractcraft.big_water": "大水",
        "item.abstractcraft.big_sleep": "大覺",
        "item.abstractcraft.thin_muscle": "薄肌",
        "item.abstractcraft.self_love": "愛你老己",
        "item.abstractcraft.abstractifier": "抽象化器",
        "item.abstractcraft.short_drama": "短劇",
        "item.abstractcraft.open_box": "開箱",
        "item.abstractcraft.npc_certificate": "NPC 證書",
        "block.abstractcraft.one_man_company": "一人公司",
        "block.abstractcraft.token_block": "詞元方塊",
        "block.abstractcraft.big_result_block": "大結果方塊",
        "block.abstractcraft.abstract_block": "抽象方塊",
        "effect.abstractcraft.not_heartburn": "不燒心",
        "effect.abstractcraft.abstract": "抽象",
    },
    "zh_cn": {
        "itemGroup.abstractcraft.abstract": "抽象词元",
        "item.abstractcraft.token": "词元",
        "item.abstractcraft.big_result": "大结果",
        "item.abstractcraft.not_heartburn_latiao": "不烧心辣条",
        "item.abstractcraft.big_water": "大水",
        "item.abstractcraft.big_sleep": "大觉",
        "item.abstractcraft.thin_muscle": "薄肌",
        "item.abstractcraft.self_love": "爱你老己",
        "item.abstractcraft.abstractifier": "抽象化器",
        "item.abstractcraft.short_drama": "短剧",
        "item.abstractcraft.open_box": "开箱",
        "item.abstractcraft.npc_certificate": "NPC 证书",
        "block.abstractcraft.one_man_company": "一人公司",
        "block.abstractcraft.token_block": "词元方块",
        "block.abstractcraft.big_result_block": "大结果方块",
        "block.abstractcraft.abstract_block": "抽象方块",
        "effect.abstractcraft.not_heartburn": "不烧心",
        "effect.abstractcraft.abstract": "抽象",
    },
    "en_us": {
        "itemGroup.abstractcraft.abstract": "Abstract Token",
        "item.abstractcraft.token": "Token",
        "item.abstractcraft.big_result": "Big Result",
        "item.abstractcraft.not_heartburn_latiao": "Not-Heartburn Latiao",
        "item.abstractcraft.big_water": "Big Water",
        "item.abstractcraft.big_sleep": "Big Sleep",
        "item.abstractcraft.thin_muscle": "Thin Muscle",
        "item.abstractcraft.self_love": "Love Yourself",
        "item.abstractcraft.abstractifier": "Abstractifier",
        "item.abstractcraft.short_drama": "Short Drama",
        "item.abstractcraft.open_box": "Open Box",
        "item.abstractcraft.npc_certificate": "NPC Certificate",
        "block.abstractcraft.one_man_company": "One-Man Company",
        "block.abstractcraft.token_block": "Token Block",
        "block.abstractcraft.big_result_block": "Big Result Block",
        "block.abstractcraft.abstract_block": "Abstract Block",
        "effect.abstractcraft.not_heartburn": "Not Heartburn",
        "effect.abstractcraft.abstract": "Abstract",
    },
}


def gen_lang():
    for lang, entries in LANG.items():
        write_json(os.path.join(ROOT, "lang", f"{lang}.json"), entries)


def gen_contact_sheet():
    """For human inspection only; written outside the mod resources."""
    cell = 96
    labels = [(i, None) for i in ITEMS] + [(b, None) for b in BLOCKS]
    cols = 8
    rows = (len(labels) + cols - 1) // cols
    sheet = Image.new("RGBA", (cols * cell, rows * (cell + 16)), (30, 30, 36, 255))
    d = ImageDraw.Draw(sheet)
    for idx, (name, _) in enumerate(labels):
        sub = "item" if name in ITEMS else "block"
        img = Image.open(os.path.join(ROOT, "textures", sub, f"{name}.png")).convert("RGBA").resize((cell - 8, cell - 8), Image.NEAREST)
        x = (idx % cols) * cell + 4
        y = (idx // cols) * (cell + 16) + 4
        sheet.alpha_composite(img, (x, y))
        d.text((x, y + cell - 2), name[:14], fill=(240, 240, 240, 255))
    sheet.save("/tmp/abstractcraft_contact.png")


if __name__ == "__main__":
    tex_token()
    tex_big_result()
    tex_latiao()
    tex_big_water()
    tex_big_sleep()
    tex_thin_muscle()
    tex_self_love()
    tex_abstractifier()
    tex_short_drama()
    tex_open_box()
    tex_npc_certificate()
    tex_one_man_company()
    tex_token_block()
    tex_big_result_block()
    tex_abstract_block()
    tex_effect_icons()
    tex_icon()
    gen_models()
    gen_recipes()
    gen_lang()
    gen_contact_sheet()
    print("assets generated")