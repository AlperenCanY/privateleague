/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonGame_Image
/*    */   extends ButtonGame
/*    */ {
/* 11 */   public int imageID = 0;
/*    */   public int iconWidth;
/*    */   
/*    */   public ButtonGame_Image(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, int imageID) {
/* 15 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable);
/*    */     
/* 17 */     this.imageID = imageID;
/*    */     
/* 19 */     float iconScale = getImageScale(imageID) * 1.25F;
/* 20 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 21 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */   }
/*    */   public int iconHeight;
/*    */   public ButtonGame_Image(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, int nHeight, boolean isClickable, int imageID) {
/* 25 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, nHeight, isClickable);
/*    */     
/* 27 */     this.imageID = imageID;
/*    */     
/* 29 */     float iconScale = getImageScale(imageID) * 1.25F;
/* 30 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 31 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 37 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - (this.iTextWidth + CFG.PADDING * 2 + this.iconWidth) / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*    */     
/* 39 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - (this.iTextWidth + CFG.PADDING * 2 + this.iconWidth) / 2 + CFG.PADDING * 2 + this.iconWidth + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   private final float getImageScale(int iImageID) {
/* 43 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonGame_Image.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */