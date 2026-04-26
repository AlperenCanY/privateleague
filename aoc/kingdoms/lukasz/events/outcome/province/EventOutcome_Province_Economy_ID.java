/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ public class EventOutcome_Province_Economy_ID
/*    */   extends EventOutcome {
/*    */   public int provID;
/*    */   public float value;
/*    */   
/*    */   public EventOutcome_Province_Economy_ID(int provID, float value) {
/* 14 */     this.provID = provID;
/* 15 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateProvince(int iProvinceID) {
/*    */     try {
/* 21 */       Game.getProvince(this.provID).setEconomy(Game.getProvince(this.provID).getEconomy() + this.value);
/*    */       
/* 23 */       Game.getProvince(this.provID).updateAfterEconomyChange();
/* 24 */       Game.getCiv(Game.getProvince(this.provID).getCivID()).updateTotalIncomePerMonth();
/* 25 */     } catch (Exception ex) {
/* 26 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 32 */     return Game.lang.get("Economy") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 37 */     return ((this.value > 0.0F) ? "+" : "") + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/*    */     try {
/* 43 */       return Game.getProvince(this.provID).getProvinceName();
/* 44 */     } catch (Exception ex) {
/* 45 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 48 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getImage() {
/* 53 */     return Game_Calendar.IMG_ECONOMY;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Economy_ID.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */