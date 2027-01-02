package net.ember.tutorialmod.blocks;

import com.mojang.datafixers.types.Func;
import net.ember.tutorialmod.TutorialMod;
import net.ember.tutorialmod.blocks.custom.AetheriteLampBlock;
import net.ember.tutorialmod.blocks.custom.MagicBlock;
import net.ember.tutorialmod.blocks.custom.PedestalBlock;
import net.ember.tutorialmod.blocks.custom.SeismicLaunchpadBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.PackResources;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModBlocks {

    public static final Block AETHERITE_BLOCK = registerBlock("aetherite_block",properties -> new Block(properties
            .strength(4f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.NETHERITE_BLOCK)));

    public static final Block AETHERITE_STAIRS = registerBlock("aetherite_stairs",properties -> new StairBlock(ModBlocks.AETHERITE_BLOCK.defaultBlockState(),
            properties
            .strength(3f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.NETHERITE_BLOCK)));

    public static final Block AETHERITE_SLAB = registerBlock("aetherite_slab",properties -> new SlabBlock(properties
                    .strength(3f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.NETHERITE_BLOCK)));

    public static final Block AETHERITE_BUTTON = registerBlock("aetherite_button",properties -> new ButtonBlock(BlockSetType.IRON,20,properties
            .strength(2f)
            .noCollision()
            .sound(SoundType.NETHERITE_BLOCK)));

    public static final Block AETHERITE_PRESSURE_PLATE = registerBlock("aetherite_pressure_plate",properties -> new PressurePlateBlock(BlockSetType.IRON,properties
            .mapColor(MapColor.COLOR_BLUE)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASEDRUM)
            .noCollision()
            .strength(0.5F)
            .pushReaction(PushReaction.DESTROY)));

    public static final Block AETHERITE_FENCE = registerBlock("aetherite_fence",properties -> new FenceBlock(properties
            .strength(3f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.NETHERITE_BLOCK)));

    public static final Block AETHERITE_FENCE_GATE = registerBlock("aetherite_fence_gate",properties -> new FenceGateBlock(WoodType.OAK,properties
            .strength(3f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.NETHERITE_BLOCK)));

    public static final Block AETHERITE_WALL = registerBlock("aetherite_wall",properties -> new WallBlock(properties
            .strength(3f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.NETHERITE_BLOCK)));

    public static final Block AETHERITE_DOOR = registerBlock("aetherite_door",properties -> new DoorBlock(BlockSetType.IRON,properties
            .strength(3f)
            .noOcclusion()
            .requiresCorrectToolForDrops()
            .sound(SoundType.NETHERITE_BLOCK)));

    public static final Block AETHERITE_TRAPDOOR = registerBlock("aetherite_trapdoor",properties -> new TrapDoorBlock(BlockSetType.IRON,properties
            .strength(3f)
            .noOcclusion()
            .requiresCorrectToolForDrops()
            .sound(SoundType.NETHERITE_BLOCK)));

    public static final Block RAW_AETHERITE_BLOCK = registerBlock("raw_aetherite_block",properties -> new Block(properties
            .strength(3f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.ANCIENT_DEBRIS)));

    public static final Block AETHERITE_ORE = registerBlock("aetherite_ore",properties -> new DropExperienceBlock(new UniformInt(2,5),properties
            .strength(3f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)));

    public static final Block DEEPSLATE_AETHERITE_ORE = registerBlock("deepslate_aetherite_ore",properties -> new DropExperienceBlock(new UniformInt(3,6),properties
            .strength(4f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.DEEPSLATE)));

    public static final Block RESONANCE_ORE = registerBlock("resonance_ore",properties -> new DropExperienceBlock(new UniformInt(2,5),properties
            .strength(3f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)));

    public static final Block DEEPSLATE_RESONANCE_ORE = registerBlock("deepslate_resonance_ore",properties -> new DropExperienceBlock(new UniformInt(3,6),properties
            .strength(4f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.DEEPSLATE)));

    public static final Block MAGIC_BLOCK = registerBlock("magic_block",properties -> new MagicBlock(properties
            .strength(2f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.AMETHYST)),Component.translatable("tooltip.tutorialmod.magic_block"));

    public static final Block SEISMIC_LAUNCHPAD = registerBlock("seismic_launchpad",properties -> new SeismicLaunchpadBlock(properties
            .strength(2f)
            .requiresCorrectToolForDrops()
            .noOcclusion()
            .lightLevel(state -> state.getValue(SeismicLaunchpadBlock.CHARGE)*5)
            .sound(SoundType.AMETHYST)), Component.translatable("tooltip.tutorialmod.seismic_launchpad"));

    public static final Block AETHERITE_LAMP = registerBlock("aetherite_lamp",properties ->
            new AetheriteLampBlock(properties.
                    strength(2f)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> state.getValue(AetheriteLampBlock.CLICKED) ? 15 : 0)
            ));

    public static final Block PEDESTAL = registerBlock("pedestal",properties ->
            new PedestalBlock(properties
                    .noOcclusion()
                    .strength(3f)
                    .requiresCorrectToolForDrops()
            ));


    private static Block registerBlock(String name , Function<BlockBehaviour.Properties,Block>function, Component... tooltips){

        Block toregister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK,Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID,name))));
        registerBlockItem(name,toregister,tooltips);
        return Registry.register(BuiltInRegistries.BLOCK,Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID,name),toregister);

    }

    private static void registerBlockItem(String name, Block block, Component... tooltips){
        Registry.register(
                BuiltInRegistries.ITEM ,
                Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, name),
                new BlockItem(block,new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM,Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID,name))))
                {
                    @Override
                    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<net.minecraft.network.chat.Component> builder, TooltipFlag tooltipFlag) {
                        for (var component : tooltips){
                            builder.accept(component);
                        }

                        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
                    }
                }
                );
    }

    private static Block registerBlock(String name , Function<BlockBehaviour.Properties,Block>function){

        Block toregister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK,Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID,name))));
        registerBlockItem(name,toregister);
        return Registry.register(BuiltInRegistries.BLOCK,Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID,name),toregister);

    }

    private static void registerBlockItem(String name, Block block){
        Registry.register(
                BuiltInRegistries.ITEM ,
                Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, name),
                new BlockItem(block,new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM,Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID,name))))
        );
    }

    public static void registerModBlocks (){
        TutorialMod.LOGGER.info("Registering Mod Block for " + TutorialMod.MOD_ID);

    }



}
