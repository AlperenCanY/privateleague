/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class TextTop_Ships extends TextTop {
/*    */   public TextTop_Ships(int paramInt1, String paramString1, String paramString2, int paramInt2, int paramInt3) {
/*  7 */     super(paramInt1, paramString1, paramString2, paramInt2, paramInt3);
/*  8 */     setText("");
/*  9 */     setText2("");
/* 10 */     setWidthOfButton();
/*    */   }
/*    */   
/*    */   public String getTextToDraw() {
/* 14 */     return "";
/*    */   }
/*    */   
/*    */   public boolean getIsActiveButton() {
/* 18 */     return Game.menuManager.getVisibleInGame_RecruitArmy();
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextTop_Ships.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */