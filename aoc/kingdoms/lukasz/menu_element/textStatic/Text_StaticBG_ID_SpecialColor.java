/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class Text_StaticBG_ID_SpecialColor
/*    */   extends Text_StaticBG_ID_Special
/*    */ {
/*    */   public Color textColor;
/*    */   public String sText2;
/*    */   public int iTextWidth2;
/*    */   
/*    */   public Text_StaticBG_ID_SpecialColor(String sText, String sText2, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id, Color nColor) {
/* 17 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight, id);
/*    */     
/* 19 */     this.textColor = nColor;
/* 20 */     this.id = id;
/*    */     
/* 22 */     this.sText2 = sText2;
/*    */     
/* 24 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID), sText2);
/* 25 */     this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 30 */     return this.textColor;
/*    */   }
/*    */ 
/*    */   
/*    */   public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 35 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*    */     
/* 37 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText2, getPosX() + getWidth() - this.iTextWidth2 - this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_ID_SpecialColor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */