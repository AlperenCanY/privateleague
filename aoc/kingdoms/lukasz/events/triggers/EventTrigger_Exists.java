/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class EventTrigger_Exists
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public String value;
/*    */   
/*    */   public EventTrigger_Exists(String value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 18 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 19 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && Game.getCiv(i).getCivTag().indexOf(this.value) >= 0 && 
/* 20 */           Game.getCiv(i).getCivTag().equals(this.value)) {
/* 21 */           return true;
/*    */         }
/*    */       }
/*    */     
/* 25 */     } catch (Exception ex) {
/* 26 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/* 29 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 34 */     return Game.lang.get("CivilizationExist") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 39 */     return "" + Game.lang.getCiv(this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 44 */     return "";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_Exists.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */