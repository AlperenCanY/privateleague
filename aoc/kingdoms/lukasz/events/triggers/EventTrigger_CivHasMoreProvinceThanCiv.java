/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivHasMoreProvinceThanCiv
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public String civA;
/*    */   public String civB;
/*    */   
/*    */   public EventTrigger_CivHasMoreProvinceThanCiv(String civA, String civB) {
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
/* 23 */       return (Game.getCiv(idA).getNumOfProvinces() > Game.getCiv(idB).getNumOfProvinces());
/*    */     }
/*    */     
/* 26 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 31 */     return Game.lang.get("Provinces") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 36 */     return "" + Game.lang.getCiv(this.civA) + " > " + Game.lang.getCiv(this.civB);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 41 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 46 */     return Images.provinces;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivHasMoreProvinceThanCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */