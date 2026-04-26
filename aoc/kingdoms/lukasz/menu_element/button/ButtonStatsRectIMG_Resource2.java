/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class ButtonStatsRectIMG_Resource2
/*    */   extends Button
/*    */ {
/*    */   public int imageID;
/*    */   public int iconWidth;
/*    */   public int iconHeight;
/*    */   public int maxIconWidth;
/*    */   public int id;
/*    */   
/*    */   public ButtonStatsRectIMG_Resource2(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id) {
/* 23 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 25 */     this.imageID = imageID;
/* 26 */     this.id = id;
/*    */     
/* 28 */     this.maxIconWidth = maxIconWidth;
/*    */     
/* 30 */     float iconScale = Math.min(1.0F, getImageScale(imageID));
/* 31 */     this.iconWidth = (int)(((Image)ResourcesManager.resourceImages.get(imageID)).getWidth() * iconScale);
/* 32 */     this.iconHeight = (int)(((Image)ResourcesManager.resourceImages.get(imageID)).getHeight() * iconScale);
/*    */     
/* 34 */     int tWMax = 0;
/* 35 */     while (this.iTextWidth >= getWidth() - ((this.iTextPositionX > 0) ? this.iTextPositionX : 0) - maxIconWidth + CFG.PADDING * 2 && getText().length() > 5 && ++tWMax < 100) {
/* 36 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 42 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 43 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 44 */     oSB.setColor(Color.WHITE);
/*    */     
/* 46 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/* 47 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight(), 1.0F);
/* 48 */     oSB.setColor(Color.WHITE);
/*    */     
/* 50 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/* 51 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight());
/*    */     
/* 53 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/* 54 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, getHeight());
/*    */ 
/*    */     
/* 57 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 58 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 59 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*    */     
/* 61 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/* 62 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 63 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*    */     
/* 65 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 69 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 74 */     ((Image)ResourcesManager.resourceImages.get(this.imageID)).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*    */     
/* 76 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   private final float getImageScale(int iImageID) {
/* 80 */     return (getHeight() - CFG.PADDING * 2) / ((Image)ResourcesManager.resourceImages.get(iImageID)).getHeight();
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 85 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 91 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getValue1() {
/* 96 */     return this.imageID;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Resource2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */