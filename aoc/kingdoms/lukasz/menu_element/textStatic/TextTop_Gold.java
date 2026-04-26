/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class TextTop_Gold
/*    */   extends TextTop {
/*  8 */   public float lastValuePerMonth = -997654.3F;
/*    */   
/*    */   public TextTop_Gold(int imageID, String sText, String sText2, int iPosX, int iPosY) {
/* 11 */     super(imageID, sText, sText2, iPosX, iPosY);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 16 */     if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fGold) {
/* 17 */       if ((Game.getCiv(Game.player.iCivID)).fGold >= 100000.0F) {
/* 18 */         setText("" + CFG.getShortNumber((int)Math.floor((Game.getCiv(Game.player.iCivID)).fGold)));
/*    */       } else {
/*    */         
/* 21 */         setText("" + (int)Math.floor((Game.getCiv(Game.player.iCivID)).fGold));
/*    */       } 
/*    */       
/* 24 */       this.lastValue = (Game.getCiv(Game.player.iCivID)).fGold;
/*    */     } 
/*    */     
/* 27 */     if (this.lastValuePerMonth != (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(Game.player.iCivID)).civBonuses.MonthlyIncome - (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth) {
/* 28 */       float fGold = (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(Game.player.iCivID)).civBonuses.MonthlyIncome - (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth;
/*    */       
/* 30 */       if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getMaxAmountOfGold(Game.player.iCivID)) {
/* 31 */         setText2("---");
/*    */       } else {
/*    */         
/* 34 */         setText2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, (Math.abs(fGold) < 10.0F) ? 100 : ((Math.abs(fGold) < 100.0F) ? 10 : 1)));
/*    */       } 
/*    */       
/* 37 */       this.lastValuePerMonth = fGold;
/*    */     } 
/*    */     
/* 40 */     return super.getTextToDraw();
/*    */   }
/*    */   
/*    */   public boolean getIsActiveButton() {
/* 44 */     return Game.menuManager.getVisibleInGame_Budget();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextTop_Gold.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */