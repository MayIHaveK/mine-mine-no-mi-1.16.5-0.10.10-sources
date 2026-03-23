package xyz.pixelatedw.mineminenomi.api.abilities;

import net.minecraft.entity.LivingEntity;

@Deprecated
public interface IFallDamageBlockingAbility {
  void resetFallDamage(LivingEntity paramLivingEntity);
  
  boolean hasFallDamage();
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */