/*    */ package xyz.pixelatedw.mineminenomi.entities.projectiles.electro;
/*    */ 
/*    */ import java.lang.invoke.SerializedLambda;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.potion.Effect;
/*    */ import net.minecraft.potion.EffectInstance;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import xyz.pixelatedw.mineminenomi.abilities.electro.ElectricalLunaAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.RangeComponent;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.AbilityProjectileEntity;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.goro.LightningEntity;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModEffects;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModParticleEffects;
/*    */ import xyz.pixelatedw.mineminenomi.particles.effects.ParticleEffect;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*    */ 
/*    */ public class ElectricalLunaProjectile extends AbilityProjectileEntity {
/*    */   private ElectricalLunaAbility ability;
/*    */   
/*    */   public ElectricalLunaProjectile(EntityType type, World world) {
/* 22 */     super(type, world);
/*    */   }
/*    */   
/*    */   public ElectricalLunaProjectile(World world, LivingEntity player, ElectricalLunaAbility ability) {
/* 26 */     super((EntityType)ElectroProjectiles.ELECTRICAL_LUNA.get(), world, player, ability);
/* 28 */     this.ability = ability;
/* 30 */     setMaxLife(20);
/* 31 */     setPassThroughEntities();
/* 33 */     this.onTickEvent = this::onTickEvent;
/* 35 */     this.onBlockImpactEvent = this::onHitBlock;
/*    */   }
/*    */   
/*    */   private void onHitBlock(BlockPos pos) {
/* 39 */     this.ability.getComponent(ModAbilityKeys.RANGE).ifPresent(comp -> {
/* 40 */           int range = 6;
/* 41 */           List<LivingEntity> targets = comp.getTargetsInArea(getThrower(), (float)range);
/* 42 */           for (LivingEntity target : targets) {
/* 43 */             target.func_195064_c(new EffectInstance((Effect)ModEffects.PARALYSIS.get(), 30, 0));
/* 45 */             int amount = 16;
/* 46 */             for (int j = 0; j < amount; j++) {
/* 47 */               float boltSize = (float)WyHelper.randomWithRange(3, range);
/* 48 */               LightningEntity bolt = new LightningEntity((Entity)this, (double)target.func_233580_cy_().func_177958_n(), (double)target.func_233580_cy_().func_177956_o() + 0.25D, (double)target.func_233580_cy_().func_177952_p(), (float)WyHelper.randomWithRange(0, 360), 
/* 49 */                   (float)WyHelper.randomWithRange(0, 5), boltSize, 8.0F, this.ability.getCore());
/* 50 */               bolt.setAngle(60);
/* 51 */               bolt.setMaxLife(20);
/* 52 */               bolt.setDamage(0.0F);
/* 53 */               bolt.setExplosion(0, false);
/* 54 */               bolt.setSize(boltSize / 600.0F);
/* 55 */               bolt.setBranches((int)WyHelper.randomWithRange(1, 3));
/* 56 */               bolt.setSegments((int)((double)boltSize * 0.6D));
/* 57 */               bolt.setLightningMimic(false);
/* 58 */               this.field_70170_p.func_217376_c((Entity)bolt);
/*    */             } 
/*    */           } 
/*    */         });
/*    */   }
/*    */   
/*    */   private void onTickEvent() {
/* 66 */     if (this.field_70173_aa < 0)
/*    */       return; 
/* 70 */     WyHelper.spawnParticleEffect((ParticleEffect)ModParticleEffects.ELECTRICAL_LUNA.get(), (Entity)this, func_226277_ct_(), func_226278_cu_(), func_226281_cx_());
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */