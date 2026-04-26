/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Button_Notification_Flag
/*    */   extends Button_Notification
/*    */ {
/*    */   public int civID;
/*    */   
/*    */   public Button_Notification_Flag(String sText, String sText2, int nPosX, int nPosY, int nWidth, int nHeight, int imageID, int notificationID, long lTime, int civID) {
/* 19 */     super(sText, sText2, nPosX, nPosY, nWidth, nHeight, imageID, notificationID, lTime);
/*    */     
/* 21 */     this.civID = civID;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateTextWidth() {
/* 26 */     int tWMax = 0;
/* 27 */     while (this.iTextWidth > getWidth() - this.iTextWidth2 - CFG.PADDING * 8 - ImageManager.getImage(Images.flagRect2).getWidth() - this.iconWidth && getText().length() > 5 && ++tWMax < 100) {
/* 28 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 34 */     drawIcon(oSB, iTranslateX, iTranslateY, isActive);
/*    */     
/* 36 */     oSB.setShader(Renderer.shaderAlpha);
/* 37 */     if (this.civID >= 0) {
/* 38 */       Game.getCiv(this.civID).getFlag().getTexture().bind(1);
/*    */     } else {
/* 40 */       ImageManager.getImage(Images.randomCivilizationFlag).getTexture().bind(1);
/*    */     } 
/* 42 */     Gdx.gl.glActiveTexture(33984);
/*    */     
/* 44 */     ImageManager.getImage(Images.flagRect2Mask).draw(oSB, 
/* 45 */         getPosX() + this.iconWidth + CFG.PADDING * 4 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*    */     
/* 47 */     oSB.flush();
/* 48 */     oSB.setShader(Renderer.shaderDefault);
/* 49 */     ImageManager.getImage(Images.flagRect2).draw(oSB, getPosX() + this.iconWidth + CFG.PADDING * 4 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*    */ 
/*    */ 
/*    */     
/* 53 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + this.iconWidth + CFG.PADDING * 6 + ImageManager.getImage(Images.flagRect2).getWidth() + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor2(getColor(isActive)));
/* 54 */     Renderer.drawText(oSB, this.fontID, this.sText2, getPosX() + getWidth() - CFG.PADDING * 2 - this.iTextWidth2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor2(getColor(isActive)));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Notification_Flag.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */