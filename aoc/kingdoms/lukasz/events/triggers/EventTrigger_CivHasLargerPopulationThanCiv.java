/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivHasLargerPopulationThanCiv
/*    */   extends EventTrigger_Value {
/*    */   public String civA;
/*    */   public String civB;
/*    */   
/*    */   public EventTrigger_CivHasLargerPopulationThanCiv(String civA, String civB) {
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
/* 22 */       return (Game.getCiv(idA).getPopulationTotal() > Game.getCiv(idB).getPopulationTotal());
/*    */     }
/*    */     
/* 25 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 30 */     return Game.lang.get("Provinces") + ": ";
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
/* 45 */     return Images.population;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivHasLargerPopulationThanCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */