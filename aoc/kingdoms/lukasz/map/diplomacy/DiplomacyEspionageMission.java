/*    */ package aoc.kingdoms.lukasz.map.diplomacy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DiplomacyEspionageMission
/*    */ {
/*    */   public int iCivID;
/*    */   public int iReportTurnID;
/*    */   public int iReportExpiresTurnID;
/*    */   
/*    */   public DiplomacyEspionageMission() {}
/*    */   
/*    */   public DiplomacyEspionageMission(int iCivID, int iReportTurnID) {
/* 18 */     this.iCivID = iCivID;
/* 19 */     this.iReportTurnID = iReportTurnID;
/* 20 */     this.iReportExpiresTurnID = iReportTurnID + GameValues.spy.SEND_SPY_REPORT_ACTIVE;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isActive() {
/* 26 */     return (Game_Calendar.TURN_ID >= this.iReportTurnID);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\diplomacy\DiplomacyEspionageMission.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */