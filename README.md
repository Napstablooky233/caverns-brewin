# Cavern's Brewin' · 洞穴豪饮 1.4.0

[下载 / Download](https://github.com/Napstablooky233/caverns-brewin/releases/tag/v1.4.0-mc1.19.2-forge) · [所有版本 / All releases](https://github.com/Napstablooky233/caverns-brewin/releases)

**Minecraft 1.19.2 · Forge 43.5.0 · Java 17**

用洞穴食材酿酒、做下酒菜和熟成奶酪。除了地下酒馆，平原、沙漠、热带草原、雪原和针叶林的新村庄也有机会出现当地风格的酒馆。

## 下载安装

1. 1.19.2 请使用 Forge，勿混入 1.20.1 或 NeoForge 文件。
2. 下载以下配套版本（测试组合）  
   [Farmer’s Delight / 农夫乐事 1.19.2-1.2.4](https://www.curseforge.com/minecraft/mc-mods/farmers-delight/files/5051241) · [Brewin’ And Chewin’ / 饮酒作乐 1.19-2.0](https://modrinth.com/version/gj3ERfxM) · [Cavern’s Delight / 洞穴乐事 2.6.0 (1.19.2)](https://github.com/Napstablooky233/caverns-delight/releases/tag/v2.6.0-mc1.19.2-forge)
3. 在下方 **Assets** 下载 `cavernsbrewin-1.4.0+1.19.2-forge.jar`，与前置 JAR 一起放进该实例的 `mods` 文件夹。联机时客户端和服务端使用相同版本，每个模组只保留一份。`Source code` 压缩包仅供开发使用。

## 第一次游玩

把一本普通书和一个空酒杯无序合成**洞穴酿酒手札**，按条目准备基底、配料并调整发酵桶温度。

饮酒作乐 2.0 使用物品作为基底。将空酒杯或蜜脾放进容器槽，发酵后直接从输出槽取酒饮或未熟奶酪轮。部分酒效时长按整分钟调整，原有的狂怒效果改为力量。

新结构只会在新生成的区块中出现。使用已有存档前请备份，避免用旧版游戏打开新版存档。

## English

Install **Forge 43.5.0** for Minecraft **1.19.2** with Java **17**. Download the JAR under **Assets** and the required mods linked in step 2. Put one copy of each in `mods` on both client and server. Back up existing worlds before changing versions.

Brew drinks, age cheese and look for taverns underground or in newly generated villages. Craft a **Cavern Brewer’s Journal** with a book and an empty tankard. In Brewin’ And Chewin’ 2.0, insert the base item and ingredients, put an empty tankard or honeycomb in the container slot, then collect the finished item from the output slot. Some effect durations use whole minutes and Strength replaces Raging.

## 验证范围 / Test coverage

两款拓展与前置一起通过服务端 GameTest，共加载 112 个配方和 19 个结构模板，五种村庄房屋池均已接入酒馆。尚未实测客户端界面或新区块自然生成。

The server GameTest loaded 112 recipes and 19 structure templates across both add-ons and registered taverns in all five village pools. Client screens and natural generation in new chunks remain unverified.

## Build from source

Use JDK 17. Check out [Cavern’s Delight 1.19.2](https://github.com/Napstablooky233/caverns-delight/tree/v2.6.0-mc1.19.2-forge) alongside this repository. Keep the folder names `caverns-brewin` and `caverns-delight`. Gradle uses `../caverns-delight/cavernsdelight` as a source dependency.

Run `./gradlew build` (Windows `gradlew.bat build`) from the repository root. The JAR is written to `cavernsbrewin/build/libs/`.
