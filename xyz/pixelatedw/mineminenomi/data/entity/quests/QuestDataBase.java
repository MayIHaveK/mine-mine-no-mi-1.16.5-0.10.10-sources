/*     */ package xyz.pixelatedw.mineminenomi.data.entity.quests;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.ServerPlayerEntity;
/*     */ import xyz.pixelatedw.mineminenomi.api.quests.Quest;
/*     */ import xyz.pixelatedw.mineminenomi.api.quests.QuestId;
/*     */ import xyz.pixelatedw.mineminenomi.api.quests.objectives.Objective;
/*     */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAdvancements;
/*     */ 
/*     */ public class QuestDataBase implements IQuestData {
/*     */   private PlayerEntity owner;
/*     */   
/*  19 */   private Quest[] inProgressQuests = new Quest[4];
/*     */   
/*  20 */   private List<QuestId> finishedQuests = new ArrayList<>();
/*     */   
/*     */   public IQuestData setOwner(PlayerEntity entity) {
/*  24 */     this.owner = entity;
/*  25 */     return this;
/*     */   }
/*     */   
/*     */   public boolean addInProgressQuest(Quest quest) {
/*  31 */     for (int i = 0; i < this.inProgressQuests.length; i++) {
/*  33 */       Quest ogQuest = this.inProgressQuests[i];
/*  34 */       if (ogQuest == null) {
/*  36 */         this.inProgressQuests[i] = quest;
/*  37 */         return true;
/*     */       } 
/*     */     } 
/*  40 */     return false;
/*     */   }
/*     */   
/*     */   public boolean setInProgressQuest(int slot, Quest quest) {
/*  46 */     Quest ogQuest = getInProgressQuest(quest);
/*  47 */     if (ogQuest == null && slot <= 4) {
/*  49 */       this.inProgressQuests[slot] = quest;
/*  50 */       return true;
/*     */     } 
/*  52 */     return false;
/*     */   }
/*     */   
/*     */   public boolean removeInProgressQuest(QuestId quest) {
/*  58 */     Quest ogQuest = getInProgressQuest(quest);
/*  59 */     if (ogQuest != null)
/*  61 */       for (int i = 0; i < this.inProgressQuests.length; i++) {
/*  63 */         Quest inProgressQuest = this.inProgressQuests[i];
/*  64 */         if (inProgressQuest != null && inProgressQuest.equals(ogQuest)) {
/*  66 */           inProgressQuest.resetProgress(this.owner);
/*  67 */           this.inProgressQuests[i] = null;
/*  68 */           return true;
/*     */         } 
/*     */       }  
/*  72 */     return false;
/*     */   }
/*     */   
/*     */   public boolean removeInProgressQuest(Quest quest) {
/*  78 */     Quest ogQuest = getInProgressQuest(quest);
/*  79 */     if (ogQuest != null)
/*  81 */       for (int i = 0; i < this.inProgressQuests.length; i++) {
/*  83 */         Quest inProgressQuest = this.inProgressQuests[i];
/*  84 */         if (inProgressQuest != null && inProgressQuest.equals(ogQuest)) {
/*  86 */           inProgressQuest.resetProgress(this.owner);
/*  87 */           this.inProgressQuests[i] = null;
/*  88 */           return true;
/*     */         } 
/*     */       }  
/*  92 */     return false;
/*     */   }
/*     */   
/*     */   public boolean hasInProgressQuest(QuestId quest) {
/*  98 */     return Arrays.<Quest>stream(this.inProgressQuests)
/*  99 */       .filter(qst -> (qst != null))
/* 100 */       .anyMatch(qst -> qst.getCore().equals(quest));
/*     */   }
/*     */   
/*     */   public boolean hasInProgressQuest(Quest quest) {
/* 106 */     return Arrays.<Quest>stream(this.inProgressQuests)
/* 107 */       .filter(qst -> (qst != null))
/* 108 */       .anyMatch(qst -> qst.equals(quest));
/*     */   }
/*     */   
/*     */   public <T extends Quest> T getInProgressQuest(QuestId<T> quest) {
/* 114 */     return Arrays.<T>stream((T[])this.inProgressQuests)
/* 115 */       .filter(qst -> (qst != null && qst.getCore().equals(quest)))
/* 116 */       .findFirst().orElse(null);
/*     */   }
/*     */   
/*     */   public <T extends Quest> T getInProgressQuest(T quest) {
/* 122 */     return Arrays.<T>stream((T[])this.inProgressQuests)
/* 123 */       .filter(qst -> (qst != null && qst.equals(quest)))
/* 124 */       .findFirst().orElse(null);
/*     */   }
/*     */   
/*     */   public <T extends Quest> T getInProgressQuest(int slot) {
/* 130 */     return (T)this.inProgressQuests[slot];
/*     */   }
/*     */   
/*     */   public int getInProgressQuestSlot(Quest quest) {
/* 136 */     for (int i = 0; i < this.inProgressQuests.length; i++) {
/* 138 */       if (this.inProgressQuests[i] != null && this.inProgressQuests[i].equals(quest))
/* 139 */         return i; 
/*     */     } 
/* 143 */     return -1;
/*     */   }
/*     */   
/*     */   public <T extends Objective> List<T> getInProgressObjectives() {
/* 149 */     return (List<T>)Arrays.<Quest>stream(getInProgressQuests())
/* 150 */       .filter(q -> (q != null && !q.isComplete()))
/* 151 */       .flatMap(q -> q.getObjectives().stream())
/* 152 */       .filter(o -> (!o.isHidden() && !o.isLocked()))
/* 153 */       .collect(Collectors.toList());
/*     */   }
/*     */   
/*     */   public Quest[] getInProgressQuests() {
/* 159 */     return this.inProgressQuests;
/*     */   }
/*     */   
/*     */   public void clearInProgressQuests() {
/* 165 */     for (int i = 0; i < this.inProgressQuests.length; i++) {
/* 167 */       Quest quest = this.inProgressQuests[i];
/* 168 */       if (quest != null)
/* 170 */         this.inProgressQuests[i] = null; 
/*     */     } 
/*     */   }
/*     */   
/*     */   public int countInProgressQuests() {
/* 178 */     return Arrays.<Quest>stream(this.inProgressQuests)
/* 179 */       .filter(quest -> (quest != null))
/* 180 */       .mapToInt(q -> 1).sum();
/*     */   }
/*     */   
/*     */   public boolean addFinishedQuest(QuestId quest) {
/* 186 */     QuestId ogQuest = getFinishedQuest(quest);
/* 187 */     if (ogQuest == null) {
/* 189 */       if (this.owner instanceof ServerPlayerEntity)
/* 190 */         ModAdvancements.COMPLETE_QUEST.trigger((ServerPlayerEntity)this.owner, quest); 
/* 193 */       this.finishedQuests.add(quest);
/* 194 */       return true;
/*     */     } 
/* 196 */     return false;
/*     */   }
/*     */   
/*     */   public boolean removeFinishedQuest(QuestId quest) {
/* 202 */     QuestId ogQuest = getFinishedQuest(quest);
/* 203 */     if (ogQuest != null) {
/* 205 */       this.finishedQuests.remove(ogQuest);
/* 206 */       return true;
/*     */     } 
/* 208 */     return false;
/*     */   }
/*     */   
/*     */   public boolean hasFinishedQuest(QuestId quest) {
/* 214 */     if (!CommonConfig.INSTANCE.isQuestProgressionEnabled())
/* 215 */       return true; 
/* 217 */     return this.finishedQuests.stream().filter(q -> (q != null)).anyMatch(qst -> qst.equals(quest));
/*     */   }
/*     */   
/*     */   public <T extends QuestId> T getFinishedQuest(T quest) {
/* 223 */     return this.finishedQuests.stream().filter(qst -> (qst != null && qst.equals(quest))).findFirst().orElse(null);
/*     */   }
/*     */   
/*     */   public List<QuestId> getFinishedQuests() {
/* 229 */     return (List<QuestId>)this.finishedQuests.stream().filter(q -> (q != null)).collect(Collectors.toList());
/*     */   }
/*     */   
/*     */   public void clearFinishedQuests() {
/* 235 */     this.finishedQuests.clear();
/*     */   }
/*     */   
/*     */   public int countFinishedQuests() {
/* 241 */     return this.finishedQuests.size();
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */