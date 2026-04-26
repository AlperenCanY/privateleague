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
/*    */ public class MenuElement_HoverElement_Type_TextTitle
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   private String sText;
/*    */   private int iTextWidth;
/*    */   private Color oColor;
/* 17 */   private int fontID = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitle(String sText) {
/* 22 */     init(sText, 0, Colors.HOVER_LEFT);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitle(String sText, int fontID) {
/* 26 */     init(sText, fontID, Colors.HOVER_LEFT);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitle(String sText, Color nColor) {
/* 30 */     init(sText, 0, nColor);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitle(String sText, int fontID, Color nColor) {
/* 34 */     init(sText, fontID, nColor);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void init(String sText, int nFontID, Color oColor) {
/* 40 */     this.sText = sText;
/* 41 */     this.oColor = oColor;
/* 42 */     this.fontID = nFontID;
/*    */     
/* 44 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/* 45 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 52 */     Renderer.drawText(oSB, this.fontID, this.sText, nPosX, nPosY + CFG.PADDING * 2, new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 57 */     return this.iTextWidth;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 62 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_TextTitle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */