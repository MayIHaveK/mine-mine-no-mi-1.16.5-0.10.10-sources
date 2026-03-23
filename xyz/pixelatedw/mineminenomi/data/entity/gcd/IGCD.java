package xyz.pixelatedw.mineminenomi.data.entity.gcd;

import net.minecraft.entity.LivingEntity;

public interface IGCD {
  IGCD setOwner(LivingEntity paramLivingEntity);
  
  void startGCD();
  
  boolean isOnGCD();
  
  void tickGCD();
  
  int getCurrentGCD();
  
  int getDefaultGCD();
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */