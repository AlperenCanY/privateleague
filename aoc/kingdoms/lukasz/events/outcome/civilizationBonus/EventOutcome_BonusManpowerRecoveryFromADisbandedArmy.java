/*    */ package aoc.kingdoms.lukasz.events.outcome.civilizationBonus;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;
/*    */ 
/*    */ public class EventOutcome_BonusManpowerRecoveryFromADisbandedArmy
/*    */   extends EventOutcome {
/*    */   public float value;
/*    */   
/*    */   public EventOutcome_BonusManpowerRecoveryFromADisbandedArmy(float value) {
/* 14 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 20 */       CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*    */       
/* 22 */       nCivBonus.ManpowerRecoveryFromADisbandedArmy = this.value / 100.0F;
/* 23 */       nCivBonus.TempTurnID = Game_Calendar.TURN_ID + bonus_duration * 365;
/*    */       
/* 25 */       Game.getCiv(iCivID).addCivilizationBonus_Temporary(nCivBonus);
/* 26 */     } catch (Exception ex) {
/* 27 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 33 */     return Game.lang.get("ManpowerRecoveryFromADisbandedArmy") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 38 */     return ((this.value > 0.0F) ? "+" : "") + CFG.getPrecision2(this.value, 100) + "%";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/* 43 */     return Game.lang.get("YearsX", bonus_duration);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 48 */     return Game_Calendar.IMG_MANPOWER_DISBAND;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\civilizationBonus\EventOutcome_BonusManpowerRecoveryFromADisbandedArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */