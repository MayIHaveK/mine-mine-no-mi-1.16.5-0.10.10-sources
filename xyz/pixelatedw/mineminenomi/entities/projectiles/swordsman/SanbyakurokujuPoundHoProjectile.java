/*    */ package xyz.pixelatedw.mineminenomi.entities.projectiles.swordsman;
/*    */ 
/*    */ import java.lang.invoke.SerializedLambda;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.ExplosionAbility;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.AbilityProjectileEntity;
/*    */ import xyz.pixelatedw.mineminenomi.particles.effects.CommonExplosionParticleEffect;
/*    */ 
/*    */ public class SanbyakurokujuPoundHoProjectile extends AbilityProjectileEntity {
/*    */   public SanbyakurokujuPoundHoProjectile(EntityType type, World world) {
/* 14 */     super(type, world);
/*    */   }
/*    */   
/*    */   public SanbyakurokujuPoundHoProjectile(World world, LivingEntity player, Ability ability) {
/* 18 */     super((EntityType)SwordsmanProjectiles.SANBYAKUROKUJU_POUND_HO.get(), world, player, ability);
/* 20 */     setDamage(25.0F);
/* 21 */     setMaxLife(40);
/* 22 */     setBlocksAffectedLimit(218);
/* 23 */     setPassThroughEntities();
/* 25 */     setDamageSource(getDamageSource().setSlash());
/* 26 */     this.onBlockImpactEvent = this::onBlockImpactEvent;
/*    */   }
/*    */   
/*    */   private void onBlockImpactEvent(BlockPos hit) {
/* 30 */     ExplosionAbility explosion = createExplosion((Entity)getThrower(), this.field_70170_p, (double)hit.func_177958_n(), (double)hit.func_177956_o(), (double)hit.func_177952_p(), 2.0F);
/* 31 */     explosion.setStaticDamage(10.0F);
/* 32 */     explosion.setExplosionSound(true);
/* 33 */     explosion.setDamageOwner(false);
/* 34 */     explosion.setDestroyBlocks(true);
/* 35 */     explosion.setFireAfterExplosion(false);
/* 36 */     explosion.setSmokeParticles(new CommonExplosionParticleEffect(2));
/* 37 */     explosion.setDamageEntities(true);
/* 38 */     explosion.doExplosion();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */