package net.ember.tutorialmod.creativemodetab;

import net.ember.tutorialmod.TutorialMod;
import net.ember.tutorialmod.blocks.ModBlocks;
import net.ember.tutorialmod.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {

    public static final CreativeModeTab AETHERITE_ITEM_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID , "aetherite_items"),
            FabricCreativeModeTab.builder()
                    .icon(()->new ItemStack(ModItems.AETHERITE_INGOT))
                    .title(Component.translatable("creativemodetab.tutorialmod.aetherite_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.RAW_AETHERITE);
                        output.accept(ModItems.AETHERITE_INGOT);
                        output.accept(ModItems.INFUSED_AETHERITE_CORE);
                        output.accept(ModBlocks.AETHERITE_BLOCK);
                        output.accept(ModBlocks.RAW_AETHERITE_BLOCK);
                        output.accept(ModBlocks.AETHERITE_ORE);
                        output.accept(ModBlocks.DEEPSLATE_AETHERITE_ORE);
                        output.accept(ModItems.CHISEL);
                        output.accept(ModItems.SEISMIC_DOWSING_ROD);
                        output.accept(ModBlocks.MAGIC_BLOCK);
                        output.accept(ModBlocks.SEISMIC_LAUNCHPAD);
                        output.accept(ModItems.AETHERITE_BERRY);
                        output.accept(ModItems.AETHERITE_SPORES);
                        output.accept(ModBlocks.AETHERITE_STAIRS);
                        output.accept(ModBlocks.AETHERITE_SLAB);
                        output.accept(ModBlocks.AETHERITE_BUTTON);
                        output.accept(ModBlocks.AETHERITE_FENCE);
                        output.accept(ModBlocks.AETHERITE_FENCE_GATE);
                        output.accept(ModBlocks.AETHERITE_WALL);
                        output.accept(ModBlocks.AETHERITE_PRESSURE_PLATE);
                        output.accept(ModBlocks.AETHERITE_DOOR);
                        output.accept(ModBlocks.AETHERITE_TRAPDOOR);
                        output.accept(ModBlocks.AETHERITE_LAMP);
                        output.accept(ModItems.VIBRANIUM_INGOT);
                        output.accept(ModItems.AEHERITE_SWORD);
                        output.accept(ModItems.AEHERITE_SHOVEL);
                        output.accept(ModItems.AEHERITE_PICKAXE);
                        output.accept(ModItems.AEHERITE_AXE);
                        output.accept(ModItems.AEHERITE_SPEAR);
                        output.accept(ModItems.AEHERITE_HELMET);
                        output.accept(ModItems.AEHERITE_CHESTPLATE);
                        output.accept(ModItems.AEHERITE_LEGGINGS);
                        output.accept(ModItems.AEHERITE_BOOTS);
                        output.accept(ModItems.AEHERITE_HOE);
                        output.accept(ModItems.AETHERITE_HORSE_ARMOR);
                        output.accept(ModItems.AETHERITE_BOW);
                        output.accept(ModItems.ECO_STAFF);

                    })
                    .build()
            );

    public static final CreativeModeTab RESONANCE_ITEM_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID , "resonance_items"),
            FabricCreativeModeTab.builder()
                    .icon(()->new ItemStack(ModItems.RESONANCE_SHARD))
                    .title(Component.translatable("creativemodetab.tutorialmod.resonance_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.RAW_RESONANCE_SHARD);
                        output.accept(ModItems.RESONANCE_SHARD);
                        output.accept(ModBlocks.RESONANCE_ORE);
                        output.accept(ModBlocks.DEEPSLATE_RESONANCE_ORE);
                        output.accept(ModItems.CHISEL);
                    })
                    .build()
    );


    public static void registerModCreativeTabs(){
        TutorialMod.LOGGER.info("Registering the creative mode tabs for " + TutorialMod.MOD_ID);
    }



}
