package net.ember.tutorialmod.item;

import net.ember.tutorialmod.TutorialMod;
import net.ember.tutorialmod.food.ModFoods;
import net.ember.tutorialmod.item.custom.ChiselItem;
import net.ember.tutorialmod.item.custom.SeismicDowsingRodItem;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModItems {

    public static final Item RESONANCE_SHARD = registeritem("resonance_shard", properties -> new Item(properties){
        @Override
        public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
            builder.accept(Component.translatable("tooltip.tutorialmod.resonance_shard"));
            super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
        }
    });
    public static final Item RAW_RESONANCE_SHARD = registeritem("raw_resonance_shard", Item::new);
    public static final Item AETHERITE_INGOT = registeritem("aetherite_ingot", Item::new);
    public static final Item RAW_AETHERITE = registeritem("raw_aetherite", Item::new);
    public static final Item INFUSED_AETHERITE_CORE = registeritem("infused_aetherite_core", Item::new);

    public static final Item AETHERITE_SPORES = registeritem("aetherite_spores", properties -> new Item(properties.stacksTo(16)));

    public static final Item STRAWBERRY = registeritem("strawberry",properties -> new Item(properties
            .food(ModFoods.STRAWBERRY,ModFoods.STRAWBERRY_CONSUMABLE))
    {
        @Override
        public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
            builder.accept(Component.translatable("tooltip.tutorialmod.strawberry"));
            super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
        }
    });
    public static final Item AETHERITE_BERRY = registeritem("aetherite_berry",properties -> new Item(properties
            .food(ModFoods.AETHERITE_BERRY,ModFoods.AETHERITE_BERRY_CONSUMABLE)));

    public static final Item CHISEL = registeritem("chisel",properties -> new ChiselItem(properties.durability(64)));
    public static final Item SEISMIC_DOWSING_ROD = registeritem("seismic_dowsing_rod",properties -> new SeismicDowsingRodItem(properties.durability(64)));






    private static Item registeritem(String name, Function<Item.Properties , Item> function){
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, name)))));
    }


    public static void registerModItems(){

        TutorialMod.LOGGER.info("Registering Mod items for " + TutorialMod.MOD_ID);


        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(RESONANCE_SHARD);
            output.accept(RAW_RESONANCE_SHARD);
            output.accept(AETHERITE_INGOT);
            output.accept(RAW_AETHERITE);
            output.accept(INFUSED_AETHERITE_CORE);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(CHISEL);
            output.accept(SEISMIC_DOWSING_ROD);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(output ->{
            output.accept(STRAWBERRY);
            output.accept(AETHERITE_BERRY);
        });
    }
}
