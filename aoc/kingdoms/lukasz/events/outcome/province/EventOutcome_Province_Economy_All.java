/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ public class EventOutcome_Province_Economy_All
/*    */   extends EventOutcome
/*    */ {
/*    */   public float value;
/*    */   
/*    */   public EventOutcome_Province_Economy_All(float value) {
/* 14 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 20 */       for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 21 */         Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).setEconomy(Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getEconomy() + this.value);
/*    */         
/* 23 */         Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).updateAfterEconomyChange();
/*    */       } 
/*    */       
/* 26 */       Game.getCiv(iCivID).updateTotalIncomePerMonth();
/* 27 */     } catch (Exception ex) {
/* 28 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 34 */     return Game.lang.get("Economy") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 39 */     return ((this.value > 0.0F) ? "+" : "") + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/* 44 */     return Game.lang.get("AllProvinces");
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 49 */     return Game_Calendar.IMG_ECONOMY;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Economy_All.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */