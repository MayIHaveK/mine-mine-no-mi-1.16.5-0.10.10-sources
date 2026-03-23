package xyz.pixelatedw.mineminenomi.mixins;

import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.feature.template.Template;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Template.class})
public interface ITemplateMixin {
  @Accessor("size")
  void setSize(BlockPos paramBlockPos);
  
  @Accessor("palettes")
  List<Template.Palette> getBlocks();
  
  @Accessor("entityInfoList")
  List<Template.EntityInfo> getEntities();
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */