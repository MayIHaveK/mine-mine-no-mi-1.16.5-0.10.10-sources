/*    */ package xyz.pixelatedw.mineminenomi.entities.projectiles.zou;
/*    */ 
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.RegistryObject;
/*    */ import net.minecraftforge.fml.client.registry.IRenderFactory;
/*    */ import net.minecraftforge.fml.client.registry.RenderingRegistry;
/*    */ import net.minecraftforge.fml.common.Mod;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
/*    */ import xyz.pixelatedw.mineminenomi.models.abilities.CubeModel;
/*    */ import xyz.pixelatedw.mineminenomi.renderers.abilities.AbilityProjectileRenderer;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyRegistry;
/*    */ 
/*    */ @Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*    */ public class ZouProjectiles {
/* 19 */   public static final RegistryObject<EntityType<TrunkShotProjectile>> TRUNK_SHOT = WyRegistry.registerEntityType("Trunk Shot", () -> WyRegistry.createEntityType(TrunkShotProjectile::new).func_220321_a(1.0F, 1.0F).func_206830_a("mineminenomi:trunk_shot"));
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   @SubscribeEvent
/*    */   public static void registerEntityRenderers(FMLClientSetupEvent event) {
/* 25 */     RenderingRegistry.registerEntityRenderingHandler((EntityType)TRUNK_SHOT.get(), (IRenderFactory)new AbilityProjectileRenderer.Factory(new CubeModel()).setTexture("zouskin").setScale(3.0D, 3.0D, 4.0D));
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */