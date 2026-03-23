/*    */ package xyz.pixelatedw.mineminenomi.abilities.ushigiraffe;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.ai.attributes.AttributeModifier;
/*    */ import net.minecraft.entity.ai.attributes.Attributes;
/*    */ import net.minecraft.util.text.ITextComponent;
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
/*    */ public class GiraffeWalkPointAbility extends MorphAbility2 {
/* 24 */   private static final ITextComponent[] DESCRIPTION = (ITextComponent[])AbilityHelper.registerDescriptionText("mineminenomi", "giraffe_walk_point", new Pair[] { ImmutablePair.of("Transforms the user into a giraffe, which focuses on speed and high jumps.", null) });
/*    */   
/* 27 */   public static final AbilityCore<GiraffeWalkPointAbility> INSTANCE = new AbilityCore.Builder<GiraffeWalkPointAbility>("Giraffe Walk Point", AbilityCategory.DEVIL_FRUITS, GiraffeWalkPointAbility::new)
/* 28 */     .addDescriptionLine(DESCRIPTION)
/* 29 */     .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE, CooldownComponent.getTooltip(10.0F), ContinuousComponent.getTooltip(), ChangeStatsComponent.getTooltip())
/* 30 */     .build();
/*    */   
/* 32 */   private static final AbilityAttributeModifier SPEED_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_MOVEMENT_SPEED_UUID, INSTANCE, "Giraffe Walk Point Speed Modifier", 0.800000011920929D, AttributeModifier.Operation.MULTIPLY_BASE);
/*    */   
/* 33 */   private static final AbilityAttributeModifier JUMP_BOOST_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_JUMP_BOOST_UUID, INSTANCE, "Giraffe Walk Point Jump Modifier", 0.5D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 34 */   private static final AbilityAttributeModifier STRENGTH_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_STRENGTH_UUID, INSTANCE, "Giraffe Walk Point Modifier", 1.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 35 */   private static final AbilityAttributeModifier STEP_HEIGHT_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_STEP_HEIGHT_UUID, INSTANCE, "Giraffe Walk Point Modifier", 1.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 36 */   private static final AbilityAttributeModifier ATTACK_SPEED_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_ATTACK_SPEED_UUID, INSTANCE, "Giraffe Walk Point Modifier", 0.15000000596046448D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 37 */   private static final AbilityAttributeModifier REACH_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_ATTACK_REACH_UUID, INSTANCE, "Giraffe Walk Point Reach Modifier", 1.1D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 38 */   private static final AbilityAttributeModifier FALL_RESISTANCE_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_FALL_RESISTANCE_UUID, INSTANCE, "Giraffe Walk Point Fall Resistance Modifier", 0.25D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 39 */   private static final AbilityAttributeModifier ARMOR_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_ARMOR_UUID, INSTANCE, "Giraffe Walk Point Modifier", 7.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 40 */   private static final AbilityAttributeModifier TOUGHNESS_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_TOUGHNESS_UUID, INSTANCE, "Giraffe Walk Point Toughness Modifier", 2.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/*    */   public GiraffeWalkPointAbility(AbilityCore<GiraffeWalkPointAbility> core) {
/* 43 */     super(core);
/* 45 */     this.statsComponent.addAttributeModifier(Attributes.field_233821_d_, SPEED_MODIFIER);
/* 46 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.PUNCH_DAMAGE, STRENGTH_MODIFIER);
/* 47 */     this.statsComponent.addAttributeModifier(Attributes.field_233825_h_, ATTACK_SPEED_MODIFIER);
/* 48 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.JUMP_HEIGHT, JUMP_BOOST_MODIFIER);
/* 49 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.STEP_HEIGHT, STEP_HEIGHT_MODIFIER);
/* 50 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.ATTACK_RANGE, REACH_MODIFIER);
/* 51 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.FALL_RESISTANCE, FALL_RESISTANCE_MODIFIER);
/* 52 */     this.statsComponent.addAttributeModifier(Attributes.field_233826_i_, ARMOR_MODIFIER);
/* 53 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.TOUGHNESS, TOUGHNESS_MODIFIER);
/*    */   }
/*    */   
/*    */   public MorphInfo getTransformation() {
/* 58 */     return (MorphInfo)ModMorphs.GIRAFFE_WALK.get();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */