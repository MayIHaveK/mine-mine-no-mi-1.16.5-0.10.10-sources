/*    */ package xyz.pixelatedw.mineminenomi.abilities.magu;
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
/*    */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceElement;
/*    */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceHakiNature;
/*    */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.magu.MeigoProjectile;
/*    */ 
/*    */ public class MeigoAbility extends Ability {
/* 21 */   private static final ITextComponent[] DESCRIPTION = (ITextComponent[])AbilityHelper.registerDescriptionText("mineminenomi", "meigo", new Pair[] { ImmutablePair.of("The user transforms their arm into magma and thrusts it at the opponent at incredible speeds", null) });
/*    */   
/*    */   private static final float COOLDOWN = 600.0F;
/*    */   
/* 26 */   public static final AbilityCore<MeigoAbility> INSTANCE = new AbilityCore.Builder<MeigoAbility>("Meigo", AbilityCategory.DEVIL_FRUITS, MeigoAbility::new)
/* 27 */     .addDescriptionLine(DESCRIPTION)
/* 28 */     .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE, CooldownComponent.getTooltip(600.0F))
/* 29 */     .addAdvancedDescriptionLine(ProjectileComponent.getProjectileTooltips())
/* 30 */     .setSourceHakiNature(SourceHakiNature.SPECIAL)
/* 31 */     .setSourceElement(SourceElement.MAGMA)
/* 32 */     .build();
/*    */   
/* 34 */   private final ProjectileComponent projectileComponent = new ProjectileComponent(this, this::createProjectile);
/*    */   
/*    */   public MeigoAbility(AbilityCore<MeigoAbility> core) {
/* 37 */     super(core);
/* 39 */     this.isNew = true;
/* 41 */     addComponents((AbilityComponent)this.projectileComponent);
/* 43 */     addUseEvent(this::onUse);
/*    */   }
/*    */   
/*    */   private void onUse(LivingEntity entity, IAbility ability) {
/* 47 */     this.projectileComponent.shoot(entity, 1.5F, 1.0F);
/* 49 */     this.cooldownComponent.startCooldown(entity, 600.0F);
/*    */   }
/*    */   
/*    */   private MeigoProjectile createProjectile(LivingEntity entity) {
/* 53 */     return new MeigoProjectile(entity.field_70170_p, entity, this);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */