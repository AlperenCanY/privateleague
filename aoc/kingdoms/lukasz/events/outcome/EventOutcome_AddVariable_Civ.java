/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class EventOutcome_AddVariable_Civ
/*    */   extends EventOutcome {
/*    */   public String addToCiv;
/*    */   public String value;
/*    */   
/*    */   public EventOutcome_AddVariable_Civ(String addToCiv, String value) {
/* 12 */     this.addToCiv = addToCiv;
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 19 */       int toCivID = Game.getCivID(this.addToCiv);
/*    */       
/* 21 */       if (toCivID > 0) {
/* 22 */         (Game.getCiv(toCivID)).eventsDataVariables.addVariable(this.value);
/*    */       }
/* 24 */     } catch (Exception ex) {
/* 25 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AddVariable_Civ.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */