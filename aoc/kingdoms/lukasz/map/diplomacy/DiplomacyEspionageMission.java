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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\diplomacy\DiplomacyEspionageMission.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */