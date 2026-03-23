package xyz.pixelatedw.mineminenomi.api.quests.objectives;

import net.minecraft.entity.player.PlayerEntity;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;

public interface IUseAbilityObjective {
  boolean checkAbility(PlayerEntity paramPlayerEntity, IAbility paramIAbility);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */