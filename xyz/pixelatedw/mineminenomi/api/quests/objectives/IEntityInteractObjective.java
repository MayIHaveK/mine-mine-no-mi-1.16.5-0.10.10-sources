package xyz.pixelatedw.mineminenomi.api.quests.objectives;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

public interface IEntityInteractObjective {
  boolean checkInteraction(PlayerEntity paramPlayerEntity, Entity paramEntity);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */