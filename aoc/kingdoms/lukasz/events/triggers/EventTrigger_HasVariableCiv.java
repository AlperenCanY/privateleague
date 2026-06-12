/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class EventTrigger_HasVariableCiv
/*    */   extends EventTrigger_Value {
/*    */   public String civTAG;
/*    */   public String value;
/*    */   
/*    */   public EventTrigger_HasVariableCiv(String civTAG, String value) {
/* 11 */     this.civTAG = civTAG;
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 17 */     int civID = Game.getCivID(this.civTAG);
/*    */     
/* 19 */     if (civID <= 0) {
/* 20 */       return false;
/*    */     }
/*    */     
/* 23 */     return (Game.getCiv(civID)).eventsDataVariables.hasVariable(this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 28 */     return Game.lang.getCiv(this.civTAG) + ", " + Game.lang.get("HasVariable") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 33 */     return "" + Game.lang.get(this.value).replace("_", " ");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 38 */     return "";
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_HasVariableCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */