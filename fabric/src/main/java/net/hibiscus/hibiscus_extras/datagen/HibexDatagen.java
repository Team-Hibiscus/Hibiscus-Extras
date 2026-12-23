package net.hibiscus.hibiscus_extras.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.hibiscus.hibiscus_extras.datagensets.BlockLootTables;
import net.hibiscus.hibiscus_extras.datagensets.LangSets;
import net.hibiscus.hibiscus_extras.datagensets.BlockstateModels;
import org.jetbrains.annotations.NotNull;

import static net.hibiscus.hibiscus_extras.HibiscusExtras.LOG;
import static net.hibiscus.hibiscus_extras.HibiscusExtras.MOD_ID;

public class HibexDatagen implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(@NotNull FabricDataGenerator fabricDataGenerator) {
        BlockstateModels.init();
        BlockLootTables.init();
        LangSets.init();

        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(HibexModels::new);
        LOG.info("MODELS DONE");
        pack.addProvider(HibexLangGen::new);
        LOG.info("LANG DONE");
        //pack.addProvider(NSRecipeGenerator::new);
        pack.addProvider(HibexBlockLootTables::new);
        HibexBlockTags blockTagProvider = pack.addProvider(HibexBlockTags::new);
        //pack.addProvider((output, registries) -> new NSItemTagGenerator(output, registries, blockTagProvider));
    }


    @Override
    public String getEffectiveModId() {
        return MOD_ID;
    }
}
