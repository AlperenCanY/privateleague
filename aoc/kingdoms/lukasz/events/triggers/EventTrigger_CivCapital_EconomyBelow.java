/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ public class EventTrigger_CivCapital_EconomyBelow
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public float value;
/*    */   
/*    */   public EventTrigger_CivCapital_EconomyBelow(float value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 19 */       if (Game.getCiv(iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getCivID() == iCivID) {
/* 20 */         return (Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getEconomyWithBonuses() < this.value);
/*    */       }
/* 22 */     } catch (Exception ex) {
/* 23 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/* 26 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 31 */     return Game.lang.get("Capital") + ", " + Game.lang.get("Economy") + " < ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 36 */     return "" + CFG.getPrecision2(this.value, 1);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 41 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2(Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getEconomyWithBonuses(), 1) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 46 */     return Game_Calendar.IMG_ECONOMY;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivCapital_EconomyBelow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */