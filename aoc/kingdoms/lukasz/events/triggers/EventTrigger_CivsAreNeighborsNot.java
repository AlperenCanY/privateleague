/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.civilization.CivilizationsNeighbors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivsAreNeighborsNot extends EventTrigger_Value {
/*    */   public String civA;
/*    */   public String civB;
/*    */   
/*    */   public EventTrigger_CivsAreNeighborsNot(String civA, String civB) {
/* 12 */     this.civA = civA;
/* 13 */     this.civB = civB;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 18 */     int idA = Game.getCivID(this.civA);
/* 19 */     int idB = Game.getCivID(this.civB);
/*    */     
/* 21 */     if (idA > 0 && idB > 0) {
/* 22 */       for (int i = 0; i < (Game.getCiv(idA)).civNeighbors.civsSize; i++) {
/* 23 */         if (((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(idA)).civNeighbors.civs.get(i)).civID == idB && ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(idA)).civNeighbors.civs.get(i)).byLand) {
/* 24 */           return false;
/*    */         }
/*    */       } 
/*    */     }
/*    */     
/* 29 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 34 */     return Game.lang.get("NOT") + ", " + Game.lang.get("Neighbors") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 39 */     return "" + Game.lang.getCiv(this.civA) + " - " + Game.lang.getCiv(this.civB);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 44 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 49 */     return Images.frontLine;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivsAreNeighborsNot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */