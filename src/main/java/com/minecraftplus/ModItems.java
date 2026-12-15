
package com.minecraftplus;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.entity.EntityType;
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

    public static final RegistryObject<Item> WITHER_SPAWN_EGG =
            ITEMS.register("wither_spawn_egg",
                    () -> new SpawnEggItem(
                            new Item.Properties().spawnEgg(EntityType.WITHER)));

    public static final RegistryObject<Item> ENDER_DRAGON_SPAWN_EGG =
            ITEMS.register("ender_dragon_spawn_egg",
                    () -> new SpawnEggItem(
                            new Item.Properties().spawnEgg(EntityType.ENDER_DRAGON)));
}
