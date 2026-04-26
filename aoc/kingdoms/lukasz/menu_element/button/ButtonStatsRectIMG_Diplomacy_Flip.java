/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonStatsRectIMG_Diplomacy_Flip
/*    */   extends ButtonStatsRectIMG_Active
/*    */ {
/*    */   public ButtonStatsRectIMG_Diplomacy_Flip(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id) {
/* 15 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth + CFG.PADDING, id, CFG.FONT_REGULAR);
/*    */     
/* 17 */     this.iconWidth = ImageManager.getImage(imageID).getWidth();
/* 18 */     this.iconHeight = ImageManager.getImage(imageID).getHeight();
/*    */   }
/*    */   
/*    */   public ButtonStatsRectIMG_Diplomacy_Flip(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id, int fontID) {
/* 22 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth + CFG.PADDING, id, fontID);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 27 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 28 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 29 */     oSB.setColor(Color.WHITE);
/*    */     
/* 31 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/* 32 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getWidth() - CFG.PADDING * 2 + this.maxIconWidth + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight(), 1.0F);
/* 33 */     oSB.setColor(Color.WHITE);
/*    */     
/* 35 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.25F));
/* 36 */     Images.gradientFull.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 + this.maxIconWidth + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight());
/*    */     
/* 38 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.15F));
/* 39 */     Images.gradientXY.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 + this.maxIconWidth + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight());
/*    */     
/* 41 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 42 */     Images.gradientFull.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 + this.maxIconWidth + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 43 */     Images.gradientFull.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 + this.maxIconWidth + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*    */     
/* 45 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/* 46 */     Images.gradientFull.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 + this.maxIconWidth + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 47 */     Images.gradientFull.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 + this.maxIconWidth + iTranslateX, getPosY() + 1 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*    */     
/* 49 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 54 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 + this.maxIconWidth + (this.maxIconWidth + CFG.PADDING * 2) / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*    */     
/* 56 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + (getWidth() - CFG.PADDING * 2 + this.maxIconWidth) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 60 */     if (isActive) {
/* 61 */       return Colors.BUTTON_TEXT_ACTIVE;
/*    */     }
/* 63 */     if (getIsHovered()) {
/* 64 */       return Colors.BUTTON_TEXT_HOVERED;
/*    */     }
/*    */     
/* 67 */     return getClickable() ? Colors.BUTTON_TEXT : Colors.BUTTON_TEXT_DISABLED;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Diplomacy_Flip.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */