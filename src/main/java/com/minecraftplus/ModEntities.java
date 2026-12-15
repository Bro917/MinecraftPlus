package com.minecraftplus;

import com.minecraftplus.entity.BattleRobot;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "minecraftplus");

    public static final RegistryObject<EntityType<BattleRobot>> BATTLE_ROBOT =
            ENTITY_TYPES.register("battle_robot",
                    () -> EntityType.Builder.of(BattleRobot::new, MobCategory.MONSTER)
                            .sized(1.0F, 2.0F)
                            .build("battle_robot"));
}