/*    */ package aoc.kingdoms.lukasz.events.outcome.civilizationBonus;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_BonusInflation
/*    */   extends EventOutcome {
/*    */   public float value;
/*    */   
/*    */   public EventOutcome_BonusInflation(float value) {
/* 15 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 21 */       CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*    */       
/* 23 */       nCivBonus.Inflation = this.value / 100.0F;
/* 24 */       nCivBonus.TempTurnID = Game_Calendar.TURN_ID + bonus_duration * 365;
/*    */       
/* 26 */       Game.getCiv(iCivID).addCivilizationBonus_Temporary(nCivBonus);
/* 27 */     } catch (Exception ex) {
/* 28 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 34 */     return Game.lang.get("Inflation") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 39 */     return ((this.value > 0.0F) ? "+" : "") + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 44 */     return Images.inflation;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\civilizationBonus\EventOutcome_BonusInflation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */