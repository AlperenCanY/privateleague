/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonIdeology2
/*    */   extends Button
/*    */ {
/*    */   public int ideologyID;
/*    */   public int imgWidth;
/*    */   public int imgHeight;
/*    */   
/*    */   public ButtonIdeology2(int ideologyID, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 22 */     this.ideologyID = ideologyID;
/*    */     
/* 24 */     init((Game.ideologiesManager.getIdeology(ideologyID)).Name, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, iWidth, iHeight, true, true, false, false);
/*    */     
/* 26 */     if (ImageManager.getImage(Images.population).getHeight() < ((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getHeight()) {
/* 27 */       float fScale = ImageManager.getImage(Images.population).getHeight() / ((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getHeight();
/* 28 */       this.imgWidth = (int)(((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getWidth() * fScale);
/* 29 */       this.imgHeight = (int)(((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getHeight() * fScale);
/*    */     } else {
/*    */       
/* 32 */       this.imgWidth = ((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getWidth();
/* 33 */       this.imgHeight = ((Image)Game.ideologiesManager.ideologiesImages.get(ideologyID)).getHeight();
/*    */     } 
/*    */     
/* 36 */     int tWMax = 0;
/* 37 */     while (this.iTextWidth > getWidth() - CFG.PADDING && getText().length() > 5 && ++tWMax < 100) {
/* 38 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 44 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 45 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */ 
/*    */ 
/*    */     
/* 49 */     oSB.setColor(Color.WHITE);
/*    */     
/* 51 */     oSB.setColor(TextIcon2.getColor_gradientXY());
/* 52 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextHeightBG() + iTranslateY, getWidth(), getTextHeightBG());
/*    */     
/* 54 */     oSB.setColor(TextIcon2.getColor_gradientFull());
/* 55 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextHeightBG() + iTranslateY, getWidth(), 1);
/* 56 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 57 */     oSB.setColor(Color.WHITE);
/*    */     
/* 59 */     if (getIsHovered() || isActive) {
/* 60 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 61 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 62 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 68 */     ((Image)Game.ideologiesManager.ideologiesImages.get(this.ideologyID)).draw(oSB, getPosX() + getWidth() / 2 - this.imgWidth / 2 + iTranslateX, getPosY() + (getHeight() - getTextHeightBG()) / 2 - this.imgHeight / 2 + iTranslateY, this.imgWidth, this.imgHeight);
/*    */     
/* 70 */     Renderer.drawText(oSB, this.fontID, getText(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - CFG.TEXT_HEIGHT / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   public static int getTextHeightBG() {
/* 74 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 78 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 83 */     this.menuElementHover = Game.ideologiesManager.getHoverIdeology(this.ideologyID, false, false);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonIdeology2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */