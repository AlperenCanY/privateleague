/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*    */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonGame2Sparks_Hovered
/*    */   extends ButtonGame2
/*    */ {
/*    */   public ButtonGame2Sparks_Hovered(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/* 12 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable);
/*    */   }
/*    */   
/*    */   public ButtonGame2Sparks_Hovered(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, int nHeight) {
/* 16 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable, nHeight);
/*    */   }
/*    */   
/*    */   public ButtonGame2Sparks_Hovered(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean checkBox) {
/* 20 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable, checkBox);
/*    */   }
/*    */ 
/*    */   
/*    */   public void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 25 */     super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*    */     
/* 27 */     if (getIsHovered() || isActive) {
/* 28 */       oSB.setColor(MainMenu.sparksColors);
/* 29 */       MenuManager.sparksAnimationHover.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 30 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonGame2Sparks_Hovered.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */