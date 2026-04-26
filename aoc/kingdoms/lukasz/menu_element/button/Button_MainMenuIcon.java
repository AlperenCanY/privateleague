/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Button_MainMenuIcon
/*    */   extends Button
/*    */ {
/*    */   public int imgID;
/*    */   
/*    */   public Button_MainMenuIcon(int imgID, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 14 */     this.imgID = imgID;
/*    */     
/* 16 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 26 */     if (isActive) {
/* 27 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.2F));
/* 28 */     } else if (getIsHovered()) {
/* 29 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.1F));
/*    */     } else {
/* 31 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.035F));
/*    */     } 
/*    */     
/* 34 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), true, false);
/*    */     
/* 36 */     if (isActive) {
/* 37 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F));
/* 38 */     } else if (getIsHovered()) {
/* 39 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.5F));
/*    */     } else {
/* 41 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.3F));
/*    */     } 
/*    */     
/* 44 */     ImageManager.getImage(this.imgID).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(this.imgID).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(this.imgID).getHeight() / 2 + iTranslateY);
/*    */     
/* 46 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_MainMenuIcon.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */