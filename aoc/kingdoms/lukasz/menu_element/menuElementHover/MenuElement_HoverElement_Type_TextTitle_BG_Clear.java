/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_TextTitle_BG_Clear
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   private String sText;
/*    */   private int iTextWidth;
/*    */   private int iTextHeight;
/*    */   private Color oColor;
/* 18 */   private int fontID = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitle_BG_Clear(String sText) {
/* 23 */     init(sText, 0, Colors.HOVER_LEFT);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitle_BG_Clear(String sText, int fontID) {
/* 27 */     init(sText, fontID, Colors.HOVER_LEFT);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitle_BG_Clear(String sText, Color nColor) {
/* 31 */     init(sText, 0, nColor);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitle_BG_Clear(String sText, int fontID, Color nColor) {
/* 35 */     init(sText, fontID, nColor);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void init(String sText, int nFontID, Color oColor) {
/* 41 */     this.sText = sText;
/* 42 */     this.oColor = oColor;
/* 43 */     this.fontID = nFontID;
/*    */     
/* 45 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/* 46 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 47 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 54 */     Renderer.drawText(oSB, this.fontID, this.sText, nPosX, nPosY + getHeight() / 2 - this.iTextHeight / 2, new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 59 */     return this.iTextWidth;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 64 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 5;
/*    */   }
/*    */   
/*    */   public int getHeight2() {
/* 68 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_TextTitle_BG_Clear.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */