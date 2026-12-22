package net.ember.tutorialmod.datagen;

import net.ember.tutorialmod.blocks.ModBlocks;
import net.ember.tutorialmod.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;

public class ModModelProvider extends FabricModelProvider {
    TextureMapping magicBlockTextures = new TextureMapping()
            .put(TextureSlot.TOP, TextureMapping.getBlockTexture(ModBlocks.MAGIC_BLOCK, "_top"))
            .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(ModBlocks.MAGIC_BLOCK, "_side"))
            .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(ModBlocks.MAGIC_BLOCK, "_side"));


    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.AETHERITE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.RAW_AETHERITE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.AETHERITE_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.DEEPSLATE_AETHERITE_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.RESONANCE_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.DEEPSLATE_RESONANCE_ORE);
        blockModelGenerators.createTrivialBlock(
                ModBlocks.MAGIC_BLOCK,
                TexturedModel.createDefault(
                        block -> new TextureMapping()
                                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_top"))
                                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block, "_side"))
                                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(block, "_side")),
                        ModelTemplates.CUBE_BOTTOM_TOP
                )
        );


    }


    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.RESONANCE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RAW_RESONANCE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RAW_AETHERITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AETHERITE_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.INFUSED_AETHERITE_CORE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHISEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SEISMIC_DOWSING_ROD, ModelTemplates.FLAT_HANDHELD_ITEM);

    }
}
