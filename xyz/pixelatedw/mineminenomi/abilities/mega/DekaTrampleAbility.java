/*     */ package xyz.pixelatedw.mineminenomi.abilities.mega;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.material.Material;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.vector.Vector3d;
/*     */ import net.minecraft.util.text.ITextComponent;
/*     */ import net.minecraft.world.IWorld;
/*     */ import org.apache.commons.lang3.tuple.ImmutablePair;
/*     */ import org.apache.commons.lang3.tuple.Pair;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityType;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.PassiveAbility2;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AbilityComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.DealDamageComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.RangeComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.RequireMorphComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceHakiNature;
/*     */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceType;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.MorphHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;
/*     */ import xyz.pixelatedw.mineminenomi.api.protection.block.FoliageBlockProtectionRule;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModMorphs;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModParticleEffects;
/*     */ import xyz.pixelatedw.mineminenomi.particles.effects.BreakingBlocksParticleEffect;
/*     */ import xyz.pixelatedw.mineminenomi.particles.effects.ParticleEffect;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ 
/*     */ public class DekaTrampleAbility extends PassiveAbility2 {
/*  34 */   private static final ITextComponent[] DESCRIPTION = (ITextComponent[])AbilityHelper.registerDescriptionText("mineminenomi", "deka_trample", new Pair[] { ImmutablePair.of("Running speed increases with acceleration trampling any nearby entity.", null) });
/*     */   
/*     */   private static final float TRAMPLE_AREA = 5.0F;
/*     */   
/*     */   private static final int BLOCK_BREAKING_AREA = 7;
/*     */   
/*     */   private static final float MAX_SPEED = 0.45F;
/*     */   
/*     */   private static final float DAMAGE = 8.0F;
/*     */   
/*  42 */   public static final AbilityCore<DekaTrampleAbility> INSTANCE = new AbilityCore.Builder<DekaTrampleAbility>("Deka Trample", AbilityCategory.DEVIL_FRUITS, AbilityType.PASSIVE, DekaTrampleAbility::new)
/*  43 */     .addDescriptionLine(DESCRIPTION)
/*  44 */     .addDescriptionLine(AbilityDescriptionLine.NEW_LINE, RequireMorphComponent.getTooltip())
/*  45 */     .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE, RangeComponent.getTooltip(5.0F, RangeComponent.RangeType.AOE), DealDamageComponent.getTooltip(8.0F))
/*  46 */     .setSourceHakiNature(SourceHakiNature.HARDENING)
/*  47 */     .setSourceType(SourceType.FIST)
/*  48 */     .build();
/*     */   
/*  50 */   private final RangeComponent rangeComponent = new RangeComponent(this);
/*     */   
/*  51 */   private final DealDamageComponent dealDamageComponent = new DealDamageComponent(this);
/*     */   
/*  52 */   private final RequireMorphComponent requireMorphComponent = new RequireMorphComponent(this, (MorphInfo)ModMorphs.MEGA.get(), new MorphInfo[0]);
/*     */   
/*  54 */   private BreakingBlocksParticleEffect.Details details = new BreakingBlocksParticleEffect.Details(100);
/*     */   
/*  55 */   public float speed = 0.0F;
/*     */   
/*     */   public DekaTrampleAbility(AbilityCore<DekaTrampleAbility> ability) {
/*  58 */     super(ability);
/*  60 */     addComponents((AbilityComponent)this.rangeComponent, (AbilityComponent)this.dealDamageComponent, (AbilityComponent)this.requireMorphComponent);
/*  62 */     addDuringPassiveEvent(this::duringPassiveEvent);
/*     */   }
/*     */   
/*     */   public void duringPassiveEvent(LivingEntity entity) {
/*  66 */     if (!entity.func_233570_aj_())
/*     */       return; 
/*  70 */     if (MorphHelper.getZoanInfo(entity) != ModMorphs.MEGA.get())
/*     */       return; 
/*  74 */     if (!entity.func_70051_ag()) {
/*  75 */       this.speed = 0.0F;
/*     */     } else {
/*  78 */       List<LivingEntity> targets = this.rangeComponent.getTargetsInArea(entity, entity.func_233580_cy_(), 5.0F);
/*  80 */       float acceleration = 0.004F;
/*  81 */       acceleration *= (this.speed > 0.0F) ? (1.0F - this.speed / 0.45F) : 1.0F;
/*  82 */       if (entity.field_191988_bg <= 0.0F || entity.field_70123_F)
/*  83 */         acceleration = -0.044999998F; 
/*  85 */       this.speed = MathHelper.func_76131_a(this.speed + acceleration, 0.2F, 0.45F);
/*  87 */       int d2 = (entity.field_191988_bg > 0.0F) ? 1 : 0;
/*  89 */       Vector3d vec = entity.func_70040_Z();
/*  90 */       double x = vec.field_72450_a * (double)this.speed * (double)d2;
/*  91 */       double z = vec.field_72449_c * (double)this.speed * (double)d2;
/*  92 */       AbilityHelper.setDeltaMovement((Entity)entity, x, (entity.func_213322_ci()).field_72448_b, z);
/*  94 */       if (!entity.field_70170_p.field_72995_K) {
/*  95 */         List<BlockPos> blocks = WyHelper.getNearbyBlocks(
/*  96 */             entity.func_233580_cy_(), (IWorld)entity.field_70170_p, 7, 7, 7, state -> 
/*     */             
/* 101 */             (!state.func_185904_a().equals(Material.field_151579_a) && FoliageBlockProtectionRule.INSTANCE.isApproved(state)));
/* 102 */         List<BlockPos> positions = new ArrayList<>();
/* 104 */         for (BlockPos pos : blocks) {
/* 105 */           if (AbilityHelper.placeBlockIfAllowed(entity, pos, Blocks.field_150350_a.func_176223_P(), FoliageBlockProtectionRule.INSTANCE))
/* 106 */             positions.add(pos); 
/*     */         } 
/* 110 */         if (positions.size() > 0) {
/* 111 */           this.details.setPositions(positions);
/* 112 */           WyHelper.spawnParticleEffect((ParticleEffect)ModParticleEffects.BREAKING_BLOCKS.get(), (Entity)entity, 0.0D, 0.0D, 0.0D, (ParticleEffect.Details)this.details);
/*     */         } 
/* 115 */         for (LivingEntity target : targets) {
/* 116 */           if (this.dealDamageComponent.hurtTarget(entity, target, 8.0F)) {
/* 117 */             Vector3d speed = WyHelper.propulsion(entity, 2.0D, 2.0D);
/* 118 */             AbilityHelper.setDeltaMovement((Entity)target, speed.field_72450_a, 0.2D, speed.field_72449_c);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */