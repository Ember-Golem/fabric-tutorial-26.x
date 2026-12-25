package net.ember.tutorialmod.tags;

import net.ember.tutorialmod.TutorialMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks{
        public static final TagKey<Block> NEED_AETHERITE_TOOL = createTag("need_aetherite_tool");
        public static final TagKey<Block> INCORRECT_FOR_AETHERITE_TOOL = createTag("incorrect_for_aetherite_tool");
        private static TagKey<Block> createTag(String name){
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID,name)) ;
        }
    }

    public static class Items{

        public static final TagKey<Item> TRANSFORMABLE_ITEMS = createTag("transformable_items");
        public static final TagKey<Item> AETHERITE_REPAIR = createTag("aetherite_repair");


        private static TagKey<Item> createTag(String name){
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID,name)) ;
        }
    }
}
