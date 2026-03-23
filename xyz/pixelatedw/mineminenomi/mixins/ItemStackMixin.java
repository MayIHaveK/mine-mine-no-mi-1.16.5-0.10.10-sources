/*    */ package xyz.pixelatedw.mineminenomi.mixins;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ import xyz.pixelatedw.mineminenomi.api.helpers.HakiHelper;
/*    */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*    */ 
/*    */ @Mixin({ItemStack.class})
/*    */ public class ItemStackMixin {
/*    */   @Inject(method = {"hurtAndBreak"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public <T extends net.minecraft.entity.LivingEntity> void hurtAndBreak(int amount, T entity, Consumer<T> onBroken, CallbackInfo callback) {
/* 22 */     Item item = ((ItemStack)this).func_77973_b();
/* 23 */     if (item.func_219967_s() != null || CommonConfig.INSTANCE.isItemBannedFromImbuing(item))
/*    */       return; 
/* 26 */     boolean hakiActiveFlag = HakiHelper.hasImbuingActive(entity);
/* 27 */     if (hakiActiveFlag)
/* 28 */       callback.cancel(); 
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */