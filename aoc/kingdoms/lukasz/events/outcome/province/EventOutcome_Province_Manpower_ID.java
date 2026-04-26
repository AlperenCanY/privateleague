/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ public class EventOutcome_Province_Manpower_ID
/*    */   extends EventOutcome {
/*    */   public int provID;
/*    */   public float value;
/*    */   
/*    */   public EventOutcome_Province_Manpower_ID(int provID, float value) {
/* 14 */     this.provID = provID;
/* 15 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateProvince(int iProvinceID) {
/*    */     try {
/* 21 */       Game.getProvince(this.provID).setManpower(Game.getProvince(this.provID).getManpower() + this.value);
/* 22 */       Game.gameThreadTurns.addCivUpdateMaxManpower(Game.getProvince(this.provID).getCivID());
/* 23 */     } catch (Exception ex) {
/* 24 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 30 */     return Game.lang.get("LocalManpower") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 35 */     return ((this.value > 0.0F) ? "+" : "") + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/*    */     try {
/* 41 */       return Game.getProvince(this.provID).getProvinceName();
/* 42 */     } catch (Exception ex) {
/* 43 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 46 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getImage() {
/* 51 */     return Game_Calendar.IMG_MANPOWER;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Manpower_ID.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */