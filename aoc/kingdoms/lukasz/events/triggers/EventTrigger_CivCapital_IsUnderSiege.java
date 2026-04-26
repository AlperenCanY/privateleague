/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EventTrigger_CivCapital_IsUnderSiege
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 17 */       if (Game.getCiv(iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getCivID() == iCivID) {
/* 18 */         return Game.getProvinceData4(Game.getCiv(iCivID).getCapitalProvinceID()).isUnderSiege();
/*    */       }
/* 20 */     } catch (Exception ex) {
/* 21 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/* 24 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 29 */     return Game.lang.get("Capital") + ", " + Game.lang.get("UnderSiege");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 34 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 39 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 44 */     return Game_Calendar.IMG_FORT_DEFENSE;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivCapital_IsUnderSiege.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */