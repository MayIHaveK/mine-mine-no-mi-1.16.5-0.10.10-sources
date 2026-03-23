package xyz.pixelatedw.mineminenomi.api.abilities;

import javax.annotation.Nullable;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

@Deprecated
public interface IHitAbility {
  boolean isActive(PlayerEntity paramPlayerEntity);
  
  boolean isStoppingAfterHit();
  
  <T extends xyz.pixelatedw.mineminenomi.init.ModDamageSource> T getDamageSource(PlayerEntity paramPlayerEntity, @Nullable T paramT);
  
  float hitEntity(PlayerEntity paramPlayerEntity, LivingEntity paramLivingEntity);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */