package xyz.pixelatedw.mineminenomi.api.entities.revenge;

import net.minecraft.entity.LivingEntity;

public interface IRevengeCheck {
  int revengeMeterGain();
  
  boolean check(LivingEntity paramLivingEntity);
  
  void resetMarkers();
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */