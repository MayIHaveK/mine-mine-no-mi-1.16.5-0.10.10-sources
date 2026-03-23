/*    */ package xyz.pixelatedw.mineminenomi.data.entity.projectilesextra;
/*    */ 
/*    */ import net.minecraft.nbt.CompoundNBT;
/*    */ import net.minecraft.nbt.INBT;
/*    */ import net.minecraft.util.Direction;
/*    */ import net.minecraftforge.common.capabilities.Capability;
/*    */ import net.minecraftforge.common.capabilities.ICapabilitySerializable;
/*    */ import net.minecraftforge.common.util.LazyOptional;
/*    */ 
/*    */ public class ProjectileExtrasProvider implements ICapabilitySerializable<CompoundNBT> {
/* 10 */   private IProjectileExtras instance = (IProjectileExtras)ProjectileExtrasCapability.INSTANCE.getDefaultInstance();
/*    */   
/*    */   public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
/* 14 */     return ProjectileExtrasCapability.INSTANCE.orEmpty(cap, LazyOptional.of(() -> this.instance));
/*    */   }
/*    */   
/*    */   public CompoundNBT serializeNBT() {
/* 19 */     return (CompoundNBT)ProjectileExtrasCapability.INSTANCE.getStorage().writeNBT(ProjectileExtrasCapability.INSTANCE, this.instance, null);
/*    */   }
/*    */   
/*    */   public void deserializeNBT(CompoundNBT nbt) {
/* 24 */     ProjectileExtrasCapability.INSTANCE.getStorage().readNBT(ProjectileExtrasCapability.INSTANCE, this.instance, null, (INBT)nbt);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */