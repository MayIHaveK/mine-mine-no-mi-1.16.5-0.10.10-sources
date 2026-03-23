/*    */ package xyz.pixelatedw.mineminenomi.config.options;
/*    */ 
/*    */ import me.shedaniel.math.Color;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*    */ 
/*    */ public class ColorOption extends StringOption {
/*    */   public ColorOption(String defaultValue, String optionName, String optionDescription) {
/* 10 */     super(defaultValue, optionName, optionDescription);
/*    */   }
/*    */   
/*    */   public void saveColor(Color color) {
/* 15 */     getValue().set(WyHelper.rgbToHex(color.getRed(), color.getGreen(), color.getBlue()));
/*    */   }
/*    */   
/*    */   public Color getDefaultColor() {
/* 20 */     java.awt.Color c = WyHelper.hexToRGB(getDefault());
/* 21 */     return Color.ofRGB(c.getRed(), c.getGreen(), c.getBlue());
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */