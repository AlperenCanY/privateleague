/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ public class EventOutcome_Province_Manpower
/*    */   extends EventOutcome {
/*    */   public float value;
/*    */   
/*    */   public EventOutcome_Province_Manpower(float value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateProvince(int iProvinceID) {
/*    */     try {
/* 19 */       Game.getProvince(iProvinceID).setManpower(Game.getProvince(iProvinceID).getManpower() + this.value);
/* 20 */       Game.gameThreadTurns.addCivUpdateMaxManpower(Game.getProvince(iProvinceID).getCivID());
/* 21 */     } catch (Exception ex) {
/* 22 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 28 */     return Game.lang.get("LocalManpower") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 33 */     return ((this.value > 0.0F) ? "+" : "") + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/*    */     try {
/* 39 */       return Game.getProvince((Game.getCiv(Game.player.iCivID)).eventProvinceID).getProvinceName();
/* 40 */     } catch (Exception ex) {
/* 41 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 44 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getImage() {
/* 49 */     return Game_Calendar.IMG_MANPOWER;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Manpower.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */