/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class EventTrigger_HasVariable
/*    */   extends EventTrigger_Value {
/*    */   public String value;
/*    */   
/*    */   public EventTrigger_HasVariable(String value) {
/* 10 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 15 */     return (Game.getCiv(iCivID)).eventsDataVariables.hasVariable(this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 20 */     return Game.lang.get("HasVariable") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 25 */     return "" + Game.lang.get(this.value).replace("_", " ");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 30 */     return "";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_HasVariable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */