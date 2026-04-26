/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class TextIcon2_ProvinceIncome
/*    */   extends Button
/*    */ {
/*    */   public int imageID;
/*    */   public int iProvinceID;
/* 18 */   public float lastValue = -997654.3F;
/*    */   
/*    */   public TextIcon2_ProvinceIncome(int nProvinceID, String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight) {
/* 21 */     this.iProvinceID = nProvinceID;
/* 22 */     this.imageID = imageID;
/*    */     
/* 24 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */   
/*    */   public static Color getColor_gradientXY() {
/* 31 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.7F);
/*    */   }
/*    */   
/*    */   public static Color getColor_gradientFull() {
/* 35 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.45F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 40 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/* 41 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */     
/* 43 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 44 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/*    */     
/* 46 */     oSB.setColor(Color.WHITE);
/*    */     
/* 48 */     oSB.setColor(getColor_gradientXY());
/* 49 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH());
/*    */     
/* 51 */     oSB.setColor(getColor_gradientFull());
/* 52 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), 1);
/* 53 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 54 */     oSB.setColor(Color.WHITE);
/*    */     
/* 56 */     if (getIsHovered() || isActive) {
/* 57 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 58 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 59 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */     
/* 62 */     ImageManager.getImage(getImageID()).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(getImageID()).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - ImageManager.getImage(getImageID()).getHeight() / 2 + iTranslateY);
/* 63 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - getTextHeight() + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   public int getTextH() {
/* 67 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*    */   }
/*    */   
/*    */   public int getImageID() {
/* 71 */     return this.imageID;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 76 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 81 */     if (this.lastValue != (Game.getProvince(this.iProvinceID)).fProvinceIncome - (Game.getProvince(this.iProvinceID)).fProvinceMaintenance) {
/* 82 */       this.lastValue = (Game.getProvince(this.iProvinceID)).fProvinceIncome - (Game.getProvince(this.iProvinceID)).fProvinceMaintenance;
/* 83 */       setText("" + CFG.getPrecision2(this.lastValue, (this.lastValue < 10.0F) ? 100 : 10));
/*    */     } 
/*    */     
/* 86 */     return super.getTextToDraw();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_ProvinceIncome.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */