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
/*    */ public class TextIcon_Vertical
/*    */   extends Button {
/*    */   public int imageID;
/*    */   public int iconWidth;
/*    */   public int iconHeight;
/*    */   
/*    */   public TextIcon_Vertical(String sText, int imageID, int nProvinceID, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 19 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 21 */     this.imageID = imageID;
/*    */     
/* 23 */     float iconScale = getImageScale(imageID) * 1.2F;
/* 24 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 25 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */     
/* 27 */     int tWMax = 0;
/* 28 */     while (this.iTextWidth > getHeight() - this.iconHeight - CFG.PADDING * 4 && getText().length() > 5 && ++tWMax < 100) {
/* 29 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 35 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 36 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 37 */     oSB.setColor(Color.WHITE);
/*    */     
/* 39 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, getBoxAlpha(getClickable(), getIsHovered(), isActive) / 2.0F));
/* 40 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - this.iconHeight - CFG.PADDING * 2 + iTranslateY, getWidth(), this.iconHeight + CFG.PADDING * 2, 1.0F);
/* 41 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 45 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 50 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - this.iconHeight + iTranslateY, this.iconWidth, this.iconHeight);
/*    */     
/* 52 */     Renderer.drawTextWithShadowRotated(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextHeight() / 2 + iTranslateX, getPosY() + (getHeight() - CFG.PADDING * 2 - this.iconHeight) / 2 + getTextWidth() / 2 + iTranslateY, getColor(isActive), 90.0F);
/*    */   }
/*    */   
/*    */   private final float getImageScale(int iImageID) {
/* 56 */     return CFG.TEXT_HEIGHT_SMALL / ImageManager.getImage(iImageID).getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon_Vertical.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */