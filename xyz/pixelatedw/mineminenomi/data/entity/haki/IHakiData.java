package xyz.pixelatedw.mineminenomi.data.entity.haki;

import net.minecraft.entity.LivingEntity;
import xyz.pixelatedw.mineminenomi.api.enums.StatChangeSource;

public interface IHakiData {
  IHakiData setOwner(LivingEntity paramLivingEntity);
  
  float getTotalHakiExp();
  
  float getMaxHakiExp();
  
  int getHakiOveruse();
  
  int getMaxOveruse();
  
  void alterHakiOveruse(int paramInt);
  
  void setHakiOveruse(int paramInt);
  
  float getKenbunshokuHakiExp();
  
  boolean alterKenbunshokuHakiExp(float paramFloat, StatChangeSource paramStatChangeSource);
  
  void setKenbunshokuHakiExp(float paramFloat);
  
  float getBusoshokuHakiExp();
  
  boolean alterBusoshokuHakiExp(float paramFloat, StatChangeSource paramStatChangeSource);
  
  void setBusoshokuHakiExp(float paramFloat);
  
  int getHaoshokuHakiColour();
  
  void setHaoshokuHakiColour(int paramInt);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */