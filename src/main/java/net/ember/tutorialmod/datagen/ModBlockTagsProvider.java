package net.ember.tutorialmod.datagen;

import net.ember.tutorialmod.blocks.ModBlocks;
import net.ember.tutorialmod.item.ModItems;
import net.ember.tutorialmod.item.ModToolMaterials;
import net.ember.tutorialmod.tags.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;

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
                .add(ModBlocks.SEISMIC_LAUNCHPAD)
                .add(ModBlocks.AETHERITE_FENCE)
                .add(ModBlocks.AETHERITE_FENCE_GATE)
                .add(ModBlocks.AETHERITE_WALL)
                .add(ModBlocks.AETHERITE_DOOR)
                .add(ModBlocks.AETHERITE_TRAPDOOR)
                .add(ModBlocks.MAGIC_BLOCK)
                .add(ModBlocks.SEISMIC_LAUNCHPAD)
                .add(ModBlocks.AETHERITE_LAMP)
                .add(ModBlocks.PEDESTAL);


        valueLookupBuilder(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.AETHERITE_ORE)
                .add(ModBlocks.DEEPSLATE_AETHERITE_ORE)
                .add(ModBlocks.SEISMIC_LAUNCHPAD);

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
        valueLookupBuilder(BlockTags.DOORS).add(ModBlocks.AETHERITE_DOOR);
        valueLookupBuilder(BlockTags.TRAPDOORS).add(ModBlocks.AETHERITE_TRAPDOOR);

        valueLookupBuilder(BlockTags.LANTERNS).add(ModBlocks.AETHERITE_LAMP);

        valueLookupBuilder(ModTags.Blocks.NEED_AETHERITE_TOOL)
                .add(ModBlocks.AETHERITE_LAMP)
                .add(ModBlocks.MAGIC_BLOCK);

        valueLookupBuilder(ModTags.Blocks.INCORRECT_FOR_AETHERITE_TOOL);



        valueLookupBuilder(BlockTags.INCORRECT_FOR_NETHERITE_TOOL)
                .addTag(ModTags.Blocks.NEED_AETHERITE_TOOL);
        valueLookupBuilder(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .addTag(ModTags.Blocks.NEED_AETHERITE_TOOL);
        valueLookupBuilder(BlockTags.INCORRECT_FOR_IRON_TOOL)
                .addTag(ModTags.Blocks.NEED_AETHERITE_TOOL);
        valueLookupBuilder(BlockTags.INCORRECT_FOR_GOLD_TOOL)
                .addTag(ModTags.Blocks.NEED_AETHERITE_TOOL);
        valueLookupBuilder(BlockTags.INCORRECT_FOR_STONE_TOOL)
                .addTag(ModTags.Blocks.NEED_AETHERITE_TOOL);
        valueLookupBuilder(BlockTags.INCORRECT_FOR_WOODEN_TOOL)
                .addTag(ModTags.Blocks.NEED_AETHERITE_TOOL);


    }
}
