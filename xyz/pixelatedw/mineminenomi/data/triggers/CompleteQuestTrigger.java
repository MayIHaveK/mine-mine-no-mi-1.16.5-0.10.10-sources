/*    */ package xyz.pixelatedw.mineminenomi.data.triggers;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.advancements.criterion.AbstractCriterionTrigger;
/*    */ import net.minecraft.advancements.criterion.CriterionInstance;
/*    */ import net.minecraft.advancements.criterion.EntityPredicate;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.loot.ConditionArrayParser;
/*    */ import net.minecraft.loot.ConditionArraySerializer;
/*    */ import net.minecraft.util.JSONUtils;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import xyz.pixelatedw.mineminenomi.api.ModRegistries;
/*    */ import xyz.pixelatedw.mineminenomi.api.quests.QuestId;
/*    */ 
/*    */ public class CompleteQuestTrigger extends AbstractCriterionTrigger<CompleteQuestTrigger.Instance> {
/* 18 */   private static final ResourceLocation ID = new ResourceLocation("mineminenomi", "complete_quest");
/*    */   
/*    */   public ResourceLocation func_192163_a() {
/* 22 */     return ID;
/*    */   }
/*    */   
/*    */   public Instance createInstance(JsonObject json, EntityPredicate.AndPredicate pEntityPredicate, ConditionArrayParser pConditionsParser) {
/* 27 */     QuestId<?> challenge = (QuestId)ModRegistries.QUESTS.getValue(new ResourceLocation(JSONUtils.func_151200_h(json, "quest")));
/* 28 */     return new Instance(pEntityPredicate, challenge);
/*    */   }
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, QuestId<?> quest) {
/* 32 */     func_235959_a_(player, instance -> 
/* 33 */         instance.matches(player, quest));
/*    */   }
/*    */   
/*    */   public static class Instance extends CriterionInstance {
/*    */     private QuestId<?> quest;
/*    */     
/*    */     public Instance(EntityPredicate.AndPredicate entityPredicate, QuestId<?> quest) {
/* 41 */       super(CompleteQuestTrigger.ID, entityPredicate);
/* 42 */       this.quest = quest;
/*    */     }
/*    */     
/*    */     public static Instance completeChallenge(@Nullable QuestId<?> challenge) {
/* 46 */       return new Instance(EntityPredicate.AndPredicate.field_234582_a_, challenge);
/*    */     }
/*    */     
/*    */     public boolean matches(ServerPlayerEntity player, QuestId<?> challenge) {
/* 50 */       return this.quest.equals(challenge);
/*    */     }
/*    */     
/*    */     public JsonObject func_230240_a_(ConditionArraySerializer pConditions) {
/* 55 */       JsonObject jsonobject = super.func_230240_a_(pConditions);
/* 56 */       jsonobject.addProperty("quest", this.quest.getRegistryName().toString());
/* 57 */       return jsonobject;
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */