/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class EventTrigger_IsNotPlayer
/*    */   extends EventTrigger_Value {
/*    */   public String value;
/*    */   
/*    */   public EventTrigger_IsNotPlayer(String value) {
/* 11 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 17 */       return (Game.player.iCivID != Game.getCivID(this.value));
/* 18 */     } catch (Exception ex) {
/* 19 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 22 */       return false;
/*    */     } 
/*    */   }
/*    */   
/*    */   public String getText() {
/* 27 */     return Game.lang.get("NOT") + ", " + Game.lang.get("Player") + " -> ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 32 */     return "" + Game.lang.getCiv(this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 37 */     return "";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_IsNotPlayer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */