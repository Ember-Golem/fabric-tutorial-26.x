package net.ember.tutorialmod.datagen;

import net.ember.tutorialmod.item.ModItems;
import net.ember.tutorialmod.tags.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {

    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(ModTags.Items.TRANSFORMABLE_ITEMS)
                .add(ModItems.AETHERITE_INGOT)
                .add(ModItems.RAW_RESONANCE_SHARD)
                .add(Items.IRON_INGOT);


        valueLookupBuilder(ModTags.Items.AETHERITE_REPAIR)
                .add(ModItems.AETHERITE_INGOT);



        valueLookupBuilder(ItemTags.SWORDS)
                .add(ModItems.AEHERITE_SWORD);
        valueLookupBuilder(ItemTags.PICKAXES)
                .add(ModItems.AEHERITE_PICKAXE);
        valueLookupBuilder(ItemTags.AXES)
                .add(ModItems.AEHERITE_AXE);
        valueLookupBuilder(ItemTags.SHOVELS)
                .add(ModItems.AEHERITE_SHOVEL);
        valueLookupBuilder(ItemTags.HOES)
                .add(ModItems.AEHERITE_HOE);
        valueLookupBuilder(ItemTags.SPEARS)
                .add(ModItems.AEHERITE_SPEAR);
        valueLookupBuilder(ItemTags.HEAD_ARMOR)
                .add(ModItems.AEHERITE_HELMET);
        valueLookupBuilder(ItemTags.CHEST_ARMOR)
                .add(ModItems.AEHERITE_CHESTPLATE);
        valueLookupBuilder(ItemTags.LEG_ARMOR)
                .add(ModItems.AEHERITE_LEGGINGS);
        valueLookupBuilder(ItemTags.FOOT_ARMOR)
                .add(ModItems.AEHERITE_BOOTS);

        valueLookupBuilder(ItemTags.BOW_ENCHANTABLE)
                .add(ModItems.AETHERITE_BOW);
    }


}
