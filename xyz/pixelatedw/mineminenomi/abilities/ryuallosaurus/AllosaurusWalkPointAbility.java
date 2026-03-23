/*    */ package xyz.pixelatedw.mineminenomi.abilities.ryuallosaurus;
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
/*    */ public class AllosaurusWalkPointAbility extends MorphAbility2 {
/* 25 */   private static final ITextComponent[] DESCRIPTION = (ITextComponent[])AbilityHelper.registerDescriptionText("mineminenomi", "allosaurus_walk_point", new Pair[] { ImmutablePair.of("Transforms the user into an ancient allosaurus.", null) });
/*    */   
/* 28 */   public static final AbilityCore<AllosaurusWalkPointAbility> INSTANCE = new AbilityCore.Builder<AllosaurusWalkPointAbility>("Allosaurus Walk Point", AbilityCategory.DEVIL_FRUITS, AllosaurusWalkPointAbility::new)
/* 29 */     .addDescriptionLine(DESCRIPTION)
/* 30 */     .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE, CooldownComponent.getTooltip(10.0F), ContinuousComponent.getTooltip(), ChangeStatsComponent.getTooltip())
/* 31 */     .build();
/*    */   
/* 33 */   private static final AbilityAttributeModifier SPEED_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_MOVEMENT_SPEED_UUID, INSTANCE, "Allosaurus Walk Point Speed Modifier", 0.18D, AttributeModifier.Operation.MULTIPLY_BASE);
/*    */   
/* 34 */   private static final AbilityAttributeModifier ARMOR_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_ARMOR_UUID, INSTANCE, "Allosaurus Walk Point Armor Modifier", 15.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 35 */   private static final AbilityAttributeModifier STRENGTH_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_STRENGTH_UUID, INSTANCE, "Allosaurus Walk Point Strength Modifier", 14.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 36 */   private static final AbilityAttributeModifier ATTACK_SPEED_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_ATTACK_SPEED_UUID, INSTANCE, "Allosaurus Walk Point Attack Speed Modifier", -0.20000000298023224D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 37 */   private static final AbilityAttributeModifier REACH_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_ATTACK_REACH_UUID, INSTANCE, "Allosaurus Walk Point Reach Modifier", 0.5D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 38 */   private static final AbilityAttributeModifier STEP_HEIGHT_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_STEP_HEIGHT_UUID, INSTANCE, "Allosaurus Walk Point Step Height Modifier", 2.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 39 */   private static final AbilityAttributeModifier KNOCKBACK_RESISTANCE_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_KNOCKBACK_RESISTANCE_UUID, INSTANCE, "Allosaurus Walk Point Knockback Resistance Modifier", 1.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 40 */   private static final AbilityAttributeModifier JUMP_BOOST_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_JUMP_BOOST_UUID, INSTANCE, "Allosaurus Walk Point Jump Modifier", 1.6D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 41 */   private static final AbilityAttributeModifier FALL_RESISTANCE_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_FALL_RESISTANCE_UUID, INSTANCE, "Allosaurus Walk Point Fall Resistance Modifier", 2.25D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 42 */   private static final AbilityAttributeModifier TOUGHNESS_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_TOUGHNESS_UUID, INSTANCE, "Allosaurus Walk Point Toughness Modifier", 3.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/*    */   public AllosaurusWalkPointAbility(AbilityCore<AllosaurusWalkPointAbility> core) {
/* 45 */     super(core);
/* 47 */     this.statsComponent.addAttributeModifier(Attributes.field_233821_d_, SPEED_MODIFIER);
/* 48 */     this.statsComponent.addAttributeModifier(Attributes.field_233826_i_, ARMOR_MODIFIER);
/* 49 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.PUNCH_DAMAGE, STRENGTH_MODIFIER);
/* 50 */     this.statsComponent.addAttributeModifier(Attributes.field_233825_h_, ATTACK_SPEED_MODIFIER);
/* 51 */     this.statsComponent.addAttributeModifier((Supplier)ForgeMod.REACH_DISTANCE, REACH_MODIFIER);
/* 52 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.ATTACK_RANGE, REACH_MODIFIER);
/* 53 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.STEP_HEIGHT, STEP_HEIGHT_MODIFIER);
/* 54 */     this.statsComponent.addAttributeModifier(Attributes.field_233820_c_, KNOCKBACK_RESISTANCE_MODIFIER);
/* 55 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.JUMP_HEIGHT, JUMP_BOOST_MODIFIER);
/* 56 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.FALL_RESISTANCE, FALL_RESISTANCE_MODIFIER);
/* 57 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.TOUGHNESS, TOUGHNESS_MODIFIER);
/*    */   }
/*    */   
/*    */   public MorphInfo getTransformation() {
/* 62 */     return (MorphInfo)ModMorphs.ALLOSAURUS_WALK.get();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */