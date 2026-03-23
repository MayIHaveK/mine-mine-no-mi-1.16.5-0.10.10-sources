/*    */ package xyz.pixelatedw.mineminenomi.entities.projectiles.extra;
/*    */ 
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.world.World;
/*    */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceElement;
/*    */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceHakiNature;
/*    */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceType;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.AbilityProjectileEntity;
/*    */ 
/*    */ public class KujaArrowProjectile extends AbilityProjectileEntity {
/*    */   public KujaArrowProjectile(EntityType type, World world) {
/* 15 */     super(type, world);
/*    */   }
/*    */   
/*    */   public KujaArrowProjectile(World world, LivingEntity player) {
/* 20 */     super((EntityType)ExtraProjectiles.KUJA_ARROW.get(), world, player, SourceElement.NONE, SourceHakiNature.IMBUING, new SourceType[] { SourceType.PROJECTILE, SourceType.PHYSICAL });
/* 21 */     setDamage(15.0F);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */