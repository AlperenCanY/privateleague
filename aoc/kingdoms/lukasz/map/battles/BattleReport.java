/*    */ package aoc.kingdoms.lukasz.map.battles;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BattleReport
/*    */ {
/*    */   public String key;
/*    */   public CivReport civReportLeft;
/*    */   public CivReport civReportRight;
/*    */   public float fWarScore;
/*    */   public boolean leftSideWon;
/*    */   public boolean playerWon;
/*    */   public int iProvinceID;
/*    */   public int iTurnID;
/*    */   
/*    */   public static class CivReport
/*    */   {
/*    */     public int iCivID;
/*    */     public int iSoldiers;
/*    */     public int iCasualties;
/*    */     public int iRetreated;
/*    */     
/*    */     public CivReport(int iCivID, int iSoldiers, int iCasualties, int iRetreated) {
/* 29 */       this.iCivID = iCivID;
/*    */       
/* 31 */       this.iSoldiers = iSoldiers;
/* 32 */       this.iCasualties = iCasualties;
/* 33 */       this.iRetreated = iRetreated;
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public BattleReport(String key, int iProvinceID, float fWarScore, boolean leftSideWon, boolean playerWon, int iTurnID, CivReport civReportLeft, CivReport civReportRight) {
/* 40 */     this.key = key;
/*    */     
/* 42 */     this.iProvinceID = iProvinceID;
/* 43 */     this.fWarScore = fWarScore;
/* 44 */     this.leftSideWon = leftSideWon;
/* 45 */     this.playerWon = playerWon;
/*    */     
/* 47 */     this.civReportLeft = civReportLeft;
/* 48 */     this.civReportRight = civReportRight;
/*    */     
/* 50 */     this.iTurnID = iTurnID;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\battles\BattleReport.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */