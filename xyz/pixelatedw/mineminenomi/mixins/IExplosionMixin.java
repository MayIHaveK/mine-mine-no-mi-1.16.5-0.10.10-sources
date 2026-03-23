package xyz.pixelatedw.mineminenomi.mixins;

import net.minecraft.world.Explosion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Explosion.class})
public interface IExplosionMixin {
  @Accessor("radius")
  float getRadius();
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */