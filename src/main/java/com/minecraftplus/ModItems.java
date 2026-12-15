package com.minecraftplus;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, "minecraftplus");

    public static final RegistryObject<Item> ROBOT_CORE =
            ITEMS.register("robot_core",
                    () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ROBOT_SCRAP =
            ITEMS.register("robot_scrap",
                    () -> new Item(new Item.Properties()));
}