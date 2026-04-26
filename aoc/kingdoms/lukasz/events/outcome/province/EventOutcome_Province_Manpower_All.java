/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ public class EventOutcome_Province_Manpower_All
/*    */   extends EventOutcome
/*    */ {
/*    */   public float value;
/*    */   
/*    */   public EventOutcome_Province_Manpower_All(float value) {
/* 14 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 20 */       for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 21 */         Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).setManpower(Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getManpower() + this.value);
/*    */       }
/*    */       
/* 24 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/* 25 */     } catch (Exception ex) {
/* 26 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 32 */     return Game.lang.get("LocalManpower") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 37 */     return ((this.value > 0.0F) ? "+" : "") + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/* 42 */     return Game.lang.get("AllProvinces");
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 47 */     return Game_Calendar.IMG_MANPOWER;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Manpower_All.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */