package com.cavernsbrewin.worldgen;

import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import org.slf4j.Logger;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@EventBusSubscriber(modid = "cavernsbrewin")
public final class VillageTavernIntegration {

    private static final Logger LOGGER = LogUtils.getLogger();

    private static final int TAVERN_WEIGHT = 25;

    private static final ResourceKey<StructureProcessorList> EMPTY_PROCESSOR_LIST_KEY =
            ResourceKey.create(Registries.PROCESSOR_LIST, ResourceLocation.withDefaultNamespace("empty"));

    private static final List<TavernEntry> TAVERN_ENTRIES = List.of(
            new TavernEntry("minecraft:village/plains/houses", "cavernsbrewin:village/plains_tavern", TAVERN_WEIGHT),
            new TavernEntry("minecraft:village/desert/houses", "cavernsbrewin:village/desert_tavern", TAVERN_WEIGHT),
            new TavernEntry("minecraft:village/savanna/houses", "cavernsbrewin:village/savanna_tavern", TAVERN_WEIGHT),
            new TavernEntry("minecraft:village/snowy/houses", "cavernsbrewin:village/snowy_tavern", TAVERN_WEIGHT),
            new TavernEntry("minecraft:village/taiga/houses", "cavernsbrewin:village/taiga_tavern", TAVERN_WEIGHT)
    );

    private static final Field RAW_TEMPLATES_FIELD = resolveField("rawTemplates");
    private static final Field TEMPLATES_FIELD = resolveField("templates");

    private VillageTavernIntegration() {
    }

    @SubscribeEvent
    public static void onServerAboutToStart(ServerAboutToStartEvent event) {
        if (RAW_TEMPLATES_FIELD == null || TEMPLATES_FIELD == null) {
            LOGGER.error("[Cavern's Brewin'] Failed to resolve StructureTemplatePool fields; skipping village tavern injection.");
            return;
        }

        try {
            Registry<StructureTemplatePool> templatePoolRegistry =
                    event.getServer().registryAccess().registryOrThrow(Registries.TEMPLATE_POOL);
            Registry<StructureProcessorList> processorListRegistry =
                    event.getServer().registryAccess().registryOrThrow(Registries.PROCESSOR_LIST);

            Optional<Holder.Reference<StructureProcessorList>> emptyProcessorList =
                    processorListRegistry.getHolder(EMPTY_PROCESSOR_LIST_KEY);

            int injectedCount = 0;
            for (TavernEntry entry : TAVERN_ENTRIES) {
                if (injectIntoPool(templatePoolRegistry, emptyProcessorList.orElse(null), entry)) {
                    injectedCount++;
                }
            }

            LOGGER.info("[Cavern's Brewin'] Village tavern pool injection complete: {}/{} pools updated.",
                    injectedCount, TAVERN_ENTRIES.size());
        } catch (Throwable t) {
            LOGGER.error("[Cavern's Brewin'] Unexpected error during village tavern pool injection.", t);
        }
    }

    @SuppressWarnings("unchecked")
    private static boolean injectIntoPool(
            Registry<StructureTemplatePool> poolRegistry,
            Holder<StructureProcessorList> emptyProcessorList,
            TavernEntry entry
    ) {
        ResourceLocation poolId = ResourceLocation.parse(entry.poolId());
        StructureTemplatePool pool = poolRegistry.get(poolId);
        if (pool == null) {
            LOGGER.warn("[Cavern's Brewin'] Target village template pool not found: {}", poolId);
            return false;
        }

        synchronized (pool) {
            try {
                List<Pair<StructurePoolElement, Integer>> existingRaw =
                        (List<Pair<StructurePoolElement, Integer>>) RAW_TEMPLATES_FIELD.get(pool);
                ObjectArrayList<StructurePoolElement> existingTemplates =
                        (ObjectArrayList<StructurePoolElement>) TEMPLATES_FIELD.get(pool);

                if (existingRaw == null || existingTemplates == null) {
                    LOGGER.error("[Cavern's Brewin'] Null template lists on pool {}, skipping.", poolId);
                    return false;
                }

                if (containsTemplate(existingRaw, existingTemplates, entry.templateId())) {
                    LOGGER.debug("[Cavern's Brewin'] Template {} already present in pool {}, skipping duplicate.",
                            entry.templateId(), poolId);
                    return false;
                }

                StructurePoolElement element = (emptyProcessorList != null
                        ? StructurePoolElement.single(entry.templateId(), emptyProcessorList)
                        : StructurePoolElement.single(entry.templateId()))
                        .apply(StructureTemplatePool.Projection.RIGID);

                List<Pair<StructurePoolElement, Integer>> updatedRaw = new ArrayList<>(existingRaw);
                updatedRaw.add(Pair.of(element, entry.weight()));
                RAW_TEMPLATES_FIELD.set(pool, updatedRaw);

                for (int i = 0; i < entry.weight(); i++) {
                    existingTemplates.add(element);
                }

                LOGGER.info("[Cavern's Brewin'] Injected {} (weight={}) into {} (total entries: {}).",
                        entry.templateId(), entry.weight(), poolId, existingTemplates.size());
                return true;
            } catch (Throwable t) {
                LOGGER.error("[Cavern's Brewin'] Failed to inject {} into pool {}.",
                        entry.templateId(), poolId, t);
                return false;
            }
        }
    }

    private static boolean containsTemplate(
            List<Pair<StructurePoolElement, Integer>> rawTemplates,
            ObjectArrayList<StructurePoolElement> templates,
            String templateId
    ) {
        for (Pair<StructurePoolElement, Integer> pair : rawTemplates) {
            StructurePoolElement element = pair.getFirst();
            if (element != null && element.toString().contains(templateId)) {
                return true;
            }
        }
        for (StructurePoolElement element : templates) {
            if (element != null && element.toString().contains(templateId)) {
                return true;
            }
        }
        return false;
    }

    private static Field resolveField(String name) {
        try {
            Field field = StructureTemplatePool.class.getDeclaredField(name);
            field.setAccessible(true);
            return field;
        } catch (NoSuchFieldException exception) {
            LOGGER.error("Could not find StructureTemplatePool field {}.", name, exception);
            return null;
        }
    }

    private record TavernEntry(String poolId, String templateId, int weight) {
    }
}
