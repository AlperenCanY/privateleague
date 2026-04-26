/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AI_CreateNewArmy_Task
/*    */ {
/*    */   public String key;
/* 14 */   public List<AI_CreateNewArmy> cre = new ArrayList<>();
/*    */ 
/*    */   
/* 17 */   public int rL = 0;
/*    */ 
/*    */   
/* 20 */   public int t = 0;
/*    */   
/*    */   public AI_CreateNewArmy_Task() {}
/*    */   
/*    */   public AI_CreateNewArmy_Task(String key, List<AI_CreateNewArmy> nCreateNewArmy, int expiresTurnID) {
/* 25 */     this.key = key;
/* 26 */     this.cre = nCreateNewArmy;
/* 27 */     this.t = expiresTurnID;
/*    */     
/* 29 */     for (int i = this.cre.size() - 1; i >= 0; i--) {
/* 30 */       this.rL += ((AI_CreateNewArmy)this.cre.get(i)).n;
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean recruitArmy(int civID) {
/* 40 */     List<Integer> possibleProvinces = new ArrayList<>();
/* 41 */     for (int i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 42 */       if (!Game.getProvince(Game.getCiv(civID).getProvinceID(i)).isOccupied()) {
/* 43 */         possibleProvinces.add(Integer.valueOf(Game.getCiv(civID).getProvinceID(i)));
/*    */       }
/*    */     } 
/* 46 */     int possibleProvincesSize = possibleProvinces.size();
/*    */     
/* 48 */     if (possibleProvinces.size() > 0) {
/*    */       
/* 50 */       int randomID = Game.oR.nextInt(iSize);
/*    */       int iSize;
/* 52 */       while ((iSize = this.cre.size()) > 0 && Game.getCiv(civID).recruitArmy(new ArmyRecruit(((Integer)possibleProvinces.get(Game.oR.nextInt(possibleProvincesSize))).intValue(), ((AI_CreateNewArmy)this.cre.get(randomID)).u, ((AI_CreateNewArmy)this.cre.get(randomID)).a, this.key))) {
/* 53 */         ((AI_CreateNewArmy)this.cre.get(randomID)).n--;
/* 54 */         this.rL--;
/*    */         
/* 56 */         if (((AI_CreateNewArmy)this.cre.get(randomID)).n <= 0) {
/* 57 */           this.cre.remove(randomID);
/*    */         }
/*    */       } 
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 66 */     possibleProvinces.clear();
/*    */     
/* 68 */     return (this.cre.size() <= 0);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_CreateNewArmy_Task.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */