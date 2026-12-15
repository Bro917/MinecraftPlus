package com.minecraftplus;

import net.minecraftforge.fml.common.Mod;

@Mod("minecraftplus")
public class MinecraftPlus {

    public MinecraftPlus() {
        var bus = net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext.get().getModEventBus();

        ModEntities.ENTITY_TYPES.register(bus);
        ModItems.ITEMS.register(bus);
        ModCreativeTabs.TABS.register(bus);
        ModBlocks.BLOCKS.register(bus);

        System.out.println("Minecraft+ successfully loaded!");
    }
}