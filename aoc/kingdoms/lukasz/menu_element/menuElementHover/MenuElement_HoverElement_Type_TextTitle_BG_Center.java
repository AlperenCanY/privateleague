/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_TextTitle_BG_Center
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   private String sText;
/*    */   private int iTextWidth;
/*    */   private Color oColor;
/* 19 */   private int fontID = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitle_BG_Center(String sText) {
/* 24 */     init(sText, 0, Colors.HOVER_LEFT);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitle_BG_Center(String sText, int fontID) {
/* 28 */     init(sText, fontID, Colors.HOVER_LEFT);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitle_BG_Center(String sText, Color nColor) {
/* 32 */     init(sText, 0, nColor);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_TextTitle_BG_Center(String sText, int fontID, Color nColor) {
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
/* 54 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F * nAlpha));
/* 55 */     Images.pix.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2() + CFG.PADDING * 2);
/* 56 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F * nAlpha));
/* 57 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2() + CFG.PADDING * 2);
/* 58 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F * nAlpha));
/* 59 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2() + CFG.PADDING * 2);
/*    */     
/* 61 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F * nAlpha));
/* 62 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING * 2);
/*    */     
/* 64 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F * nAlpha));
/* 65 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/* 66 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() + CFG.PADDING * 2 - 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*    */     
/* 68 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F * nAlpha));
/* 69 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/* 70 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() + CFG.PADDING * 2 - 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*    */     
/* 72 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.15F * nAlpha));
/* 73 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() + CFG.PADDING * 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING);
/* 74 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() + CFG.PADDING * 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING, false, true);
/*    */     
/* 76 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY - CFG.PADDING, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING, false, true);
/* 77 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY - CFG.PADDING, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING, false, true);
/*    */     
/* 79 */     oSB.setColor(Color.WHITE);
/*    */     
/* 81 */     Renderer.drawText(oSB, this.fontID, this.sText, nPosX + iMaxWidth / 2 - this.iTextWidth / 2, nPosY + CFG.PADDING * 2 + CFG.PADDING / 2, new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 86 */     return this.iTextWidth;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 91 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 5;
/*    */   }
/*    */   
/*    */   public int getHeight2() {
/* 95 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_TextTitle_BG_Center.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */