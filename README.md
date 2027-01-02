# Peach Crisp (桃酥)

[English](#english) | [简体中文](#简体中文)

## English

Peach Crisp is a Fabric mod for Minecraft that adds two new foods — **Peach Crisp** and **Golden Peach Crisp** — along with a placeable **Peach Crisp Gift Box**, new recipes, villager trades, chest loot and advancements.

### Features

**Peach Crisp**
- Restores 4 hunger and 6 saturation.
- Grants Regeneration II for 3 seconds.
- Crafted from 1 Cookie surrounded by 4 Pink Petals (yields 2).

**Golden Peach Crisp**
- Restores 8 hunger and 12 saturation, and can be eaten even when full.
- Grants Haste II for 3:00, Resistance I for 1:00 and Regeneration II for 0:10.
- Crafted like a Golden Apple, with a Peach Crisp in the center (yields 1).

**Peach Crisp Gift Box**
- Includes the Peach Crisp Gift Box and Gift Box Lid.
- Crafted from 7 Paper, 1 Red Dye and 1 String (starts without a lid); craft the Lid separately from 4 Paper and 1 Red Dye.
- Place the gift box in the world; right-click to open it or put the lid back on, with custom sounds and subtitles.
- Use String on a closed gift box to seal it, and Shears to unseal it (the string is returned).
- Supports [Jade](https://modrinth.com/mod/jade): the tooltip shows when a gift box is sealed.

**World integration**
- **Chest loot:** Peach Crisps appear in dungeon, abandoned mineshaft, desert pyramid, ancient city and village chests; Golden Peach Crisps appear in ruined portal chests.
- **Trading:** Master-level Farmers sell 8 Peach Crisps for 5 Emeralds (up to 24 trades).
- **Advancements:** "Peach Crisp!" (unlocked by obtaining either food) and both foods are included in "Balanced Diet".
- **Localization:** 30 languages supported.

### Requirements
- Minecraft 26.4.1
- Fabric Loader 0.20.1 or newer
- Fabric API
- Other Minecraft versions are available on the Modrinth versions page.

### Installation
1. Install Fabric Loader for Minecraft 26.4.1.
2. Download Fabric API and this mod, then place both `.jar` files in the `mods` folder.
3. Launch the game with the Fabric profile.

### Build from source
Requires JDK 25:

```bash
./gradlew build
```

The mod jar is generated in `build/libs/`. To regenerate recipes, loot tables, advancements and villager trades:

```bash
./gradlew runDatagen
```

### Links
- Modrinth: <https://modrinth.com/mod/peach-crisp>
- Source code and issues: <https://github.com/WBX0513/peach-crisp>
- Changelog: [CHANGELOG.md](CHANGELOG.md)

### License
MIT License — see [LICENSE](LICENSE).

### Authors
- WBX0513
- acoikonjac123

## 简体中文

桃酥（Peach Crisp）是一个 Minecraft Fabric 模组，新增了**桃酥**与**金桃酥**两种食物，以及可放置的**桃酥礼盒**、合成配方、村民交易、箱子战利品和进度。

### 特性

**桃酥**
- 恢复 4 点饥饿值、6 点饱和度。
- 食用后获得生命恢复 II，持续 3 秒。
- 由 4 个粉红色花簇和 1 个曲奇合成，产出 2 个。

**金桃酥**
- 恢复 8 点饥饿值、12 点饱和度，饱食时也能食用。
- 食用后获得急迫 II（3:00）、抗性提升 I（1:00）和生命恢复 II（0:10）。
- 合成方式类似金苹果，中间放桃酥，产出 1 个。

**桃酥礼盒**
- 包括桃酥礼盒和礼盒盖。
- 盒身由 7 张纸、1 个红色染料和 1 根线合成（不带盒盖）；盒盖由 4 张纸和 1 个红色染料单独合成。
- 可将礼盒放置在世界中，右键打开或重新盖上盒盖，并带有专属音效和字幕。
- 手持线右键可封缄礼盒，手持剪刀右键可拆封并返还线。
- 支持 [Jade](https://modrinth.com/mod/jade)：提示框会显示礼盒是否已封缄。

**世界内容**
- **箱子战利品：** 地牢、废弃矿井、沙漠神殿、古城和村庄的箱子中会出现桃酥；废弃传送门的箱子中会出现金桃酥。
- **村民交易：** 大师级农夫以 5 个绿宝石出售 8 个桃酥（限 24 次）。
- **进度：** 新增进度“桃酥！”（获得任意一种桃酥即可解锁），两种桃酥也都计入“均衡饮食”。
- **本地化：** 支持 30 种语言。

### 环境要求
- Minecraft 26.4.1
- Fabric Loader 0.20.1 或更高
- Fabric API
- 其它 Minecraft 版本可在 Modrinth 的版本列表中下载。

### 安装
1. 为 Minecraft 26.4.1 安装 Fabric Loader。
2. 下载 Fabric API 和本模组，将两个 `.jar` 文件放入 `mods` 文件夹。
3. 使用 Fabric 配置启动游戏。

### 从源码构建
需要 JDK 25：

```bash
./gradlew build
```

模组 jar 会生成在 `build/libs/`。如需重新生成配方、战利品表、进度和村民交易：

```bash
./gradlew runDatagen
```

### 链接
- Modrinth：<https://modrinth.com/mod/peach-crisp>
- 源码与问题反馈：<https://github.com/WBX0513/peach-crisp>
- 更新日志：[CHANGELOG.md](CHANGELOG.md)

### 许可证
MIT License，详见 [LICENSE](LICENSE)。

### 作者
- WBX0513
- acoikonjac123
