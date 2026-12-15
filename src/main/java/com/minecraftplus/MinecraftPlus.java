package com.minecraftplus;

import net.minecraftforge.fml.common.Mod;

@Mod("minecraftplus")
public class MinecraftPlus {

    public MinecraftPlus() {ModItems.ITEMS.register(
        net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext.get().getModEventBus()
);
        ModEntities.ENTITY_TYPES.register(
                net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext.get().getModEventBus()
        );

        System.out.println("Minecraft+ successfully loaded!");
    }
}