/*    */ package xyz.pixelatedw.mineminenomi.data;
/*    */ 
/*    */ import com.google.gson.Gson;
/*    */ import com.google.gson.GsonBuilder;
/*    */ import com.google.gson.JsonElement;
/*    */ import com.google.gson.JsonObject;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.client.resources.JsonReloadListener;
/*    */ import net.minecraft.profiler.IProfiler;
/*    */ import net.minecraft.resources.IResourceManager;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import net.minecraftforge.registries.IForgeRegistry;
/*    */ import net.minecraftforge.registries.IForgeRegistryEntry;
/*    */ 
/*    */ public class MappedTag<K extends IForgeRegistryEntry<K>> extends JsonReloadListener {
/* 19 */   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
/*    */   
/* 21 */   private HashMap<K, Float> values = new HashMap<>();
/*    */   
/*    */   private final ResourceLocation id;
/*    */   
/*    */   private final IForgeRegistry<K> registry;
/*    */   
/*    */   public MappedTag(ResourceLocation id, String directory, IForgeRegistry<K> registry) {
/* 28 */     super(GSON, directory);
/* 30 */     this.id = id;
/* 32 */     this.registry = registry;
/*    */   }
/*    */   
/*    */   protected void apply(Map<ResourceLocation, JsonElement> pObject, IResourceManager pResourceManager, IProfiler pProfiler) {
/* 37 */     JsonObject obj = pObject.get(this.id).getAsJsonObject();
/* 39 */     for (Map.Entry<String, JsonElement> objEntry : obj.entrySet()) {
/* 40 */       ResourceLocation resourceId = new ResourceLocation(objEntry.getKey());
/* 42 */       K key = (K)this.registry.getValue(resourceId);
/* 44 */       float value = objEntry.getValue().getAsFloat();
/* 46 */       this.values.put(key, Float.valueOf(value));
/*    */     } 
/*    */   }
/*    */   
/*    */   public float getValue(K type) {
/* 51 */     return this.values.getOrDefault(type, Float.valueOf(0.0F));
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */