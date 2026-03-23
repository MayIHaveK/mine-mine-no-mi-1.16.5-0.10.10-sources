/*    */ package xyz.pixelatedw.mineminenomi.config.options;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraftforge.common.ForgeConfigSpec;
/*    */ 
/*    */ public class DoubleOption extends MinMaxOption<Double> {
/*    */   public DoubleOption(Double defaultValue, Double min, Double max, String optionName, @Nullable String optionDescription) {
/* 12 */     super(defaultValue, min, max, optionName, optionDescription);
/*    */   }
/*    */   
/*    */   protected ForgeConfigSpec.ConfigValue<Double> buildValue(ForgeConfigSpec.Builder builder) {
/* 18 */     if (getDescription() != null)
/* 19 */       builder.comment(getDescription()); 
/* 21 */     return (ForgeConfigSpec.ConfigValue<Double>)builder.defineInRange(getTitle(), getDefault().doubleValue(), getMin().doubleValue(), getMax().doubleValue());
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */