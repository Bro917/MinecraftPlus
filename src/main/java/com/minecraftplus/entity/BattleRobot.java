package com.minecraftplus.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;

public class BattleRobot extends PathfinderMob {

    public BattleRobot(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }
}