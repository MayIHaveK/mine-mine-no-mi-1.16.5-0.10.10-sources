/*    */ package xyz.pixelatedw.mineminenomi.abilities.ori;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.text.ITextComponent;
/*    */ import org.apache.commons.lang3.tuple.ImmutablePair;
/*    */ import org.apache.commons.lang3.tuple.Pair;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AbilityComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ProjectileComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceHakiNature;
/*    */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.ori.AwaseBaoriProjectile;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModBlocks;
/*    */ 
/*    */ public class AwaseBaoriAbility extends Ability {
/* 25 */   private static final ITextComponent[] DESCRIPTION = (ITextComponent[])AbilityHelper.registerDescriptionText("mineminenomi", "awase_baori", new Pair[] { ImmutablePair.of("Launches a short range projectile that creates a small cage around the hit target.", null) });
/*    */   
/*    */   private static final int COOLDOWN = 200;
/*    */   
/*    */   private static final int HOLD_TIME = 100;
/*    */   
/* 31 */   public static final AbilityCore<AwaseBaoriAbility> INSTANCE = new AbilityCore.Builder<AwaseBaoriAbility>("Awase Baori", AbilityCategory.DEVIL_FRUITS, AwaseBaoriAbility::new)
/* 32 */     .addDescriptionLine(DESCRIPTION)
/* 33 */     .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE, CooldownComponent.getTooltip(200.0F), ContinuousComponent.getTooltip(100.0F))
/* 34 */     .setSourceHakiNature(SourceHakiNature.SPECIAL)
/* 35 */     .build();
/*    */   
/* 37 */   private final ContinuousComponent continuousComponent = new ContinuousComponent(this).addStartEvent(this::startContinuityEvent).addTickEvent(this::duringContinuityEvent).addEndEvent(this::endContinuityEvent);
/*    */   
/* 38 */   private final ProjectileComponent projectileComponent = new ProjectileComponent(this, this::createProjectile);
/*    */   
/*    */   private AwaseBaoriProjectile proj;
/*    */   
/* 41 */   private List<BlockPos> placedBlocks = new ArrayList<>();
/*    */   
/*    */   public AwaseBaoriAbility(AbilityCore<AwaseBaoriAbility> core) {
/* 44 */     super(core);
/* 46 */     this.isNew = true;
/* 47 */     addComponents((AbilityComponent)this.continuousComponent, (AbilityComponent)this.projectileComponent);
/* 49 */     addUseEvent(this::useEvent);
/*    */   }
/*    */   
/*    */   private void useEvent(LivingEntity entity, IAbility ability) {
/* 53 */     this.continuousComponent.triggerContinuity(entity, 200.0F);
/*    */   }
/*    */   
/*    */   private void startContinuityEvent(LivingEntity entity, IAbility ability) {
/* 57 */     this.proj = (AwaseBaoriProjectile)this.projectileComponent.getNewProjectile(entity);
/* 58 */     entity.field_70170_p.func_217376_c((Entity)this.proj);
/* 59 */     this.proj.func_234612_a_((Entity)entity, entity.field_70125_A, entity.field_70177_z, 0.0F, 2.0F, 1.0F);
/*    */   }
/*    */   
/*    */   private void duringContinuityEvent(LivingEntity entity, IAbility ability) {
/* 63 */     if (this.placedBlocks.isEmpty()) {
/* 64 */       if (this.proj != null && this.proj.getBlocks() != null) {
/* 65 */         this.placedBlocks = this.proj.getBlocks();
/*    */         return;
/*    */       } 
/* 69 */       if (this.proj == null || !this.proj.func_70089_S()) {
/* 70 */         this.continuousComponent.stopContinuity(entity);
/*    */         return;
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   private void endContinuityEvent(LivingEntity entity, IAbility ability) {
/* 77 */     this.proj.func_70106_y();
/* 78 */     for (BlockPos pos : this.placedBlocks) {
/* 79 */       if (entity.field_70170_p.func_180495_p(pos).func_177230_c() == ModBlocks.ORI_BARS.get())
/* 80 */         entity.field_70170_p.func_175656_a(pos, Blocks.field_150350_a.func_176223_P()); 
/*    */     } 
/* 83 */     this.placedBlocks.clear();
/* 85 */     this.cooldownComponent.startCooldown(entity, 200.0F);
/*    */   }
/*    */   
/*    */   private AwaseBaoriProjectile createProjectile(LivingEntity entity) {
/* 89 */     AwaseBaoriProjectile proj = new AwaseBaoriProjectile(entity.field_70170_p, entity);
/* 90 */     return proj;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */