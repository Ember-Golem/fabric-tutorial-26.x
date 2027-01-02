package net.ember.tutorialmod.item;

import net.ember.tutorialmod.TutorialMod;
import net.ember.tutorialmod.blocks.ModBlocks;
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
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.equipment.ArmorType;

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
    public static final Item VIBRANIUM_INGOT = registeritem("vibranium_ingot",Item::new);


    public static final Item AEHERITE_SWORD = registeritem("aetherite_sword",
            properties -> new Item(properties.sword(
            ModToolMaterials.AETHERITE,3f,-2.3f
    )
            .fireResistant()
    ));
    public static final Item AEHERITE_PICKAXE = registeritem("aetherite_pickaxe",properties -> new Item(properties.pickaxe(
                    ModToolMaterials.AETHERITE,1f,-2.5f
            )
            .fireResistant()
    ));
    public static final Item AEHERITE_AXE = registeritem("aetherite_axe",properties -> new Item(properties.axe(
                    ModToolMaterials.AETHERITE,5f,-2.9f
            )
            .fireResistant()
    ));
    public static final Item AEHERITE_SHOVEL = registeritem("aetherite_shovel",properties -> new Item(properties.shovel(
                    ModToolMaterials.AETHERITE,1.5f,-3.0f
            )
            .fireResistant()
    ));
    public static final Item AEHERITE_HOE = registeritem("aetherite_hoe",properties -> new Item(properties.hoe(
                    ModToolMaterials.AETHERITE,-4f,0f
            )
            .fireResistant()
    ));
    public static final Item AEHERITE_SPEAR = registeritem("aetherite_spear",properties -> new Item(properties.spear(
                    ModToolMaterials.AETHERITE,1.2f,1.4f,0.3f,2.4f,8f,4.5f,5.1f,8.25f,4.6f
            )
            .fireResistant()
    ));

    public static final Item AEHERITE_HELMET = registeritem("aetherite_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmourMaterials.AETHERITE_ARMOR_MATERIAL, ArmorType.HELMET)
                    .fireResistant()
            ));
    public static final Item AEHERITE_CHESTPLATE = registeritem("aetherite_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmourMaterials.AETHERITE_ARMOR_MATERIAL, ArmorType.CHESTPLATE)
                    .fireResistant()
            ));
    public static final Item AEHERITE_LEGGINGS = registeritem("aetherite_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmourMaterials.AETHERITE_ARMOR_MATERIAL, ArmorType.LEGGINGS)
                    .fireResistant()
            ));
    public static final Item AEHERITE_BOOTS = registeritem("aetherite_boots",
            properties -> new Item(properties.humanoidArmor(ModArmourMaterials.AETHERITE_ARMOR_MATERIAL, ArmorType.BOOTS)
                    .fireResistant()
            ));

    public static final Item AETHERITE_HORSE_ARMOR = registeritem("aetherite_horse_armor",properties -> new Item(
            properties.horseArmor(ModArmourMaterials.AETHERITE_ARMOR_MATERIAL)));

    public static final Item AETHERITE_BOW = registeritem("aetherite_bow",properties -> new BowItem(properties
            .durability(500)));

    public static final Item ECO_STAFF = registeritem("eco_staff",properties ->
            new Item(properties.stacksTo(1)));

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
            output.accept(ModItems.AEHERITE_SWORD);
            output.accept(ModItems.AEHERITE_SHOVEL);
            output.accept(ModItems.AEHERITE_PICKAXE);
            output.accept(ModItems.AEHERITE_AXE);
            output.accept(ModItems.AEHERITE_SPEAR);
            output.accept(ModItems.AEHERITE_HOE);
            output.accept(ModBlocks.PEDESTAL);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(output ->{
            output.accept(STRAWBERRY);
            output.accept(AETHERITE_BERRY);
        });

        CreativeModeTabEvents.modifyOutputEvent((CreativeModeTabs.COMBAT)).register(output -> {
            output.accept(ModItems.AEHERITE_HELMET);
            output.accept(ModItems.AEHERITE_CHESTPLATE);
            output.accept(ModItems.AEHERITE_LEGGINGS);
            output.accept(ModItems.AEHERITE_BOOTS);
            output.accept(ModItems.AETHERITE_BOW);
            output.accept(ModItems.ECO_STAFF);
        });
    }
}
