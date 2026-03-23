/*    */ package xyz.pixelatedw.mineminenomi.abilities.horo;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.text.ITextComponent;
/*    */ import org.apache.commons.lang3.tuple.ImmutablePair;
/*    */ import org.apache.commons.lang3.tuple.Pair;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AbilityComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ProjectileComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceHakiNature;
/*    */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.horo.NegativeHollowProjectile;
/*    */ 
/*    */ public class NegativeHollowAbility extends Ability {
/* 20 */   private static final ITextComponent[] DESCRIPTION = (ITextComponent[])AbilityHelper.registerDescriptionText("mineminenomi", "negative_hollow", new Pair[] { ImmutablePair.of("The user launches a ghost that drains the target's will, debuffing them.", null) });
/*    */   
/*    */   private static final int COOLDOWN = 80;
/*    */   
/* 25 */   public static final AbilityCore<NegativeHollowAbility> INSTANCE = new AbilityCore.Builder<NegativeHollowAbility>("Negative Hollow", AbilityCategory.DEVIL_FRUITS, NegativeHollowAbility::new)
/* 26 */     .addDescriptionLine(DESCRIPTION)
/* 27 */     .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE, CooldownComponent.getTooltip(80.0F))
/* 28 */     .addAdvancedDescriptionLine(ProjectileComponent.getProjectileTooltips())
/* 29 */     .setSourceHakiNature(SourceHakiNature.SPECIAL)
/* 30 */     .build();
/*    */   
/* 32 */   private final ProjectileComponent projectileComponent = new ProjectileComponent(this, this::createProjectile);
/*    */   
/*    */   public NegativeHollowAbility(AbilityCore<NegativeHollowAbility> core) {
/* 35 */     super(core);
/* 37 */     this.isNew = true;
/* 38 */     addComponents((AbilityComponent)this.projectileComponent);
/* 40 */     addUseEvent(this::useEvent);
/*    */   }
/*    */   
/*    */   private void useEvent(LivingEntity entity, IAbility ability) {
/* 44 */     this.projectileComponent.shoot(entity, 2.0F, 0.5F);
/* 45 */     this.cooldownComponent.startCooldown(entity, 80.0F);
/*    */   }
/*    */   
/*    */   private NegativeHollowProjectile createProjectile(LivingEntity entity) {
/* 49 */     NegativeHollowProjectile proj = new NegativeHollowProjectile(entity.field_70170_p, entity, this);
/* 50 */     return proj;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */