/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class TextIconScaled
/*    */   extends Button
/*    */ {
/*    */   public int imageID;
/*    */   public int imgWidth;
/*    */   public int imgHeight;
/*    */   
/*    */   public TextIconScaled(String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight) {
/* 21 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/* 22 */     this.imageID = imageID;
/*    */     
/* 24 */     if (ImageManager.getImage(imageID).getHeight() > getHeight() - getTextH() - CFG.PADDING * 2) {
/* 25 */       this.imgHeight = getHeight() - getTextH() - CFG.PADDING * 2;
/* 26 */       this.imgWidth = (int)(ImageManager.getImage(imageID).getWidth() * (getHeight() - getTextH() - CFG.PADDING * 2) / ImageManager.getImage(imageID).getHeight());
/*    */     } else {
/*    */       
/* 29 */       this.imgWidth = ImageManager.getImage(imageID).getWidth();
/* 30 */       this.imgHeight = ImageManager.getImage(imageID).getHeight();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 42 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 43 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 44 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 45 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/* 46 */     oSB.setColor(Color.WHITE);
/*    */     
/* 48 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - this.imgWidth / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - this.imgHeight / 2 + iTranslateY, this.imgWidth, this.imgHeight);
/*    */     
/* 50 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - getTextHeight() + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   public int getTextH() {
/* 54 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 59 */     return Colors.getColorTopStatsHover(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIconScaled.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */