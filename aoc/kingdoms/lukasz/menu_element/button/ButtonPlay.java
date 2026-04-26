/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonPlay
/*    */   extends ButtonMain
/*    */ {
/*    */   public boolean flipX;
/*    */   
/*    */   public ButtonPlay(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, boolean flipX) {
/* 16 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.buttonPlay).getWidth(), true);
/* 17 */     this.flipX = flipX;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 22 */     if (getIsHovered() || isActive) {
/* 23 */       ImageManager.getImage(Images.buttonPlay2).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), this.flipX, false);
/*    */     } else {
/*    */       
/* 26 */       ImageManager.getImage(Images.buttonPlay).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), this.flipX, false);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 32 */     if (isActive) {
/* 33 */       Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + (this.flipX ? 0 : Images.buttonPlayPADDING) + (getWidth() - Images.buttonPlayPADDING) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */     } else {
/* 35 */       Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + (this.flipX ? 0 : Images.buttonPlayPADDING) + (getWidth() - Images.buttonPlayPADDING) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 41 */     return Colors.getColorTopStats(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 46 */     return ImageManager.getImage(Images.buttonPlay).getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonPlay.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */