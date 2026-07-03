/*    */ package aoc.kingdoms.lukasz.jakowski.Player.More;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class PlayerStats2
/*    */ {
/* 10 */   public List<Integer> income = new ArrayList<>();
/* 11 */   public List<Integer> balance = new ArrayList<>();
/*    */ 
/*    */ 
/*    */   
/*    */   public void addIncome() {
/* 16 */     this.income.add(Integer.valueOf((int)Math.ceil((((Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(Game.player.iCivID)).civBonuses.MonthlyIncome) * 100.0F))));
/*    */   }
/*    */   
/*    */   public void addBalance() {
/* 20 */     this.balance.add(Integer.valueOf((int)Math.ceil((((Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(Game.player.iCivID)).civBonuses.MonthlyIncome - (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth) * 100.0F))));
/*    */   }
/*    */   
/*    */   public final void updateData() {
/* 24 */     addIncome();
/* 25 */     addBalance();
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Player\More\PlayerStats2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */