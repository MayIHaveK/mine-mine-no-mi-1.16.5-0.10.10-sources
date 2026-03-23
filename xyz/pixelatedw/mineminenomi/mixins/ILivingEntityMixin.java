package xyz.pixelatedw.mineminenomi.mixins;

import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({LivingEntity.class})
public interface ILivingEntityMixin {
  @Invoker("getJumpPower")
  float invokeGetJumpPower();
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */