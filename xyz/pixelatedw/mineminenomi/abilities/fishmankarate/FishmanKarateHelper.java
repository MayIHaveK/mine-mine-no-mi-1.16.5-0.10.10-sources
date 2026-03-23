/*    */ package xyz.pixelatedw.mineminenomi.abilities.fishmankarate;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.text.ITextComponent;
/*    */ import net.minecraft.util.text.StringTextComponent;
/*    */ import xyz.pixelatedw.mineminenomi.abilities.sui.FreeSwimmingAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityStat;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.DealDamageComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ProjectileComponent;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.AbilityProjectileEntity;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*    */ 
/*    */ public class FishmanKarateHelper {
/*    */   public static boolean isInWater(LivingEntity entity) {
/* 19 */     boolean isInWater = entity.func_70090_H();
/* 20 */     boolean isFreeSwimming = false;
/* 22 */     IAbilityData props = AbilityDataCapability.get(entity);
/* 23 */     FreeSwimmingAbility freeSwimming = (FreeSwimmingAbility)props.getEquippedAbility(FreeSwimmingAbility.INSTANCE);
/* 24 */     if (freeSwimming != null && freeSwimming.isContinuous() && freeSwimming.isSwimming())
/* 25 */       isFreeSwimming = true; 
/* 28 */     return (isInWater || isFreeSwimming);
/*    */   }
/*    */   
/*    */   public static AbilityDescriptionLine.IDescriptionLine getWaterBuffedProjectileDamageStat(float waterMultiplier) {
/* 32 */     return (entity, ability) -> {
/* 33 */         AbilityProjectileEntity proj = ability.getComponent(ModAbilityKeys.PROJECTILE).map(comp -> comp.getCachedProjectile(entity)).orElse(null);
/* 35 */         if (proj != null && proj.getDamage() > 0.0F) {
/* 36 */           float waterDamage = proj.getDamage() * waterMultiplier;
/* 38 */           AbilityStat.Builder baseStatBuilder = new AbilityStat.Builder((ITextComponent)ModI18n.ABILITY_DESCRIPTION_STAT_NAME_BASE_DAMAGE, proj.getDamage());
/* 39 */           AbilityStat.Builder waterStatBuilder = new AbilityStat.Builder((ITextComponent)ModI18n.ABILITY_DESCRIPTION_STAT_NAME_WATER_DAMAGE, waterDamage);
/* 41 */           ability.getComponent(ModAbilityKeys.PROJECTILE).ifPresent(comp -> {
/* 42 */                 float baseBonus = comp.getDamageBonusManager().applyBonus(proj.getDamage()) - proj.getDamage();
/* 43 */                 AbilityStat.AbilityStatType bonusType = (baseBonus > 0.0F) ? AbilityStat.AbilityStatType.BUFF : ((baseBonus < 0.0F) ? AbilityStat.AbilityStatType.DEBUFF : AbilityStat.AbilityStatType.NEUTRAL);
/* 44 */                 baseStatBuilder.withBonus(baseBonus, bonusType);
/* 46 */                 float waterBonusDamage = comp.getDamageBonusManager().applyBonus(waterDamage) - waterDamage;
/* 47 */                 AbilityStat.AbilityStatType waterBonusType = (waterBonusDamage > 0.0F) ? AbilityStat.AbilityStatType.BUFF : ((waterBonusDamage < 0.0F) ? AbilityStat.AbilityStatType.DEBUFF : AbilityStat.AbilityStatType.NEUTRAL);
/* 48 */                 waterStatBuilder.withBonus(waterBonusDamage, waterBonusType);
/*    */               });
/* 51 */           ITextComponent baseStat = baseStatBuilder.build().getStatDescription(2);
/* 52 */           ITextComponent waterStat = waterStatBuilder.build().getStatDescription(2);
/* 54 */           StringBuilder sb = new StringBuilder();
/* 55 */           sb.append("§a" + ModI18n.ABILITY_DESCRIPTION_STAT_NAME_PROJECTILE.getString() + "§r\n");
/* 56 */           sb.append(baseStat.getString() + "\n");
/* 57 */           sb.append(waterStat.getString());
/* 59 */           return new StringTextComponent(sb.toString());
/*    */         } 
/* 62 */         return null;
/*    */       };
/*    */   }
/*    */   
/*    */   public static AbilityDescriptionLine.IDescriptionLine getWaterBuffedDamageStat(float normalDamage, float waterMultiplier) {
/* 67 */     return (entity, ability) -> {
/* 68 */         float waterDamage = normalDamage * waterMultiplier;
/* 70 */         AbilityStat.Builder baseStatBuilder = new AbilityStat.Builder((ITextComponent)ModI18n.ABILITY_DESCRIPTION_STAT_NAME_BASE_DAMAGE, normalDamage, normalDamage);
/* 71 */         AbilityStat.Builder waterStatBuilder = new AbilityStat.Builder((ITextComponent)ModI18n.ABILITY_DESCRIPTION_STAT_NAME_WATER_DAMAGE, waterDamage, waterDamage);
/* 73 */         ability.getComponent(ModAbilityKeys.DAMAGE).ifPresent(comp -> {
/* 74 */               float baseBonusDamage = comp.getBonusManager().applyBonus(normalDamage) - normalDamage;
/* 75 */               AbilityStat.AbilityStatType baseBonusType = (baseBonusDamage > 0.0F) ? AbilityStat.AbilityStatType.BUFF : ((baseBonusDamage < 0.0F) ? AbilityStat.AbilityStatType.DEBUFF : AbilityStat.AbilityStatType.NEUTRAL);
/* 76 */               baseStatBuilder.withBonus(baseBonusDamage, baseBonusType);
/* 78 */               float waterBonusDamage = comp.getBonusManager().applyBonus(waterDamage) - waterDamage;
/* 79 */               AbilityStat.AbilityStatType waterBonusType = (waterBonusDamage > 0.0F) ? AbilityStat.AbilityStatType.BUFF : ((waterBonusDamage < 0.0F) ? AbilityStat.AbilityStatType.DEBUFF : AbilityStat.AbilityStatType.NEUTRAL);
/* 80 */               waterStatBuilder.withBonus(waterBonusDamage, waterBonusType);
/*    */             });
/* 82 */         ITextComponent baseStat = baseStatBuilder.build().getStatDescription();
/* 83 */         ITextComponent waterStat = waterStatBuilder.build().getStatDescription();
/* 85 */         StringBuilder sb = new StringBuilder();
/* 86 */         sb.append(baseStat.getString() + "\n");
/* 87 */         sb.append(waterStat.getString());
/* 89 */         return new StringTextComponent(sb.toString());
/*    */       };
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */