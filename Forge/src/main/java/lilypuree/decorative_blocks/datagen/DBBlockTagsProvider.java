package lilypuree.decorative_blocks.datagen;

import lilypuree.decorative_blocks.Constants;
import lilypuree.decorative_blocks.blocks.types.IWoodType;
import lilypuree.decorative_blocks.blocks.types.VanillaWoodTypes;
import lilypuree.decorative_blocks.registration.DBBlocks;
import lilypuree.decorative_blocks.registration.DBTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class DBBlockTagsProvider extends BlockTagsProvider {

    public DBBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @org.jetbrains.annotations.Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Constants.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        for (WoodType woodType : VanillaWoodTypes.VANILLA) {
            if (!VanillaWoodTypes.isNetherWood(woodType)) {
                if (woodType != WoodType.BAMBOO)
                    tag(DBTags.Blocks.BEAMS_THAT_BURN).add(DBBlocks.BEAMS.get(woodType).get());
                tag(DBTags.Blocks.SEATS_THAT_BURN).add(DBBlocks.SEATS.get(woodType).get());
                tag(DBTags.Blocks.PALISADES_THAT_BURN).add(DBBlocks.PALISADES.get(woodType).get());
                tag(DBTags.Blocks.SUPPORTS_THAT_BURN).add(DBBlocks.SUPPORTS.get(woodType).get());
            } else {
                tag(DBTags.Blocks.BEAMS).add(DBBlocks.BEAMS.get(woodType).get());
                tag(DBTags.Blocks.SEATS).add(DBBlocks.SEATS.get(woodType).get());
                tag(DBTags.Blocks.PALISADES).add(DBBlocks.PALISADES.get(woodType).get());
                tag(DBTags.Blocks.SUPPORTS).add(DBBlocks.SUPPORTS.get(woodType).get());
            }
        }
        tag(DBTags.Blocks.BEAMS).addTag(DBTags.Blocks.BEAMS_THAT_BURN);
        tag(DBTags.Blocks.SUPPORTS).addTag(DBTags.Blocks.SUPPORTS_THAT_BURN);
        tag(DBTags.Blocks.SEATS).addTag(DBTags.Blocks.SEATS_THAT_BURN);
        tag(DBTags.Blocks.PALISADES).addTag(DBTags.Blocks.PALISADES_THAT_BURN);
        tag(BlockTags.WALLS).addTag(DBTags.Blocks.PALISADES);
        tag(DBTags.Blocks.CHANDELIERS).add(DBBlocks.CHANDELIER.get(), DBBlocks.SOUL_CHANDELIER.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE).replace(false)
                .addTag(DBTags.Blocks.BRAZIERS)
                .add(DBBlocks.BAR_PANEL.get())
                .add(DBBlocks.CHAIN.get())
                .add(DBBlocks.STONE_PILLAR.get())
                .add(DBBlocks.SMOOTH_STONE_PILLAR.get())
                .add(DBBlocks.SANDSTONE_PILLAR.get())
                .add(DBBlocks.RED_SANDSTONE_PILLAR.get())
                .add(DBBlocks.BLACKSTONE_PILLAR.get())
                .add(DBBlocks.BASALT_PILLAR.get())
                .add(DBBlocks.TUFF_PILLAR.get())
                .add(DBBlocks.MUD_PILLAR.get());
    }
}
