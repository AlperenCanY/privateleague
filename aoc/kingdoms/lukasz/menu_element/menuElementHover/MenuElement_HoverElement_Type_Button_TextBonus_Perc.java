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
/*    */ public class MenuElement_HoverElement_Type_Button_TextBonus_Perc
/*    */   extends MenuElement_HoverElement_Type_Button_TextBonus
/*    */ {
/*    */   public float perc;
/*    */   
/*    */   public MenuElement_HoverElement_Type_Button_TextBonus_Perc(String sText, String sText2, int imageID, int fontID, Color nColorBonus, float perc) {
/* 18 */     super(sText, sText2, imageID, fontID, nColorBonus);
/* 19 */     this.perc = Math.max(0.05F, Math.min(1.0F, perc));
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_Button_TextBonus_Perc(String sText, String sText2, int imageID, int fontID, int fontID2, Color nColorBonus, float perc) {
/* 23 */     super(sText, sText2, imageID, fontID, fontID2, nColorBonus);
/* 24 */     this.perc = Math.max(0.05F, Math.min(1.0F, perc));
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_Button_TextBonus_Perc(String sText, String sText2, int imageID, int fontID, int fontID2, Color nColorLeft, Color nColorBonus, float perc) {
/* 28 */     super(sText, sText2, imageID, fontID, fontID2, nColorLeft, nColorBonus);
/* 29 */     this.perc = Math.max(0.05F, Math.min(1.0F, perc));
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 34 */     nPosY += getPaddingY();
/*    */     
/* 36 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F * nAlpha));
/* 37 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX, nPosY, iMaxWidth, getHeight2(), 1.0F * nAlpha);
/* 38 */     oSB.setColor(Color.WHITE);
/*    */     
/* 40 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.35F * nAlpha));
/* 41 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2(), 1.0F * nAlpha);
/* 42 */     oSB.setColor(Color.WHITE);
/*    */     
/* 44 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F * nAlpha));
/* 45 */     Images.gradientFull.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2());
/*    */     
/* 47 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F * nAlpha));
/* 48 */     Images.gradientXY.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2());
/*    */     
/* 50 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 51 */     Images.gradientFull.draw(oSB, nPosX, nPosY + getHeight2() - 1, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 52 */     Images.gradientFull.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*    */     
/* 54 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F * nAlpha));
/* 55 */     Images.gradientFull.draw(oSB, nPosX, nPosY + getHeight2() - 2, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 56 */     Images.gradientFull.draw(oSB, nPosX, nPosY + 1, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*    */     
/* 58 */     oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.25F));
/* 59 */     Renderer.drawBoxProgress(oSB, Images.statsRectBG, nPosX, nPosY, (int)(iMaxWidth * this.perc), getHeight2(), (int)(iMaxWidth * this.perc));
/*    */ 
/*    */ 
/*    */     
/* 63 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/*    */     
/* 65 */     ImageManager.getImage(this.imageID).draw(oSB, nPosX + (this.maxIconWidth + CFG.PADDING * 2) / 2 - this.iconWidth / 2, nPosY + (getHeight2() - this.iconHeight) / 2, this.iconWidth, this.iconHeight);
/*    */     
/* 67 */     Renderer.drawText(oSB, this.fontID, this.sText, nPosX + this.maxIconWidth + CFG.PADDING * 4, nPosY + (getHeight2() - this.iTextHeight) / 2, new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
/* 68 */     Renderer.drawText(oSB, this.fontID2, this.sText2, nPosX + this.maxIconWidth + this.iTextWidth + CFG.PADDING * 4, nPosY + (getHeight2() - this.iTextHeight) / 2, new Color(this.oColorBonus.r, this.oColorBonus.g, this.oColorBonus.b, nAlpha));
/*    */     
/* 70 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Button_TextBonus_Perc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */