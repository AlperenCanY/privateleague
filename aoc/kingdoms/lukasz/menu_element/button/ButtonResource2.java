/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class ButtonResource2
/*    */   extends Button
/*    */ {
/*    */   public int resourceID;
/*    */   public int imgWidth;
/*    */   public int imgHeight;
/*    */   
/*    */   public ButtonResource2(int resourceID, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 23 */     this.resourceID = resourceID;
/*    */     
/* 25 */     init(ResourcesManager.getResourceName(resourceID), CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, iWidth, iHeight, true, true, false, false);
/*    */     
/* 27 */     if (resourceID >= 0) {
/* 28 */       if (ImageManager.getImage(Images.population).getHeight() < ((Image)ResourcesManager.resourceImages.get(resourceID)).getHeight()) {
/* 29 */         float fScale = ImageManager.getImage(Images.population).getHeight() / ((Image)ResourcesManager.resourceImages.get(resourceID)).getHeight();
/* 30 */         this.imgWidth = (int)(((Image)ResourcesManager.resourceImages.get(resourceID)).getWidth() * fScale);
/* 31 */         this.imgHeight = (int)(((Image)ResourcesManager.resourceImages.get(resourceID)).getHeight() * fScale);
/*    */       } else {
/*    */         
/* 34 */         this.imgWidth = ((Image)ResourcesManager.resourceImages.get(resourceID)).getWidth();
/* 35 */         this.imgHeight = ((Image)ResourcesManager.resourceImages.get(resourceID)).getHeight();
/*    */       }
/*    */     
/*    */     }
/* 39 */     else if (ImageManager.getImage(Images.population).getHeight() < ImageManager.getImage(Images.resourceNone).getHeight()) {
/* 40 */       float fScale = ImageManager.getImage(Images.population).getHeight() / ImageManager.getImage(Images.resourceNone).getHeight();
/* 41 */       this.imgWidth = (int)(ImageManager.getImage(Images.resourceNone).getWidth() * fScale);
/* 42 */       this.imgHeight = (int)(ImageManager.getImage(Images.resourceNone).getHeight() * fScale);
/*    */     } else {
/*    */       
/* 45 */       this.imgWidth = ImageManager.getImage(Images.resourceNone).getWidth();
/* 46 */       this.imgHeight = ImageManager.getImage(Images.resourceNone).getHeight();
/*    */     } 
/*    */ 
/*    */     
/* 50 */     int tWMax = 0;
/* 51 */     while (this.iTextWidth > getWidth() - CFG.PADDING && getText().length() > 5 && ++tWMax < 100) {
/* 52 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 58 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 59 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */ 
/*    */ 
/*    */     
/* 63 */     oSB.setColor(Color.WHITE);
/*    */     
/* 65 */     oSB.setColor(TextIcon2.getColor_gradientXY());
/* 66 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextHeightBG() + iTranslateY, getWidth(), getTextHeightBG());
/*    */     
/* 68 */     oSB.setColor(TextIcon2.getColor_gradientFull());
/* 69 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextHeightBG() + iTranslateY, getWidth(), 1);
/* 70 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 71 */     oSB.setColor(Color.WHITE);
/*    */     
/* 73 */     if (getIsHovered() || isActive) {
/* 74 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 75 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 76 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 82 */     if (this.resourceID < 0) {
/* 83 */       ImageManager.getImage(Images.resourceNone).draw(oSB, getPosX() + getWidth() / 2 - this.imgWidth / 2 + iTranslateX, getPosY() + (getHeight() - getTextHeightBG()) / 2 - this.imgHeight / 2 + iTranslateY, this.imgWidth, this.imgHeight);
/*    */     } else {
/*    */       
/* 86 */       ((Image)ResourcesManager.resourceImages.get(this.resourceID)).draw(oSB, getPosX() + getWidth() / 2 - this.imgWidth / 2 + iTranslateX, getPosY() + (getHeight() - getTextHeightBG()) / 2 - this.imgHeight / 2 + iTranslateY, this.imgWidth, this.imgHeight);
/*    */     } 
/*    */     
/* 89 */     Renderer.drawText(oSB, this.fontID, getText(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - CFG.TEXT_HEIGHT / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   public static int getTextHeightBG() {
/* 93 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 97 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */   
/*    */   public void buildElementHover() {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonResource2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */