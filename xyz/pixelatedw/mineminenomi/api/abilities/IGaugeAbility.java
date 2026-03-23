package xyz.pixelatedw.mineminenomi.api.abilities;

import com.mojang.blaze3d.matrix.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@Deprecated
public interface IGaugeAbility<T extends Ability> {
  @OnlyIn(Dist.CLIENT)
  void renderGauge(PlayerEntity paramPlayerEntity, MatrixStack paramMatrixStack, int paramInt1, int paramInt2, T paramT);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */