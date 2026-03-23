package xyz.pixelatedw.mineminenomi.mixins.client;

import net.minecraft.client.renderer.entity.layers.BipedArmorLayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({BipedArmorLayer.class})
public interface IBipedArmorLayerMixin<T extends net.minecraft.entity.LivingEntity, M extends net.minecraft.client.renderer.entity.model.BipedModel<T>, A extends net.minecraft.client.renderer.entity.model.BipedModel<T>> {
  @Accessor("innerModel")
  A getLegsModel();
  
  @Accessor("outerModel")
  A getBodyModel();
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */