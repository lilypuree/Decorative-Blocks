package lilypuree.decorative_blocks.datagen;

import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;

public class DBLootTables extends LootTableProvider {

    public DBLootTables(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(pOutput, Set.of(), List.of(new LootTableProvider.SubProviderEntry(DBBlockLoots::new, LootContextParamSets.BLOCK)), lookupProvider);
    }

}
