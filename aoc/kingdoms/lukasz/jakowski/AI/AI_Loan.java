/*    */ package aoc.kingdoms.lukasz.jakowski.AI;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class AI_Loan
/*    */ {
/*    */   public static boolean canTakeLoan(int civID) {
/*  8 */     return ((Game.getCiv(civID)).iLoansSize < Game.aiValues.LOANS_LIMIT);
/*    */   }
/*    */   
/*    */   public static boolean takeLoan_Chance(int civID, int chance) {
/* 12 */     if (Game.oR.nextInt(100) < chance) {
/* 13 */       return takeLoan(civID);
/*    */     }
/*    */     
/* 16 */     return false;
/*    */   }
/*    */   
/*    */   public static boolean takeLoan(int civID) {
/* 20 */     if ((Game.getCiv(civID)).iLoansSize >= Game.getLoanMaxNumber(civID)) {
/* 21 */       return false;
/*    */     }
/*    */     
/* 24 */     if ((Game.getCiv(civID)).fGold > Game.aiValues.TAKE_LOAN_ONLY_IF_TREASURY_BELOW) {
/* 25 */       return false;
/*    */     }
/*    */     
/* 28 */     Game.getCiv(civID).takeLoan();
/*    */     
/* 30 */     Game.getCiv(civID).reduceInflation();
/*    */     
/* 32 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\AI_Loan.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */