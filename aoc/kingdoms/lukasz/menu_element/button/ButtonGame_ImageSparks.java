/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*    */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonGame_ImageSparks
/*    */   extends ButtonGame_Image
/*    */ {
/*    */   public ButtonGame_ImageSparks(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, int imageID) {
/* 12 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable, imageID);
/*    */   }
/*    */   
/*    */   public ButtonGame_ImageSparks(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, int nHeight, boolean isClickable, int imageID) {
/* 16 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, nHeight, isClickable, imageID);
/*    */   }
/*    */ 
/*    */   
/*    */   public void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 21 */     super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*    */     
/* 23 */     oSB.setColor(MainMenu.sparksColors);
/* 24 */     MenuManager.sparksAnimation.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 25 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonGame_ImageSparks.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */