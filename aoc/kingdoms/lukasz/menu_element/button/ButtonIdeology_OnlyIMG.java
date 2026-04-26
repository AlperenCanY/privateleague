/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonIdeology_OnlyIMG
/*    */   extends Button
/*    */ {
/*    */   public int ideologyID;
/*    */   public int imgWidth;
/*    */   public int imgHeight;
/*    */   
/*    */   public ButtonIdeology_OnlyIMG(int ideologyID, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 21 */     this.ideologyID = ideologyID;
/*    */     
/* 23 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, iWidth, iHeight, true, true, false, false);
/*    */     
/* 25 */     if (ImageManager.getImage(Images.population).getHeight() < ((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getHeight()) {
/* 26 */       float fScale = ImageManager.getImage(Images.population).getHeight() / ((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getHeight();
/* 27 */       this.imgWidth = (int)(((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getWidth() * fScale);
/* 28 */       this.imgHeight = (int)(((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getHeight() * fScale);
/*    */     } else {
/*    */       
/* 31 */       this.imgWidth = ((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getWidth();
/* 32 */       this.imgHeight = ((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getHeight();
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 38 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 39 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 40 */     oSB.setColor(Color.WHITE);
/*    */     
/* 42 */     if (getIsHovered() || isActive) {
/* 43 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 44 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 45 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 51 */     ((Image)Game.ideologiesManager.ideologiesImages.get(this.ideologyID)).draw(oSB, getPosX() + getWidth() / 2 - this.imgWidth / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.imgHeight / 2 + iTranslateY, this.imgWidth, this.imgHeight);
/*    */   }
/*    */   
/*    */   public static int getTextHeightBG() {
/* 55 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 59 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 64 */     this.menuElementHover = Game.ideologiesManager.getHoverIdeology(this.ideologyID, false, false);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonIdeology_OnlyIMG.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */