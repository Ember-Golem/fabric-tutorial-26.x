package net.ember.tutorialmod.datagen;

import net.ember.tutorialmod.blocks.ModBlocks;
import net.ember.tutorialmod.blocks.custom.AetheriteLampBlock;
import net.ember.tutorialmod.blocks.custom.SeismicLaunchpadBlock;
import net.ember.tutorialmod.item.ModArmourMaterials;
import net.ember.tutorialmod.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.resources.Identifier;
import net.minecraft.util.random.WeightedList;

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
        MultiVariant Charge0 = BlockModelGenerators.plainVariant(
                ModelTemplates.CUBE_ALL.createWithSuffix(
                        ModBlocks.SEISMIC_LAUNCHPAD,"_0",
                        TextureMapping.cube(TextureMapping.getBlockTexture(ModBlocks.SEISMIC_LAUNCHPAD, "_0")),
                        blockModelGenerators.modelOutput
                )
        );

        MultiVariant Charge1 = BlockModelGenerators.plainVariant(
                ModelTemplates.CUBE_ALL.createWithSuffix(
                        ModBlocks.SEISMIC_LAUNCHPAD,"_1",
                        TextureMapping.cube(TextureMapping.getBlockTexture(ModBlocks.SEISMIC_LAUNCHPAD, "_1")),
                        blockModelGenerators.modelOutput
                )
        );

        MultiVariant Charge2 = BlockModelGenerators.plainVariant(
                ModelTemplates.CUBE_ALL.createWithSuffix(
                        ModBlocks.SEISMIC_LAUNCHPAD,"_2",
                        TextureMapping.cube(TextureMapping.getBlockTexture(ModBlocks.SEISMIC_LAUNCHPAD, "_2")),
                        blockModelGenerators.modelOutput
                )
        );

        MultiVariant Charge3 = BlockModelGenerators.plainVariant(
                ModelTemplates.CUBE_ALL.createWithSuffix(
                        ModBlocks.SEISMIC_LAUNCHPAD,"_3",
                        TextureMapping.cube(TextureMapping.getBlockTexture(ModBlocks.SEISMIC_LAUNCHPAD, "_3")),
                        blockModelGenerators.modelOutput
                )
        );

        //blockModelGenerators.createTrivialCube(ModBlocks.AETHERITE_BLOCK);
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
        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.SEISMIC_LAUNCHPAD)
                        .with(PropertyDispatch.initial(SeismicLaunchpadBlock.CHARGE)
                                .select(0, Charge0)
                                .select(1, Charge1)
                                .select(2, Charge2)
                                .select(3, Charge3)
                        )
        );
        blockModelGenerators.registerSimpleItemModel(
                ModBlocks.SEISMIC_LAUNCHPAD,
                ModelLocationUtils.getModelLocation(ModBlocks.SEISMIC_LAUNCHPAD,"_0")
        );

        blockModelGenerators.family(ModBlocks.AETHERITE_BLOCK)
                .stairs(ModBlocks.AETHERITE_STAIRS)
                .button(ModBlocks.AETHERITE_BUTTON)
                .pressurePlate(ModBlocks.AETHERITE_PRESSURE_PLATE)
                .fence(ModBlocks.AETHERITE_FENCE)
                .fenceGate(ModBlocks.AETHERITE_FENCE_GATE)
                .wall(ModBlocks.AETHERITE_WALL)
                .slab(ModBlocks.AETHERITE_SLAB);

        blockModelGenerators.createDoor(ModBlocks.AETHERITE_DOOR);
        blockModelGenerators.createTrapdoor(ModBlocks.AETHERITE_TRAPDOOR);

        Identifier LampOffIdentifier = TexturedModel.CUBE.create(ModBlocks.AETHERITE_LAMP,blockModelGenerators.modelOutput);
        Identifier LampOnIdentifier = blockModelGenerators.createSuffixedVariant(
                ModBlocks.AETHERITE_LAMP,"_on",ModelTemplates.CUBE_ALL,TextureMapping::cube);

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.AETHERITE_LAMP).with(BlockModelGenerators.createBooleanModelDispatch(
                        AetheriteLampBlock.CLICKED,
                        new MultiVariant(WeightedList.<Variant>builder().add(new Variant(LampOnIdentifier)).build()),
                        new MultiVariant(WeightedList.<Variant>builder().add(new Variant(LampOffIdentifier)).build())

                ))
        );
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.PEDESTAL);



    }


    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.RESONANCE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RAW_RESONANCE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RAW_AETHERITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AETHERITE_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.INFUSED_AETHERITE_CORE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STRAWBERRY, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AETHERITE_BERRY, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AETHERITE_SPORES, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.VIBRANIUM_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AETHERITE_HORSE_ARMOR, ModelTemplates.FLAT_ITEM);


        itemModelGenerators.generateFlatItem(ModItems.CHISEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SEISMIC_DOWSING_ROD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AEHERITE_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AEHERITE_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AEHERITE_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AEHERITE_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AEHERITE_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AEHERITE_SPEAR, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateTrimmableItem(ModItems.AEHERITE_HELMET, ModArmourMaterials.AETHERITE_KEY,
                ItemModelGenerators.TRIM_PREFIX_HELMET,false);
        itemModelGenerators.generateTrimmableItem(ModItems.AEHERITE_CHESTPLATE, ModArmourMaterials.AETHERITE_KEY,
                ItemModelGenerators.TRIM_PREFIX_CHESTPLATE,false);
        itemModelGenerators.generateTrimmableItem(ModItems.AEHERITE_LEGGINGS, ModArmourMaterials.AETHERITE_KEY,
                ItemModelGenerators.TRIM_PREFIX_LEGGINGS,false);
        itemModelGenerators.generateTrimmableItem(ModItems.AEHERITE_BOOTS, ModArmourMaterials.AETHERITE_KEY,
                ItemModelGenerators.TRIM_PREFIX_BOOTS,false);
        itemModelGenerators.createFlatItemModel(ModItems.AETHERITE_BOW,ModelTemplates.BOW);
        itemModelGenerators.generateBow(ModItems.AETHERITE_BOW);
        itemModelGenerators.declareCustomModelItem(ModItems.ECO_STAFF);

    }
}
