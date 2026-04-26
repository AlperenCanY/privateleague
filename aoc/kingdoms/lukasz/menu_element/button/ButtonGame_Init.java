/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class ButtonGame_Init
/*    */   extends ButtonGame
/*    */ {
/* 13 */   public static long INIT_TIME = 0L;
/*    */   public static final float INIT_ANIMATION_TIME = 750.0F;
/*    */   
/*    */   public ButtonGame_Init(String sText, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 17 */     super(sText, iPosX, iPosY, nWidth, nHeight);
/* 18 */     INIT_TIME = CFG.currentTimeMillis;
/*    */   }
/*    */   
/*    */   public ButtonGame_Init(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/* 22 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable);
/* 23 */     INIT_TIME = CFG.currentTimeMillis;
/*    */   }
/*    */   
/*    */   public ButtonGame_Init(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, int nHeight, boolean isClickable) {
/* 27 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, nHeight, isClickable);
/* 28 */     INIT_TIME = CFG.currentTimeMillis;
/*    */   }
/*    */   
/*    */   public ButtonGame_Init(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean checkBox) {
/* 32 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable, checkBox);
/* 33 */     INIT_TIME = CFG.currentTimeMillis;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 40 */     super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*    */     
/* 42 */     float fAlpha = 1.0F - (float)(CFG.currentTimeMillis - INIT_TIME) / 750.0F;
/*    */     
/* 44 */     if (fAlpha > 0.0F) {
/* 45 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, fAlpha));
/* 46 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + 2 + iTranslateY, getWidth(), getHeight() - 4, false, true);
/*    */       
/* 48 */       Images.gradientFull.draw(oSB, getPosX() + (int)(getWidth() * (1.0F - fAlpha)) / 2 + iTranslateX, getPosY() + 2 + iTranslateY, (int)(getWidth() * fAlpha), getHeight() - 4);
/* 49 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonGame_Init.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */