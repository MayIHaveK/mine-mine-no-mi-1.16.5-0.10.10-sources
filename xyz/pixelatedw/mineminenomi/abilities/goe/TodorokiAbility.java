/*    */ package xyz.pixelatedw.mineminenomi.abilities.goe;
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
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.goe.TodorokiProjectile;
/*    */ 
/*    */ public class TodorokiAbility extends Ability {
/* 21 */   private static final ITextComponent[] DESCRIPTION = (ITextComponent[])AbilityHelper.registerDescriptionText("mineminenomi", "todoroki", new Pair[] { ImmutablePair.of("The user shouts and creates a powerful sound blast.", null) });
/*    */   
/*    */   private static final float COOLDOWN = 160.0F;
/*    */   
/* 26 */   public static final AbilityCore<TodorokiAbility> INSTANCE = new AbilityCore.Builder<TodorokiAbility>("Todoroki", AbilityCategory.DEVIL_FRUITS, TodorokiAbility::new)
/* 27 */     .addDescriptionLine(DESCRIPTION)
/* 28 */     .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE, CooldownComponent.getTooltip(160.0F))
/* 29 */     .addAdvancedDescriptionLine(ProjectileComponent.getProjectileTooltips())
/* 30 */     .setSourceHakiNature(SourceHakiNature.SPECIAL)
/* 31 */     .setSourceElement(SourceElement.SHOCKWAVE)
/* 32 */     .build();
/*    */   
/* 34 */   private final ProjectileComponent projectileComponent = new ProjectileComponent(this, this::createProjectile);
/*    */   
/*    */   public TodorokiAbility(AbilityCore<TodorokiAbility> core) {
/* 37 */     super(core);
/* 39 */     this.isNew = true;
/* 40 */     addComponents((AbilityComponent)this.projectileComponent);
/* 42 */     addUseEvent(this::useEvent);
/*    */   }
/*    */   
/*    */   private void useEvent(LivingEntity entity, IAbility ability) {
/* 46 */     this.projectileComponent.shoot(entity, 4.0F, 1.0F);
/* 47 */     this.cooldownComponent.startCooldown(entity, 160.0F);
/*    */   }
/*    */   
/*    */   private TodorokiProjectile createProjectile(LivingEntity entity) {
/* 51 */     TodorokiProjectile proj = new TodorokiProjectile(entity.field_70170_p, entity, this);
/* 52 */     return proj;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */