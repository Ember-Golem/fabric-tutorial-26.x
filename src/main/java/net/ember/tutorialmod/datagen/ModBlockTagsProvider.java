package net.ember.tutorialmod.datagen;

import net.ember.tutorialmod.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.AETHERITE_BLOCK)
                .add(ModBlocks.AETHERITE_STAIRS)
                .add(ModBlocks.AETHERITE_SLAB)
                .add(ModBlocks.AETHERITE_ORE)
                .add(ModBlocks.DEEPSLATE_AETHERITE_ORE)
                .add(ModBlocks.RAW_AETHERITE_BLOCK)
                .add(ModBlocks.RESONANCE_ORE)
                .add(ModBlocks.DEEPSLATE_RESONANCE_ORE)
                .add(ModBlocks.MAGIC_BLOCK)
                .add(ModBlocks.SEISMIC_LAUNCHPAD);

        valueLookupBuilder(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.AETHERITE_ORE)
                .add(ModBlocks.DEEPSLATE_AETHERITE_ORE);

        valueLookupBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.RESONANCE_ORE)
                .add(ModBlocks.DEEPSLATE_RESONANCE_ORE);

        valueLookupBuilder(BlockTags.STAIRS).add(ModBlocks.AETHERITE_STAIRS);
        valueLookupBuilder(BlockTags.SLABS).add(ModBlocks.AETHERITE_SLAB);
        valueLookupBuilder(BlockTags.BUTTONS).add(ModBlocks.AETHERITE_BUTTON);
        valueLookupBuilder(BlockTags.PRESSURE_PLATES).add(ModBlocks.AETHERITE_PRESSURE_PLATE);
        valueLookupBuilder(BlockTags.FENCES).add(ModBlocks.AETHERITE_FENCE);
        valueLookupBuilder(BlockTags.FENCE_GATES).add(ModBlocks.AETHERITE_FENCE_GATE);
        valueLookupBuilder(BlockTags.WALLS).add(ModBlocks.AETHERITE_WALL);

    }
}
