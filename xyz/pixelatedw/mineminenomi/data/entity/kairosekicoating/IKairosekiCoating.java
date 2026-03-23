package xyz.pixelatedw.mineminenomi.data.entity.kairosekicoating;

import net.minecraft.entity.Entity;

public interface IKairosekiCoating {
  void setOwner(Entity paramEntity);
  
  boolean isFullyCoated();
  
  int getCoatingLevel();
  
  boolean addCoatingLevel(int paramInt);
  
  void setCoatingLevel(int paramInt);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */