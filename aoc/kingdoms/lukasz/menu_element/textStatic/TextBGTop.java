/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class TextBGTop
/*    */   extends Button
/*    */ {
/*    */   public TextBGTop(String sText, int textPos, int iPosX, int iPosY, int nHeight) {
/* 15 */     init(sText, CFG.FONT_REGULAR_SMALL, textPos, iPosX, iPosY, 20, nHeight, true, true, false, false);
/*    */     
/* 17 */     setWidth(getTextWidth() + CFG.PADDING * 4);
/*    */   }
/*    */   
/*    */   public TextBGTop(String sText, int textPos, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 21 */     init(sText, CFG.FONT_REGULAR_SMALL, textPos, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 23 */     int tWMax = 0;
/* 24 */     while (this.iTextWidth > nWidth - CFG.PADDING * 2 && getText().length() > 5 && ++tWMax < 100) {
/* 25 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 31 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 32 */     Renderer.drawBoxTOP(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 33 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 38 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextBGTop.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */