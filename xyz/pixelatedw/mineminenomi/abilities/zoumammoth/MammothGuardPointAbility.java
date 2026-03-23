/*    */ package xyz.pixelatedw.mineminenomi.abilities.zoumammoth;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.ai.attributes.AttributeModifier;
/*    */ import net.minecraft.entity.ai.attributes.Attributes;
/*    */ import net.minecraft.util.text.ITextComponent;
/*    */ import net.minecraftforge.common.ForgeMod;
/*    */ import org.apache.commons.lang3.tuple.ImmutablePair;
/*    */ import org.apache.commons.lang3.tuple.Pair;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityAttributeModifier;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.MorphAbility2;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ChangeStatsComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*    */ import xyz.pixelatedw.mineminenomi.api.helpers.AttributeHelper;
/*    */ import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAttributes;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModMorphs;
/*    */ 
/*    */ public class MammothGuardPointAbility extends MorphAbility2 {
/* 25 */   private static final ITextComponent[] DESCRIPTION = (ITextComponent[])AbilityHelper.registerDescriptionText("mineminenomi", "mammoth_guard_point", new Pair[] { ImmutablePair.of("Transforms the user into an ancient mammoth, which focuses on defense.", null) });
/*    */   
/* 28 */   public static final AbilityCore<MammothGuardPointAbility> INSTANCE = new AbilityCore.Builder<MammothGuardPointAbility>("Mammoth Guard Point", AbilityCategory.DEVIL_FRUITS, MammothGuardPointAbility::new)
/* 29 */     .addDescriptionLine(DESCRIPTION)
/* 30 */     .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE, CooldownComponent.getTooltip(10.0F), ContinuousComponent.getTooltip(), ChangeStatsComponent.getTooltip())
/* 31 */     .build();
/*    */   
/* 33 */   private static final AbilityAttributeModifier SPEED_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_MOVEMENT_SPEED_UUID, INSTANCE, "Mammoth Guard Point Modifier", -0.15000000596046448D, AttributeModifier.Operation.MULTIPLY_BASE);
/*    */   
/* 34 */   private static final AbilityAttributeModifier HEALTH_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_HEALTH_UUID, INSTANCE, "Mammoth Guard Point Modifier", 25.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 35 */   private static final AbilityAttributeModifier ARMOR_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_ARMOR_UUID, INSTANCE, "Mammoth Guard Point Modifier", 20.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 36 */   private static final AbilityAttributeModifier STRENGTH_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_STRENGTH_UUID, INSTANCE, "Mammoth Guard Point Modifier", 6.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 37 */   private static final AbilityAttributeModifier ATTACK_SPEED_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_ATTACK_SPEED_UUID, INSTANCE, "Mammoth Guard Point Modifier", -0.15000000596046448D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 38 */   private static final AbilityAttributeModifier REACH_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_ATTACK_REACH_UUID, INSTANCE, "Mammoth Guard Point Reach Modifier", 1.8D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 39 */   private static final AbilityAttributeModifier KNOCKBACK_RESISTANCE = new AbilityAttributeModifier(AttributeHelper.MORPH_KNOCKBACK_RESISTANCE_UUID, INSTANCE, "Mammoth Guard Point Knockback Resistance Modifier", 1.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 40 */   private static final AbilityAttributeModifier STEP_HEIGHT = new AbilityAttributeModifier(AttributeHelper.MORPH_STEP_HEIGHT_UUID, INSTANCE, "Mammoth Guard Point Step Height Modifier", 1.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 41 */   private static final AbilityAttributeModifier FALL_RESISTANCE_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_FALL_RESISTANCE_UUID, INSTANCE, "Mammoth Guard Fall Resistance Modifier", 10.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 42 */   private static final AbilityAttributeModifier TOUGHNESS_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_TOUGHNESS_UUID, INSTANCE, "Mammoth Guard Point Toughness Modifier", 5.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/*    */   public MammothGuardPointAbility(AbilityCore<MammothGuardPointAbility> core) {
/* 45 */     super(core);
/* 47 */     this.statsComponent.addAttributeModifier(Attributes.field_233821_d_, SPEED_MODIFIER);
/* 48 */     this.statsComponent.addAttributeModifier(Attributes.field_233826_i_, ARMOR_MODIFIER);
/* 49 */     this.statsComponent.addAttributeModifier(Attributes.field_233818_a_, HEALTH_MODIFIER);
/* 50 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.PUNCH_DAMAGE, STRENGTH_MODIFIER);
/* 51 */     this.statsComponent.addAttributeModifier(Attributes.field_233825_h_, ATTACK_SPEED_MODIFIER);
/* 52 */     this.statsComponent.addAttributeModifier((Supplier)ForgeMod.REACH_DISTANCE, REACH_MODIFIER);
/* 53 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.ATTACK_RANGE, REACH_MODIFIER);
/* 54 */     this.statsComponent.addAttributeModifier(Attributes.field_233820_c_, KNOCKBACK_RESISTANCE);
/* 55 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.STEP_HEIGHT, STEP_HEIGHT);
/* 56 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.FALL_RESISTANCE, FALL_RESISTANCE_MODIFIER);
/* 57 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.TOUGHNESS, TOUGHNESS_MODIFIER);
/*    */   }
/*    */   
/*    */   public MorphInfo getTransformation() {
/* 62 */     return (MorphInfo)ModMorphs.MAMMOTH_GUARD.get();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */