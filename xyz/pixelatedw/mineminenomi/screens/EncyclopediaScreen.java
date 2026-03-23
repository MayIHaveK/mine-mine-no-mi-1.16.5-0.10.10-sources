/*     */ package xyz.pixelatedw.mineminenomi.screens;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.blaze3d.matrix.MatrixStack;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import java.awt.Color;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.gui.screen.ReadBookScreen;
/*     */ import net.minecraft.client.gui.screen.Screen;
/*     */ import net.minecraft.client.gui.widget.button.Button;
/*     */ import net.minecraft.client.gui.widget.button.ChangePageButton;
/*     */ import net.minecraft.client.renderer.BufferBuilder;
/*     */ import net.minecraft.client.renderer.Tessellator;
/*     */ import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.nbt.CompoundNBT;
/*     */ import net.minecraft.util.IItemProvider;
/*     */ import net.minecraft.util.IReorderingProcessor;
/*     */ import net.minecraft.util.ResourceLocation;
/*     */ import net.minecraft.util.math.vector.Matrix4f;
/*     */ import net.minecraft.util.text.ITextComponent;
/*     */ import net.minecraft.util.text.ITextProperties;
/*     */ import net.minecraft.util.text.StringTextComponent;
/*     */ import net.minecraft.util.text.TextFormatting;
/*     */ import net.minecraft.util.text.TranslationTextComponent;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import xyz.pixelatedw.mineminenomi.api.DFEncyclopediaEntry;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.RendererHelper;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModResources;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModValues;
/*     */ import xyz.pixelatedw.mineminenomi.items.AkumaNoMiItem;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ 
/*     */ @OnlyIn(Dist.CLIENT)
/*     */ public class EncyclopediaScreen extends Screen {
/*     */   private int currPage;
/*     */   
/*     */   private ItemStack bookStack;
/*     */   
/*  43 */   private List<DFEncyclopediaEntry> entries = Lists.newArrayList();
/*     */   
/*     */   protected EncyclopediaScreen(ItemStack stack) {
/*  47 */     super(new StringTextComponent(""));
/*  48 */     this.bookStack = stack;
/*  49 */     this.entries = getDefaultList(stack);
/*     */   }
/*     */   
/*     */   public void func_230430_a_(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
/*     */     ResourceLocation baseIcon;
/*  55 */     func_230446_a_(matrixStack);
/*  56 */     RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
/*  57 */     this.field_230706_i_.func_110434_K().func_110577_a(ReadBookScreen.field_214167_b);
/*  59 */     int posX = (this.field_230708_k_ - 192) / 2;
/*  60 */     int posY = 2;
/*  62 */     func_238474_b_(matrixStack, posX, posY, 0, 0, 192, 192);
/*  64 */     DFEncyclopediaEntry entry = !this.entries.isEmpty() ? this.entries.get(this.currPage) : null;
/*  66 */     TranslationTextComponent translationTextComponent = new TranslationTextComponent("book.pageIndicator", new Object[] { this.currPage + 1, Math.max(getPageCount(), 1) });
/*  67 */     int textSize = this.field_230712_o_.func_238414_a_((ITextProperties)translationTextComponent);
/*  68 */     this.field_230712_o_.func_243248_b(matrixStack, (ITextComponent)translationTextComponent, (float)(posX - textSize + 192 - 44), 18.0F, 0);
/*  70 */     RenderSystem.pushMatrix();
/*  72 */     RenderSystem.enableBlend();
/*  74 */     ResourceLocation stemIcon = null;
/*  76 */     Color baseColor = (entry != null) ? entry.getBaseColor().orElse(Color.BLACK) : Color.BLACK;
/*  77 */     Color stemColor = (entry != null) ? entry.getStemColor().orElse(Color.BLACK) : Color.BLACK;
/*  79 */     if (entry == null || !entry.getShape().isPresent() || entry.getShape().get() <= 0) {
/*  80 */       baseIcon = ModResources.QUESTION_MARK;
/*     */     } else {
/*  84 */       baseIcon = new ResourceLocation("mineminenomi", "textures/items/fruits/generic/generic_fruit_" + entry.getShape().get() + ".png");
/*  85 */       stemIcon = new ResourceLocation("mineminenomi", "textures/items/fruits/generic/generic_fruit_" + entry.getShape().get() + "_stem.png");
/*     */     } 
/*  88 */     RenderSystem.translated((double)(posX + 55), (double)(posY + 40), 2.0D);
/*  89 */     RenderSystem.translated(64.0D, 64.0D, 0.0D);
/*  90 */     RenderSystem.scaled(0.800000011920929D, 0.800000011920929D, 0.800000011920929D);
/*  91 */     RenderSystem.translated(-64.0D, -64.0D, 1.0D);
/*  92 */     this.field_230706_i_.func_110434_K().func_110577_a(baseIcon);
/*  93 */     if (baseIcon.equals(ModResources.QUESTION_MARK)) {
/*  95 */       drawUpperIcon(baseIcon, matrixStack, 0, 0, 64, 32, (float)stemColor.getRed() / 255.0F, (float)stemColor.getGreen() / 255.0F, (float)stemColor.getBlue() / 255.0F, 1.0F);
/*  96 */       drawLowerIcon(baseIcon, matrixStack, 0, 32, 64, 32, (float)baseColor.getRed() / 255.0F, (float)baseColor.getGreen() / 255.0F, (float)baseColor.getBlue() / 255.0F, 1.0F);
/*     */     } else {
/* 100 */       RendererHelper.drawIcon(baseIcon, matrixStack, 0.0F, 0.0F, 1.0F, 64.0F, 64.0F, (float)baseColor.getRed() / 255.0F, (float)baseColor.getGreen() / 255.0F, (float)baseColor.getBlue() / 255.0F, 1.0F);
/*     */     } 
/* 103 */     if (stemIcon != null) {
/* 105 */       this.field_230706_i_.func_110434_K().func_110577_a(stemIcon);
/* 106 */       if (entry != null && entry.getShape().isPresent() && entry.getShape().get() > 0)
/* 108 */         RendererHelper.drawIcon(stemIcon, matrixStack, 0.0F, 0.0F, 1.0F, 64.0F, 64.0F, (float)stemColor.getRed() / 255.0F, (float)stemColor.getGreen() / 255.0F, (float)stemColor.getBlue() / 255.0F, 1.0F); 
/*     */     } 
/* 112 */     RenderSystem.popMatrix();
/* 114 */     if (entry != null) {
/* 116 */       String fruitName = new ItemStack((IItemProvider)entry.getDevilFruit()).func_200301_q().getString();
/* 117 */       int color = entry.isComplete() ? TextFormatting.GOLD.func_211163_e() : -1;
/* 118 */       List<IReorderingProcessor> splitText = this.field_230712_o_.func_238425_b_(new StringTextComponent(fruitName), 110);
/* 119 */       for (int j = 0; j < splitText.size(); j++)
/* 120 */         WyHelper.drawStringWithBorder(this.field_230712_o_, matrixStack, splitText.get(j), posX + 93 - this.field_230712_o_.func_243245_a(splitText.get(j)) / 2, posY + 113 + j * 12, color); 
/*     */     } 
/* 124 */     super.func_230430_a_(matrixStack, mouseX, mouseY, partialTicks);
/*     */   }
/*     */   
/*     */   protected void func_231160_c_() {
/* 130 */     int posX = (this.field_230708_k_ - 192) / 2;
/* 131 */     int posY = 2;
/* 133 */     func_230480_a_(new ChangePageButton(posX + 116, posY + 159, true, button -> 
/*     */           
/* 135 */           nextPage(), true));
/* 137 */     func_230480_a_(new ChangePageButton(posX + 43, posY + 159, false, button -> 
/*     */           
/* 139 */           previousPage(), true));
/* 142 */     func_230480_a_(new Button(this.field_230708_k_ / 2 - 150, 196, 98, 20, new StringTextComponent("All"), button -> {
/* 144 */             this.entries = getDefaultList(this.bookStack);
/* 145 */             this.currPage = 0;
/*     */           }));
/* 148 */     func_230480_a_(new Button(this.field_230708_k_ / 2 - 50, 196, 98, 20, new StringTextComponent("Partially Complete"), button -> {
/* 150 */             this.entries = (List<DFEncyclopediaEntry>)getDefaultList(this.bookStack).stream().filter(entry -> (entry.getCompletion() > 0)).collect(Collectors.toList());
/* 151 */             this.currPage = 0;
/*     */           }));
/* 154 */     func_230480_a_(new Button(this.field_230708_k_ / 2 + 50, 196, 98, 20, new StringTextComponent("Only Complete"), button -> {
/* 156 */             this.entries = (List<DFEncyclopediaEntry>)getDefaultList(this.bookStack).stream().filter(entry -> (entry.getCompletion() >= 3)).collect(Collectors.toList());
/* 157 */             this.currPage = 0;
/*     */           }));
/* 160 */     super.func_231160_c_();
/*     */   }
/*     */   
/*     */   private void previousPage() {
/* 165 */     if (this.currPage > 0) {
/* 167 */       this.currPage--;
/* 169 */     } else if (this.currPage == 0) {
/* 171 */       this.currPage = getPageCount() - 1;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void nextPage() {
/* 177 */     if (this.currPage < getPageCount() - 1) {
/* 179 */       this.currPage++;
/* 181 */     } else if (this.currPage == getPageCount() - 1) {
/* 183 */       this.currPage = 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   private int getPageCount() {
/* 189 */     return this.entries.size();
/*     */   }
/*     */   
/*     */   public List<DFEncyclopediaEntry> getDefaultList(ItemStack stack) {
/* 193 */     List<DFEncyclopediaEntry> list = Lists.newArrayList();
/* 194 */     CompoundNBT nbt = stack.func_190925_c("unlocked");
/* 196 */     for (AkumaNoMiItem fruit : ModValues.DEVIL_FRUITS) {
/* 197 */       if (fruit.getRegistryName() == null)
/*     */         continue; 
/* 201 */       String key = fruit.getFruitKey();
/* 202 */       if (!nbt.isEmpty() && nbt.func_74764_b(key)) {
/* 203 */         DFEncyclopediaEntry dFEncyclopediaEntry = DFEncyclopediaEntry.of(nbt.func_74775_l(key));
/* 204 */         dFEncyclopediaEntry.setDevilFruit(fruit);
/* 205 */         list.add(dFEncyclopediaEntry);
/*     */         continue;
/*     */       } 
/* 208 */       DFEncyclopediaEntry entry = DFEncyclopediaEntry.of(Optional.empty(), Optional.empty(), Optional.empty());
/* 209 */       entry.setDevilFruit(fruit);
/* 210 */       list.add(entry);
/*     */     } 
/* 213 */     Collections.reverse(list);
/* 214 */     return list;
/*     */   }
/*     */   
/*     */   public boolean func_231177_au__() {
/* 220 */     return false;
/*     */   }
/*     */   
/*     */   public static void drawUpperIcon(ResourceLocation rs, MatrixStack matrixStack, int x, int y, int u, int v, float red, float green, float blue, float alpha) {
/* 225 */     Matrix4f matrix = matrixStack.func_227866_c_().func_227870_a_();
/* 226 */     Minecraft.func_71410_x().func_110434_K().func_110577_a(rs);
/* 227 */     BufferBuilder bufferbuilder = Tessellator.func_178181_a().func_178180_c();
/* 228 */     bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_227851_o_);
/* 229 */     bufferbuilder.func_227888_a_(matrix, (float)x, (float)(y + v), 1.0F).func_227885_a_(red, green, blue, alpha).func_225583_a_(0.0F, 0.5F).func_181675_d();
/* 230 */     bufferbuilder.func_227888_a_(matrix, (float)(x + u), (float)(y + v), 1.0F).func_227885_a_(red, green, blue, alpha).func_225583_a_(1.0F, 0.5F).func_181675_d();
/* 231 */     bufferbuilder.func_227888_a_(matrix, (float)(x + u), (float)y, 1.0F).func_227885_a_(red, green, blue, alpha).func_225583_a_(1.0F, 0.0F).func_181675_d();
/* 232 */     bufferbuilder.func_227888_a_(matrix, (float)x, (float)y, 1.0F).func_227885_a_(red, green, blue, alpha).func_225583_a_(0.0F, 0.0F).func_181675_d();
/* 233 */     Tessellator.func_178181_a().func_78381_a();
/*     */   }
/*     */   
/*     */   public static void drawLowerIcon(ResourceLocation rs, MatrixStack matrixStack, int x, int y, int u, int v, float red, float green, float blue, float alpha) {
/* 238 */     Matrix4f matrix = matrixStack.func_227866_c_().func_227870_a_();
/* 239 */     Minecraft.func_71410_x().func_110434_K().func_110577_a(rs);
/* 240 */     BufferBuilder bufferbuilder = Tessellator.func_178181_a().func_178180_c();
/* 241 */     bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_227851_o_);
/* 242 */     bufferbuilder.func_227888_a_(matrix, (float)x, (float)(y + v), 1.0F).func_227885_a_(red, green, blue, alpha).func_225583_a_(0.0F, 1.0F).func_181675_d();
/* 243 */     bufferbuilder.func_227888_a_(matrix, (float)(x + u), (float)(y + v), 1.0F).func_227885_a_(red, green, blue, alpha).func_225583_a_(1.0F, 1.0F).func_181675_d();
/* 244 */     bufferbuilder.func_227888_a_(matrix, (float)(x + u), (float)y, 1.0F).func_227885_a_(red, green, blue, alpha).func_225583_a_(1.0F, 0.5F).func_181675_d();
/* 245 */     bufferbuilder.func_227888_a_(matrix, (float)x, (float)y, 1.0F).func_227885_a_(red, green, blue, alpha).func_225583_a_(0.0F, 0.5F).func_181675_d();
/* 246 */     Tessellator.func_178181_a().func_78381_a();
/*     */   }
/*     */   
/*     */   public static void open(ItemStack stack) {
/* 251 */     Minecraft.func_71410_x().func_147108_a(new EncyclopediaScreen(stack));
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */