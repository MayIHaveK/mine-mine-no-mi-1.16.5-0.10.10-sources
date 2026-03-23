/*     */ package xyz.pixelatedw.mineminenomi.screens;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.blaze3d.matrix.MatrixStack;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Enumeration;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.client.MainWindow;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.entity.player.ClientPlayerEntity;
/*     */ import net.minecraft.client.gui.IGuiEventListener;
/*     */ import net.minecraft.client.gui.INestedGuiEventHandler;
/*     */ import net.minecraft.client.gui.screen.Screen;
/*     */ import net.minecraft.client.gui.widget.Widget;
/*     */ import net.minecraft.client.gui.widget.button.Button;
/*     */ import net.minecraft.client.settings.KeyBinding;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.util.ResourceLocation;
/*     */ import net.minecraft.util.text.IFormattableTextComponent;
/*     */ import net.minecraft.util.text.ITextComponent;
/*     */ import net.minecraft.util.text.StringTextComponent;
/*     */ import net.minecraft.util.text.Style;
/*     */ import net.minecraft.util.text.TextComponentUtils;
/*     */ import net.minecraft.util.text.TextFormatting;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCoreUnlockWrapper;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ChargeComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.DisableComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.RendererHelper;
/*     */ import xyz.pixelatedw.mineminenomi.config.ClientConfig;
/*     */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*     */ import xyz.pixelatedw.mineminenomi.events.CombatModeEvents;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModKeybindings;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModResources;
/*     */ import xyz.pixelatedw.mineminenomi.packets.client.ability.CEquipAbilityPacket;
/*     */ import xyz.pixelatedw.mineminenomi.packets.client.ability.CRemoveAbilityPacket;
/*     */ import xyz.pixelatedw.mineminenomi.screens.extra.buttons.AbilitySlotButton;
/*     */ import xyz.pixelatedw.mineminenomi.screens.extra.buttons.TextAnimatedButton;
/*     */ import xyz.pixelatedw.mineminenomi.screens.extra.buttons.TexturedIconButton;
/*     */ import xyz.pixelatedw.mineminenomi.screens.extra.panels.AbilitiesListScreenPanel;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ @OnlyIn(Dist.CLIENT)
/*     */ public class SelectHotbarAbilitiesScreen<A extends IAbility> extends Screen implements INestedGuiEventHandler {
/*  60 */   private static final List<ITextComponent> EMPTY_TOOLTIPS = new ArrayList<>();
/*     */   
/*     */   protected PlayerEntity player;
/*     */   
/*     */   private AbilitiesListScreenPanel abilitiesList;
/*     */   
/*  64 */   public int groupSelected = 0;
/*     */   
/*  65 */   public int slotSelected = -1;
/*     */   
/*     */   public boolean isDirty;
/*     */   
/*     */   private int tickCount;
/*     */   
/*     */   private IAbilityData abilityDataProps;
/*     */   
/*  71 */   protected final List<AbilitySlotButton> abilitySlots = Lists.newArrayList();
/*     */   
/*  72 */   private final List<Widget> backgroundWidgets = new ArrayList<>();
/*     */   
/*  73 */   private final List<Widget> foregroundWidgets = new ArrayList<>();
/*     */   
/*  75 */   private static final Map<AbilityCore<? extends IAbility>, List<ITextComponent>> TOOLTIPS_CACHE = new HashMap<>();
/*     */   
/*  77 */   private static final int TOOLTIP_BACKGROUND_START = WyHelper.hexToRGB("#A78342").getRGB();
/*     */   
/*  78 */   private static final int TOOLTIP_BACKGROUND_END = WyHelper.hexToRGB("#AD8F58").getRGB();
/*     */   
/*  79 */   private static final int TOOLTIP_BORDER_START = WyHelper.hexToRGB("#e3b160").getRGB();
/*     */   
/*  80 */   private static final int TOOLTIP_BORDER_END = WyHelper.hexToRGB("#cb7e23").getRGB();
/*     */   
/*  82 */   private static boolean hasStatsShown = false;
/*     */   
/*  83 */   private static boolean clearCache = false;
/*     */   
/*     */   private Compactness compactness;
/*     */   
/*     */   private Selection selection;
/*     */   
/*     */   private boolean showTooltips;
/*     */   
/*  88 */   private AbilityCore<?> draggedAbility = null;
/*     */   
/*     */   public SelectHotbarAbilitiesScreen(PlayerEntity player) {
/*  91 */     super(new StringTextComponent(""));
/*  92 */     this.player = player;
/*  93 */     this.field_230706_i_ = Minecraft.func_71410_x();
/*  94 */     this.compactness = ClientConfig.INSTANCE.getCompactness();
/*  95 */     this.selection = ClientConfig.INSTANCE.getSelectionMode();
/*  96 */     this.showTooltips = ClientConfig.INSTANCE.getTooltipsShown();
/*  98 */     this.abilityDataProps = AbilityDataCapability.get((LivingEntity)player);
/*     */   }
/*     */   
/*     */   public void func_230430_a_(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
/* 103 */     func_230446_a_(matrixStack);
/* 107 */     int posX = this.field_230708_k_;
/* 108 */     int posY = this.field_230709_l_;
/* 110 */     this.field_230706_i_.func_110434_K().func_110577_a(ModResources.BOARD);
/* 112 */     func_230926_e_(func_230927_p_() + 100);
/* 113 */     func_238474_b_(matrixStack, (posX - 250) / 2, (posY - 230) / 2, 0, 0, 256, 256);
/* 114 */     func_238474_b_(matrixStack, (posX - 250) / 2, posY - 60, 0, 0, 256, 256);
/* 115 */     func_230926_e_(func_230927_p_() - 100);
/* 117 */     for (int i = 0; i < this.backgroundWidgets.size(); i++)
/* 118 */       this.backgroundWidgets.get(i).func_230430_a_(matrixStack, mouseX, mouseY, partialTicks); 
/* 121 */     this.field_230706_i_.func_110434_K().func_110577_a(ModResources.BLANK_NEW);
/* 123 */     this.field_230706_i_.func_110434_K().func_110577_a(ModResources.BLANK_NEW);
/* 125 */     func_230926_e_(func_230927_p_() + 200);
/* 126 */     func_238474_b_(matrixStack, (posX - 250) / 2, (posY - 230) / 2, 0, 0, 256, 256);
/* 127 */     func_238474_b_(matrixStack, (posX - 250) / 2, posY - 60, 0, 0, 256, 256);
/* 128 */     func_230926_e_(func_230927_p_() - 200);
/* 130 */     String barId = (1 + this.groupSelected) + "";
/* 131 */     matrixStack.func_227861_a_(0.0D, 0.0D, 250.0D);
/* 132 */     WyHelper.drawStringWithBorder(this.field_230706_i_.field_71466_p, matrixStack, barId, (posX + 8) / 2 - (this.field_230706_i_.field_71466_p.func_78256_a(barId) + 104), posY - 24, 16777215);
/* 133 */     matrixStack.func_227861_a_(0.0D, 0.0D, -250.0D);
/* 136 */     if (this.abilitiesList != null) {
/* 137 */       matrixStack.func_227861_a_(0.0D, 0.0D, 250.0D);
/* 138 */       this.abilitiesList.func_230430_a_(matrixStack, mouseX, mouseY, partialTicks);
/* 139 */       matrixStack.func_227861_a_(0.0D, 0.0D, -250.0D);
/*     */     } 
/* 142 */     func_230926_e_(func_230927_p_() + 150);
/* 143 */     for (int k = 0; k < this.abilitySlots.size(); k++) {
/* 144 */       AbilitySlotButton slot = this.abilitySlots.get(k);
/* 145 */       slot.func_230430_a_(matrixStack, mouseX, mouseY, partialTicks);
/*     */     } 
/* 151 */     func_230926_e_(func_230927_p_() - 150);
/* 153 */     func_230926_e_(func_230927_p_() + 150);
/* 154 */     for (int j = 0; j < this.foregroundWidgets.size(); j++)
/* 155 */       this.foregroundWidgets.get(j).func_230430_a_(matrixStack, mouseX, mouseY, partialTicks); 
/* 157 */     func_230926_e_(func_230927_p_() - 150);
/* 159 */     if (hasDraggedAbility())
/* 160 */       RendererHelper.drawIcon(getDraggedAbility().getIcon(), matrixStack, (float)mouseX, (float)mouseY, 1.0F, 16.0F, 16.0F); 
/*     */   }
/*     */   
/*     */   public void func_231160_c_() {
/* 166 */     int posX2 = this.field_230708_k_ / 2;
/* 167 */     int posY2 = this.field_230709_l_ / 2;
/* 169 */     TOOLTIPS_CACHE.clear();
/* 170 */     this.groupSelected = this.abilityDataProps.getCombatBarSet();
/* 172 */     this.foregroundWidgets.clear();
/* 173 */     this.backgroundWidgets.clear();
/* 175 */     updateSlots();
/* 176 */     setupOptionsAndHelp();
/* 179 */     int idx = 0;
/* 180 */     for (AbilityCategory category : AbilityCategory.values()) {
/* 181 */       if (category != AbilityCategory.ALL) {
/* 185 */         AbilityCore<A> core = this.abilityDataProps.getUnlockedAbilities().stream()
/* 186 */           .map(AbilityCoreUnlockWrapper::getAbilityCore)
/* 187 */           .filter(category.isCorePartofCategory())
/* 188 */           .filter(AbilityCore::isVisible)
/* 189 */           .findFirst()
/* 190 */           .orElse(null);
/* 192 */         if (core != null) {
/* 193 */           boolean isFlipped = false;
/* 194 */           int iconOffset = 0;
/* 195 */           if (idx == 4) {
/* 196 */             posX2 += 250;
/* 197 */             posY2 -= 140;
/*     */           } 
/* 199 */           if (idx >= 4) {
/* 200 */             isFlipped = true;
/* 201 */             iconOffset = 4;
/*     */           } 
/* 203 */           int posY3 = posY2 - 100 + idx * 70 / 2;
/* 204 */           ResourceLocation icon = category.getIcon(this.player);
/* 205 */           if (icon == null) {
/* 206 */             IAbility abl = this.abilityDataProps.getEquippedOrPassiveAbility(core);
/* 207 */             if (abl != null) {
/* 208 */               icon = abl.getIcon((LivingEntity)this.player);
/*     */             } else {
/* 211 */               icon = core.getIcon();
/*     */             } 
/*     */           } 
/* 214 */           TexturedIconButton button = new TexturedIconButton(ModResources.BUTTON, posX2 - 145 + iconOffset, posY3, 40, 30, new StringTextComponent(""), btn -> updateListScreen(category));
/* 215 */           button = button.setTextureInfo(posX2 - 150, posY3 - 6, 55, 40).setFlipped(isFlipped).setIconInfo(icon, posX2 - 136 + iconOffset, posY3 + 2, 1.45D);
/* 216 */           this.backgroundWidgets.add(button);
/* 217 */           func_230480_a_((Widget)button);
/* 218 */           idx++;
/*     */         } 
/*     */       } 
/*     */     } 
/* 222 */     updateListScreen(AbilityCategory.DEVIL_FRUITS);
/*     */   }
/*     */   
/*     */   public void updateSlots() {
/* 226 */     int posX = this.field_230708_k_;
/* 227 */     int posY = this.field_230709_l_;
/* 229 */     this.slotSelected = -1;
/* 231 */     this.field_230710_m_.removeIf(w -> (w instanceof AbilitySlotButton && this.abilitySlots.contains(w)));
/* 232 */     this.field_230705_e_.removeIf(w -> (w instanceof AbilitySlotButton && this.abilitySlots.contains(w)));
/* 233 */     this.abilitySlots.clear();
/* 235 */     posX += 10;
/* 238 */     for (int i = 0; i < 8; i++) {
/* 239 */       RenderSystem.enableBlend();
/* 240 */       int id = i + this.groupSelected * 8;
/* 241 */       IAbility abl = this.abilityDataProps.getEquippedAbility(id);
/* 243 */       AbilitySlotButton slotButton = new AbilitySlotButton(abl, posX / 2 - 101 + i * 25, posY - 31, 22, 21, this.player, btn -> onClickAbilitySlot(btn, id));
/* 245 */       func_230481_d_((IGuiEventListener)slotButton);
/* 246 */       this.abilitySlots.add(slotButton);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setupOptionsAndHelp() {
/* 251 */     int posX = this.field_230708_k_;
/* 252 */     int posY = this.field_230709_l_;
/*     */     Button.ITooltip helpTooltip = (btn, matrix, mouseX, mouseY) -> {
/* 255 */         StringBuilder sb = new StringBuilder();
/* 256 */         if (this.selection == Selection.DRAG_AND_DROP) {
/* 257 */           sb.append(ModI18n.HELP_ABILITY_SELECTOR_DRAG_AND_DROP.getString());
/* 259 */         } else if (this.selection == Selection.KEYBIND) {
/* 260 */           sb.append(ModI18n.HELP_ABILITY_SELECTOR_KEYBIND.getString());
/*     */         } 
/* 263 */         sb.append("\n\n");
/* 265 */         if (this.showTooltips) {
/* 266 */           sb.append(ModI18n.HELP_ABILITY_SELECTOR_HIDE_TOOLTIPS.getString());
/*     */         } else {
/* 269 */           sb.append(ModI18n.HELP_ABILITY_SELECTOR_SHOW_TOOLTIPS.getString());
/*     */         } 
/* 272 */         func_238654_b_(matrix, this.field_230706_i_.field_71466_p.func_238425_b_(new StringTextComponent(sb.toString()), Math.max(this.field_230708_k_ / 2 - 43, 170)), mouseX, mouseY);
/*     */       };
/* 275 */     TextAnimatedButton helpButton = new TextAnimatedButton(posX - 20, this.field_230709_l_ - 20, 20, 20, new StringTextComponent("?"), btn -> {
/*     */         
/* 275 */         }, helpTooltip);
/* 276 */     if (ClientConfig.INSTANCE.getHelpButtonShown()) {
/* 277 */       this.foregroundWidgets.add(helpButton);
/* 278 */       func_230480_a_((Widget)helpButton);
/*     */     } 
/*     */     Button.ITooltip compactnessTooltip = (btn, matrix, mouseX, mouseY) -> {
/* 282 */         if (mouseY - 16 < 0)
/* 283 */           mouseY = 16; 
/* 285 */         func_238654_b_(matrix, this.field_230706_i_.field_71466_p.func_238425_b_(new StringTextComponent(this.compactness.toString()), Math.max(this.field_230708_k_ / 2 - 43, 170)), mouseX, mouseY);
/*     */       };
/* 288 */     Button compactnessButton = new Button(posX - 20, 0, 20, 20, new StringTextComponent(this.compactness.getShortNotation()), btn -> {
/* 289 */           this.compactness = this.compactness.nextElement();
/* 290 */           this.abilitiesList.setCompactness(this.compactness);
/* 291 */           btn.func_238482_a_(new StringTextComponent(this.compactness.getShortNotation()));
/* 292 */           ClientConfig.INSTANCE.setCompactness(this.compactness);
/* 293 */           helpButton.setMarked();
/*     */         }, compactnessTooltip);
/* 295 */     this.foregroundWidgets.add(compactnessButton);
/* 296 */     func_230480_a_((Widget)compactnessButton);
/*     */     Button.ITooltip selectionTooltip = (btn, matrix, mouseX, mouseY) -> {
/* 299 */         if (mouseY - 16 < 0)
/* 300 */           mouseY = 16; 
/* 302 */         func_238654_b_(matrix, this.field_230706_i_.field_71466_p.func_238425_b_(new StringTextComponent(this.selection.toString()), Math.max(this.field_230708_k_ / 2 - 43, 170)), mouseX, mouseY);
/*     */       };
/* 305 */     Button selectionButton = new Button(posX - 40, 0, 20, 20, new StringTextComponent(this.selection.getShortNotation()), btn -> {
/* 306 */           this.slotSelected = -1;
/* 307 */           for (AbilitySlotButton slot : this.abilitySlots)
/* 308 */             slot.setIsPressed(false); 
/* 311 */           this.selection = this.selection.nextElement();
/* 312 */           btn.func_238482_a_(new StringTextComponent(this.selection.getShortNotation()));
/* 313 */           ClientConfig.INSTANCE.setSelectionMode(this.selection);
/* 314 */           helpButton.setMarked();
/*     */         }, selectionTooltip);
/* 316 */     this.foregroundWidgets.add(selectionButton);
/* 317 */     func_230480_a_((Widget)selectionButton);
/*     */     Button.ITooltip showTooltipsTooltip = (btn, matrix, mouseX, mouseY) -> {
/* 320 */         if (mouseY - 16 < 0)
/* 321 */           mouseY = 16; 
/* 323 */         func_238654_b_(matrix, this.field_230706_i_.field_71466_p.func_238425_b_(new StringTextComponent("Show tooltips"), Math.max(this.field_230708_k_ / 2 - 43, 170)), mouseX, mouseY);
/*     */       };
/* 326 */     Button showTooltips = new Button(posX - 60, 0, 20, 20, new StringTextComponent(this.showTooltips ? "O" : "X"), btn -> {
/* 327 */           ClientConfig.INSTANCE.toggleShowingTooltips();
/* 328 */           this.showTooltips = ClientConfig.INSTANCE.getTooltipsShown();
/* 329 */           btn.func_238482_a_(new StringTextComponent(this.showTooltips ? "O" : "X"));
/* 330 */           helpButton.setMarked();
/*     */         }, showTooltipsTooltip);
/* 332 */     this.foregroundWidgets.add(showTooltips);
/* 333 */     func_230480_a_((Widget)showTooltips);
/*     */   }
/*     */   
/*     */   public void onClickAbilitySlot(Button btn, int id) {
/* 340 */     if (getSelectionMode() == Selection.DRAG_AND_DROP) {
/* 341 */       AbilitySlotButton slot = null;
/* 342 */       for (int btnid = 0; btnid < this.abilitySlots.size(); btnid++) {
/* 343 */         slot = this.abilitySlots.get(btnid);
/* 344 */         if (slot != null && slot == btn) {
/* 345 */           int slotId = btnid + this.groupSelected * 8;
/* 346 */           IAbility ability = this.abilityDataProps.getEquippedAbility(slotId);
/* 347 */           if (ability != null)
/* 348 */             setDraggedAbility(ability.getCore()); 
/* 350 */           WyNetwork.sendToServer(new CRemoveAbilityPacket(slotId));
/* 351 */           this.abilityDataProps.setEquippedAbility(slotId, null);
/* 352 */           ((AbilitySlotButton)btn).setAbility(null);
/*     */           break;
/*     */         } 
/*     */       } 
/*     */       return;
/*     */     } 
/* 359 */     if (this.slotSelected != id) {
/* 360 */       this.slotSelected = id;
/* 361 */       for (AbilitySlotButton slotBtn : this.abilitySlots)
/* 362 */         slotBtn.setIsPressed(false); 
/* 364 */       ((AbilitySlotButton)btn).setIsPressed(true);
/*     */     } else {
/* 366 */       IAbility ability = this.abilityDataProps.getEquippedAbility(this.slotSelected);
/* 368 */       if (ability == null)
/*     */         return; 
/* 373 */       if (ability.hasComponent(ModAbilityKeys.COOLDOWN) && ability.<CooldownComponent>getComponent(ModAbilityKeys.COOLDOWN).get().isOnCooldown())
/*     */         return; 
/* 375 */       if (ability.hasComponent(ModAbilityKeys.DISABLE) && ability.<DisableComponent>getComponent(ModAbilityKeys.DISABLE).get().isDisabled())
/*     */         return; 
/* 377 */       if (ability.hasComponent(ModAbilityKeys.CONTINUOUS) && ability.<ContinuousComponent>getComponent(ModAbilityKeys.CONTINUOUS).get().isContinuous())
/*     */         return; 
/* 379 */       if (ability.hasComponent(ModAbilityKeys.CHARGE) && ability.<ChargeComponent>getComponent(ModAbilityKeys.CHARGE).get().isCharging())
/*     */         return; 
/* 383 */       WyNetwork.sendToServer(new CRemoveAbilityPacket(this.slotSelected));
/* 385 */       this.abilityDataProps.setEquippedAbility(this.slotSelected, null);
/* 387 */       ((AbilitySlotButton)btn).setAbility(null);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void func_231023_e_() {
/* 397 */     if (this.isDirty && 
/* 398 */       this.tickCount++ >= 1) {
/* 399 */       int i = 0;
/* 400 */       for (AbilitySlotButton slotBtn : this.abilitySlots) {
/* 401 */         int id = i + this.groupSelected * 8;
/* 402 */         IAbility abl = this.abilityDataProps.getEquippedAbility(id);
/* 403 */         slotBtn.setAbility(abl);
/* 404 */         i++;
/*     */       } 
/* 406 */       this.isDirty = false;
/* 407 */       this.tickCount = 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean func_231046_a_(int key, int pScanCode, int pModifiers) {
/* 414 */     checkKeybinding(key);
/* 415 */     return super.func_231046_a_(key, pScanCode, pModifiers);
/*     */   }
/*     */   
/*     */   public boolean func_231044_a_(double mouseX, double mouseY, int button) {
/* 420 */     checkKeybinding(button);
/* 423 */     if (button == 1) {
/* 424 */       int slotId = -1;
/* 425 */       AbilitySlotButton slot = null;
/* 427 */       for (int i = 0; i < this.abilitySlots.size(); i++) {
/* 428 */         slot = this.abilitySlots.get(i);
/* 429 */         if (slot != null && slot.func_231047_b_(mouseX, mouseY)) {
/* 430 */           slotId = i + this.groupSelected * 8;
/*     */           break;
/*     */         } 
/*     */       } 
/* 435 */       if (slot != null && slotId >= 0)
/* 436 */         if (getSelectionMode() == Selection.KEYBIND && this.slotSelected >= 0) {
/* 437 */           WyNetwork.sendToServer(new CRemoveAbilityPacket(slotId));
/* 438 */           this.abilityDataProps.setEquippedAbility(slotId, null);
/* 439 */           this.abilitySlots.get(slotId % 8).setAbility(null);
/* 440 */           this.slotSelected = -1;
/* 441 */           slot.setIsPressed(false);
/* 442 */         } else if (getSelectionMode() == Selection.DRAG_AND_DROP) {
/* 443 */           WyNetwork.sendToServer(new CRemoveAbilityPacket(slotId));
/* 444 */           this.abilityDataProps.setEquippedAbility(slotId, null);
/* 445 */           this.abilitySlots.get(slotId % 8).setAbility(null);
/*     */         }  
/*     */     } 
/* 450 */     return super.func_231044_a_(mouseX, mouseY, button);
/*     */   }
/*     */   
/*     */   public boolean func_231048_c_(double mouseX, double mouseY, int button) {
/* 455 */     if (getSelectionMode() == Selection.DRAG_AND_DROP && hasDraggedAbility() && button == 0) {
/* 456 */       for (int i = 0; i < this.abilitySlots.size(); i++) {
/* 457 */         AbilitySlotButton slot = this.abilitySlots.get(i);
/* 458 */         if (slot != null && slot.func_231047_b_(mouseX, mouseY)) {
/* 459 */           int id = i + this.groupSelected * 8;
/* 460 */           WyNetwork.sendToServer(new CEquipAbilityPacket(id, getDraggedAbility()));
/* 461 */           this.isDirty = true;
/*     */           break;
/*     */         } 
/*     */       } 
/* 465 */       setDraggedAbility(null);
/*     */     } 
/* 468 */     return true;
/*     */   }
/*     */   
/*     */   private void checkKeybinding(int key) {
/* 472 */     if (getSelectionMode() == Selection.KEYBIND)
/* 473 */       for (int i = 0; i < ModKeybindings.keyBindsCombatbar.size(); i++) {
/* 474 */         KeyBinding bind = ModKeybindings.keyBindsCombatbar.get(i);
/* 475 */         if (bind.getKey().func_197937_c() == key) {
/* 476 */           i %= 8;
/* 477 */           int id = i + this.groupSelected * 8;
/* 478 */           this.slotSelected = id;
/* 480 */           AbilityCore<IAbility> core = (AbilityCore)this.abilitiesList.getHoveredEntry();
/* 481 */           if (core != null) {
/* 483 */             if (this.abilityDataProps.hasEquippedAbility(core)) {
/* 484 */               int slotId = this.abilityDataProps.getEquippedAbilitySlot(core);
/* 485 */               WyNetwork.sendToServer(new CRemoveAbilityPacket(slotId));
/* 486 */               this.abilityDataProps.setEquippedAbility(slotId, null);
/* 487 */               this.abilitySlots.get(i).setAbility(null);
/*     */             } 
/* 491 */             WyNetwork.sendToServer(new CEquipAbilityPacket(id, core));
/* 492 */             this.isDirty = true;
/* 495 */             for (AbilitySlotButton slot : this.abilitySlots)
/* 496 */               slot.setIsPressed(false); 
/* 498 */             this.abilitySlots.get(i).setIsPressed(true);
/*     */             break;
/*     */           } 
/*     */           break;
/*     */         } 
/*     */       }  
/* 506 */     int clientMaxBars = CommonConfig.INSTANCE.getAbilityBars();
/* 507 */     int maxBars = Math.min(clientMaxBars, CombatModeEvents.Client.ABILITY_BARS);
/* 509 */     if (key == ModKeybindings.nextCombatBar.getKey().func_197937_c()) {
/* 510 */       if (this.groupSelected < maxBars - 1) {
/* 511 */         this.groupSelected++;
/*     */       } else {
/* 514 */         this.groupSelected = 0;
/*     */       } 
/* 516 */       updateSlots();
/* 518 */     } else if (key == ModKeybindings.prevCombatBar.getKey().func_197937_c()) {
/* 519 */       if (this.groupSelected > 0) {
/* 520 */         this.groupSelected--;
/*     */       } else {
/* 523 */         this.groupSelected = maxBars - 1;
/*     */       } 
/* 525 */       updateSlots();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void updateListScreen(AbilityCategory category) {
/* 530 */     this.field_230705_e_.remove(this.abilitiesList);
/* 531 */     this.abilitiesList = new AbilitiesListScreenPanel<>(this, this.abilityDataProps, category);
/* 532 */     this.field_230705_e_.add(this.abilitiesList);
/* 533 */     func_231035_a_((IGuiEventListener)this.abilitiesList);
/*     */   }
/*     */   
/*     */   public static boolean canShowTooltips() {
/* 537 */     boolean canShowTooltips = ClientConfig.INSTANCE.getTooltipsShown();
/* 538 */     if (canShowTooltips) {
/* 539 */       if (ModKeybindings.isAltKeyDown())
/* 540 */         return false; 
/* 542 */       return true;
/*     */     } 
/* 544 */     if (ModKeybindings.isAltKeyDown())
/* 545 */       return true; 
/* 547 */     return false;
/*     */   }
/*     */   
/*     */   private static List<ITextComponent> generateAbilityTooltip(IAbility ability) {
/* 552 */     boolean canShowAdvancedTooltips = (Minecraft.func_71410_x()).field_71474_y.field_82882_x;
/* 553 */     boolean canShowStats = (!ClientConfig.INSTANCE.hidesAbilityStats() || ModKeybindings.isShiftKeyDown());
/* 554 */     Set<AbilityDescriptionLine> newSet = ability.getCore().getDescription();
/* 555 */     List<ITextComponent> tooltips = new ArrayList<>();
/* 556 */     ClientPlayerEntity player = (Minecraft.func_71410_x()).field_71439_g;
/* 558 */     tooltips.add(new StringTextComponent(ability.getDisplayName().getString() + ((newSet != null && !newSet.isEmpty()) ? "\n" : "")));
/* 559 */     if (newSet != null) {
/* 560 */       long advancedLines = newSet.stream().filter(line -> line.isAdvanced()).count();
/* 561 */       newSet.stream()
/* 562 */         .filter(line -> (!line.isAdvanced() || (line.isAdvanced() && canShowStats)))
/* 563 */         .map(line -> line.getTextComponent((LivingEntity)player, ability))
/* 564 */         .map(text -> {
/* 565 */             if (text == null)
/* 566 */               return null; 
/*     */             try {
/* 570 */               return TextComponentUtils.func_240645_a_(null, text, (Entity)player, 1);
/* 572 */             } catch (CommandSyntaxException e) {
/* 573 */               e.printStackTrace();
/* 574 */               return null;
/*     */             } 
/* 577 */           }).filter(Objects::nonNull)
/* 578 */         .forEach(tooltips::add);
/* 580 */       if (advancedLines > 0L && ClientConfig.INSTANCE.hidesAbilityStats() && !ModKeybindings.isShiftKeyDown()) {
/* 581 */         tooltips.add(AbilityDescriptionLine.NEW_LINE.expand((LivingEntity)player, ability));
/* 582 */         tooltips.add(ModI18n.GUI_SHOW_ABILITY_STATS.func_230530_a_(Style.field_240709_b_.func_240722_b_(Boolean.valueOf(true)).func_240712_a_(TextFormatting.YELLOW)));
/*     */       } 
/*     */     } 
/* 586 */     if (canShowAdvancedTooltips) {
/* 587 */       boolean isNew = false;
/* 588 */       if (ability instanceof Ability && ((Ability)ability).isNew) {
/* 589 */         isNew = true;
/* 591 */       } else if (ability instanceof xyz.pixelatedw.mineminenomi.api.abilities.PassiveAbility2) {
/* 592 */         isNew = true;
/*     */       } 
/* 595 */       String color = "§c";
/* 597 */       if (isNew)
/* 598 */         color = "§7"; 
/* 601 */       ResourceLocation key = ability.getCore().getRegistryName();
/* 602 */       if (key != null)
/* 603 */         tooltips.add(new StringTextComponent("\n" + color + key.toString())); 
/*     */     } 
/* 607 */     return tooltips;
/*     */   }
/*     */   
/*     */   public static void renderAbilityTooltip(MatrixStack matrixStack, int mouseX, int mouseY, IAbility ability) {
/* 611 */     Minecraft mc = Minecraft.func_71410_x();
/* 612 */     MainWindow window = mc.func_228018_at_();
/* 614 */     if (ClientConfig.INSTANCE.hidesAbilityStats()) {
/* 615 */       if (ModKeybindings.isShiftKeyDown() && !hasStatsShown) {
/* 616 */         clearCache = true;
/* 617 */         hasStatsShown = true;
/* 619 */       } else if (!ModKeybindings.isShiftKeyDown() && hasStatsShown) {
/* 620 */         clearCache = true;
/* 621 */         hasStatsShown = false;
/*     */       } 
/* 624 */       if (clearCache) {
/* 625 */         TOOLTIPS_CACHE.clear();
/* 626 */         clearCache = false;
/*     */       } 
/*     */     } 
/* 630 */     if (!TOOLTIPS_CACHE.containsKey(ability.getCore()))
/* 631 */       TOOLTIPS_CACHE.putIfAbsent(ability.getCore(), generateAbilityTooltip(ability)); 
/* 633 */     List<ITextComponent> tooltips = TOOLTIPS_CACHE.getOrDefault(ability.getCore(), EMPTY_TOOLTIPS);
/* 634 */     RendererHelper.drawAbilityTooltip(ability, matrixStack, (List)tooltips, mouseX, mouseY, window.func_198107_o(), window.func_198087_p(), 210, TOOLTIP_BACKGROUND_START, TOOLTIP_BACKGROUND_END, TOOLTIP_BORDER_START, TOOLTIP_BORDER_END, mc.field_71466_p);
/* 635 */     RenderSystem.enableBlend();
/*     */   }
/*     */   
/*     */   public void func_231175_as__() {
/* 640 */     super.func_231175_as__();
/*     */   }
/*     */   
/*     */   public boolean func_231177_au__() {
/* 645 */     return false;
/*     */   }
/*     */   
/*     */   public Compactness getCompactness() {
/* 649 */     return this.compactness;
/*     */   }
/*     */   
/*     */   public Selection getSelectionMode() {
/* 653 */     return this.selection;
/*     */   }
/*     */   
/*     */   public boolean showTooltips() {
/* 657 */     return this.showTooltips;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public AbilityCore<?> getDraggedAbility() {
/* 662 */     return this.draggedAbility;
/*     */   }
/*     */   
/*     */   public boolean hasDraggedAbility() {
/* 666 */     return (this.draggedAbility != null);
/*     */   }
/*     */   
/*     */   public void setDraggedAbility(AbilityCore<?> core) {
/* 670 */     this.draggedAbility = core;
/*     */   }
/*     */   
/*     */   public enum Selection implements Enumeration<Selection> {
/* 674 */     DRAG_AND_DROP, KEYBIND;
/*     */     
/*     */     public String toString() {
/* 680 */       switch (this) {
/*     */         case DRAG_AND_DROP:
/* 682 */           return "Drag and Drop";
/*     */         case KEYBIND:
/* 684 */           return "Keybind";
/*     */       } 
/* 686 */       return "None";
/*     */     }
/*     */     
/*     */     public String getShortNotation() {
/* 691 */       switch (this) {
/*     */         case DRAG_AND_DROP:
/* 693 */           return "D";
/*     */         case KEYBIND:
/* 695 */           return "K";
/*     */       } 
/* 697 */       return "-";
/*     */     }
/*     */     
/*     */     public boolean hasMoreElements() {
/* 703 */       return true;
/*     */     }
/*     */     
/*     */     public Selection nextElement() {
/* 708 */       return values()[(ordinal() + 1) % (values()).length];
/*     */     }
/*     */   }
/*     */   
/*     */   public enum Compactness implements Enumeration<Compactness> {
/* 713 */     SPATIOUS(1.25F, 16, 1.0F, 0, 4, 0, 0),
/* 714 */     COMPACT(1.05F, 16, 1.0F, 0, 4, 0, 0),
/* 715 */     MINIMAL(0.9F, 12, 0.8F, 5, 2, 5, 2);
/*     */     
/*     */     private final float spacing;
/*     */     
/*     */     private final int iconSize;
/*     */     
/*     */     private final float slotScale;
/*     */     
/*     */     private final int slotOffsetX;
/*     */     
/*     */     private final int slotOffsetY;
/*     */     
/*     */     private final int iconOffsetX;
/*     */     
/*     */     private final int iconOffsetY;
/*     */     
/*     */     Compactness(float spacing, int iconSize, float slotScale, int slotOffsetX, int slotOffsetY, int iconOffsetX, int iconOffsetY) {
/* 727 */       this.spacing = spacing;
/* 728 */       this.iconSize = iconSize;
/* 729 */       this.slotScale = slotScale;
/* 730 */       this.slotOffsetX = slotOffsetX;
/* 731 */       this.slotOffsetY = slotOffsetY;
/* 732 */       this.iconOffsetX = iconOffsetX;
/* 733 */       this.iconOffsetY = iconOffsetY;
/*     */     }
/*     */     
/*     */     public float getSpacing() {
/* 737 */       return this.spacing;
/*     */     }
/*     */     
/*     */     public int getIconSize() {
/* 741 */       return this.iconSize;
/*     */     }
/*     */     
/*     */     public float getSlotScale() {
/* 745 */       return this.slotScale;
/*     */     }
/*     */     
/*     */     public int getSlotOffsetX() {
/* 749 */       return this.slotOffsetX;
/*     */     }
/*     */     
/*     */     public int getSlotOffsetY() {
/* 753 */       return this.slotOffsetY;
/*     */     }
/*     */     
/*     */     public int getIconOffsetX() {
/* 757 */       return this.iconOffsetX;
/*     */     }
/*     */     
/*     */     public int getIconOffsetY() {
/* 761 */       return this.iconOffsetY;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 766 */       return WyHelper.capitalize(name());
/*     */     }
/*     */     
/*     */     public String getShortNotation() {
/* 770 */       switch (this) {
/*     */         case COMPACT:
/* 772 */           return "C";
/*     */         case MINIMAL:
/* 774 */           return "M";
/*     */         case SPATIOUS:
/* 776 */           return "S";
/*     */       } 
/* 778 */       return "S";
/*     */     }
/*     */     
/*     */     public boolean hasMoreElements() {
/* 784 */       return true;
/*     */     }
/*     */     
/*     */     public Compactness nextElement() {
/* 789 */       return values()[(ordinal() + 1) % (values()).length];
/*     */     }
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */