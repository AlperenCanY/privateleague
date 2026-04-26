/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.civilization.CivilizationsNeighbors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivsAreNeighbors
/*    */   extends EventTrigger_Value {
/*    */   public String civA;
/*    */   public String civB;
/*    */   
/*    */   public EventTrigger_CivsAreNeighbors(String civA, String civB) {
/* 13 */     this.civA = civA;
/* 14 */     this.civB = civB;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 19 */     int idA = Game.getCivID(this.civA);
/* 20 */     int idB = Game.getCivID(this.civB);
/*    */     
/* 22 */     if (idA > 0 && idB > 0) {
/* 23 */       for (int i = 0; i < (Game.getCiv(idA)).civNeighbors.civsSize; i++) {
/* 24 */         if (((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(idA)).civNeighbors.civs.get(i)).civID == idB && ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(idA)).civNeighbors.civs.get(i)).byLand) {
/* 25 */           return true;
/*    */         }
/*    */       } 
/*    */     }
/*    */     
/* 30 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 35 */     return Game.lang.get("Neighbors") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 40 */     return "" + Game.lang.getCiv(this.civA) + " - " + Game.lang.getCiv(this.civB);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 45 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 50 */     return Images.frontLine;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivsAreNeighbors.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */