package com.cavernsbrewin.client;

import com.cavernsbrewin.registry.CBItems;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import com.cavernsdelight.client.BookScreen;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.ForgeRegistries;
import org.lwjgl.glfw.GLFW;
import umpaz.brewinandchewin.common.registry.BCItems;

/**
 * Cavern Brewer's Journal - an interactive double-page spread guidebook for Cavern's Brewin'.
 * <p>
 * Built dynamically inside {@link #init()} using the live {@link #font} metrics (including line
 * height for the active font/language) so every entry auto-paginates cleanly onto continuation
 * pages ({@code <Item Name> (Cont.)} / {@code <物品名>（续）}) with zero truncation.
 */
public class CavernBrewersGuideScreen extends BookScreen {

    // ------------------------------------------------------------------------------------------
    // Book geometry (fits every vanilla GUI scale)
    // ------------------------------------------------------------------------------------------
    private static final int BOOK_W = 304;
    private static final int BOOK_H = 204;
    private static final int PAGE_MARGIN = 10;
    private static final int SPINE_W = 4;
    private static final int PAGE_W = (BOOK_W - PAGE_MARGIN * 2 - SPINE_W) / 2; // 140
    private static final int PAGE_H = BOOK_H - PAGE_MARGIN * 2;                 // 184
    private static final int TEXT_PAD = 5;
    private static final int TEXT_W = PAGE_W - TEXT_PAD * 2;                    // 130
    private static final int ICON_SIZE = 16;
    private static final int BOTTOM_PAD = 8;
    /** Page-local y of the lowest pixel text may reach. */
    private static final int PAGE_BODY_BOTTOM = PAGE_H - BOTTOM_PAD;            // 176

    // Chapter / cover spread header
    private static final int HEADER_ICON_Y = 6;
    private static final int HEADER_TEXT_Y = 10;
    private static final int RULE_Y = 32;
    private static final int BODY_Y = 36;

    // Overview spread: clickable item grid on the right page
    private static final int GRID_COLS = 5;
    private static final int GRID_ROWS = 2;
    private static final int GRID_SPACING_X = 24;
    private static final int GRID_SPACING_Y = 22;
    private static final int GRID_RULE_Y = 111;
    private static final int GRID_LABEL_Y = 118;
    private static final int GRID_ROW0_Y = 131;

    // Per-item entry page
    private static final int ENTRY_HEADER_Y = 5;
    private static final int ENTRY_RULE_Y = 14;
    private static final int ENTRY_FRAME_Y = 16;
    private static final int ENTRY_FRAME_SIZE = 38;
    private static final int ENTRY_ICON_SCALE = 2;
    private static final int ENTRY_ICON_SIZE = ICON_SIZE * ENTRY_ICON_SCALE; // 32
    private static final int ENTRY_NAME_GAP = 2;
    private static final int ENTRY_NAME_MAX_LINES = 2;
    /** First line of body text on a continuation page (no icon frame there). */
    private static final int CONT_TEXT_Y = ENTRY_RULE_Y + 5;                    // 19

    // Brewing / recipe callout box
    private static final int NOTE_HEAD_H = 12;
    private static final int NOTE_BOX_TAIL = 3;
    private static final int NOTE_BOX_GAP = 6;
    private static final int NOTE_TEXT_W = TEXT_W - 10;

    // Chapter-end page
    private static final int END_TITLE_DY = -44;

    // Table of contents buttons (right page of spread 0 - occupies the whole page)
    private static final int TOC_BTN_TOP = 42;
    /** Preferred (maximum) TOC button height; buttons shrink automatically if chapters are added. */
    private static final int TOC_BTN_H = 26;
    private static final int TOC_BTN_GAP = 6;

    // Strictly 3 fixed top-level bookmarks on the left edge of the book
    private static final int BM_COUNT = 3;
    private static final int BM_W = 18;
    private static final int BM_H = 26;
    private static final int BM_STEP = 30;
    private static final int BM_TOP = 26;
    private static final int BM_REACH = 3;

    // Bottom navigation bar
    private static final int BAR_GAP = 4;
    private static final int BAR_H = 14;
    private static final int BAR_SIDE_PAD = 8;
    private static final int BAR_BTN_W = 54;
    private static final int BAR_CHAPTER_W = 62;
    private static final int BAR_TOC_W = 58;

    // Spread kinds
    private static final int KIND_TOC = 0;
    private static final int KIND_OVERVIEW = 1;
    private static final int KIND_ENTRY = 2;

    // Entry page kinds
    private static final int EP_ITEM_FIRST = 0;
    private static final int EP_ITEM_CONT = 1;
    private static final int EP_CHAPTER_END = 2;
    private static final int EP_BLANK = 3;

    // Chapter indices
    private static final int CH_KEG = 0;
    private static final int CH_BREWS = 1;
    private static final int CH_CHEESE = 2;
    private static final int CH_TAVERN = 3;
    private static final int CH_IZAKAYA = 4;

    // ------------------------------------------------------------------------------------------
    // Line breaking rules (CJK kinsoku + unbroken numbers/units/ranges)
    // ------------------------------------------------------------------------------------------
    /** Characters that may never start a wrapped line (closing / trailing punctuation). */
    private static final String NO_LINE_START = "。，、；：！？）》】」』”’.,;:!?)]}";
    /** Characters that may never be left alone at the end of a wrapped line (opening punctuation). */
    private static final String NO_LINE_END = "（《【「『“‘([{";
    /** Non-alphanumeric symbols that must stay glued to the token they belong to. */
    private static final String WORD_SYMBOLS = "+-*/=<>%^_&|~$#@'\"";
    /** How far a trailing punctuation mark may hang past the margin instead of wrapping. */
    private static final int KINSOKU_SLACK = 3;

    // ------------------------------------------------------------------------------------------
    // Palette (warm subterranean parchment & cellar oak)
    // ------------------------------------------------------------------------------------------
    private static final int COL_PAGE = 0xFFF7EDD8;
    private static final int COL_SPINE = 0xFFD8C5A2;
    private static final int COL_SPINE_LINE = 0xFFB9A47E;
    private static final int COL_RULE = 0xFFCDBB96;
    private static final int COL_INK = 0xFF3E3629;
    private static final int COL_INK_FAINT = 0xFF8A7C63;
    private static final int COL_HEADING = 0xFF5A4A33;
    private static final int COL_ACCENT = 0xFF9A6B2F;
    private static final int COL_BAR_TEXT = 0xFFE7DCC2;

    private static final int COL_FRAME_BG = 0xFFE5D7B8;
    private static final int COL_FRAME_EDGE = 0xFFC3AF8A;
    private static final int COL_SLOT = 0x1F8A7455;
    private static final int COL_HOVER_GLOW = 0x55F0E2C1;

    private static final int COL_BTN_BG = 0xFFF6ECD6;
    private static final int COL_BTN_BG_HOVER = 0xFFE6D6B0;
    private static final int COL_BTN_BORDER = 0xFFB9A47E;

    // Recipe / brewing notes callout box (warm amber-oak tint)
    private static final int COL_NOTE_BG = 0x33B8873E;
    private static final int COL_NOTE_BORDER = 0xFFA67B3B;
    private static final int COL_NOTE_STRIPE = 0xFF8F5E24;
    private static final int COL_NOTE_TITLE = 0xFF6B4216;

    private static final int[] CHAPTER_COLORS = {
            0xFF8A6542, // 1 Keg & Brewing Basics
            0xFFB8762E, // 2 Cavern Brews
            0xFF3A7B79, // 3 Cave-Aged Cheeses
            0xFFA65233, // 4 Fermented Snacks & Tavern Dishes
            0xFF6F8A3C, // 5 Cavern Izakaya & Wasabi Cellar
            0xFF9A6A46  // 6 Village & Underground Taverns
    };

    private static final int COL_BOOKMARK_TOC = 0xFF9A6B2F;

    private static final Component AUTHOR_LINE =
            Component.translatable("guide.cavernsbrewin.author")
                    .withStyle(ChatFormatting.ITALIC);

    // ------------------------------------------------------------------------------------------
    // Book model (measured and rebuilt inside init(), because it needs the live font)
    // ------------------------------------------------------------------------------------------
    private record Spread(int kind, int chapter, EntryPage left, EntryPage right) {
        boolean isToc() {
            return this.kind == KIND_TOC;
        }

        boolean isOverview() {
            return this.kind == KIND_OVERVIEW;
        }

        boolean isEntry() {
            return this.kind == KIND_ENTRY;
        }
    }

    private record EntryPage(int kind, int chapter, Item item, List<String> titleLines,
            List<String> descLines, List<String> noteLines, boolean noteHeading) {
    }

    public record Chapter(String id, String titleKey, String tocKey, String leftBodyKey,
            String rightBodyKey, Item iconItem, List<Item> items) {
    }

    // ------------------------------------------------------------------------------------------
    // Screen state
    // ------------------------------------------------------------------------------------------
    private int leftPos;
    private int topPos;
    private int pageY;
    private int leftTextX;
    private int rightTextX;
    private int spreadIndex;
    private int lineHeight = 10;
    private int noteLineHeight = 9;

    private List<Chapter> chapterList = List.of();
    private List<Spread> spreadList = List.of();
    private int[] overviewIndex = new int[0];
    private Map<Item, Integer> itemSpreadMap = new HashMap<>();

    private ItemStack hoveredStack = ItemStack.EMPTY;
    private Component hoveredText;

    public CavernBrewersGuideScreen() {
        super(Component.translatable("guide.cavernsbrewin.title"));
    }

    // ------------------------------------------------------------------------------------------
    // Chapter catalogue
    // ------------------------------------------------------------------------------------------
    private static List<Chapter> buildChapters() {
        List<Chapter> list = new ArrayList<>();

        // 1 - Keg & Brewing Basics (7)
        list.add(new Chapter("keg",
                "guide.cavernsbrewin.ch.keg.title",
                "guide.cavernsbrewin.ch.keg.toc",
                "guide.cavernsbrewin.ch.keg.left",
                "guide.cavernsbrewin.ch.keg.right",
                BCItems.KEG.get(),
                List.of(
                        CBItems.CAVERN_BREWERS_JOURNAL.get(),
                        BCItems.KEG.get(),
                        BCItems.TANKARD.get(),
                        Items.MAGMA_BLOCK,
                        Items.PACKED_ICE,
                        CBItems.TAVERN_TANKARD_RACK.get(),
                        CBItems.STACKED_WINE_CASKS.get())));

        // 2 - Cavern Brews (10)
        list.add(new Chapter("brews",
                "guide.cavernsbrewin.ch.brews.title",
                "guide.cavernsbrewin.ch.brews.toc",
                "guide.cavernsbrewin.ch.brews.left",
                "guide.cavernsbrewin.ch.brews.right",
                CBItems.AMBER_CAP_ALE.get(),
                List.of(
                        CBItems.GLOW_BERRY_CIDER.get(),
                        CBItems.AMBER_CAP_ALE.get(),
                        CBItems.DEEPSLATE_STOUT.get(),
                        CBItems.AMETHYST_SPARKLING_WINE.get(),
                        CBItems.SPORE_BLOSSOM_MEAD.get(),
                        CBItems.CINDER_PEPPER_FIREWATER.get(),
                        CBItems.SCULK_ABSINTHE.get(),
                        CBItems.MINER_GROG.get(),
                        CBItems.STALACTITE_SPRING_WHITE.get(),
                        CBItems.MOSSY_COPPER_STOUT.get())));

        // 3 - Cave-Aged Cheeses (6)
        list.add(new Chapter("cheese",
                "guide.cavernsbrewin.ch.cheese.title",
                "guide.cavernsbrewin.ch.cheese.toc",
                "guide.cavernsbrewin.ch.cheese.left",
                "guide.cavernsbrewin.ch.cheese.right",
                CBItems.SCULK_CHEESE_WHEEL.get(),
                List.of(
                        CBItems.UNRIPE_SCULK_CHEESE_WHEEL.get(),
                        CBItems.SCULK_CHEESE_WHEEL.get(),
                        CBItems.SCULK_CHEESE_WEDGE.get(),
                        CBItems.UNRIPE_AMBER_CHEESE_WHEEL.get(),
                        CBItems.AMBER_CHEESE_WHEEL.get(),
                        CBItems.AMBER_CHEESE_WEDGE.get())));

        // 4 - Fermented Snacks, Pairing Dishes & Tavern Dishes (10)
        list.add(new Chapter("tavern",
                "guide.cavernsbrewin.ch.tavern.title",
                "guide.cavernsbrewin.ch.tavern.toc",
                "guide.cavernsbrewin.ch.tavern.left",
                "guide.cavernsbrewin.ch.tavern.right",
                CBItems.TAVERN_CAVERN_PLATTER.get(),
                List.of(
                        CBItems.FERMENTED_CAVE_GARLIC.get(),
                        CBItems.PICKLED_AMBER_CAPS.get(),
                        CBItems.CINDER_KIMCHI.get(),
                        CBItems.GLOW_BERRY_KOMBUCHA_JERKY.get(),
                        CBItems.MOSS_SALT_BISCUITS.get(),
                        CBItems.ROCKSALT_MUSHROOM_ROLLS.get(),
                        CBItems.AMBER_CURD_MUSHROOM_PIE.get(),
                        CBItems.DEEPSLATE_SAUERKRAUT_POT.get(),
                        CBItems.TAVERN_CAVERN_PLATTER.get(),
                        CBItems.CINDER_CHEESE_FONDUE.get())));

        // 5 - Cavern Izakaya & Wasabi Cellar (7)
        list.add(new Chapter("izakaya",
                "guide.cavernsbrewin.ch.izakaya.title",
                "guide.cavernsbrewin.ch.izakaya.toc",
                "guide.cavernsbrewin.ch.izakaya.left",
                "guide.cavernsbrewin.ch.izakaya.right",
                CBItems.CAVERN_SAKE.get(),
                List.of(
                        CBItems.CAVERN_SAKE.get(),
                        CBItems.WASABI_GINGER_ALE.get(),
                        CBItems.AMBER_SPORE_LIQUEUR.get(),
                        CBItems.PICKLED_WASABI_STEMS.get(),
                        CBItems.CINDER_PEPPER_MISO_JERKY.get(),
                        CBItems.CAVERN_IZAKAYA_PLATTER.get(),
                        CBItems.SAKE_STEAMED_COD_POT.get())));

        // 6 - Village & Underground Taverns (4)
        list.add(new Chapter("village_taverns",
                "guide.cavernsbrewin.ch.village_taverns.title",
                "guide.cavernsbrewin.ch.village_taverns.toc",
                "guide.cavernsbrewin.ch.village_taverns.left",
                "guide.cavernsbrewin.ch.village_taverns.right",
                CBItems.STACKED_WINE_CASKS.get(),
                List.of(
                        CBItems.STACKED_WINE_CASKS.get(),
                        CBItems.TAVERN_TANKARD_RACK.get(),
                        CBItems.AMBER_CHEESE_WHEEL.get(),
                        CBItems.SCULK_CHEESE_WHEEL.get())));

        return list;
    }

    // ------------------------------------------------------------------------------------------
    // Book assembly (font-aware, re-run from init() whenever the font/language may have changed)
    // ------------------------------------------------------------------------------------------

    private void rebuildBook() {
        if (this.font == null) {
            return;
        }
        // Dynamically measure active font line height for the current language/font pack.
        this.lineHeight = Math.max(10, this.font.lineHeight + 1);
        this.noteLineHeight = Math.max(9, this.font.lineHeight);

        List<Chapter> chapters = buildChapters();
        List<Spread> spreads = new ArrayList<>();
        spreads.add(new Spread(KIND_TOC, -1, null, null));

        int[] overviews = new int[chapters.size()];
        Map<Item, Integer> itemPages = new HashMap<>();

        for (int c = 0; c < chapters.size(); c++) {
            overviews[c] = spreads.size();
            spreads.add(new Spread(KIND_OVERVIEW, c, null, null));

            List<EntryPage> pages = new ArrayList<>();
            for (Item item : chapters.get(c).items()) {
                List<EntryPage> itemEntries = new ArrayList<>();
                buildItemPages(chapters, c, item, itemEntries);
                // Keep multi-page items (description + recipe) on the same two-page spread:
                // if an item spans 2+ pages and would start on the right page, push it to the
                // left page of the next spread so both pages are visible side by side.
                if (itemEntries.size() > 1 && (pages.size() % 2 == 1)) {
                    pages.add(new EntryPage(EP_BLANK, c, null, List.of(), List.of(), List.of(),
                            false));
                }
                pages.addAll(itemEntries);
            }

            int firstSpread = spreads.size();
            for (int i = 0; i < pages.size(); i++) {
                EntryPage page = pages.get(i);
                if (page.kind() == EP_ITEM_FIRST && page.item() != null) {
                    itemPages.putIfAbsent(page.item(), firstSpread + i / 2);
                }
            }

            for (int i = 0; i < pages.size(); i += 2) {
                EntryPage left = pages.get(i);
                EntryPage right = (i + 1 < pages.size())
                        ? pages.get(i + 1)
                        : new EntryPage(EP_CHAPTER_END, c, null, List.of(), List.of(), List.of(),
                                false);
                spreads.add(new Spread(KIND_ENTRY, c, left, right));
            }
        }

        this.chapterList = chapters;
        this.spreadList = spreads;
        this.overviewIndex = overviews;
        this.itemSpreadMap = itemPages;
    }

    /**
     * Emits the {@link EntryPage}s for a single item: always one {@code ITEM_FIRST} page, then as
     * many {@code ITEM_CONT} pages as needed for any remaining description and recipe callout text.
     */
    private void buildItemPages(List<Chapter> chapters, int chapter, Item item,
            List<EntryPage> out) {
        Chapter ch = chapters.get(chapter);
        List<String> titleLines = entryTitleLines(new ItemStack(item));

        String path = itemPath(item);
        String descKey = "guide.cavernsbrewin.item." + path + ".desc";
        Component description = hasTranslation(descKey)
                ? Component.translatable(descKey)
                : Component.translatable(ch.rightBodyKey());
        List<String> desc = wrapLines(this.font, description.getString(), TEXT_W);

        String noteKey = "guide.cavernsbrewin.item." + path + ".recipe";
        List<String> notes = hasTranslation(noteKey)
                ? wrapLines(this.font, Component.translatable(noteKey).getString(), NOTE_TEXT_W)
                : List.of();

        // ---- Page 1: breadcrumb + framed icon + name + divider + as much text as fits ----
        int descY = firstPageDescY(titleLines.size());
        int firstAvail = Math.max(0, (PAGE_BODY_BOTTOM - descY) / this.lineHeight);
        int descIdx = Math.min(desc.size(), firstAvail);
        List<String> firstDesc = new ArrayList<>(desc.subList(0, descIdx));

        List<String> firstNote = new ArrayList<>();
        boolean firstNoteHeading = false;
        int noteIdx = 0;
        boolean noteHeadingPending = !notes.isEmpty();

        if (descIdx >= desc.size() && !notes.isEmpty()) {
            int boxTopMin = descY + descIdx * this.lineHeight + NOTE_BOX_GAP;
            int boxH = NOTE_HEAD_H + notes.size() * this.noteLineHeight + NOTE_BOX_TAIL;
            if (boxTopMin + boxH <= PAGE_BODY_BOTTOM) {
                firstNote.addAll(notes);
                firstNoteHeading = true;
                noteIdx = notes.size();
                noteHeadingPending = false;
            }
        }

        out.add(new EntryPage(EP_ITEM_FIRST, chapter, item, List.copyOf(titleLines),
                List.copyOf(firstDesc), List.copyOf(firstNote), firstNoteHeading));

        // ---- Continuation pages: auto-paginate overflow so zero text is ever truncated ----
        while (descIdx < desc.size() || noteIdx < notes.size()) {
            int avail = Math.max(0, (PAGE_BODY_BOTTOM - CONT_TEXT_Y) / this.lineHeight);
            int take = Math.min(desc.size() - descIdx, avail);
            List<String> contDesc = new ArrayList<>(desc.subList(descIdx, descIdx + take));
            descIdx += take;

            List<String> contNote = new ArrayList<>();
            boolean contNoteHeading = false;
            if (descIdx >= desc.size() && noteIdx < notes.size()) {
                int headH = noteHeadingPending ? NOTE_HEAD_H : 0;
                int boxTopMin = take > 0
                        ? CONT_TEXT_Y + take * this.lineHeight + NOTE_BOX_GAP
                        : CONT_TEXT_Y;
                int fitLines = Math.max(0,
                        (PAGE_BODY_BOTTOM - boxTopMin - headH - NOTE_BOX_TAIL) / this.noteLineHeight);
                int takeNote = Math.min(notes.size() - noteIdx, fitLines);
                if (takeNote > 0) {
                    contNote.addAll(notes.subList(noteIdx, noteIdx + takeNote));
                    noteIdx += takeNote;
                    contNoteHeading = noteHeadingPending;
                    noteHeadingPending = false;
                }
            }

            if (take == 0 && contNote.isEmpty()) {
                break;
            }

            out.add(new EntryPage(EP_ITEM_CONT, chapter, item, List.of(), List.copyOf(contDesc),
                    List.copyOf(contNote), contNoteHeading));
        }
    }

    private int firstPageDescY(int nameLineCount) {
        int nameY = ENTRY_FRAME_Y + ENTRY_FRAME_SIZE + ENTRY_NAME_GAP;
        int rule2Y = nameY + nameLineCount * this.lineHeight + 2;
        return rule2Y + 5;
    }

    private List<String> entryTitleLines(ItemStack stack) {
        List<String> lines = wrapLines(this.font, stack.getHoverName().getString(), TEXT_W);
        if (lines.size() <= ENTRY_NAME_MAX_LINES) {
            return lines;
        }
        List<String> cut = new ArrayList<>();
        cut.add(lines.get(0));
        StringBuilder rest = new StringBuilder();
        for (int i = 1; i < lines.size(); i++) {
            rest.append(lines.get(i));
        }
        cut.add(elide(this.font, rest.toString(), TEXT_W));
        return cut;
    }

    private static Component continuationTitle(Item item) {
        Component name = new ItemStack(item).getHoverName();
        String key = "guide.cavernsbrewin.cont_suffix";
        Component suffix = hasTranslation(key)
                ? Component.translatable(key)
                : Component.literal(" (Cont.)");
        return Component.empty().append(name).append(suffix);
    }

    private List<Chapter> chapters() {
        return this.chapterList;
    }

    // ------------------------------------------------------------------------------------------
    // Screen lifecycle
    // ------------------------------------------------------------------------------------------
    @Override
    protected void init() {
        this.leftPos = (this.width - BOOK_W) / 2;
        this.topPos = (this.height - BOOK_H) / 2;
        this.pageY = this.topPos + PAGE_MARGIN;
        this.leftTextX = this.leftPos + PAGE_MARGIN + TEXT_PAD;
        this.rightTextX = this.leftPos + PAGE_MARGIN + PAGE_W + SPINE_W + TEXT_PAD;

        Spread previous = this.spreadList.isEmpty() ? null : spread();

        rebuildBook();
        this.spreadIndex = resolveAnchor(previous);
    }

    private Spread spread() {
        return this.spreadList.get(this.spreadIndex);
    }

    private int resolveAnchor(Spread previous) {
        if (this.spreadList.isEmpty()) {
            return 0;
        }
        if (previous != null) {
            for (int i = 0; i < this.spreadList.size(); i++) {
                Spread s = this.spreadList.get(i);
                if (s.kind() == previous.kind() && s.chapter() == previous.chapter()
                        && samePage(s.left(), previous.left())
                        && samePage(s.right(), previous.right())) {
                    return i;
                }
            }
            Item anchorItem = previous.left() != null ? previous.left().item() : null;
            if (anchorItem == null && previous.right() != null) {
                anchorItem = previous.right().item();
            }
            if (anchorItem != null) {
                Integer target = this.itemSpreadMap.get(anchorItem);
                if (target != null) {
                    return Math.max(0, Math.min(target, this.spreadList.size() - 1));
                }
            }
        }
        return 0;
    }

    private static boolean samePage(EntryPage a, EntryPage b) {
        if (a == null || b == null) {
            return a == b;
        }
        return a.kind() == b.kind() && a.chapter() == b.chapter() && a.item() == b.item();
    }

    private int pageBottom() {
        return this.pageY + PAGE_H - BOTTOM_PAD;
    }

    // ------------------------------------------------------------------------------------------
    // Navigation
    // ------------------------------------------------------------------------------------------
    private void goToSpread(int index) {
        if (this.spreadList.isEmpty()) {
            return;
        }
        int clamped = Math.max(0, Math.min(index, this.spreadList.size() - 1));
        if (clamped == this.spreadIndex) {
            return;
        }
        this.spreadIndex = clamped;
        playPageSound();
    }

    private void goToChapterOverview(int chapter) {
        if (chapter < 0 || chapter >= this.overviewIndex.length) {
            return;
        }
        goToSpread(this.overviewIndex[chapter]);
    }

    private void goToItem(Item item) {
        Integer target = this.itemSpreadMap.get(item);
        if (target != null) {
            goToSpread(target);
        }
    }

    private void playPageSound() {
        if (this.minecraft != null) {
            this.minecraft.getSoundManager()
                    .play(SimpleSoundInstance.forUI(SoundEvents.BOOK_PAGE_TURN, 1.0F));
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        if (delta > 0.0D) {
            goToSpread(this.spreadIndex - 1);
            return true;
        }
        if (delta < 0.0D) {
            goToSpread(this.spreadIndex + 1);
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_LEFT || keyCode == GLFW.GLFW_KEY_PAGE_UP) {
            goToSpread(this.spreadIndex - 1);
            return true;
        }
        if (keyCode == GLFW.GLFW_KEY_RIGHT || keyCode == GLFW.GLFW_KEY_PAGE_DOWN) {
            goToSpread(this.spreadIndex + 1);
            return true;
        }
        if (keyCode == GLFW.GLFW_KEY_HOME) {
            goToSpread(0);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    // ------------------------------------------------------------------------------------------
    // Rendering
    // ------------------------------------------------------------------------------------------
    @Override
    public void render(PoseStack pose, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(pose);
        BookGraphics guiGraphics = new BookGraphics(pose);

        this.hoveredStack = ItemStack.EMPTY;
        this.hoveredText = null;

        if (this.font == null || this.spreadList.isEmpty()) {
            super.render(pose, mouseX, mouseY, partialTick);
            return;
        }

        this.renderBook(guiGraphics);
        this.renderBookmarks(guiGraphics, mouseX, mouseY);
        this.renderPages(guiGraphics, mouseX, mouseY);
        this.renderBar(guiGraphics, mouseX, mouseY);

        super.render(pose, mouseX, mouseY, partialTick);

        if (this.hoveredText != null) {
            guiGraphics.renderTooltip(this.font, this.hoveredText, mouseX, mouseY);
        } else if (!this.hoveredStack.isEmpty()) {
            guiGraphics.renderTooltip(this.font, this.hoveredStack, mouseX, mouseY);
        }
    }

    private void renderBook(BookGraphics guiGraphics) {
        int x = this.leftPos;
        int y = this.topPos;

        // Drop shadow
        guiGraphics.fill(x + 4, y + 4, x + BOOK_W + 4, y + BOOK_H + 4, 0x50000000);

        // Cover
        guiGraphics.fill(x - 2, y - 2, x + BOOK_W + 2, y + BOOK_H + 2, 0xFF4A3624);
        guiGraphics.fill(x, y, x + BOOK_W, y + BOOK_H, COL_PAGE);

        // Spine
        int spineX = x + PAGE_MARGIN + PAGE_W;
        guiGraphics.fill(spineX, y + PAGE_MARGIN, spineX + SPINE_W, y + BOOK_H - PAGE_MARGIN,
                COL_SPINE);
        guiGraphics.fill(spineX + SPINE_W / 2, y + PAGE_MARGIN, spineX + SPINE_W / 2 + 1,
                y + BOOK_H - PAGE_MARGIN, COL_SPINE_LINE);

        // Page edge highlights
        guiGraphics.fill(x, y + BOOK_H - 1, x + BOOK_W, y + BOOK_H, 0xFFE2D2B2);
        guiGraphics.fill(x, y, x + BOOK_W, y + 1, 0xFFE2D2B2);
    }

    private void renderBookmarks(BookGraphics guiGraphics, int mouseX, int mouseY) {
        for (int i = 0; i < BM_COUNT; i++) {
            boolean active = bookmarkActive(i);
            int base = bookmarkColor(i);
            int reach = active ? BM_REACH : 0;
            int x = this.leftPos - BM_W + 2 - reach;
            int y = this.topPos + BM_TOP + i * BM_STEP;
            int w = BM_W + reach;

            int fill = active ? brighten(base, 1.18F) : brighten(base, 0.74F);
            int border = brighten(base, 0.45F);

            guiGraphics.fill(x, y, x + w, y + BM_H, fill);
            guiGraphics.fill(x, y, x + w, y + 1, border);
            guiGraphics.fill(x, y + BM_H - 1, x + w, y + BM_H, border);
            guiGraphics.fill(x, y, x + 1, y + BM_H, border);
            guiGraphics.fill(x + w - 1, y, x + w, y + BM_H, border);

            guiGraphics.renderItem(new ItemStack(bookmarkIcon(i)),
                    x + (w - ICON_SIZE) / 2, y + (BM_H - ICON_SIZE) / 2);

            if (hovering(this.leftPos - BM_W + 2 - BM_REACH, y, BM_W + BM_REACH, BM_H, mouseX,
                    mouseY)) {
                this.hoveredText = Component.translatable(bookmarkLabelKey(i));
            }
        }
    }

    private void renderPages(BookGraphics guiGraphics, int mouseX, int mouseY) {
        Spread spread = spread();
        if (spread.isToc()) {
            renderTocLeft(guiGraphics);
            renderTocRight(guiGraphics, mouseX, mouseY);
        } else if (spread.isOverview()) {
            renderOverviewLeft(guiGraphics, spread.chapter());
            renderOverviewRight(guiGraphics, spread.chapter(), mouseX, mouseY);
        } else {
            if (spread.left() != null) {
                renderEntryPage(guiGraphics, this.leftTextX, spread.left(), mouseX, mouseY);
            }
            if (spread.right() != null) {
                renderEntryPage(guiGraphics, this.rightTextX, spread.right(), mouseX, mouseY);
            }
        }
    }

    // ---- Spread 0: cover + dedicated full-page table of contents -----------------------------

    private void renderTocLeft(BookGraphics guiGraphics) {
        int x = this.leftTextX;
        int top = this.pageY;

        guiGraphics.renderItem(new ItemStack(CBItems.CAVERN_BREWERS_JOURNAL.get()), x,
                top + HEADER_ICON_Y);
        drawHeading(guiGraphics, x + ICON_SIZE + 4, top + HEADER_TEXT_Y,
                "guide.cavernsbrewin.title", TEXT_W - ICON_SIZE - 4);
        guiGraphics.fill(x, top + RULE_Y, x + TEXT_W, top + RULE_Y + 1, COL_RULE);

        int centerX = x + TEXT_W / 2;
        guiGraphics.drawCenteredString(this.font, AUTHOR_LINE, centerX, top + BODY_Y,
                COL_INK_FAINT);

        int ruleY = top + BODY_Y + this.lineHeight + 2;
        guiGraphics.fill(x, ruleY, x + TEXT_W, ruleY + 1, COL_RULE);

        int bodyY = ruleY + 5;
        drawWrapped(guiGraphics, x, bodyY, linesThatFit(bodyY, pageBottom()),
                Component.translatable("guide.cavernsbrewin.cover.intro"), COL_INK);
    }

    private void renderTocRight(BookGraphics guiGraphics, int mouseX, int mouseY) {
        int x = this.rightTextX;
        int top = this.pageY;

        guiGraphics.drawCenteredString(this.font,
                Component.translatable("guide.cavernsbrewin.toc_btn"), x + TEXT_W / 2, top + 14,
                COL_HEADING);
        guiGraphics.fill(x, top + RULE_Y, x + TEXT_W, top + RULE_Y + 1, COL_RULE);

        // Full-page Table of Contents: chapter buttons only (no body text above buttons).
        int count = chapters().size();
        int btnH = tocBtnHeight(count);
        int step = btnH + TOC_BTN_GAP;
        for (int c = 0; c < count; c++) {
            int y = top + TOC_BTN_TOP + c * step;
            if (y + btnH > pageBottom()) {
                break;
            }
            drawTocButton(guiGraphics, x, y, TEXT_W, btnH, c, mouseX, mouseY);
        }
    }

    /**
     * Height of one Table of Contents button. Buttons shrink uniformly as chapters are added so the
     * catalogue always fits between {@link #TOC_BTN_TOP} and {@link #PAGE_BODY_BOTTOM}.
     */
    private static int tocBtnHeight(int chapterCount) {
        int n = Math.max(1, chapterCount);
        int available = PAGE_BODY_BOTTOM - TOC_BTN_TOP;
        int fit = (available - TOC_BTN_GAP * (n - 1)) / n;
        return Math.max(12, Math.min(TOC_BTN_H, fit));
    }

    private void drawTocButton(BookGraphics guiGraphics, int x, int y, int w, int h, int chapter,
            int mouseX, int mouseY) {
        Chapter ch = chapters().get(chapter);
        int accent = CHAPTER_COLORS[chapter % CHAPTER_COLORS.length];
        boolean hovered = hovering(x, y, w, h, mouseX, mouseY);

        guiGraphics.fill(x, y, x + w, y + h, hovered ? COL_BTN_BG_HOVER : COL_BTN_BG);
        guiGraphics.fill(x, y, x + w, y + 1, COL_BTN_BORDER);
        guiGraphics.fill(x, y + h - 1, x + w, y + h, COL_BTN_BORDER);
        guiGraphics.fill(x, y, x + 1, y + h, COL_BTN_BORDER);
        guiGraphics.fill(x + w - 1, y, x + w, y + h, COL_BTN_BORDER);

        // Chapter accent stripe + index number
        guiGraphics.fill(x + 1, y + 1, x + 4, y + h - 1, accent);
        String number = String.valueOf(chapter + 1);
        int textY = y + (h - 8) / 2;
        guiGraphics.drawString(this.font, number, x + 7, textY, COL_INK_FAINT, false);

        String label = elide(this.font, Component.translatable(ch.tocKey()).getString(),
                w - 16 - 8);
        guiGraphics.drawString(this.font, label, x + 16, textY, hovered ? COL_ACCENT : COL_INK,
                false);
    }

    // ---- Chapter overview spread -------------------------------------------------------------

    private void renderOverviewLeft(BookGraphics guiGraphics, int chapter) {
        Chapter ch = chapters().get(chapter);
        int x = this.leftTextX;
        int top = this.pageY;

        guiGraphics.renderItem(new ItemStack(ch.iconItem()), x, top + HEADER_ICON_Y);
        drawHeading(guiGraphics, x + ICON_SIZE + 4, top + HEADER_TEXT_Y, ch.titleKey(),
                TEXT_W - ICON_SIZE - 4);
        guiGraphics.fill(x, top + RULE_Y, x + TEXT_W, top + RULE_Y + 1, COL_RULE);

        int bodyY = top + BODY_Y;
        drawWrapped(guiGraphics, x, bodyY, linesThatFit(bodyY, pageBottom()),
                Component.translatable(ch.leftBodyKey()), COL_INK);
    }

    private void renderOverviewRight(BookGraphics guiGraphics, int chapter, int mouseX,
            int mouseY) {
        Chapter ch = chapters().get(chapter);
        int x = this.rightTextX;
        int top = this.pageY;

        int bodyY = top + BODY_Y;
        int bodyMaxLines = linesThatFit(bodyY, top + GRID_RULE_Y - 4);
        drawWrapped(guiGraphics, x, bodyY, bodyMaxLines, Component.translatable(ch.rightBodyKey()),
                COL_INK);

        guiGraphics.fill(x, top + GRID_RULE_Y, x + TEXT_W, top + GRID_RULE_Y + 1, COL_RULE);
        guiGraphics.drawCenteredString(this.font,
                Component.translatable("guide.cavernsbrewin.entries_hint"), x + TEXT_W / 2,
                top + GRID_LABEL_Y, COL_ACCENT);

        renderItemGrid(guiGraphics, chapter, mouseX, mouseY);
    }

    private void renderItemGrid(BookGraphics guiGraphics, int chapter, int mouseX, int mouseY) {
        List<Item> items = chapters().get(chapter).items();
        int count = Math.min(items.size(), GRID_COLS * GRID_ROWS);
        if (count <= 0) {
            return;
        }
        int rows = (count + GRID_COLS - 1) / GRID_COLS;
        int perRow = (count + rows - 1) / rows;

        for (int i = 0; i < count; i++) {
            int row = i / perRow;
            int col = i % perRow;
            int rowCount = Math.min(perRow, count - row * perRow);
            int rowWidth = ICON_SIZE + (rowCount - 1) * GRID_SPACING_X;
            int startX = this.rightTextX + (TEXT_W - rowWidth) / 2;
            int iconX = startX + col * GRID_SPACING_X;
            int iconY = this.pageY + GRID_ROW0_Y + row * GRID_SPACING_Y;

            ItemStack stack = new ItemStack(items.get(i));
            boolean hovered = hovering(iconX, iconY, ICON_SIZE, ICON_SIZE, mouseX, mouseY);
            guiGraphics.fill(iconX - 2, iconY - 2, iconX + ICON_SIZE + 2, iconY + ICON_SIZE + 2,
                    hovered ? COL_HOVER_GLOW : COL_SLOT);
            guiGraphics.renderItem(stack, iconX, iconY);

            if (hovered) {
                this.hoveredStack = stack;
            }
        }
    }

    private Item gridItemAt(int chapter, double mouseX, double mouseY) {
        List<Item> items = chapters().get(chapter).items();
        int count = Math.min(items.size(), GRID_COLS * GRID_ROWS);
        if (count <= 0) {
            return null;
        }
        int rows = (count + GRID_COLS - 1) / GRID_COLS;
        int perRow = (count + rows - 1) / rows;

        for (int i = 0; i < count; i++) {
            int row = i / perRow;
            int col = i % perRow;
            int rowCount = Math.min(perRow, count - row * perRow);
            int rowWidth = ICON_SIZE + (rowCount - 1) * GRID_SPACING_X;
            int startX = this.rightTextX + (TEXT_W - rowWidth) / 2;
            int iconX = startX + col * GRID_SPACING_X;
            int iconY = this.pageY + GRID_ROW0_Y + row * GRID_SPACING_Y;
            if (hovering(iconX, iconY, ICON_SIZE, ICON_SIZE, mouseX, mouseY)) {
                return items.get(i);
            }
        }
        return null;
    }

    // ---- Per-item entry pages ----------------------------------------------------------------

    private void renderEntryPage(BookGraphics guiGraphics, int textX, EntryPage page, int mouseX,
            int mouseY) {
        if (page.kind() == EP_BLANK) {
            return;
        }
        if (page.kind() == EP_CHAPTER_END) {
            renderChapterEndPage(guiGraphics, textX, page.chapter(), mouseX, mouseY);
            return;
        }

        int pageTop = this.pageY;
        int bottom = pageTop + PAGE_BODY_BOTTOM;
        int centerX = textX + TEXT_W / 2;
        boolean first = page.kind() == EP_ITEM_FIRST;

        // (a) Muted header (chapter breadcrumb or "<Item Name> (Cont.)") + divider
        String rawHeader = first
                ? Component.translatable(chapters().get(page.chapter()).titleKey()).getString()
                : continuationTitle(page.item()).getString();
        String header = elide(this.font, rawHeader, TEXT_W);
        guiGraphics.drawString(this.font, header, textX, pageTop + ENTRY_HEADER_Y, COL_INK_FAINT,
                false);
        guiGraphics.fill(textX, pageTop + ENTRY_RULE_Y, textX + TEXT_W, pageTop + ENTRY_RULE_Y + 1,
                COL_RULE);

        int textY;
        if (first) {
            // (b) Centred 2x item icon inside a parchment frame
            ItemStack stack = new ItemStack(page.item());
            int frameX = centerX - ENTRY_FRAME_SIZE / 2;
            int frameY = pageTop + ENTRY_FRAME_Y;
            guiGraphics.fill(frameX, frameY, frameX + ENTRY_FRAME_SIZE, frameY + ENTRY_FRAME_SIZE,
                    COL_FRAME_BG);
            guiGraphics.fill(frameX, frameY, frameX + ENTRY_FRAME_SIZE, frameY + 1, COL_FRAME_EDGE);
            guiGraphics.fill(frameX, frameY + ENTRY_FRAME_SIZE - 1, frameX + ENTRY_FRAME_SIZE,
                    frameY + ENTRY_FRAME_SIZE, COL_FRAME_EDGE);
            guiGraphics.fill(frameX, frameY + 1, frameX + 1, frameY + ENTRY_FRAME_SIZE - 1,
                    COL_FRAME_EDGE);
            guiGraphics.fill(frameX + ENTRY_FRAME_SIZE - 1, frameY + 1,
                    frameX + ENTRY_FRAME_SIZE, frameY + ENTRY_FRAME_SIZE - 1, COL_FRAME_EDGE);

            int iconX = frameX + (ENTRY_FRAME_SIZE - ENTRY_ICON_SIZE) / 2;
            int iconY = frameY + (ENTRY_FRAME_SIZE - ENTRY_ICON_SIZE) / 2;
            if (hovering(iconX, iconY, ENTRY_ICON_SIZE, ENTRY_ICON_SIZE, mouseX, mouseY)) {
                this.hoveredStack = stack;
            }
            guiGraphics.pose().pushPose();
            guiGraphics.pose().translate((float) iconX, (float) iconY, 0.0F);
            guiGraphics.pose().scale((float) ENTRY_ICON_SCALE, (float) ENTRY_ICON_SCALE, 1.0F);
            guiGraphics.renderItem(stack, 0, 0);
            guiGraphics.pose().popPose();

            int nameY = pageTop + ENTRY_FRAME_Y + ENTRY_FRAME_SIZE + ENTRY_NAME_GAP;
            List<String> nameLines = page.titleLines();
            for (int i = 0; i < nameLines.size(); i++) {
                String line = nameLines.get(i);
                guiGraphics.drawString(this.font, line, centerX - this.font.width(line) / 2,
                        nameY + i * this.lineHeight, COL_HEADING, false);
            }

            // (c) Divider under the name
            int rule2Y = nameY + nameLines.size() * this.lineHeight + 2;
            guiGraphics.fill(textX, rule2Y, textX + TEXT_W, rule2Y + 1, COL_RULE);
            textY = pageTop + firstPageDescY(nameLines.size());
        } else {
            textY = pageTop + CONT_TEXT_Y;
        }

        // (d) Description lines
        List<String> descLines = page.descLines();
        for (int i = 0; i < descLines.size(); i++) {
            guiGraphics.drawString(this.font, descLines.get(i), textX,
                    textY + i * this.lineHeight, COL_INK, false);
        }

        // (e) Recipe / brewing notes callout box, bottom-anchored
        if (!page.noteLines().isEmpty()) {
            drawNoteBox(guiGraphics, textX, bottom, page.noteLines(), page.noteHeading());
        }
    }

    private void drawNoteBox(BookGraphics guiGraphics, int textX, int bottom,
            List<String> noteLines, boolean heading) {
        int headH = heading ? NOTE_HEAD_H : 4;
        int boxH = headH + noteLines.size() * this.noteLineHeight + NOTE_BOX_TAIL;
        int boxTop = bottom - boxH;

        guiGraphics.fill(textX, boxTop, textX + TEXT_W, bottom, COL_NOTE_BG);
        guiGraphics.fill(textX, boxTop, textX + TEXT_W, boxTop + 1, COL_NOTE_BORDER);
        guiGraphics.fill(textX, bottom - 1, textX + TEXT_W, bottom, COL_NOTE_BORDER);
        guiGraphics.fill(textX, boxTop, textX + 1, bottom, COL_NOTE_BORDER);
        guiGraphics.fill(textX + TEXT_W - 1, boxTop, textX + TEXT_W, bottom, COL_NOTE_BORDER);
        guiGraphics.fill(textX + 1, boxTop + 1, textX + 4, bottom - 1, COL_NOTE_STRIPE);

        if (heading) {
            String headingText = elide(this.font, Component
                    .translatable("guide.cavernsbrewin.recipe_heading").getString(),
                    TEXT_W - 10);
            guiGraphics.drawString(this.font, headingText, textX + 7, boxTop + 3,
                    COL_NOTE_TITLE, false);
        }
        for (int i = 0; i < noteLines.size(); i++) {
            int lineY = boxTop + headH + i * this.noteLineHeight;
            if (lineY + this.noteLineHeight > bottom - 1) {
                break;
            }
            guiGraphics.drawString(this.font, noteLines.get(i), textX + 7, lineY, COL_INK, false);
        }
    }

    private int chapterEndTitleY() {
        return this.pageY + PAGE_H / 2 + END_TITLE_DY;
    }

    private int chapterEndFeaturedX(int textX) {
        return textX + TEXT_W / 2 - ICON_SIZE / 2;
    }

    private int chapterEndFeaturedY() {
        return chapterEndTitleY() + 48;
    }

    private void renderChapterEndPage(BookGraphics guiGraphics, int textX, int chapter, int mouseX,
            int mouseY) {
        if (chapter < 0 || chapter >= chapters().size()) {
            return;
        }
        Chapter ch = chapters().get(chapter);
        int centerX = textX + TEXT_W / 2;
        int y = chapterEndTitleY();

        String title = elide(this.font, Component.translatable(ch.titleKey()).getString(), TEXT_W);
        guiGraphics.drawString(this.font, title, centerX - this.font.width(title) / 2, y,
                COL_HEADING, false);
        guiGraphics.fill(textX, y + 13, textX + TEXT_W, y + 14, COL_RULE);
        guiGraphics.drawCenteredString(this.font,
                Component.translatable("guide.cavernsbrewin.chapter_end"), centerX, y + 19,
                COL_INK_FAINT);

        guiGraphics.drawCenteredString(this.font,
                Component.translatable("guide.cavernsbrewin.featured"), centerX, y + 34,
                COL_ACCENT);
        ItemStack featured = new ItemStack(ch.iconItem());
        int iconX = chapterEndFeaturedX(textX);
        int iconY = chapterEndFeaturedY();
        boolean hovered = hovering(iconX - 3, iconY - 3, ICON_SIZE + 6, ICON_SIZE + 6, mouseX,
                mouseY);
        guiGraphics.fill(iconX - 3, iconY - 3, iconX + ICON_SIZE + 3, iconY + ICON_SIZE + 3,
                hovered ? COL_HOVER_GLOW : COL_SLOT);
        guiGraphics.renderItem(featured, iconX, iconY);
        if (hovered) {
            this.hoveredStack = featured;
        }
    }

    // ---- Bottom navigation bar ---------------------------------------------------------------

    private int barY() {
        return this.topPos + BOOK_H + 5;
    }

    private int prevX() {
        return this.leftPos + BAR_SIDE_PAD;
    }

    private int chapterBtnX() {
        return prevX() + BAR_BTN_W + BAR_GAP;
    }

    private int contentsX() {
        return chapterBtnX() + BAR_CHAPTER_W + BAR_GAP;
    }

    private int nextX() {
        return contentsX() + BAR_TOC_W + BAR_GAP;
    }

    private void renderBar(BookGraphics guiGraphics, int mouseX, int mouseY) {
        int y = barY();
        Spread spread = spread();

        drawBarButton(guiGraphics, prevX(), y, BAR_BTN_W, "guide.cavernsbrewin.prev",
                this.spreadIndex > 0, mouseX, mouseY);
        drawBarButton(guiGraphics, chapterBtnX(), y, BAR_CHAPTER_W,
                "guide.cavernsbrewin.back_to_chapter", spread.isEntry(), mouseX, mouseY);
        drawBarButton(guiGraphics, contentsX(), y, BAR_TOC_W, "guide.cavernsbrewin.toc_btn",
                this.spreadIndex != 0, mouseX, mouseY);
        drawBarButton(guiGraphics, nextX(), y, BAR_BTN_W, "guide.cavernsbrewin.next",
                this.spreadIndex < spreadList.size() - 1, mouseX, mouseY);

        String indicator = (this.spreadIndex + 1) + " / " + spreadList.size();
        int indicatorX = this.leftPos + BOOK_W - BAR_SIDE_PAD - this.font.width(indicator);
        guiGraphics.drawString(this.font, indicator, indicatorX, y + (BAR_H - 8) / 2, COL_BAR_TEXT,
                false);
    }

    private void drawBarButton(BookGraphics guiGraphics, int x, int y, int w, String labelKey,
            boolean enabled, int mouseX, int mouseY) {
        boolean hovered = enabled && hovering(x, y, w, BAR_H, mouseX, mouseY);

        guiGraphics.fill(x, y, x + w, y + BAR_H, hovered ? COL_BTN_BG_HOVER : COL_BTN_BG);
        int border = enabled ? COL_BTN_BORDER : 0xFFD8CBB0;
        guiGraphics.fill(x, y, x + w, y + 1, border);
        guiGraphics.fill(x, y + BAR_H - 1, x + w, y + BAR_H, border);
        guiGraphics.fill(x, y, x + 1, y + BAR_H, border);
        guiGraphics.fill(x + w - 1, y, x + w, y + BAR_H, border);

        String label = elide(this.font, Component.translatable(labelKey).getString(), w - 8);
        int color = enabled ? (hovered ? COL_ACCENT : COL_INK) : COL_INK_FAINT;
        guiGraphics.drawString(this.font, label, x + (w - this.font.width(label)) / 2,
                y + (BAR_H - 8) / 2, color, false);
    }

    // ------------------------------------------------------------------------------------------
    // Input
    // ------------------------------------------------------------------------------------------
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0 || this.spreadList.isEmpty()) {
            return super.mouseClicked(mouseX, mouseY, button);
        }
        Spread spread = spread();

        // Table of contents jump buttons (geometry matches renderTocRight/_tocBtnHeight)
        if (spread.isToc()) {
            int count = chapters().size();
            int btnH = tocBtnHeight(count);
            int step = btnH + TOC_BTN_GAP;
            for (int c = 0; c < count; c++) {
                int y = this.pageY + TOC_BTN_TOP + c * step;
                if (y + btnH > this.pageY + PAGE_BODY_BOTTOM) {
                    break;
                }
                if (hovering(this.rightTextX, y, TEXT_W, btnH, mouseX, mouseY)) {
                    goToChapterOverview(c);
                    return true;
                }
            }
        }

        // Strictly 3 fixed top-level bookmarks
        for (int i = 0; i < BM_COUNT; i++) {
            int y = this.topPos + BM_TOP + i * BM_STEP;
            if (hovering(this.leftPos - BM_W + 2 - BM_REACH, y, BM_W + BM_REACH, BM_H, mouseX,
                    mouseY)) {
                goToSpread(bookmarkTarget(i));
                return true;
            }
        }

        // Bottom bar
        int barY = barY();
        if (this.spreadIndex > 0 && hovering(prevX(), barY, BAR_BTN_W, BAR_H, mouseX, mouseY)) {
            goToSpread(this.spreadIndex - 1);
            return true;
        }
        if (spread.isEntry() && hovering(chapterBtnX(), barY, BAR_CHAPTER_W, BAR_H, mouseX,
                mouseY)) {
            goToChapterOverview(spread.chapter());
            return true;
        }
        if (this.spreadIndex != 0 && hovering(contentsX(), barY, BAR_TOC_W, BAR_H, mouseX,
                mouseY)) {
            goToSpread(0);
            return true;
        }
        if (this.spreadIndex < spreadList.size() - 1 && hovering(nextX(), barY, BAR_BTN_W, BAR_H,
                mouseX, mouseY)) {
            goToSpread(this.spreadIndex + 1);
            return true;
        }

        // Overview item grid -> jump straight to that item's first page
        if (spread.isOverview()) {
            Item clicked = gridItemAt(spread.chapter(), mouseX, mouseY);
            if (clicked != null) {
                goToItem(clicked);
                return true;
            }
        }

        // Featured item on a chapter-end page -> jump to its entry page
        if (spread.isEntry() && spread.right() != null
                && spread.right().kind() == EP_CHAPTER_END && spread.chapter() >= 0
                && spread.chapter() < chapters().size()) {
            int iconX = chapterEndFeaturedX(this.rightTextX);
            int iconY = chapterEndFeaturedY();
            if (hovering(iconX - 3, iconY - 3, ICON_SIZE + 6, ICON_SIZE + 6, mouseX, mouseY)) {
                goToItem(chapters().get(spread.chapter()).iconItem());
                return true;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    // ------------------------------------------------------------------------------------------
    // The three fixed top-level bookmarks: Cover/TOC, Cavern Brews, Cheese & Tavern Food
    // ------------------------------------------------------------------------------------------
    private boolean bookmarkActive(int index) {
        Spread spread = spread();
        return switch (index) {
            case 0 -> spread.isToc() || (!spread.isToc() && spread.chapter() == CH_KEG);
            case 1 -> !spread.isToc() && spread.chapter() == CH_BREWS;
            case 2 -> !spread.isToc()
                    && (spread.chapter() == CH_CHEESE || spread.chapter() == CH_TAVERN
                            || spread.chapter() == CH_IZAKAYA);
            default -> false;
        };
    }

    private int bookmarkTarget(int index) {
        return switch (index) {
            case 0 -> 0;
            case 1 -> overviewIndexOrZero(CH_BREWS);
            case 2 -> overviewIndexOrZero(CH_CHEESE);
            default -> 0;
        };
    }

    private int overviewIndexOrZero(int chapter) {
        return (chapter >= 0 && chapter < this.overviewIndex.length) ? this.overviewIndex[chapter]
                : 0;
    }

    private Item bookmarkIcon(int index) {
        return switch (index) {
            case 0 -> CBItems.CAVERN_BREWERS_JOURNAL.get();
            case 1 -> CBItems.AMBER_CAP_ALE.get();
            case 2 -> CBItems.SCULK_CHEESE_WHEEL.get();
            default -> CBItems.CAVERN_BREWERS_JOURNAL.get();
        };
    }

    private String bookmarkLabelKey(int index) {
        return switch (index) {
            case 0 -> "guide.cavernsbrewin.bookmark.toc";
            case 1 -> "guide.cavernsbrewin.bookmark.brews";
            case 2 -> "guide.cavernsbrewin.bookmark.cheese_food";
            default -> "guide.cavernsbrewin.bookmark.toc";
        };
    }

    private int bookmarkColor(int index) {
        return switch (index) {
            case 0 -> COL_BOOKMARK_TOC;
            case 1 -> CHAPTER_COLORS[CH_BREWS];
            case 2 -> CHAPTER_COLORS[CH_CHEESE];
            default -> COL_BOOKMARK_TOC;
        };
    }

    // ------------------------------------------------------------------------------------------
    // Text helpers (CJK kinsoku line breaking + dynamic line height)
    // ------------------------------------------------------------------------------------------

    private int linesThatFit(int startY, int maxY) {
        return Math.max(1, (maxY - startY) / this.lineHeight);
    }

    private static List<String> wrapLines(Font font, String text, int maxWidth) {
        List<String> out = new ArrayList<>();
        if (text == null || text.isEmpty()) {
            out.add("");
            return out;
        }
        int limit = Math.max(12, maxWidth);
        for (String paragraph : text.split("\n", -1)) {
            out.addAll(wrapParagraph(font, paragraph, limit));
        }
        return out;
    }

    private static List<String> wrapParagraph(Font font, String paragraph, int limit) {
        List<String> lines = new ArrayList<>();
        if (paragraph.isEmpty()) {
            lines.add("");
            return lines;
        }

        List<String> tokens = tokenize(font, paragraph, limit);
        StringBuilder cur = new StringBuilder();

        for (String token : tokens) {
            if (token.equals(" ")) {
                if (cur.length() == 0) {
                    continue;
                }
                if (font.width(cur.toString() + " ") <= limit) {
                    cur.append(' ');
                }
                continue;
            }

            if (cur.length() == 0 || font.width(cur + token) <= limit) {
                cur.append(token);
                continue;
            }

            stripTrailingSpaces(cur);

            if (isNoLineStart(token.charAt(0))) {
                int overflow = font.width(cur + token) - limit;
                if (overflow <= KINSOKU_SLACK || cur.codePointCount(0, cur.length()) <= 1) {
                    cur.append(token);
                    continue;
                }
                int cp = cur.codePointBefore(cur.length());
                int split = cur.length() - Character.charCount(cp);
                String head = cur.substring(0, split);
                String pulled = cur.substring(split);
                lines.add(head.stripTrailing());
                cur = new StringBuilder(pulled).append(token);
                continue;
            }

            StringBuilder carry = new StringBuilder();
            while (cur.length() > 1 && isNoLineEnd(cur.charAt(cur.length() - 1))) {
                char c = cur.charAt(cur.length() - 1);
                cur.deleteCharAt(cur.length() - 1);
                carry.insert(0, c);
            }
            String carryText = carry.toString();
            if (!carryText.isEmpty() && font.width(carryText + token) > limit) {
                cur.append(carryText);
                carryText = "";
            }
            lines.add(cur.toString().stripTrailing());
            cur = new StringBuilder(carryText).append(token);
        }

        if (cur.length() > 0) {
            lines.add(cur.toString().stripTrailing());
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return lines;
    }

    private static List<String> tokenize(Font font, String s, int limit) {
        List<String> out = new ArrayList<>();
        int n = s.length();
        int i = 0;
        while (i < n) {
            char c = s.charAt(i);
            if (c == ' ' || c == '\t') {
                out.add(" ");
                i++;
                continue;
            }
            if (isNoLineStart(c) || isNoLineEnd(c)) {
                out.add(String.valueOf(c));
                i++;
                continue;
            }
            if (isWordChar(c)) {
                int j = i + 1;
                while (j < n) {
                    char d = s.charAt(j);
                    if (d == ' ' || d == '\t' || isNoLineStart(d) || isNoLineEnd(d)
                            || !isWordChar(d)) {
                        break;
                    }
                    j++;
                }
                String token = s.substring(i, j);
                i = j;
                if (font.width(token) > limit) {
                    int k = 0;
                    while (k < token.length()) {
                        int cp = token.codePointAt(k);
                        int step = Character.charCount(cp);
                        out.add(token.substring(k, k + step));
                        k += step;
                    }
                } else {
                    out.add(token);
                }
                continue;
            }
            int cp = s.codePointAt(i);
            int step = Character.charCount(cp);
            out.add(s.substring(i, i + step));
            i += step;
        }
        return out;
    }

    private static boolean isNoLineStart(char c) {
        return NO_LINE_START.indexOf(c) >= 0;
    }

    private static boolean isNoLineEnd(char c) {
        return NO_LINE_END.indexOf(c) >= 0;
    }

    private static boolean isWordChar(char c) {
        if (c < 128) {
            return Character.isLetterOrDigit(c) || WORD_SYMBOLS.indexOf(c) >= 0;
        }
        return c == '≤' || c == '≥' || c == '～' || c == '×' || c == '±' || c == '°';
    }

    private static void stripTrailingSpaces(StringBuilder sb) {
        while (sb.length() > 0 && sb.charAt(sb.length() - 1) == ' ') {
            sb.setLength(sb.length() - 1);
        }
    }

    private void drawWrapped(BookGraphics guiGraphics, int x, int y, int maxLines, Component text,
            int color) {
        List<String> lines = wrapLines(this.font, text.getString(), TEXT_W);
        int shown = Math.min(lines.size(), maxLines);
        for (int i = 0; i < shown; i++) {
            guiGraphics.drawString(this.font, lines.get(i), x, y + i * this.lineHeight, color,
                    false);
        }
    }

    private void drawHeading(BookGraphics guiGraphics, int x, int y, String key, int width) {
        List<String> lines =
                wrapLines(this.font, Component.translatable(key).getString(), Math.max(24, width));
        int shown = Math.min(lines.size(), 2);
        for (int i = 0; i < shown; i++) {
            guiGraphics.drawString(this.font, lines.get(i), x, y + i * this.lineHeight, COL_HEADING,
                    false);
        }
    }

    private static String elide(Font font, String text, int maxWidth) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        if (font.width(text) <= maxWidth) {
            return text;
        }
        String ellipsis = "...";
        int available = maxWidth - font.width(ellipsis);
        if (available <= 0) {
            return font.plainSubstrByWidth(text, maxWidth);
        }
        return font.plainSubstrByWidth(text, available) + ellipsis;
    }

    private static boolean hasTranslation(String key) {
        if (key == null || key.isEmpty()) {
            return false;
        }
        String translated = Component.translatable(key).getString();
        return !translated.isEmpty() && !translated.equals(key);
    }

    private static String itemPath(Item item) {
        ResourceLocation id = ForgeRegistries.ITEMS.getKey(item);
        return (id != null) ? id.getPath() : "";
    }

    private static boolean hovering(int x, int y, int w, int h, double mouseX, double mouseY) {
        return mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + h;
    }

    private static int brighten(int argb, float factor) {
        int a = (argb >>> 24) & 0xFF;
        int r = Math.min(255, (int) (((argb >> 16) & 0xFF) * factor));
        int g = Math.min(255, (int) (((argb >> 8) & 0xFF) * factor));
        int b = Math.min(255, (int) ((argb & 0xFF) * factor));
        return (a << 24) | (r << 16) | (g << 8) | b;
    }
}
