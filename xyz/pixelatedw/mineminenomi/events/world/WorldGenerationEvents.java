/*    */ package xyz.pixelatedw.mineminenomi.events.world;
/*    */ 
/*    */ import net.minecraftforge.event.world.BiomeLoadingEvent;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ import xyz.pixelatedw.mineminenomi.config.WorldFeaturesConfig;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModBiomes;
/*    */ 
/*    */ @net.minecraftforge.fml.common.Mod.EventBusSubscriber(modid = "mineminenomi")
/*    */ public class WorldGenerationEvents {
/*    */   @SubscribeEvent
/*    */   public static void biomeLoadingEvent(BiomeLoadingEvent event) {
/* 15 */     if (!((Boolean)WorldFeaturesConfig.SPAWN_BIOMES.get()))
/*    */       return; 
/* 19 */     ModBiomes.generateBiomes();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */