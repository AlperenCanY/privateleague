/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonReorganize
/*    */   extends Button
/*    */ {
/*    */   public String sNumOfUnits;
/* 16 */   public int iNumOfUnitsWidth = 0;
/*    */   public int iconWidth;
/*    */   public int iconHeight;
/*    */   
/*    */   public ButtonReorganize(String sText, String sNumOfUnits, int nX, int nY, int nWidth) {
/* 21 */     init(sText, this.fontID, -1, nX, nY, nWidth, 1, true, true, false, false);
/*    */     
/* 23 */     this.sNumOfUnits = sNumOfUnits;
/* 24 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sNumOfUnits);
/* 25 */     this.iNumOfUnitsWidth = (int)Renderer.glyphLayout.width;
/*    */     
/* 27 */     float iconScale = getImageScale(Game_Calendar.IMG_MANPOWER);
/* 28 */     this.iconWidth = (int)(ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() * iconScale);
/* 29 */     this.iconHeight = (int)(ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getHeight() * iconScale);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 34 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 35 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 36 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/*    */     
/* 38 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/* 39 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 40 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 45 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + CFG.PADDING * 2 + iTranslateY, getColor(isActive));
/* 46 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.sNumOfUnits, getPosX() + getWidth() / 2 - (this.iNumOfUnitsWidth + CFG.PADDING + this.iconWidth) / 2 + CFG.PADDING + this.iconWidth + iTranslateX, getPosY() + CFG.TEXT_HEIGHT + CFG.TEXT_HEIGHT / 2 - CFG.TEXT_HEIGHT_SMALL / 2 + CFG.PADDING * 4 + iTranslateY, Colors.HOVER_RIGHT);
/*    */     
/* 48 */     ImageManager.getImage(Game_Calendar.IMG_MANPOWER).draw(oSB, getPosX() + getWidth() / 2 - (this.iNumOfUnitsWidth + CFG.PADDING + this.iconWidth) / 2 + iTranslateX, getPosY() + CFG.TEXT_HEIGHT + CFG.TEXT_HEIGHT / 2 - this.iconHeight / 2 + CFG.PADDING * 4 + iTranslateY, this.iconWidth, this.iconHeight);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 53 */     return CFG.TEXT_HEIGHT * 2 + CFG.PADDING * 6;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 58 */     return Colors.getColorTopStats(isActive, getIsHovered());
/*    */   }
/*    */   
/*    */   private final float getImageScale(int iImageID) {
/* 62 */     return CFG.TEXT_HEIGHT_SMALL / ImageManager.getImage(iImageID).getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonReorganize.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */