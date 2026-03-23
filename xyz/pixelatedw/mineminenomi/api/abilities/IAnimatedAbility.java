package xyz.pixelatedw.mineminenomi.api.abilities;

import net.minecraft.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.animations.IAnimation;

@Deprecated
public interface IAnimatedAbility {
  IAnimation getAnimation();
  
  boolean isAnimationActive(LivingEntity paramLivingEntity);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */