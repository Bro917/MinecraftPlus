package com.minecraftplus;

import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "minecraftplus", bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEntityAttributes {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(
                ModEntities.BATTLE_ROBOT.get(),
                AttributeSupplier.builder()
                        .add(Attributes.MAX_HEALTH, 100.0)
                        .add(Attributes.MOVEMENT_SPEED, 0.25)
                        .add(Attributes.ATTACK_DAMAGE, 12.0)
                        .build()
        );
    }
}