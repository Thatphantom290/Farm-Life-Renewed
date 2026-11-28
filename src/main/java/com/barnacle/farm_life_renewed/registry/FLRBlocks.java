package com.barnacle.farm_life_renewed.registry;

import com.barnacle.farm_life_renewed.FarmLifeRenewed;
import com.barnacle.farm_life_renewed.block.TribullCheeseWheelBlock;
import com.barnacle.farm_life_renewed.block.TribullMilkCauldronBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class FLRBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FarmLifeRenewed.MOD_ID);

    public static final DeferredBlock<Block> TRIBULL_CHEESE_WHEEL = registerBlock("tribull_cheese_wheel", () -> new TribullCheeseWheelBlock(BlockBehaviour.Properties.of().strength(0.5F).sound(SoundType.WOOL)), new Item.Properties().stacksTo(16)
    );

    public static final DeferredBlock<Block> TRIBULL_MILK_CAULDRON = registerBlock("tribull_milk_cauldron", () -> new TribullMilkCauldronBlock(BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(2.0F).noOcclusion().randomTicks()), new Item.Properties()
    );

    private static <B extends Block> DeferredBlock<B> registerBlock(String name, Supplier<? extends B> blockSupplier, Item.Properties itemProperties) {
        DeferredBlock<B> block = BLOCKS.register(name, blockSupplier);
        DeferredItem<BlockItem> blockItem = FLRItems.ITEMS.register(name, () -> new BlockItem(block.get(), itemProperties));
        FLRItems.ITEM_TRANSLATIONS.add(blockItem);
        return block;
    }

    private static <B extends Block> DeferredBlock<B> registerBlockNoLang(String name, Supplier<? extends B> supplier) {
        DeferredBlock<B> block = BLOCKS.register(name, supplier);
        FLRItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }
}
