package com.barnacle.farm_life_renewed.event;

import com.barnacle.farm_life_renewed.FarmLifeRenewed;
import com.barnacle.farm_life_renewed.block.TribullMilkCauldronBlock;
import com.barnacle.farm_life_renewed.registry.FLRBlocks;
import com.barnacle.farm_life_renewed.registry.FLRItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = FarmLifeRenewed.MOD_ID)
public class FLRGameEvents {

    @SubscribeEvent
    public static void cauldronInteract(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        Player player = event.getEntity();
        InteractionHand hand = event.getHand();
        ItemStack heldItem = player.getItemInHand(hand);

        if (heldItem.is(FLRItems.TRIBULL_MILK.get()) && state.is(Blocks.CAULDRON)) {
            if (!level.isClientSide()) {
                level.setBlock(pos, FLRBlocks.TRIBULL_MILK_CAULDRON.get().defaultBlockState(), 2);
                level.playSound(null, pos, SoundEvents.MOOSHROOM_MILK_SUSPICIOUSLY, SoundSource.BLOCKS, 1.0F, 1.0F);

                if (!player.isCreative()) {
                    player.setItemInHand(hand, new ItemStack(Items.BUCKET));
                }
            }
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
            return;
        }

        if (heldItem.isEmpty()
                && state.is(FLRBlocks.TRIBULL_MILK_CAULDRON.get())
                && state.getValue(TribullMilkCauldronBlock.STAGE) == 3) {
            if (!level.isClientSide()) {
                level.setBlock(pos, Blocks.CAULDRON.defaultBlockState(), 2);
                level.playSound(null, pos, SoundEvents.WET_GRASS_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);

                ItemStack cheese = new ItemStack(FLRBlocks.TRIBULL_CHEESE_WHEEL.get());
                if (!player.getInventory().add(cheese)) {
                    player.drop(cheese, false);
                }
            }
            player.swing(hand);
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
        }
    }
}