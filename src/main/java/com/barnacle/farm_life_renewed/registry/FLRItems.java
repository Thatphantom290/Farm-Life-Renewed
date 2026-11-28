package com.barnacle.farm_life_renewed.registry;

import com.barnacle.farm_life_renewed.FarmLifeRenewed;
import com.barnacle.farm_life_renewed.item.CheeseWedgeItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.IntFunction;
import java.util.function.Supplier;

public class FLRItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FarmLifeRenewed.MOD_ID);
    public static List<DeferredItem<? extends Item>> ITEM_TRANSLATIONS = new ArrayList<>();

    public static final DeferredItem<Item> DOMESTIC_TRIBULL_SPAWN_EGG = registerSpawnEggItem("domestic_tribull", FLREntities.DOMESTIC_TRIBULL, 0x92b3b0, 0xce4e4e);

    public static final DeferredItem<Item> TRIBULL_SHANK = registerItem("tribull_shank", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3f).effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 0), 0.25f).build())));
    public static final DeferredItem<Item> COOKED_TRIBULL_SHANK = registerItem("cooked_tribull_shank", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(10).saturationModifier(0.75f).effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 0), 0.10f).alwaysEdible().build())));
    public static final DeferredItem<Item> TRIBULL_MILK = registerItem("tribull_milk", () -> new MilkBucketItem(new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredItem<Item> TRIBULL_CHEESE_WEDGE = registerItem("tribull_cheese_wedge", () -> new CheeseWedgeItem(new Item.Properties().food(new FoodProperties.Builder().saturationModifier(0.25F).nutrition(3).build())));
    public static final DeferredItem<Item> DISC_FRAGMENT_LIFE_ON_THE_FARM = registerItem("disc_fragment_life_on_the_farm", () -> new DiscFragmentItem(new Item.Properties()));
    public static final DeferredItem<Item> MUSIC_DISC_LIFE_ON_THE_FARM  = registerItemNoLang("music_disc_life_on_the_farm", () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(FLRJukeboxSounds.LIFE_ON_THE_FARM)));

    public static final DeferredItem<Item> LOGO_ITEM = registerItem("logo_item", () -> new Item(new Item.Properties()));

    private static <I extends Item> DeferredItem<I> registerItem(String name, Supplier<? extends I> supplier) {
        DeferredItem<I> item = ITEMS.register(name, supplier);
        ITEM_TRANSLATIONS.add(item);
        return item;
    }

    private static <I extends Item> DeferredItem<I> registerItemNoLang(String name, Supplier<? extends I> supplier) {
        return ITEMS.register(name, supplier);
    }

    private static DeferredItem<Item> registerSpawnEggItem(String name, Supplier<? extends EntityType<? extends Mob>> type, int baseColor, int spotColor) {
        return registerItem(name + "_spawn_egg", () -> new DeferredSpawnEggItem(type, baseColor, spotColor, new Item.Properties()));
    }

    public static IntFunction<String> nameOf(IntFunction<? extends Enum<?>> enumGetter) {
        return id -> enumGetter.apply(id).name().toLowerCase(Locale.ROOT);
    }
}
