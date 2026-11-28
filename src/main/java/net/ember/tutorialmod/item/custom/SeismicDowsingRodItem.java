package net.ember.tutorialmod.item.custom;

import net.ember.tutorialmod.blocks.ModBlocks;
import net.ember.tutorialmod.item.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Optional;

public class SeismicDowsingRodItem extends Item {
    private ItemStack findResonanceShard(Player player) {
        Inventory inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (stack.is(ModItems.RESONANCE_SHARD)) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }
    private static final List<Block> findableBySDR = List.of(
            Blocks.DIAMOND_ORE,Blocks.DEEPSLATE_DIAMOND_ORE,
            Blocks.EMERALD_ORE,Blocks.DEEPSLATE_EMERALD_ORE,
            Blocks.ANCIENT_DEBRIS,
            ModBlocks.AETHERITE_ORE,
            ModBlocks.DEEPSLATE_AETHERITE_ORE
    );
    public SeismicDowsingRodItem(Properties properties) {
        super(properties);
    }

    MutableComponent Resonanceshardnotfound = Component.literal("Resonance Shard Not Found").withColor(0xFF5555);
    MutableComponent NoVauableOreFound = Component.literal("No Valuable Ore Found").withColor(0xFF5555);

    private static Optional<BlockPos> targetOrePos(final Level level,BlockPos Bpos){
        return BlockPos.findClosestMatch(Bpos,24,24,blockPos ->isvalidtarget(level,blockPos) );
    }

    private static boolean isvalidtarget(final Level level , final BlockPos pos){
        Block targetblock = level.getBlockState(pos).getBlock();
        return findableBySDR.contains(targetblock);
    }





    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (player!=null){
            ItemStack shardStack = findResonanceShard(player);

            if (shardStack.isEmpty() && !player.getAbilities().instabuild) {
                if (!level.isClientSide()){
                    player.sendOverlayMessage(Resonanceshardnotfound);
                }
                return InteractionResult.FAIL;
            }
            if (level.isClientSide()){
                return InteractionResult.PASS;
            }
            BlockPos pos = player.getOnPos();

            Optional<BlockPos> target = targetOrePos(level,pos);
            if (!player.getAbilities().instabuild) {
                shardStack.shrink(1);
            }
            player.getItemInHand(hand).hurtAndBreak(1, player,hand);

            if (target.isEmpty()){
                player.sendOverlayMessage(NoVauableOreFound);
            }else{
                Vec3 end = Vec3.atCenterOf(target.get());
                Vec3 start = player.getEyePosition();
                for (double t = 0.0; t <= 1.0; t += 0.05){
                    Vec3 point = start.lerp(end, t);
                    ((ServerLevel) level).sendParticles(ParticleTypes.END_ROD,
                            point.x,
                            point.y,
                            point.z,
                            1,0.0,0.0,0.0,0.0);

                }
                level.playSound(null,target.get(),
                        SoundEvents.AMETHYST_BLOCK_CHIME,
                        SoundSource.BLOCKS,2.0f,1.0f);
                player.getCooldowns().addCooldown(player.getItemInHand(hand), 300);
                player.sendOverlayMessage(Component.literal("Ore Found").withStyle(ChatFormatting.GREEN));

            }


        }

        return InteractionResult.SUCCESS;
    }
}
