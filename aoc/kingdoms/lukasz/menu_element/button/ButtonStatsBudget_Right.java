/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonStatsBudget_Right
/*    */   extends Button
/*    */ {
/*    */   public int imageID;
/*    */   public int iconWidth;
/*    */   public int iconHeight;
/*    */   public int maxIconWidth;
/*    */   
/*    */   public ButtonStatsBudget_Right(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth) {
/* 20 */     init(sText, CFG.FONT_BOLD_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 22 */     this.imageID = imageID;
/*    */     
/* 24 */     this.maxIconWidth = maxIconWidth;
/*    */     
/* 26 */     float iconScale = getImageScale(imageID);
/* 27 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 28 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */     
/* 30 */     if (getWidth() < maxIconWidth + CFG.PADDING * 4 + getTextWidth()) {
/* 31 */       setWidth(maxIconWidth + CFG.PADDING * 4 + getTextWidth());
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 37 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 38 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 39 */     oSB.setColor(Color.WHITE);
/*    */     
/* 41 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, getBoxAlpha(getClickable(), getIsHovered(), isActive) / 2.0F));
/* 42 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getWidth() - this.maxIconWidth + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/* 43 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 47 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 52 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() - CFG.PADDING - this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*    */     
/* 54 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + (getWidth() - CFG.PADDING * 2 + this.maxIconWidth) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   private final float getImageScale(int iImageID) {
/* 58 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 63 */     if (isActive) {
/* 64 */       return Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*    */     }
/* 66 */     if (getIsHovered()) {
/* 67 */       return Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*    */     }
/*    */     
/* 70 */     return getClickable() ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.BUTTON_TEXT_DISABLED;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsBudget_Right.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */