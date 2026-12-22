# Cavern's Brewin' · 洞穴豪饮 1.4.0

[下载 / Download](https://github.com/Napstablooky233/caverns-brewin/releases/tag/v1.4.0-mc1.21.1-neoforge) · [所有版本 / All releases](https://github.com/Napstablooky233/caverns-brewin/releases)

**Minecraft 1.21.1 · NeoForge 21.1.268 · Java 21**

用洞穴食材酿酒、做下酒菜和熟成奶酪。除了地下酒馆，平原、沙漠、热带草原、雪原和针叶林的新村庄也有机会出现当地风格的酒馆。

## 下载安装

1. 1.21.1 请使用 NeoForge，传统 Forge 无法加载此文件。
2. 下载以下配套版本（测试组合）  
   [Farmer’s Delight / 农夫乐事 1.3.4](https://modrinth.com/version/XTVZDOol) · [Brewin’ And Chewin’ / 饮酒作乐 4.5.0](https://modrinth.com/version/MbcR48Ou) · [Cavern’s Delight / 洞穴乐事 2.6.0 (1.21.1)](https://github.com/Napstablooky233/caverns-delight/releases/tag/v2.6.0-mc1.21.1-neoforge)
3. 在下方 **Assets** 下载 `cavernsbrewin-1.4.0+1.21.1-neoforge.jar`，与前置 JAR 一起放进该实例的 `mods` 文件夹。联机时客户端和服务端使用相同版本，每个模组只保留一份。`Source code` 压缩包仅供开发使用。

## 第一次游玩

把一本普通书和一个空酒杯无序合成**洞穴酿酒手札**，按条目准备基底、配料并调整发酵桶温度。

向发酵桶加入 1000 mB 基底液体和配料。发酵后用酒杯每次盛出 250 mB 酒饮，或用蜜脾取出一整轮未熟奶酪。

新结构只会在新生成的区块中出现。使用已有存档前请备份，避免用旧版游戏打开新版存档。

## English

Install **NeoForge 21.1.268** for Minecraft **1.21.1** with Java **21**. Download the JAR under **Assets** and the required mods linked in step 2. Put one copy of each in `mods` on both client and server. Back up existing worlds before changing versions.

Brew drinks, age cheese and look for taverns underground or in newly generated villages. Craft a **Cavern Brewer’s Journal** with a book and an empty tankard. Ferment 1,000 mB of base fluid with the ingredients. Draw 250 mB per tankard or use honeycomb to collect a wheel of unaged cheese.

## 验证范围 / Test coverage

两款拓展与前置一起通过服务端 GameTest，共加载 127 个配方和 19 个结构模板，五种村庄房屋池均已接入酒馆。尚未实测客户端界面或新区块自然生成。

The server GameTest loaded 127 recipes and 19 structure templates across both add-ons and registered taverns in all five village pools. Client screens and natural generation in new chunks remain unverified.

## Build from source

Use JDK 21. Check out [Cavern’s Delight 1.21.1](https://github.com/Napstablooky233/caverns-delight/tree/v2.6.0-mc1.21.1-neoforge) alongside this repository. Keep the folder names `caverns-brewin` and `caverns-delight`. Gradle uses `../caverns-delight/cavernsdelight` as a source dependency.

Run `./gradlew build` (Windows `gradlew.bat build`) from the repository root. The JAR is written to `cavernsbrewin/build/libs/`.
