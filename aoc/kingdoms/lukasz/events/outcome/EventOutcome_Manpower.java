/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ public class EventOutcome_Manpower
/*    */   extends EventOutcome {
/*    */   public int value;
/*    */   
/*    */   public EventOutcome_Manpower(int value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 18 */       Game.getCiv(iCivID).setManpower((Game.getCiv(iCivID)).fManpower + this.value);
/* 19 */     } catch (Exception ex) {
/* 20 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 26 */     return Game.lang.get("Manpower") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 31 */     return ((this.value > 0) ? "+" : "") + CFG.getPrecision2(this.value, 1);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 36 */     return Game_Calendar.IMG_MANPOWER;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_Manpower.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */