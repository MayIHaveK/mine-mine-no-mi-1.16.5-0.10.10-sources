/*    */ package xyz.pixelatedw.mineminenomi.entities.projectiles.extra;
/*    */ 
/*    */ import java.lang.invoke.SerializedLambda;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.ExplosionAbility;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.AbilityProjectileEntity;
/*    */ import xyz.pixelatedw.mineminenomi.particles.effects.CommonExplosionParticleEffect;
/*    */ 
/*    */ public class AxeDialProjectile extends AbilityProjectileEntity {
/*    */   public AxeDialProjectile(EntityType type, World world) {
/* 16 */     super(type, world);
/*    */   }
/*    */   
/*    */   public AxeDialProjectile(World world, LivingEntity player) {
/* 21 */     super((EntityType)ExtraProjectiles.AXE_DIAL_PROJECTILE.get(), world, player);
/* 23 */     setDamage(20.0F);
/* 24 */     setMaxLife(20);
/* 25 */     setPhysical();
/* 27 */     this.onBlockImpactEvent = this::onBlockImpactEvent;
/*    */   }
/*    */   
/*    */   private void onBlockImpactEvent(BlockPos pos) {
/* 32 */     ExplosionAbility explosion = createExplosion((Entity)getThrower(), this.field_70170_p, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 4.0F);
/* 33 */     explosion.setSmokeParticles(new CommonExplosionParticleEffect(4));
/* 34 */     explosion.doExplosion();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */