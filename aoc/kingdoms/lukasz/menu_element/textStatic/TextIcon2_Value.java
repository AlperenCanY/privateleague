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
/*    */ public class TextIcon2_Value
/*    */   extends Button
/*    */ {
/*    */   public int imageID;
/*    */   public int id;
/*    */   
/*    */   public TextIcon2_Value(String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, int id) {
/* 19 */     init(sText, CFG.FONT_BOLD_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/* 20 */     this.imageID = imageID;
/*    */     
/* 22 */     this.id = id;
/*    */   }
/*    */   
/*    */   public TextIcon2_Value(String sText, int fontID, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, int id) {
/* 26 */     init(sText, fontID, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/* 27 */     this.imageID = imageID;
/*    */     
/* 29 */     this.id = id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Color getColor_gradientXY() {
/* 41 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.7F);
/*    */   }
/*    */   
/*    */   public static Color getColor_gradientFull() {
/* 45 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.45F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 50 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/* 51 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 52 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 53 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/* 54 */     oSB.setColor(Color.WHITE);
/*    */     
/* 56 */     oSB.setColor(getColor_gradientXY());
/* 57 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH());
/*    */     
/* 59 */     oSB.setColor(getColor_gradientFull());
/* 60 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), 1);
/* 61 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 62 */     oSB.setColor(Color.WHITE);
/*    */     
/* 64 */     if (getIsHovered() || isActive) {
/* 65 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 66 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 67 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */     
/* 70 */     ImageManager.getImage(getImageID()).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(getImageID()).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - ImageManager.getImage(getImageID()).getHeight() / 2 + iTranslateY);
/*    */     
/* 72 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - getTextH() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   public int getTextH() {
/* 76 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*    */   }
/*    */   
/*    */   public int getImageID() {
/* 80 */     return this.imageID;
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 84 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 89 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_Value.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */