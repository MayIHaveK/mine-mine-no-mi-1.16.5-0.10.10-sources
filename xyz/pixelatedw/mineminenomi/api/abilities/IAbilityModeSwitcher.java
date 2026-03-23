package xyz.pixelatedw.mineminenomi.api.abilities;

import net.minecraft.entity.player.PlayerEntity;

@Deprecated
public interface IAbilityModeSwitcher {
  default void enableModes(PlayerEntity player, Ability switcher) {}
  
  default void disableModes(PlayerEntity player, Ability switcher) {}
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */