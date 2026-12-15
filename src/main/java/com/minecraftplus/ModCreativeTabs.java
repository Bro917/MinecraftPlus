package com.minecraftplus;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "minecraftplus");

    public static final RegistryObject<CreativeModeTab> MINECRAFT_PLUS =
            TABS.register("minecraftplus", () -> CreativeModeTab.builder()
                    .title(Component.literal("Minecraft+"))
                    .icon(() -> new ItemStack(ModItems.ROBOT_CORE.get()))
                    .displayItems((parameters, output) -> {

                        output.accept(ModItems.ROBOT_CORE.get());
                        output.accept(ModItems.ROBOT_SCRAP.get());

                        output.accept(ModItems.WITHER_SPAWN_EGG.get());
                        output.accept(ModItems.ENDER_DRAGON_SPAWN_EGG.get());

                        output.accept(ModBlocks.ROBOT_METAL_BLOCK.get());
                        output.accept(ModBlocks.ROBOT_CORE_BLOCK.get());

                    })
                    .build());
}