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
/*    */ public class Button_Notification_Flag_Chat
/*    */   extends Button_Notification
/*    */ {
/*    */   public int civID;
/*    */   
/*    */   public Button_Notification_Flag_Chat(String sText, String sText2, int nPosX, int nPosY, int nWidth, int nHeight, int imageID, int notificationID, long lTime, int civID) {
/* 18 */     super(sText, sText2, nPosX, nPosY, nWidth, nHeight, imageID, notificationID, lTime);
/*    */     
/* 20 */     this.civID = civID;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateTextWidth() {
/* 25 */     int tWMax = 0;
/* 26 */     while (this.iTextWidth > getWidth() - CFG.PADDING * 4 - ImageManager.getImage(Images.flagRect2).getWidth() && getText().length() > 5 && ++tWMax < 100) {
/* 27 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 35 */     oSB.setShader(Renderer.shaderAlpha);
/* 36 */     if (this.civID >= 0) {
/* 37 */       Game.getCiv(this.civID).getFlag().getTexture().bind(1);
/*    */     } else {
/* 39 */       ImageManager.getImage(Images.randomCivilizationFlag).getTexture().bind(1);
/*    */     } 
/* 41 */     Gdx.gl.glActiveTexture(33984);
/*    */     
/* 43 */     ImageManager.getImage(Images.flagRect2Mask).draw(oSB, 
/* 44 */         getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*    */     
/* 46 */     oSB.flush();
/* 47 */     oSB.setShader(Renderer.shaderDefault);
/* 48 */     ImageManager.getImage(Images.flagRect2).draw(oSB, getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*    */     
/* 50 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 4 + ImageManager.getImage(Images.flagRect2).getWidth() + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor2(getColor(isActive)));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Notification_Flag_Chat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */