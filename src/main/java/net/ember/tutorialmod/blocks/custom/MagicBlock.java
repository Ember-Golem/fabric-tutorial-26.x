package net.ember.tutorialmod.blocks.custom;

import net.ember.tutorialmod.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import java.util.Map;

public class MagicBlock extends Block {
    private static final Map<Item, Item> CONVERSION_MAP = Map.of(
            ModItems.AETHERITE_INGOT, Items.DIAMOND,
            Items.IRON_INGOT, Items.GOLD_INGOT,
            ModItems.RAW_AETHERITE, ModItems.RESONANCE_SHARD
    );
    public MagicBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        level.addParticle(ParticleTypes.GLOW,pos.getX()+0.5,pos.getY()+1,pos.getZ()+0.5,0.5,1,0);

        level.playSound(player,pos, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.BLOCKS,2f,1);

        return InteractionResult.SUCCESS;
    }



    @Override
    public void stepOn(Level level, BlockPos pos, BlockState onState, Entity entity) {
        //Add effect to player
        if(entity instanceof Player player){
            player.addEffect(new MobEffectInstance(MobEffects.GLOWING,300,1));

        }


        //change item to other item
        if (!level.isClientSide() && entity instanceof ItemEntity itemEntity) {
            ItemStack currentStack = itemEntity.getItem();
            Item outputItem = CONVERSION_MAP.get(currentStack.getItem());

            if (outputItem != null) {
                itemEntity.setItem(new ItemStack(outputItem, currentStack.getCount()));
                level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1.5f, 1.2f);
            }
        }


        super.stepOn(level, pos, onState, entity);
    }

    private boolean isValidItem(ItemStack item) {
        return item.is(ModItems.AETHERITE_INGOT) || item.is(Items.IRON_INGOT);
    }
}
