/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class EventTrigger_ExistsAnyNot
/*    */   extends EventTrigger_Value {
/*    */   public String value;
/*    */   
/*    */   public EventTrigger_ExistsAnyNot(String value) {
/* 11 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 17 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 18 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && Game.getCiv(i).getCivTag().indexOf(this.value) >= 0 && 
/* 19 */           (Game.getCiv(i)).realTag.equals(this.value)) {
/* 20 */           return false;
/*    */         }
/*    */       }
/*    */     
/* 24 */     } catch (Exception ex) {
/* 25 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/* 28 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 33 */     return Game.lang.get("CivilizationExist") + ", " + Game.lang.get("NOT") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 38 */     return "" + Game.lang.getCiv(Game.ideologiesManager.getRealTag(this.value));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 43 */     return "";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ExistsAnyNot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */