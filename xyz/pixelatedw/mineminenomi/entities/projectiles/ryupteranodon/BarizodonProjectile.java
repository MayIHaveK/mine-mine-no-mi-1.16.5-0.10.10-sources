/*    */ package xyz.pixelatedw.mineminenomi.entities.projectiles.ryupteranodon;
/*    */ 
/*    */ import java.lang.invoke.SerializedLambda;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import xyz.pixelatedw.mineminenomi.abilities.ryupteranodon.BarizodonAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.ExplosionAbility;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.AbilityProjectileEntity;
/*    */ import xyz.pixelatedw.mineminenomi.particles.effects.CommonExplosionParticleEffect;
/*    */ 
/*    */ public class BarizodonProjectile extends AbilityProjectileEntity {
/*    */   public BarizodonProjectile(EntityType type, World world) {
/* 17 */     super(type, world);
/*    */   }
/*    */   
/*    */   public BarizodonProjectile(World world, LivingEntity player) {
/* 22 */     super((EntityType)RyuPteranodonProjectiles.BARIZODON.get(), world, player, BarizodonAbility.INSTANCE);
/* 24 */     setDamage(10.0F);
/* 25 */     setPassThroughEntities();
/* 26 */     setMaxLife(32);
/* 28 */     this.onBlockImpactEvent = this::onBlockImpactEvent;
/*    */   }
/*    */   
/*    */   private void onBlockImpactEvent(BlockPos hit) {
/* 33 */     ExplosionAbility explosion = createExplosion((Entity)getThrower(), this.field_70170_p, (double)hit.func_177958_n(), (double)hit.func_177956_o(), (double)hit.func_177952_p(), 3.0F);
/* 34 */     explosion.setStaticDamage(5.0F);
/* 35 */     explosion.disableExplosionKnockback();
/* 36 */     explosion.setDestroyBlocks(true);
/* 37 */     explosion.setFireAfterExplosion(false);
/* 38 */     explosion.setExplosionSound(false);
/* 39 */     explosion.setDamageEntities(false);
/* 40 */     explosion.setSmokeParticles(new CommonExplosionParticleEffect(3));
/* 41 */     explosion.doExplosion();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */