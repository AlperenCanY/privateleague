/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Text_Desc_Simple
/*    */   extends Text_Desc
/*    */ {
/*    */   public Text_Desc_Simple(String sText, int iPosX, int iPosY, int iWidth) {
/* 16 */     super(sText, iPosX, iPosY, iWidth);
/*    */   }
/*    */   
/*    */   public Text_Desc_Simple(String sText, int iPosX, int iPosY, int iWidth, int fontID) {
/* 20 */     super(sText, iPosX, iPosY, iWidth, fontID);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 25 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 26 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 0.8F);
/*    */     
/* 28 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 29 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 0.8F);
/*    */     
/* 31 */     for (int i = 0; i < this.iLineSize; i++) {
/* 32 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sLines.get(i), getPosX() + getPadding() + iTranslateX, getPosY() + getPaddingY() + (this.iTextHeight + CFG.PADDING * 2) * i + iTranslateY, getColor(isActive));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 38 */     if (isActive) {
/* 39 */       return Colors.BUTTON_TEXT_ACTIVE;
/*    */     }
/* 41 */     if (getIsHovered()) {
/* 42 */       return Colors.BUTTON_TEXT_HOVERED;
/*    */     }
/*    */     
/* 45 */     return getClickable() ? Colors.BUTTON_TEXT_DESC_SIMPLE : Colors.BUTTON_TEXT_DISABLED;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Desc_Simple.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */