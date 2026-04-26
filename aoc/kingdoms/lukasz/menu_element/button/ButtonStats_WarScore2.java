/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonStats_WarScore2
/*    */   extends Button
/*    */ {
/* 15 */   public float fPerc = 0.35F;
/*    */   
/*    */   private int iAggressor;
/*    */   private int iDefender;
/*    */   
/*    */   public ButtonStats_WarScore2(String sText, int iPosX, int iPosY, int nWidth, int nHeight, int iAggressor, int iDefender) {
/* 21 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 23 */     this.iAggressor = iAggressor;
/* 24 */     this.iDefender = iDefender;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 29 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.3F));
/* 30 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */     
/* 32 */     oSB.setColor(Game.getCiv(this.iAggressor).getColor(0.45F));
/*    */     
/* 34 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * this.fPerc), getHeight(), false, true);
/* 35 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * this.fPerc), CFG.PADDING, false, false);
/* 36 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, (int)(getWidth() * this.fPerc), CFG.PADDING, false, true);
/* 37 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * this.fPerc), getHeight(), true, true);
/*    */     
/* 39 */     oSB.setColor(Game.getCiv(this.iDefender).getColor(0.45F));
/*    */     
/* 41 */     Images.pix.draw(oSB, getPosX() + (int)(getWidth() * this.fPerc) + iTranslateX, getPosY() + iTranslateY, getWidth() - (int)(getWidth() * this.fPerc), getHeight(), false, true);
/* 42 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + (int)(getWidth() * this.fPerc) + iTranslateX, getPosY() + iTranslateY, getWidth() - (int)(getWidth() * this.fPerc), CFG.PADDING, false, false);
/* 43 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + (int)(getWidth() * this.fPerc) + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth() - (int)(getWidth() * this.fPerc), CFG.PADDING, false, true);
/* 44 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + (int)(getWidth() * this.fPerc) + iTranslateX, getPosY() + iTranslateY, getWidth() - (int)(getWidth() * this.fPerc), getHeight(), false, true);
/*    */ 
/*    */     
/* 47 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.785F));
/* 48 */     Images.pix.draw(oSB, getPosX() + (int)(getWidth() * this.fPerc) + iTranslateX, getPosY() + iTranslateY, 1, getHeight());
/*    */     
/* 50 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.95F));
/* 51 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + getWidth() - 1 + iTranslateY, getWidth(), 1);
/*    */ 
/*    */ 
/*    */     
/* 55 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 59 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 64 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 69 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStats_WarScore2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */