package xyz.pixelatedw.mineminenomi.api.abilities;

import net.minecraft.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;

@Deprecated
public interface IMorphAbility {
  MorphInfo getTransformation();
  
  boolean isTransformationActive(LivingEntity paramLivingEntity);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */