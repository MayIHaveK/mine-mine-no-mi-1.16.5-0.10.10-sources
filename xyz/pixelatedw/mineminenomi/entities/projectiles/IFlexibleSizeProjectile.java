package xyz.pixelatedw.mineminenomi.entities.projectiles;

public interface IFlexibleSizeProjectile {
  default void setSize(float size) {}
  
  float getSize();
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */