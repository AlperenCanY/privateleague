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
/*    */ public class ButtonStatsOnlyIMG
/*    */   extends Button {
/*    */   public int imageID;
/*    */   public int iconWidth;
/*    */   public int iconHeight;
/*    */   
/*    */   public ButtonStatsOnlyIMG(int imageID, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 18 */     init("", CFG.FONT_BOLD_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 20 */     this.imageID = imageID;
/*    */     
/* 22 */     float iconScale = getImageScale(imageID) * 1.2F;
/* 23 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 24 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 29 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 30 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 31 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 35 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 40 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*    */   }
/*    */   
/*    */   private final float getImageScale(int iImageID) {
/* 44 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsOnlyIMG.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */