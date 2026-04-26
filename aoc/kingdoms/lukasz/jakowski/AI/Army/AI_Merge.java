/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class AI_Merge
/*     */ {
/*  11 */   public List<AI_MergeTask> aiMergeTasks = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addMerge(int provinceID, String armyKey) {
/*  18 */     for (int i = this.aiMergeTasks.size() - 1; i >= 0; i--) {
/*  19 */       if (((AI_MergeTask)this.aiMergeTasks.get(i)).iProvinceID == provinceID) {
/*  20 */         ((AI_MergeTask)this.aiMergeTasks.get(i)).addKey(armyKey);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/*  25 */     this.aiMergeTasks.add(new AI_MergeTask(provinceID, armyKey));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean mergeArmies(int mergeID, String armyKey, String armyKey2) {
/*  31 */     for (int i = 0; i < ((AI_MergeTask)this.aiMergeTasks.get(mergeID)).keys.size(); i++) {
/*  32 */       for (int j = i + 1; j < ((AI_MergeTask)this.aiMergeTasks.get(mergeID)).keys.size(); j++) {
/*  33 */         if ((((String)((AI_MergeTask)this.aiMergeTasks.get(mergeID)).keys.get(i)).equals(armyKey) && ((String)((AI_MergeTask)this.aiMergeTasks.get(mergeID)).keys.get(j)).equals(armyKey2)) || (((String)((AI_MergeTask)this.aiMergeTasks.get(mergeID)).keys.get(i)).equals(armyKey2) && ((String)((AI_MergeTask)this.aiMergeTasks.get(mergeID)).keys.get(j)).equals(armyKey))) {
/*  34 */           return true;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  39 */     return false;
/*     */   }
/*     */   
/*     */   public void checkMerge(int provinceID, String armyKey) {
/*  43 */     for (int i = this.aiMergeTasks.size() - 1; i >= 0; i--) {
/*  44 */       if (((AI_MergeTask)this.aiMergeTasks.get(i)).iProvinceID == provinceID) {
/*  45 */         for (int a = 0; a < Game.getProvince(provinceID).getArmySize(); a++) {
/*  46 */           for (int b = Game.getProvince(provinceID).getArmySize() - 1; b > a; b--) {
/*  47 */             if ((Game.getProvince(provinceID).getArmy(a)).civID == (Game.getProvince(provinceID).getArmy(b)).civID && mergeArmies(i, (Game.getProvince(provinceID).getArmy(a)).key, (Game.getProvince(provinceID).getArmy(b)).key)) {
/*     */               try {
/*  49 */                 List<String> toMerge = new ArrayList<>();
/*     */                 
/*  51 */                 toMerge.add((Game.getProvince(provinceID).getArmy(a)).key);
/*  52 */                 toMerge.add((Game.getProvince(provinceID).getArmy(b)).key);
/*     */                 
/*  54 */                 Game.getProvince(provinceID).mergeUnits(toMerge);
/*  55 */               } catch (Exception ex) {
/*  56 */                 CFG.exceptionStack(ex);
/*     */               } 
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkMerge_ArmyExists(int civID) {
/* 111 */     for (int i = this.aiMergeTasks.size() - 1; i >= 0; i--) {
/* 112 */       if (Game.getProvince(((AI_MergeTask)this.aiMergeTasks.get(i)).iProvinceID).getCivID() != civID) {
/* 113 */         this.aiMergeTasks.remove(i);
/*     */       } else {
/*     */         
/* 116 */         for (int j = ((AI_MergeTask)this.aiMergeTasks.get(i)).keys.size() - 1; j >= 0; j--) {
/* 117 */           if (!Game.getCiv(civID).armyExists(((AI_MergeTask)this.aiMergeTasks.get(i)).keys.get(j)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isArmyMerging(int civID, String armyKey) {
/* 128 */     checkMergeIsPossibleForArmy(civID, armyKey);
/*     */     
/* 130 */     for (int i = this.aiMergeTasks.size() - 1; i >= 0; i--) {
/* 131 */       if (((AI_MergeTask)this.aiMergeTasks.get(i)).keys.contains(armyKey)) {
/* 132 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 136 */     return false;
/*     */   }
/*     */   
/*     */   public boolean isArmyMerging_Just(int civID, String armyKey) {
/* 140 */     for (int i = this.aiMergeTasks.size() - 1; i >= 0; i--) {
/* 141 */       if (((AI_MergeTask)this.aiMergeTasks.get(i)).keys.contains(armyKey)) {
/* 142 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 146 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkMergeIsPossibleForArmy(int civID, String armyKey) {
/* 152 */     for (int i = this.aiMergeTasks.size() - 1; i >= 0; i--) {
/* 153 */       if (((AI_MergeTask)this.aiMergeTasks.get(i)).keys.contains(armyKey)) {
/* 154 */         ((AI_MergeTask)this.aiMergeTasks.get(i)).checkArmiesExists(civID);
/*     */         
/* 156 */         if (((AI_MergeTask)this.aiMergeTasks.get(i)).keys.size() < 2)
/* 157 */           this.aiMergeTasks.remove(i); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_Merge.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */