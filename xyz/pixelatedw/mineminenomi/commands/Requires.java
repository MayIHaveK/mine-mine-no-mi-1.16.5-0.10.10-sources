/*    */ package xyz.pixelatedw.mineminenomi.commands;
/*    */ 
/*    */ import java.util.function.Predicate;
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*    */ import xyz.pixelatedw.mineminenomi.integrations.perms.WyPermissions;
/*    */ 
/*    */ public class Requires {
/*    */   public static Predicate<CommandSource> hasPermission(int code, @Nullable WyPermissions.Permission perm) {
/* 12 */     return source -> {
/* 13 */         if (!CommonConfig.INSTANCE.hasPermissionsEnabled() || perm == null)
/* 14 */           return source.func_197034_c(code); 
/* 17 */         boolean hasPermission = false;
/*    */         try {
/* 20 */           ServerPlayerEntity player = source.func_197035_h();
/* 21 */           hasPermission = WyPermissions.hasPermission((PlayerEntity)player, perm);
/* 22 */         } catch (Exception ex) {
/* 23 */           ex.printStackTrace();
/*    */         } 
/* 26 */         return hasPermission;
/*    */       };
/*    */   }
/*    */   
/*    */   public static Predicate<CommandSource> hasEitherPermission(int code, @Nullable WyPermissions.Permission... perms) {
/* 31 */     return source -> {
/* 32 */         if (!CommonConfig.INSTANCE.hasPermissionsEnabled() || perms == null)
/* 33 */           return source.func_197034_c(code); 
/* 36 */         boolean hasPermission = false;
/*    */         try {
/* 39 */           ServerPlayerEntity player = source.func_197035_h();
/* 41 */           for (WyPermissions.Permission perm : perms) {
/* 42 */             if (WyPermissions.hasPermission((PlayerEntity)player, perm)) {
/* 43 */               hasPermission = true;
/*    */               break;
/*    */             } 
/*    */           } 
/* 47 */         } catch (Exception ex) {
/* 48 */           ex.printStackTrace();
/*    */         } 
/* 51 */         return hasPermission;
/*    */       };
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */