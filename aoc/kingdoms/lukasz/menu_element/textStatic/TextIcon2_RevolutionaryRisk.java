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
/*    */ public class TextIcon2_RevolutionaryRisk
/*    */   extends Button
/*    */ {
/*    */   public int imageID;
/*    */   public int iProvinceID;
/* 18 */   public float lastValue = -997654.3F;
/*    */   
/*    */   public boolean drawRed = false;
/*    */   
/*    */   public TextIcon2_RevolutionaryRisk(int nProvinceID, String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight) {
/* 23 */     this.iProvinceID = nProvinceID;
/* 24 */     this.imageID = imageID;
/*    */     
/* 26 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */   
/*    */   public static Color getColor_gradientXY() {
/* 33 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.7F);
/*    */   }
/*    */   
/*    */   public static Color getColor_gradientFull() {
/* 37 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.45F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 42 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/* 43 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */     
/* 45 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 46 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/* 47 */     oSB.setColor(Color.WHITE);
/*    */     
/* 49 */     oSB.setColor(getColor_gradientXY());
/* 50 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH());
/*    */     
/* 52 */     oSB.setColor(getColor_gradientFull());
/* 53 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), 1);
/* 54 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 55 */     oSB.setColor(Color.WHITE);
/*    */     
/* 57 */     if (this.drawRed) {
/* 58 */       oSB.setColor(new Color(Colors.HOVER_NEGATIVE.r, Colors.HOVER_NEGATIVE.g, Colors.HOVER_NEGATIVE.b, (Game.getProvince(this.iProvinceID).getCivID() == Game.player.iCivID) ? 0.5F : 0.3F));
/* 59 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH());
/* 60 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */     
/* 63 */     if (getIsHovered() || isActive) {
/* 64 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 65 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 66 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */     
/* 69 */     ImageManager.getImage(getImageID()).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(getImageID()).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - ImageManager.getImage(getImageID()).getHeight() / 2 + iTranslateY);
/* 70 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - getTextHeight() + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   public int getTextH() {
/* 74 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*    */   }
/*    */   
/*    */   public int getImageID() {
/* 78 */     return this.imageID;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 83 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 88 */     if (this.lastValue != Game.getProvince(this.iProvinceID).getRevulutionaryRisk()) {
/* 89 */       setText("" + CFG.getPrecision2(Game.getProvince(this.iProvinceID).getRevulutionaryRisk(), 10) + "%");
/* 90 */       this.lastValue = Game.getProvince(this.iProvinceID).getRevulutionaryRisk();
/*    */       
/* 92 */       this.drawRed = (this.lastValue >= 25.0F);
/*    */     } 
/*    */     
/* 95 */     return super.getTextToDraw();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_RevolutionaryRisk.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */