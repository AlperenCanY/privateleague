/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.EventsManager;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_RunEvent
/*    */   extends EventOutcome {
/*    */   public String eventID;
/*    */   
/*    */   public EventOutcome_RunEvent(String eventID) {
/* 13 */     this.eventID = eventID;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 19 */       EventsManager.runEvent.add(this.eventID);
/* 20 */     } catch (Exception ex) {
/* 21 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 27 */     return Game.lang.get("Event");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 32 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 37 */     return Images.time;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_RunEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */