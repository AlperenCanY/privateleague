/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EventTrigger_CivCapital_IsOccupiedNot
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 16 */       if (Game.getCiv(iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getCivID() == iCivID) {
/* 17 */         return !Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).isOccupied();
/*    */       }
/* 19 */     } catch (Exception ex) {
/* 20 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/* 23 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 28 */     return Game.lang.get("Capital") + ", " + Game.lang.get("Occupied") + " " + Game.lang.get("NOT");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 33 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 38 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 43 */     return Images.provinces;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivCapital_IsOccupiedNot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */