package com.foodvariety;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(FoodVariety.MOD_ID)
public class FoodVariety {
    public static final String MOD_ID = "foodvariety";
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final DeferredHolder<Item, Item> STEAMED_BUN =
            registerFood("steamed_bun", 5, 0.6F);
    public static final DeferredHolder<Item, Item> DUMPLINGS =
            registerFood("dumplings", 7, 0.8F);
    public static final DeferredHolder<Item, Item> MOONCAKE =
            registerFood("mooncake", 6, 0.7F);
    public static final DeferredHolder<Item, Item> EGG_TART =
            registerFood("egg_tart", 5, 0.6F);
    public static final DeferredHolder<Item, Item> BUBBLE_TEA =
            registerFood("bubble_tea", 4, 0.5F);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FOOD_TAB =
            CREATIVE_TABS.register("food", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + MOD_ID))
                    .icon(() -> STEAMED_BUN.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(STEAMED_BUN.get());
                        output.accept(DUMPLINGS.get());
                        output.accept(MOONCAKE.get());
                        output.accept(EGG_TART.get());
                        output.accept(BUBBLE_TEA.get());
                    })
                    .build());

    public FoodVariety(IEventBus modEventBus, ModContainer modContainer) {
        ITEMS.register(modEventBus);
        CREATIVE_TABS.register(modEventBus);
    }

    private static DeferredHolder<Item, Item> registerFood(String name, int nutrition, float saturation) {
        return ITEMS.registerSimpleItem(name, properties -> properties.food(
                new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build()));
    }
}
