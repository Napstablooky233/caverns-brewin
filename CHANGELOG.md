# Cavern's Brewin' — Changelog

## 1.4.0 — Village Taverns

### New: five biome-themed surface taverns

- **Plains — 橡木桶小馆**: oak gable with a deep front porch, stripped oak gable
  framing and a dark-oak roof ridge.
- **Desert — 砂岩绿洲茶酒坊**: sandstone flat-roof tavern with a shaded terrace
  pergola, terracotta roof trim, hanging sign and a rooftop access ladder.
- **Savanna — 金合欢红顶驿馆**: acacia-log timber frame, terracotta gable roof,
  warm hearth and grey-bark posts that break up the red-orange palette.
- **Snowy — 云杉厚雪暖炉屋**: steep spruce roof with naturally broken snow cover,
  blue-ice-free warm interior and a red runner leading to the bar.
- **Taiga — 深色云杉猎人酒舍**: tall dark-oak/spruce gable, mossy cobble base,
  upper stone wall band, twin chests/racks and a bright hearth with iron bars.

### World generation

- Each tavern is a real jigsaw template under
  `data/cavernsbrewin/structures/village/`.
- `VillageTavernIntegration` adds every tavern to its matching vanilla
  `minecraft:village/<biome>/houses` pool at weight **2** on server start.
  Injection is idempotent per pool instance and logs a verified count.
- Taverns have a single south-facing `minecraft:building_entrance` jigsaw at
  the front edge with `orientation=south_up`, plus a full-width ground layer.
- Generation applies to **newly generated** villages in new or unexplored
  chunks; existing village buildings are not retrofitted.

### Cavern's Brewin' integration

- Every tavern contains `cavernsbrewin:stacked_wine_casks`,
  `cavernsbrewin:tavern_tankard_rack`, and amber or sculk cheese wheels;
  biome-matched drinks and meals are stocked through the tavern chest.
- One chest per tavern is bound to the new loot table
  `cavernsbrewin:chests/village_tavern`.
- `village_tavern` uses four pools: house drinks, hearty bites, tavern staples
  and a rare roll with the brewer's journal, signature drinks, wheels and
  decorative keg pieces. Only real registered item IDs are used.

### Art and validation

- Worldgen interiors are clear-span 3+ blocks high with walkable aisles,
  a back bar, guest seating and functional decor placement.
- Generated templates were validated against 1.20.1 vanilla/mod blockstates,
  jigsaw orientation, chest loot binding and mod decoration counts.

### Credits

Design, multimodal concept art, art direction, v2 builder patches and Java
runtime code: **Gemini 4 Neon**. Integration, execution, static validation,
build and deployment: **DeepSeek Harness**.
