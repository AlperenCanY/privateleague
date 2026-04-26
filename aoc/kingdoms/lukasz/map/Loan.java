/*    */ package aoc.kingdoms.lukasz.map;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*    */ 
/*    */ public class Loan
/*    */ {
/*    */   public float fLoanValue;
/*    */   public float fInterestPerMonth;
/*    */   public int iExpires_TurnID;
/*    */   
/*    */   public Loan(float fLoanValue) {
/* 14 */     this.fLoanValue = fLoanValue;
/* 15 */     this.iExpires_TurnID = Game_Calendar.TURN_ID + Game.getLoanExpires();
/*    */     
/* 17 */     this.fInterestPerMonth = Game.getLoanMonthlyExpenses(fLoanValue);
/*    */   }
/*    */   
/*    */   public Loan(SaveGameManager.Save_Civ_Loan nLoan) {
/* 21 */     this.fLoanValue = nLoan.l;
/* 22 */     this.iExpires_TurnID = nLoan.e;
/*    */     
/* 24 */     this.fInterestPerMonth = nLoan.n;
/*    */   }
/*    */   
/*    */   public float getLoanValueLeft() {
/* 28 */     return this.fLoanValue * (1.0F - Math.min(1.0F, (this.iExpires_TurnID - Game_Calendar.TURN_ID) / Game.getLoanExpires()));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\Loan.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */