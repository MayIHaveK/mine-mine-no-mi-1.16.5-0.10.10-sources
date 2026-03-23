/*    */ package xyz.pixelatedw.mineminenomi.entities.projectiles.rokushiki;
/*    */ 
/*    */ import java.lang.invoke.SerializedLambda;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import xyz.pixelatedw.mineminenomi.abilities.rokushiki.RankyakuAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.ExplosionAbility;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.AbilityProjectileEntity;
/*    */ import xyz.pixelatedw.mineminenomi.particles.effects.CommonExplosionParticleEffect;
/*    */ 
/*    */ public class RankyakuProjectile extends AbilityProjectileEntity {
/*    */   public RankyakuProjectile(EntityType type, World world) {
/* 14 */     super(type, world);
/*    */   }
/*    */   
/*    */   public RankyakuProjectile(World world, LivingEntity entity) {
/* 18 */     super((EntityType)RokushikiProjectiles.RANKYAKU.get(), world, entity, RankyakuAbility.INSTANCE);
/* 20 */     setDamage(40.0F);
/* 21 */     setMaxLife(40);
/* 22 */     setBlocksAffectedLimit(256);
/* 23 */     setPassThroughEntities();
/* 25 */     this.onBlockImpactEvent = this::onBlockImpactEvent;
/*    */   }
/*    */   
/*    */   private void onBlockImpactEvent(BlockPos hit) {
/* 29 */     ExplosionAbility explosion = createExplosion((Entity)getThrower(), this.field_70170_p, (double)hit.func_177958_n(), (double)hit.func_177956_o(), (double)hit.func_177952_p(), 3.0F);
/* 30 */     explosion.setStaticDamage(15.0F);
/* 31 */     explosion.setSmokeParticles(new CommonExplosionParticleEffect(3));
/* 32 */     explosion.doExplosion();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */