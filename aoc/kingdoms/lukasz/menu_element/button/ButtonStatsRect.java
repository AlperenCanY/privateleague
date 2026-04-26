/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonStatsRect
/*    */   extends Button
/*    */ {
/*    */   public ButtonStatsRect(String sText, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 14 */     init(sText, CFG.FONT_REGULAR_SMALL, -1, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */   }
/*    */   
/*    */   public ButtonStatsRect(String sText, int iPosX, int iPosY, int nWidth, int nHeight, int fontID) {
/* 18 */     init(sText, fontID, -1, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 23 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 24 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 25 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 29 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 34 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */