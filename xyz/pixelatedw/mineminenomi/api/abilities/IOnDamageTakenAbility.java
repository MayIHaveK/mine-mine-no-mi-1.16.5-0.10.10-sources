package xyz.pixelatedw.mineminenomi.api.abilities;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.DamageSource;

@Deprecated
public interface IOnDamageTakenAbility {
  boolean isDamageTaken(LivingEntity paramLivingEntity, DamageSource paramDamageSource, float paramFloat);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */