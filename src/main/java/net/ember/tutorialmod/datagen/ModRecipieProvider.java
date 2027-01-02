package net.ember.tutorialmod.datagen;

import net.ember.tutorialmod.blocks.ModBlocks;
import net.ember.tutorialmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipieProvider extends FabricRecipeProvider {
    public ModRecipieProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries,output) {
            @Override
            public void buildRecipes() {
                List<ItemLike>AETHERITE_SMELTABLES = List.of(ModItems.RAW_AETHERITE, ModBlocks.AETHERITE_ORE,ModBlocks.DEEPSLATE_AETHERITE_ORE);
                oreSmelting(AETHERITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS,ModItems.AETHERITE_INGOT,0.25f,200,"aetherite");
                oreBlasting(AETHERITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS,ModItems.AETHERITE_INGOT,0.25f,100,"aetherite");

                List<ItemLike>RESONANCE_SMELTABLES = List.of(ModItems.RAW_RESONANCE_SHARD,ModBlocks.RESONANCE_ORE,ModBlocks.DEEPSLATE_RESONANCE_ORE);
                oreSmelting(RESONANCE_SMELTABLES, RecipeCategory.MISC,CookingBookCategory.BLOCKS,ModItems.RESONANCE_SHARD,0.25f,200,"resonance");
                oreBlasting(RESONANCE_SMELTABLES, RecipeCategory.MISC,CookingBookCategory.BLOCKS,ModItems.RESONANCE_SHARD,0.25f,100,"resonance");

                nineBlockStorageRecipes(RecipeCategory.MISC,ModItems.AETHERITE_INGOT,RecipeCategory.BUILDING_BLOCKS,ModBlocks.AETHERITE_BLOCK);

                shaped(RecipeCategory.MISC,ModBlocks.RAW_AETHERITE_BLOCK)
                        .pattern("RRR")
                        .pattern("RRR")
                        .pattern("RRR")
                        .define('R',ModItems.RAW_AETHERITE)
                        .unlockedBy(getHasName(ModItems.RAW_AETHERITE),has(ModItems.RAW_AETHERITE))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.MISC,ModItems.VIBRANIUM_INGOT)
                        .pattern("RRR")
                        .pattern("RBR")
                        .pattern("RRR")
                        .define('R',ModItems.RESONANCE_SHARD)
                        .define('B',ModItems.AETHERITE_INGOT)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.MISC,ModBlocks.AETHERITE_LAMP)
                        .pattern("RRR")
                        .pattern("RBR")
                        .pattern("RRR")
                        .define('R',ModItems.AETHERITE_INGOT)
                        .define('B',ModItems.RESONANCE_SHARD)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .unlockedBy(getHasName(ModItems.RESONANCE_SHARD),has(ModItems.RESONANCE_SHARD))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.MISC,ModItems.INFUSED_AETHERITE_CORE)
                        .pattern("VVV")
                        .pattern("VBV")
                        .pattern("VVV")
                        .define('V',ModItems.VIBRANIUM_INGOT)
                        .define('B',Items.NETHER_STAR)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.COMBAT,ModItems.AETHERITE_BOW)
                        .pattern("VR ")
                        .pattern("V B")
                        .pattern("VR ")
                        .define('B',ModItems.AETHERITE_INGOT)
                        .define('R',Items.STICK)
                        .define('V',Items.STRING)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.TOOLS,ModItems.CHISEL)
                        .pattern(" R")
                        .pattern("B ")
                        .define('R',ModItems.RESONANCE_SHARD)
                        .define('B',ModItems.AETHERITE_INGOT)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);
                shaped(RecipeCategory.TOOLS,ModItems.SEISMIC_DOWSING_ROD)
                        .pattern(" B ")
                        .pattern(" RB")
                        .pattern("S  ")
                        .define('R',ModItems.RESONANCE_SHARD)
                        .define('B',ModItems.AETHERITE_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS,ModBlocks.MAGIC_BLOCK)
                        .pattern("RBR")
                        .pattern("RCR")
                        .pattern("RBR")
                        .define('R',ModItems.RESONANCE_SHARD)
                        .define('B',ModItems.AETHERITE_INGOT)
                        .define('C',ModItems.INFUSED_AETHERITE_CORE)
                        .unlockedBy(getHasName(ModItems.INFUSED_AETHERITE_CORE),has(ModItems.INFUSED_AETHERITE_CORE))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS,ModBlocks.SEISMIC_LAUNCHPAD)
                        .pattern("C")
                        .pattern("B")
                        .pattern("B")
                        .define('B',ModItems.AETHERITE_INGOT)
                        .define('C',Items.SLIME_BLOCK)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.MISC,ModItems.ECO_STAFF)
                        .pattern("E")
                        .pattern("R")
                        .pattern("A")
                        .define('A',ModItems.AETHERITE_INGOT)
                        .define('R',ModItems.RESONANCE_SHARD)
                        .define('E',Items.ECHO_SHARD)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .unlockedBy(getHasName(Items.ECHO_SHARD),has(Items.ECHO_SHARD))
                        .group("sculk")
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS,ModBlocks.PEDESTAL)
                        .pattern("R")
                        .pattern("R")
                        .pattern("E")
                        .define('R',Items.SMOOTH_STONE_SLAB)
                        .define('E',Items.SMOOTH_STONE)
                        .unlockedBy(getHasName(Items.SMOOTH_STONE),has(Items.SMOOTH_STONE))
                        .group("stone")
                        .save(output);



                shaped(RecipeCategory.COMBAT,ModItems.AEHERITE_SWORD)
                        .pattern("B")
                        .pattern("B")
                        .pattern("C")
                        .define('B',ModItems.AETHERITE_INGOT)
                        .define('C',Items.STICK)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.TOOLS,ModItems.AEHERITE_AXE)
                        .pattern("BB")
                        .pattern("CB")
                        .pattern("C ")
                        .define('B',ModItems.AETHERITE_INGOT)
                        .define('C',Items.STICK)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.TOOLS,ModItems.AEHERITE_PICKAXE)
                        .pattern("BBB")
                        .pattern(" C ")
                        .pattern(" C ")
                        .define('B',ModItems.AETHERITE_INGOT)
                        .define('C',Items.STICK)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.TOOLS,ModItems.AEHERITE_SHOVEL)
                        .pattern("B")
                        .pattern("C")
                        .pattern("C")
                        .define('B',ModItems.AETHERITE_INGOT)
                        .define('C',Items.STICK)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.COMBAT,ModItems.AEHERITE_SPEAR)
                        .pattern("  B")
                        .pattern(" C ")
                        .pattern("C  ")
                        .define('B',ModItems.AETHERITE_INGOT)
                        .define('C',Items.STICK)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.TOOLS,ModItems.AEHERITE_HOE)
                        .pattern("BB")
                        .pattern("C ")
                        .pattern("C ")
                        .define('B',ModItems.AETHERITE_INGOT)
                        .define('C',Items.STICK)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.COMBAT,ModItems.AEHERITE_HELMET)
                        .pattern("BBB")
                        .pattern("B B")
                        .define('B',ModItems.AETHERITE_INGOT)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.COMBAT,ModItems.AEHERITE_CHESTPLATE)
                        .pattern("B B")
                        .pattern("BBB")
                        .pattern("BBB")
                        .define('B',ModItems.AETHERITE_INGOT)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.COMBAT,ModItems.AEHERITE_LEGGINGS)
                        .pattern("BBB")
                        .pattern("B B")
                        .pattern("B B")
                        .define('B',ModItems.AETHERITE_INGOT)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shaped(RecipeCategory.COMBAT,ModItems.AEHERITE_BOOTS)
                        .pattern("B B")
                        .pattern("B B")
                        .define('B',ModItems.AETHERITE_INGOT)
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                shapeless(RecipeCategory.MISC,ModItems.RAW_AETHERITE,9)
                        .requires(ModBlocks.RAW_AETHERITE_BLOCK)
                        .unlockedBy(getHasName(ModItems.RAW_AETHERITE),has(ModItems.RAW_AETHERITE))
                        .group("aetherite")
                        .save(output);


                stairBuilder(ModBlocks.AETHERITE_STAIRS, Ingredient.of(ModBlocks.AETHERITE_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.AETHERITE_BLOCK),has(ModBlocks.AETHERITE_BLOCK))
                        .group("aetherite")
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS,ModBlocks.AETHERITE_SLAB,ModBlocks.AETHERITE_BLOCK);

                buttonBuilder(ModBlocks.AETHERITE_BUTTON,Ingredient.of(ModItems.AETHERITE_INGOT))
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);
                pressurePlate(ModBlocks.AETHERITE_PRESSURE_PLATE,ModItems.AETHERITE_INGOT);

                fenceBuilder(ModBlocks.AETHERITE_FENCE,Ingredient.of(ModItems.AETHERITE_INGOT))
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);
                fenceGateBuilder(ModBlocks.AETHERITE_FENCE_GATE,Ingredient.of(ModItems.AETHERITE_INGOT))
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);
                wall(RecipeCategory.BUILDING_BLOCKS,ModBlocks.AETHERITE_WALL,ModBlocks.AETHERITE_BLOCK);

                doorBuilder(ModBlocks.AETHERITE_DOOR,Ingredient.of(ModItems.AETHERITE_INGOT))
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);

                doorBuilder(ModBlocks.AETHERITE_TRAPDOOR,Ingredient.of(ModItems.AETHERITE_INGOT))
                        .unlockedBy(getHasName(ModItems.AETHERITE_INGOT),has(ModItems.AETHERITE_INGOT))
                        .group("aetherite")
                        .save(output);


            }
        };
    }

    @Override
    public String getName() {
        return "TutoriaMod Recipies";
    }
}
