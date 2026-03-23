/*    */ package xyz.pixelatedw.mineminenomi.abilities.sui;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.text.TranslationTextComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityUseResult;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*    */ 
/*    */ public class SuiHelper {
/*    */   public static AbilityUseResult isFreeSwimming(LivingEntity entity, IAbility ability) {
/* 13 */     IAbilityData props = AbilityDataCapability.get(entity);
/* 14 */     FreeSwimmingAbility freeSwimming = (FreeSwimmingAbility)props.getEquippedAbility(FreeSwimmingAbility.INSTANCE);
/* 15 */     if (freeSwimming == null || !freeSwimming.isContinuous() || !freeSwimming.isSwimming())
/* 16 */       return AbilityUseResult.fail(new TranslationTextComponent(ModI18n.ABILITY_MESSAGE_MISSING_DEPENDENCY_SINGLE, new Object[] { ability.getCore().getLocalizedName().getString(), FreeSwimmingAbility.INSTANCE.getLocalizedName().getString() })); 
/* 19 */     return AbilityUseResult.success();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */