/*    */ package xyz.pixelatedw.mineminenomi.abilities.sai;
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
/*    */ public class SaiWalkPointAbility extends MorphAbility2 {
/* 24 */   private static final ITextComponent[] DESCRIPTION = (ITextComponent[])AbilityHelper.registerDescriptionText("mineminenomi", "sai_walk_point", new Pair[] { ImmutablePair.of("Transforms the user into a rhino, which focuses on defense and damage.", null) });
/*    */   
/* 27 */   public static final AbilityCore<SaiWalkPointAbility> INSTANCE = new AbilityCore.Builder<SaiWalkPointAbility>("Sai Walk Point", AbilityCategory.DEVIL_FRUITS, SaiWalkPointAbility::new)
/* 28 */     .addDescriptionLine(DESCRIPTION)
/* 29 */     .addAdvancedDescriptionLine(AbilityDescriptionLine.NEW_LINE, CooldownComponent.getTooltip(10.0F), ContinuousComponent.getTooltip(), ChangeStatsComponent.getTooltip())
/* 30 */     .build();
/*    */   
/* 32 */   private static final AbilityAttributeModifier SPEED_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_MOVEMENT_SPEED_UUID, INSTANCE, "Sai Walk Point Modifier", 1.100000023841858D, AttributeModifier.Operation.MULTIPLY_BASE);
/*    */   
/* 33 */   private static final AbilityAttributeModifier ARMOR_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_ARMOR_UUID, INSTANCE, "Sai Walk Point Modifier", 15.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 34 */   private static final AbilityAttributeModifier STRENGTH_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_STRENGTH_UUID, INSTANCE, "Sai Walk Point Modifier", 3.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 35 */   private static final AbilityAttributeModifier ATTACK_SPEED_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_ATTACK_SPEED_UUID, INSTANCE, "Sai Walk Point Modifier", 0.20000000298023224D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 36 */   private static final AbilityAttributeModifier STEP_HEIGHT = new AbilityAttributeModifier(AttributeHelper.MORPH_STEP_HEIGHT_UUID, INSTANCE, "Sai Walk Point Modifier", 1.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 37 */   private static final AbilityAttributeModifier TOUGHNESS_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_TOUGHNESS_UUID, INSTANCE, "Sai Walk Point Toughness Modifier", 3.0D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 38 */   private static final AbilityAttributeModifier JUMP_BOOST_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_JUMP_BOOST_UUID, INSTANCE, "Sai Walk Point Jump Modifier", -0.75D, AttributeModifier.Operation.ADDITION);
/*    */   
/* 39 */   private static final AbilityAttributeModifier FALL_RESISTANCE_MODIFIER = new AbilityAttributeModifier(AttributeHelper.MORPH_FALL_RESISTANCE_UUID, INSTANCE, "Sai Walk Point Fall Resistance Modifier", -0.25D, AttributeModifier.Operation.ADDITION);
/*    */   
/*    */   public SaiWalkPointAbility(AbilityCore<SaiWalkPointAbility> core) {
/* 42 */     super(core);
/* 44 */     this.statsComponent.addAttributeModifier(Attributes.field_233821_d_, SPEED_MODIFIER);
/* 45 */     this.statsComponent.addAttributeModifier(Attributes.field_233826_i_, ARMOR_MODIFIER);
/* 46 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.PUNCH_DAMAGE, STRENGTH_MODIFIER);
/* 47 */     this.statsComponent.addAttributeModifier(Attributes.field_233825_h_, ATTACK_SPEED_MODIFIER);
/* 48 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.STEP_HEIGHT, STEP_HEIGHT);
/* 49 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.TOUGHNESS, TOUGHNESS_MODIFIER);
/* 50 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.JUMP_HEIGHT, JUMP_BOOST_MODIFIER);
/* 51 */     this.statsComponent.addAttributeModifier((Supplier)ModAttributes.FALL_RESISTANCE, FALL_RESISTANCE_MODIFIER);
/*    */   }
/*    */   
/*    */   public MorphInfo getTransformation() {
/* 56 */     return (MorphInfo)ModMorphs.SAI_WALK.get();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */