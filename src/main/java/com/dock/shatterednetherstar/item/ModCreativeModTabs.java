package com.dock.shatterednetherstar.item;

import com.dock.shatterednetherstar.Shatterednetherstar;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Shatterednetherstar.MODID);

    public static final RegistryObject<CreativeModeTab> SHATTERED_NETHER_STAR_TAB = CREATIVE_MOD_TABS.register("shattered_nether_star_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SHATTERED_NETHER_STAR.get()))
                    .title(Component.translatable("creative.shattered_nether_star_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.SHATTERED_NETHER_STAR.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MOD_TABS.register(eventBus);
    }

}
