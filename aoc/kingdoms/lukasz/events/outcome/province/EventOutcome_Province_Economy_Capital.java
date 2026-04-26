/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ public class EventOutcome_Province_Economy_Capital
/*    */   extends EventOutcome
/*    */ {
/*    */   public float value;
/*    */   
/*    */   public EventOutcome_Province_Economy_Capital(float value) {
/* 14 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 20 */       Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).setEconomy(Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getEconomy() + this.value);
/*    */       
/* 22 */       Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).updateAfterEconomyChange();
/* 23 */       Game.getCiv(iCivID).updateTotalIncomePerMonth();
/* 24 */     } catch (Exception ex) {
/* 25 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 31 */     return Game.lang.get("Economy") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 36 */     return ((this.value > 0.0F) ? "+" : "") + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/*    */     try {
/* 42 */       return Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getProvinceName();
/* 43 */     } catch (Exception ex) {
/* 44 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 47 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getImage() {
/* 52 */     return Game_Calendar.IMG_ECONOMY;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Economy_Capital.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */