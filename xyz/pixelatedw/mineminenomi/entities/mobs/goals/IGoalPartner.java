package xyz.pixelatedw.mineminenomi.entities.mobs.goals;

public interface IGoalPartner<T extends net.minecraft.entity.LivingEntity> {
  T getPartner();
  
  void setPartner(T paramT);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */