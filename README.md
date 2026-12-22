<p align="center">
  <img src="src/main/resources/cavernsbrewin_logo.png" width="256" alt="Cavern's Brewin' · 洞穴豪饮 Logo">
</p>

<h1 align="center">Cavern's Brewin' · 洞穴豪饮</h1>

## 版本下载 / Downloads

按游戏版本选一行，进入发布页下载 **Assets** 里的 `.jar`。洞穴豪饮还需要同一行的洞穴乐事、农夫乐事和饮酒作乐。

Choose one row and download the JARs under **Assets**. Cavern’s Delight requires Farmer’s Delight. Cavern’s Brewin’ requires all three other mods in the same row.

| Minecraft | Loader | Java | Farmer’s Delight | Brewin’ And Chewin’ | Cavern’s Delight | Cavern’s Brewin’ |
| --- | --- | --- | --- | --- | --- | --- |
| 1.21.1 | NeoForge 21.1.268 | 21 | 1.3.4 | 4.5.0 | [洞穴乐事 2.6.0](https://github.com/Napstablooky233/caverns-delight/releases/tag/v2.6.0-mc1.21.1-neoforge) | [洞穴豪饮 1.4.0](https://github.com/Napstablooky233/caverns-brewin/releases/tag/v1.4.0-mc1.21.1-neoforge) |
| 1.20.1 | Forge 47.x | 17 | 1.20.1-1.3.4 | 1.20.1-3.2.1 | [洞穴乐事 2.6.0](https://github.com/Napstablooky233/caverns-delight/releases/tag/v2.6.0) | [洞穴豪饮 1.4.0](https://github.com/Napstablooky233/caverns-brewin/releases/tag/v1.4.0) |
| 1.19.2 | Forge 43.5.0 | 17 | 1.19.2-1.2.4 | 1.19-2.0 | [洞穴乐事 2.6.0](https://github.com/Napstablooky233/caverns-delight/releases/tag/v2.6.0-mc1.19.2-forge) | [洞穴豪饮 1.4.0](https://github.com/Napstablooky233/caverns-brewin/releases/tag/v1.4.0-mc1.19.2-forge) |

> `main` 和下方开发说明对应 1.20.1。其他版本的源码和编译说明请查看对应发布标签。<br>
> The `main` branch and the instructions below target 1.20.1. For other versions, use the source and build instructions at the matching release tag.

[![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-62B47A)](https://www.minecraft.net/)
[![Forge](https://img.shields.io/badge/Forge-47.x-E04E14)](https://files.minecraftforge.net/)
[![Version](https://img.shields.io/badge/version-1.4.0-C98B3C)](CHANGELOG.md)

An underground brewing and cheese-aging addon for Minecraft 1.20.1 (Forge), linking
**Cavern's Delight** and **Brewin' And Chewin'**.

## Highlights

- Cave-themed drinks, hearty dishes and aged cheese wheels.
- An in-game two-page **Cavern Brewer's Journal** with bookmarks, clickable chapters
  and detailed item pages.
- A large underground tavern structure with biome/depth variants.
- **1.4.0 — Village Taverns:** five biome-themed surface taverns that generate in
  vanilla villages:

| Biome | Tavern |
| --- | --- |
| Plains | 橡木桶小馆 |
| Desert | 砂岩绿洲茶酒坊 |
| Savanna | 金合欢红顶驿馆 |
| Snowy | 云杉厚雪暖炉屋 |
| Taiga | 深色云杉猎人酒舍 |

Each tavern is a real jigsaw structure with a walkable interior, back bar, seating,
`stacked_wine_casks`, `tavern_tankard_rack`, cheese wheels and a loot chest stocked
with Cavern's Brewin' food and drinks. See [CHANGELOG.md](CHANGELOG.md) for details.

> World generation changes apply to newly generated villages or newly explored
> chunks. Existing village buildings are not retrofitted.

## Requirements

- Minecraft **1.20.1**
- Forge **47+**
- [Farmer's Delight](https://modrinth.com/mod/farmers-delight) **1.20.1-1.3.4+**
- [Cavern's Delight](https://github.com/Napstablooky233/caverns-delight) **2.4.0+**
- Brewin' And Chewin' **1.20.1-3.2.1+** (mod id `brewinandchewin`)

## Installation

1. Install the required mods above for Forge 1.20.1.
2. Place the built `cavernsbrewin-<version>.jar` into your Minecraft `mods` folder.
3. Launch a new world or explore new chunks to find the 1.4.0 taverns.

## Building from source

Requirements: **JDK 17** and a working network connection for the first Gradle run.

```bash
./gradlew build
```

On Windows use `gradlew.bat build`. The output jar is written to `build/libs/`.

The three local development dependencies are intentionally **not** redistributed in
this repository. Place the matching jars into a `libs/` directory before building:

- `FarmersDelight-1.20.1-1.3.4.jar`
- `BrewinAndChewin-1.20.1-3.2.1.jar`
- `cavernsdelight-2.4.0.jar`

## Project layout

```text
src/main/java/com/cavernsbrewin/          Java sources
src/main/resources/assets/cavernsbrewin/ Models, textures, lang, guide UI
src/main/resources/data/cavernsbrewin/   Recipes, loot, tags, structures
```

## Credits

**Author:** Napstablooky233  
Made together with **Gemini 4 Neon** (design, art direction, runtime integration and
tavern generation code) and **DeepSeek Harness** (implementation, validation, build
and delivery).

See [CHANGELOG.md](CHANGELOG.md) for version history and detailed credits.
