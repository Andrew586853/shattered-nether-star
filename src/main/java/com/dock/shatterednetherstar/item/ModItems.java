package com.dock.shatterednetherstar.item;

import com.dock.shatterednetherstar.Shatterednetherstar;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Shatterednetherstar.MODID);

public static final RegistryObject<Item> SHATTERED_NETHER_STAR = ITEMS.register("shatterednetherstar",
        () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventbus) {
        ITEMS.register(eventbus);
    }

}
