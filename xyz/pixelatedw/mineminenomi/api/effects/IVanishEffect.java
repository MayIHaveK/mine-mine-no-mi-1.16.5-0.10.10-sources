package xyz.pixelatedw.mineminenomi.api.effects;

import net.minecraft.entity.LivingEntity;

public interface IVanishEffect {
  boolean isVanished(LivingEntity paramLivingEntity, int paramInt1, int paramInt2);
  
  boolean disableParticles();
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */