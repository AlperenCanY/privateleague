/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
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
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_TextTitleCenter
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   private String sText;
/*    */   private int iTextWidth;
/*    */   private Color oColor;
/* 19 */   private int fontID = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitleCenter(String sText) {
/* 24 */     init(sText, 0, Colors.HOVER_LEFT);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitleCenter(String sText, int fontID) {
/* 28 */     init(sText, fontID, Colors.HOVER_LEFT);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitleCenter(String sText, Color nColor) {
/* 32 */     init(sText, 0, nColor);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitleCenter(String sText, int fontID, Color nColor) {
/* 36 */     init(sText, fontID, nColor);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void init(String sText, int nFontID, Color oColor) {
/* 42 */     this.sText = sText;
/* 43 */     this.oColor = oColor;
/* 44 */     this.fontID = nFontID;
/*    */     
/* 46 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/* 47 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 54 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.275F * nAlpha));
/* 55 */     Images.statsBG.draw2(oSB, nPosX - CFG.PADDING, nPosY, iMaxWidth + CFG.PADDING * 2 - Images.statsBG2.getWidth(), getHeight() + CFG.PADDING * 2);
/* 56 */     Images.statsBG2.draw2(oSB, nPosX - CFG.PADDING + iMaxWidth - Images.statsBG2.getWidth() + CFG.PADDING * 2, nPosY, Images.statsBG2.getWidth(), getHeight() + CFG.PADDING * 2, true, false);
/* 57 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.5F * nAlpha));
/* 58 */     Images.gradientXY.draw(oSB, nPosX, nPosY, iMaxWidth, getHeight() + CFG.PADDING * 2);
/* 59 */     oSB.setColor(Color.WHITE);
/*    */     
/* 61 */     Renderer.drawText(oSB, this.fontID, this.sText, nPosX + iMaxWidth / 2 - this.iTextWidth / 2, nPosY + CFG.PADDING * 2, new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 66 */     return this.iTextWidth;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 71 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_TextTitleCenter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */