/*    */ package xyz.pixelatedw.mineminenomi.abilities.ope;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.text.TranslationTextComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityUseResult;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*    */ 
/*    */ public class OpeHelper {
/*    */   public static AbilityUseResult hasRoomActive(LivingEntity entity, IAbility ability) {
/* 12 */     RoomAbility roomAbility = (RoomAbility)AbilityDataCapability.get(entity).getEquippedAbility(RoomAbility.INSTANCE);
/* 14 */     if (roomAbility == null || !roomAbility.isEntityInRoom((Entity)entity))
/* 15 */       return AbilityUseResult.fail(new TranslationTextComponent(ModI18n.ABILITY_MESSAGE_ONLY_IN_ROOM, new Object[] { ability.getDisplayName() })); 
/* 18 */     return AbilityUseResult.success();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */