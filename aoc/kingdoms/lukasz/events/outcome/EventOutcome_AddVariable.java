/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class EventOutcome_AddVariable
/*    */   extends EventOutcome {
/*    */   public String value;
/*    */   
/*    */   public EventOutcome_AddVariable(String value) {
/* 11 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 17 */       (Game.getCiv(iCivID)).eventsDataVariables.addVariable(this.value);
/* 18 */     } catch (Exception ex) {
/* 19 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AddVariable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */