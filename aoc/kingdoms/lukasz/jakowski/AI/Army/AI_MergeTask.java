/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AI_MergeTask
/*    */ {
/*    */   public int iProvinceID;
/* 13 */   public List<String> keys = new ArrayList<>();
/*    */ 
/*    */   
/*    */   public AI_MergeTask() {}
/*    */ 
/*    */   
/*    */   public AI_MergeTask(int iProvinceID, String armyKey) {
/* 20 */     this.iProvinceID = iProvinceID;
/*    */     
/* 22 */     this.keys.add(armyKey);
/*    */   }
/*    */   
/*    */   public void addKey(String key) {
/* 26 */     if (!this.keys.contains(key)) {
/* 27 */       this.keys.add(key);
/*    */     }
/*    */   }
/*    */   
/*    */   public void removeKey(String key) {
/* 32 */     for (int i = this.keys.size() - 1; i > 0; i--) {
/* 33 */       if (((String)this.keys.get(i)).equals(key)) {
/* 34 */         this.keys.remove(i);
/*    */         return;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void checkArmiesExists(int civID) {
/* 43 */     for (int i = this.keys.size() - 1; i >= 0; i--) {
/* 44 */       if (!Game.getCiv(civID).armyExists(this.keys.get(i))) {
/* 45 */         this.keys.remove(i);
/*    */ 
/*    */       
/*    */       }
/* 49 */       else if (Game.getProvince(this.iProvinceID).getArmyKeyID(this.keys.get(i), civID) < 0 && !Game.getCiv(civID).isArmyMovingToProvince(this.keys.get(i), this.iProvinceID)) {
/* 50 */         this.keys.remove(i);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_MergeTask.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */