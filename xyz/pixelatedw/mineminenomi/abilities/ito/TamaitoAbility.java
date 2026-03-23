/*    */ package xyz.pixelatedw.mineminenomi.abilities.ito;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.network.play.server.SAnimateHandPacket;
/*    */ import net.minecraft.util.text.ITextComponent;
/*    */ import net.minecraft.world.server.ServerWorld;
/*    */ import org.apache.commons.lang3.tuple.ImmutablePair;
/*    */ import org.apache.commons.lang3.tuple.Pair;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AbilityComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AnimationComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ProjectileComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceHakiNature;
/*    */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.ito.TamaitoProjectile;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAnimations;
/*    */ 
/*    */ public class TamaitoAbility extends Ability {
/* 24 */   private static final ITextComponent[] DESCRIPTION = (ITextComponent[])AbilityHelper.registerDescriptionText("mineminenomi", "tamaito", new Pair[] { ImmutablePair.of("The user shoots a small bundle of strings, acting like a bullet", null) });
/*    */   
/*    */   private static final float COOLDOWN = 30.0F;
/*    */   
/* 29 */   public static final AbilityCore<TamaitoAbility> INSTANCE = new AbilityCore.Builder<TamaitoAbility>("Tamaito", AbilityCategory.DEVIL_FRUITS, TamaitoAbility::new)
/* 30 */     .addDescriptionLine(DESCRIPTION)
/* 31 */     .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE, CooldownComponent.getTooltip(30.0F))
/* 32 */     .addAdvancedDescriptionLine(ProjectileComponent.getProjectileTooltips())
/* 33 */     .setSourceHakiNature(SourceHakiNature.IMBUING)
/* 34 */     .build();
/*    */   
/* 36 */   private final ProjectileComponent projectileComponent = new ProjectileComponent(this, this::createProjectile);
/*    */   
/* 37 */   private final AnimationComponent animationComponent = new AnimationComponent(this);
/*    */   
/*    */   public TamaitoAbility(AbilityCore<TamaitoAbility> core) {
/* 40 */     super(core);
/* 42 */     this.isNew = true;
/* 43 */     addComponents((AbilityComponent)this.projectileComponent, (AbilityComponent)this.animationComponent);
/* 45 */     addUseEvent(this::useEvent);
/*    */   }
/*    */   
/*    */   private void useEvent(LivingEntity entity, IAbility ability) {
/* 49 */     this.projectileComponent.shoot(entity, 4.0F, 1.2F);
/* 50 */     this.animationComponent.start(entity, ModAnimations.AIM_SNIPER, 7);
/* 52 */     if (!entity.field_70170_p.field_72995_K)
/* 53 */       ((ServerWorld)entity.field_70170_p).func_72863_F().func_217216_a((Entity)entity, new SAnimateHandPacket((Entity)entity, 0)); 
/* 56 */     this.cooldownComponent.startCooldown(entity, 30.0F);
/*    */   }
/*    */   
/*    */   private TamaitoProjectile createProjectile(LivingEntity entity) {
/* 60 */     TamaitoProjectile proj = new TamaitoProjectile(entity.field_70170_p, entity, this);
/* 61 */     return proj;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */