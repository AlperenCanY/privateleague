/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivHasLargerRegimentsLimitThanCiv
/*    */   extends EventTrigger_Value {
/*    */   public String civA;
/*    */   public String civB;
/*    */   
/*    */   public EventTrigger_CivHasLargerRegimentsLimitThanCiv(String civA, String civB) {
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
/* 22 */       return ((Game.getCiv(idA)).iRegimentsLimit > (Game.getCiv(idB)).iRegimentsLimit);
/*    */     }
/*    */     
/* 25 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 30 */     return Game.lang.get("RegimentsLimit") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 35 */     return "" + Game.lang.getCiv(this.civA) + " > " + Game.lang.getCiv(this.civB);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 40 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 45 */     return Images.regimentsLimit;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivHasLargerRegimentsLimitThanCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */