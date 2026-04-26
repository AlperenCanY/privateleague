/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class Button_Outliner
/*    */   extends Button
/*    */ {
/*    */   public int iCurrent;
/*    */   
/*    */   public Button_Outliner(String sText, int nPosX, int nPosY, int nWidth, int nHeight, int iCurrent) {
/* 17 */     init(sText, CFG.FONT_REGULAR_SMALL, -1, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/* 18 */     this.iCurrent = iCurrent;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 23 */     iTranslateX = getPosX() + iTranslateX;
/* 24 */     iTranslateY = getPosY() + iTranslateY;
/*    */     
/* 26 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.75F));
/* 27 */     Renderer.drawBox(oSB, Images.statsRectBG, iTranslateX, iTranslateY, getWidth(), getHeight(), 1.0F);
/* 28 */     oSB.setColor(Color.WHITE);
/*    */     
/* 30 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/* 31 */     Renderer.drawBox(oSB, Images.statsRectBG, iTranslateX, iTranslateY, getWidth(), getHeight(), 1.0F);
/* 32 */     oSB.setColor(Color.WHITE);
/*    */     
/* 34 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/* 35 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), getHeight());
/*    */     
/* 37 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/* 38 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), getHeight());
/*    */     
/* 40 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/* 41 */     Images.gradientXY.draw(oSB, iTranslateX, iTranslateY, getWidth(), getHeight());
/*    */ 
/*    */     
/* 44 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 45 */     Images.gradientXY.draw(oSB, iTranslateX, iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/* 46 */     Images.gradientXY.draw(oSB, iTranslateX, getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*    */     
/* 48 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 49 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, iTranslateX, iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */     
/* 51 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.25F));
/* 52 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, iTranslateX - 1, -1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*    */ 
/*    */     
/* 55 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 56 */     Images.gradientFull.draw(oSB, iTranslateX, getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 57 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), 1);
/*    */     
/* 59 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/* 60 */     Images.gradientFull.draw(oSB, iTranslateX, getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 61 */     Images.gradientFull.draw(oSB, iTranslateX, 1 + iTranslateY, getWidth(), 1);
/*    */ 
/*    */     
/* 64 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 65 */     Images.gradientFull.draw(oSB, iTranslateX, getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 66 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), 1);
/*    */     
/* 68 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/* 69 */     Images.gradientFull.draw(oSB, iTranslateX, getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 70 */     Images.gradientFull.draw(oSB, iTranslateX, 1 + iTranslateY, getWidth(), 1);
/*    */     
/* 72 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 77 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 81 */     return Colors.getColorTopStats2(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 86 */     return this.iCurrent;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Outliner.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */