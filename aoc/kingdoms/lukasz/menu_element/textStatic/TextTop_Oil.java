/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*    */ 
/*    */ public class TextTop_Oil extends TextTop {
/*  8 */   private int lastValuePerMonth = Integer.MIN_VALUE;
/*    */   
/*    */   public TextTop_Oil(int paramInt1, String paramString1, String paramString2, int paramInt2, int paramInt3) {
/* 11 */     super(paramInt1, paramString1, paramString2, paramInt2, paramInt3);
/*    */   }
/*    */   
/*    */   public String getTextToDraw() {
/* 15 */     int i = Game.player.iCivID;
/* 16 */     int j = LeagueOilManager.getOil(i);
/* 17 */     if (this.lastValue != j) {
/* 18 */       setText(CFG.getNumberWithSpaces("" + j) + "L");
/* 19 */       this.lastValue = j;
/*    */     } 
/*    */     
/* 22 */     int k = LeagueOilManager.getMonthlyOilTotal(i);
/* 23 */     if (this.lastValuePerMonth != k) {
/* 24 */       setText2(((k > 0) ? "+" : "") + k + "L");
/* 25 */       this.lastValuePerMonth = k;
/*    */     } 
/*    */     
/* 28 */     return super.getTextToDraw();
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextTop_Oil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */