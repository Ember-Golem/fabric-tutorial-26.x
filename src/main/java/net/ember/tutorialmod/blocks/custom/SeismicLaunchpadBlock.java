package net.ember.tutorialmod.blocks.custom;

import net.ember.tutorialmod.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;


public class SeismicLaunchpadBlock extends Block {
    public static final IntegerProperty CHARGE = IntegerProperty.create("charge",0,3);
    public SeismicLaunchpadBlock(Properties properties){
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(CHARGE,0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CHARGE);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        int currentcharge = state.getValue(CHARGE);
        if (isLaunchpadFuel(itemStack) && canBeCharged(state)){
            if (!level.isClientSide()){
                level.setBlock(pos,state.setValue(CHARGE,currentcharge+1),3);

                if (!player.getAbilities().instabuild) {
                    itemStack.shrink(1);
                }

                level.playSound(null,pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS,1.5f,0.8f + (currentcharge*0.2f));
            }
            return InteractionResult.SUCCESS;



        }

        return super.useItemOn(itemStack, state, level, pos, player, hand, hitResult);
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState onState, Entity entity) {
        int currentcharge = onState.getValue(CHARGE);
        if (currentcharge>0 && entity instanceof LivingEntity livingEntity){
            Vec3 currentVel = livingEntity.getDeltaMovement();
            livingEntity.setDeltaMovement(currentVel.x, 1.35, currentVel.z);
            livingEntity.hurtMarked = true;

            if (!level.isClientSide()){
                level.setBlock(pos,onState.setValue(CHARGE,currentcharge-1),3);
                level.playSound(null, pos, SoundEvents.BREEZE_JUMP, SoundSource.BLOCKS, 1.5f, 1.0f);
            }else {
                for (int i = 0; i < 12; i++) {
                    level.addParticle(ParticleTypes.END_ROD,
                            pos.getX() + 0.5 + (level.getRandom().nextDouble() - 0.5),
                            pos.getY() + 1.0,
                            pos.getZ() + 0.5 + (level.getRandom().nextDouble() - 0.5),
                            0, 0.25, 0);
                }
            }
        }
        super.stepOn(level, pos, onState, entity);
    }

    private static boolean isLaunchpadFuel(final ItemStack itemInHand) {
        return itemInHand.is(ModItems.RESONANCE_SHARD);
    }

    private static boolean canBeCharged(final BlockState state) {

        return state.getValue(CHARGE) < 3;
    }
}
