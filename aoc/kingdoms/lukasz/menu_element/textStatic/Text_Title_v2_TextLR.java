/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Text_Title_v2_TextLR
/*    */   extends Text_Title_v2
/*    */ {
/*    */   public String sTextRight;
/*    */   public int iTextRightWidth;
/*    */   
/*    */   public Text_Title_v2_TextLR(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, String sTextRight) {
/* 15 */     super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*    */     
/* 17 */     this.sTextRight = sTextRight;
/*    */     
/* 19 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sTextRight);
/* 20 */     this.iTextRightWidth = (int)Renderer.glyphLayout.width;
/*    */   }
/*    */   
/*    */   public Text_Title_v2_TextLR(String sText, String sTextRight, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 24 */     super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*    */     
/* 26 */     this.sTextRight = sTextRight;
/*    */     
/* 28 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sTextRight);
/* 29 */     this.iTextRightWidth = (int)Renderer.glyphLayout.width;
/*    */   }
/*    */   
/*    */   public Text_Title_v2_TextLR(String sText, int nFontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, String sTextRight) {
/* 33 */     super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/* 34 */     this.fontID = nFontID;
/*    */     
/* 36 */     this.sTextRight = sTextRight;
/*    */     
/* 38 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sTextRight);
/* 39 */     this.iTextRightWidth = (int)Renderer.glyphLayout.width;
/*    */   }
/*    */ 
/*    */   
/*    */   public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 44 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sTextRight, getPosX() + getWidth() - this.textPosition.getTextPosition() - this.iTextRightWidth + iTranslateX, getPosY() + (getHeight() - getTextHeight()) / 2 + iTranslateY, getColor2(isActive));
/*    */     
/* 46 */     super.drawText(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*    */   }
/*    */   
/*    */   protected Color getColor2(boolean isActive) {
/* 50 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Title_v2_TextLR.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */