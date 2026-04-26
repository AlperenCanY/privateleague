/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class TextIcon2_Rank
/*    */   extends Button
/*    */ {
/*    */   public int imageID;
/*    */   public String sRank;
/*    */   public int iRankW;
/*    */   public int iRankH;
/*    */   public static final float rankScale = 0.8F;
/*    */   
/*    */   public TextIcon2_Rank(String rank, String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight) {
/* 23 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/* 24 */     this.imageID = imageID;
/*    */     
/* 26 */     this.sRank = rank;
/* 27 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sRank);
/*    */     
/* 29 */     this.iRankW = (int)(Renderer.glyphLayout.width * 0.8F);
/* 30 */     this.iRankH = (int)(Renderer.glyphLayout.height * 0.8F);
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
/* 42 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.7F);
/*    */   }
/*    */   
/*    */   public static Color getColor_gradientFull() {
/* 46 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.45F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 51 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/* 52 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 53 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 54 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/* 55 */     oSB.setColor(Color.WHITE);
/*    */     
/* 57 */     oSB.setColor(getColor_gradientXY());
/* 58 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH());
/*    */     
/* 60 */     oSB.setColor(getColor_gradientFull());
/* 61 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), 1);
/* 62 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 63 */     oSB.setColor(Color.WHITE);
/*    */     
/* 65 */     if (getIsHovered() || isActive) {
/* 66 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 67 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 68 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */     
/* 71 */     ImageManager.getImage(getImageID()).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(getImageID()).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - ImageManager.getImage(getImageID()).getHeight() / 2 + iTranslateY);
/*    */ 
/*    */     
/* 74 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.65F));
/* 75 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getWidth() - CFG.PADDING - this.iRankW - 2 + iTranslateX, getPosY() + getHeight() - getTextH() - CFG.PADDING - this.iRankH - 2 + iTranslateY, this.iRankW + 4, this.iRankH + 4, 1.0F);
/* 76 */     oSB.setColor(Color.WHITE);
/*    */     
/* 78 */     ((BitmapFont)Renderer.fontMain.get(this.fontID)).getData().setScale(0.8F);
/* 79 */     Renderer.drawText(oSB, this.fontID, this.sRank, getPosX() + getWidth() - CFG.PADDING - this.iRankW + iTranslateX, getPosY() + getHeight() - getTextH() - CFG.PADDING - this.iRankH + iTranslateY, Colors.BUTTON_TEXT_BRIGHT);
/* 80 */     ((BitmapFont)Renderer.fontMain.get(this.fontID)).getData().setScale(1.0F);
/*    */     
/* 82 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - getTextH() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   public int getTextH() {
/* 86 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*    */   }
/*    */   
/*    */   public int getImageID() {
/* 90 */     return this.imageID;
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 94 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_Rank.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */