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
/*    */ public class TextIcon2_Horizontal
/*    */   extends Button
/*    */ {
/*    */   public int imageID;
/*    */   public int iconWidth;
/*    */   public int iconHeight;
/*    */   public int maxIconWidth;
/*    */   
/*    */   public TextIcon2_Horizontal(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth) {
/* 21 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 23 */     this.imageID = imageID;
/*    */     
/* 25 */     this.maxIconWidth = maxIconWidth;
/*    */     
/* 27 */     float iconScale = getImageScale(imageID) * 1.2F;
/* 28 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 29 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */   }
/*    */   
/*    */   public TextIcon2_Horizontal(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, boolean shortText) {
/* 33 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 35 */     this.imageID = imageID;
/*    */     
/* 37 */     this.maxIconWidth = maxIconWidth;
/*    */     
/* 39 */     float iconScale = getImageScale(imageID) * 1.2F;
/* 40 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 41 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */     
/* 43 */     int tWMax = 0;
/* 44 */     while (this.iTextWidth > getWidth() - maxIconWidth - CFG.PADDING * 2 && getText().length() > 5 && ++tWMax < 100) {
/* 45 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 51 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/* 52 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 53 */     oSB.setColor(Color.WHITE);
/*    */     
/* 55 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 56 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/* 57 */     oSB.setColor(Color.WHITE);
/*    */     
/* 59 */     oSB.setColor(TextIcon2.getColor_gradientXY());
/* 60 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight());
/*    */     
/* 62 */     oSB.setColor(TextIcon2.getColor_gradientFull());
/* 63 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, 1);
/* 64 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, 1);
/* 65 */     oSB.setColor(Color.WHITE);
/*    */     
/* 67 */     if (getIsHovered() || isActive) {
/* 68 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 69 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 70 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 75 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 80 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*    */     
/* 82 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + (getWidth() - CFG.PADDING * 2 + this.maxIconWidth) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   private final float getImageScale(int iImageID) {
/* 86 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 91 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_Horizontal.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */