/*    */ package xyz.pixelatedw.mineminenomi.api.effects;
/*    */ 
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.potion.EffectInstance;
/*    */ import net.minecraft.potion.EffectType;
/*    */ import net.minecraft.util.DamageSource;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*    */ 
/*    */ public class HungerOverTimeEffect extends ModEffect {
/*    */   private final DamageSource source;
/*    */   
/*    */   private final float baseHunger;
/*    */   
/*    */   private final int freq;
/*    */   
/*    */   private Function<Integer, Float> hungerFunction;
/*    */   
/*    */   public HungerOverTimeEffect() {
/* 21 */     this(DamageSource.field_76366_f, 2.0F, 20);
/*    */   }
/*    */   
/*    */   public HungerOverTimeEffect(DamageSource source, float baseDamage, int freq) {
/* 26 */     super(EffectType.HARMFUL, WyHelper.hexToRGB("#000000").getRGB());
/* 27 */     this.source = source;
/* 28 */     this.baseHunger = baseDamage;
/* 29 */     this.freq = freq;
/* 30 */     this.hungerFunction = (amp -> this.baseHunger * (float)amp);
/*    */   }
/*    */   
/*    */   public boolean shouldRender(EffectInstance effect) {
/* 35 */     return false;
/*    */   }
/*    */   
/*    */   public boolean shouldRenderHUD(EffectInstance effect) {
/* 40 */     return false;
/*    */   }
/*    */   
/*    */   public boolean func_76397_a(int duration, int amplifier) {
/* 46 */     return (duration % this.freq == 0);
/*    */   }
/*    */   
/*    */   public void func_76394_a(LivingEntity entity, int amplifier) {
/* 52 */     if (entity instanceof PlayerEntity) {
/* 54 */       float damage = Math.max(this.baseHunger, this.hungerFunction.apply(Integer.valueOf(amplifier)).floatValue());
/* 55 */       int foodLevel = (int)((float)((PlayerEntity)entity).func_71024_bL().func_75116_a() - damage);
/* 56 */       foodLevel = Math.max(foodLevel, 0);
/* 57 */       ((PlayerEntity)entity).func_71024_bL().func_75114_a(foodLevel);
/*    */     } 
/*    */   }
/*    */   
/*    */   public float getBaseHunger() {
/* 63 */     return this.baseHunger;
/*    */   }
/*    */   
/*    */   public void setHungerFunction(Function<Integer, Float> func) {
/* 68 */     this.hungerFunction = func;
/*    */   }
/*    */   
/*    */   public boolean isLingering() {
/* 73 */     return true;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */