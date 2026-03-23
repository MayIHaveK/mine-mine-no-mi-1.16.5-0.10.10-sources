/*    */ package xyz.pixelatedw.mineminenomi.data.triggers;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import net.minecraft.advancements.criterion.AbstractCriterionTrigger;
/*    */ import net.minecraft.advancements.criterion.CriterionInstance;
/*    */ import net.minecraft.advancements.criterion.EntityPredicate;
/*    */ import net.minecraft.advancements.criterion.MinMaxBounds;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.loot.ConditionArrayParser;
/*    */ import net.minecraft.loot.ConditionArraySerializer;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ 
/*    */ public class FreedSlavesTrigger extends AbstractCriterionTrigger<FreedSlavesTrigger.Instance> {
/* 15 */   private static final ResourceLocation ID = new ResourceLocation("mineminenomi", "freed_slaves");
/*    */   
/*    */   public ResourceLocation func_192163_a() {
/* 19 */     return ID;
/*    */   }
/*    */   
/*    */   public Instance createInstance(JsonObject pJson, EntityPredicate.AndPredicate pEntityPredicate, ConditionArrayParser pConditionsParser) {
/* 24 */     MinMaxBounds.IntBound amount = MinMaxBounds.IntBound.func_211344_a(pJson.get("amount"));
/* 25 */     return new Instance(pEntityPredicate, amount);
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, int amount) {
/* 29 */     func_235959_a_(player, instance -> 
/* 30 */         instance.matches(player, amount));
/*    */   }
/*    */   
/*    */   public static class Instance extends CriterionInstance {
/*    */     private final MinMaxBounds.IntBound predicate;
/*    */     
/*    */     public Instance(EntityPredicate.AndPredicate entityPredicate, MinMaxBounds.IntBound predicate) {
/* 38 */       super(FreedSlavesTrigger.ID, entityPredicate);
/* 39 */       this.predicate = predicate;
/*    */     }
/*    */     
/*    */     public boolean matches(ServerPlayerEntity player, int amount) {
/* 43 */       return this.predicate.func_211339_d(amount);
/*    */     }
/*    */     
/*    */     public static Instance slavesFreed(int amount) {
/* 47 */       return new Instance(EntityPredicate.AndPredicate.field_234582_a_, MinMaxBounds.IntBound.func_211340_b(amount));
/*    */     }
/*    */     
/*    */     public JsonObject func_230240_a_(ConditionArraySerializer pConditions) {
/* 52 */       JsonObject jsonobject = super.func_230240_a_(pConditions);
/* 53 */       jsonobject.add("amount", this.predicate.func_200321_c());
/* 54 */       return jsonobject;
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */