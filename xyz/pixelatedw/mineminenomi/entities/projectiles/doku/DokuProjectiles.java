/*    */ package xyz.pixelatedw.mineminenomi.entities.projectiles.doku;
/*    */ 
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.RegistryObject;
/*    */ import net.minecraftforge.fml.client.registry.RenderingRegistry;
/*    */ import net.minecraftforge.fml.common.Mod;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
/*    */ import xyz.pixelatedw.mineminenomi.renderers.abilities.doku.ChloroBallRenderer;
/*    */ import xyz.pixelatedw.mineminenomi.renderers.abilities.doku.HydraRenderer;
/*    */ import xyz.pixelatedw.mineminenomi.renderers.abilities.doku.VenomRoadRenderer;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyRegistry;
/*    */ 
/*    */ @Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*    */ public class DokuProjectiles {
/* 20 */   public static final RegistryObject<EntityType<HydraProjectile>> HYDRA = WyRegistry.registerEntityType("Hydra", () -> WyRegistry.createEntityType(HydraProjectile::new).func_220321_a(2.0F, 2.0F).func_206830_a("mineminenomi:hydra"));
/*    */   
/* 21 */   public static final RegistryObject<EntityType<ChloroBallProjectile>> CHLORO_BALL = WyRegistry.registerEntityType("Chloro Ball", () -> WyRegistry.createEntityType(ChloroBallProjectile::new).func_220321_a(0.75F, 0.75F).func_206830_a("mineminenomi:chloro_ball"));
/*    */   
/* 22 */   public static final RegistryObject<EntityType<VenomRoadProjectile>> VENOM_ROAD = WyRegistry.registerEntityType("Venom Road", () -> WyRegistry.createEntityType(VenomRoadProjectile::new).func_220321_a(2.0F, 2.0F).func_206830_a("mineminenomi:venom_road"));
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   @SubscribeEvent
/*    */   public static void registerEntityRenderers(FMLClientSetupEvent event) {
/* 28 */     RenderingRegistry.registerEntityRenderingHandler((EntityType)HYDRA.get(), new HydraRenderer.Factory());
/* 29 */     RenderingRegistry.registerEntityRenderingHandler((EntityType)CHLORO_BALL.get(), new ChloroBallRenderer.Factory());
/* 30 */     RenderingRegistry.registerEntityRenderingHandler((EntityType)VENOM_ROAD.get(), new VenomRoadRenderer.Factory());
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */