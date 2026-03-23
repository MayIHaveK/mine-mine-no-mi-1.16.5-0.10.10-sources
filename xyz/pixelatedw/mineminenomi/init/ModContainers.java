/*    */ package xyz.pixelatedw.mineminenomi.init;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.inventory.container.ContainerType;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.eventbus.api.IEventBus;
/*    */ import net.minecraftforge.fml.RegistryObject;
/*    */ import xyz.pixelatedw.mineminenomi.containers.WhiteWalkieStorageContainer;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyRegistry;
/*    */ 
/*    */ public class ModContainers {
/* 11 */   public static final RegistryObject<ContainerType<WhiteWalkieStorageContainer>> WHITE_WALKIE_STORAGE = WyRegistry.registerContainer("White Walkie Storage", (menuId, inv, data) -> 
/* 12 */       new WhiteWalkieStorageContainer(menuId, inv, data));
/*    */   
/*    */   public static void register(IEventBus event) {
/* 16 */     WyRegistry.CONTAINER_TYPES.register(event);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */