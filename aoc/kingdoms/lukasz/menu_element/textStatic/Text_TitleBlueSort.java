/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Text_TitleBlueSort
/*    */   extends Text_TitleBlue
/*    */ {
/*    */   public boolean active;
/*    */   public boolean flipY;
/*    */   
/*    */   public Text_TitleBlueSort(boolean active, boolean flipY, String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 17 */     super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, CFG.FONT_BOLD);
/*    */     
/* 19 */     this.active = active;
/* 20 */     this.flipY = flipY;
/*    */   }
/*    */   
/*    */   public Text_TitleBlueSort(boolean active, boolean flipY, String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int fontID) {
/* 24 */     super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, fontID);
/*    */     
/* 26 */     this.active = active;
/* 27 */     this.flipY = flipY;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 32 */     super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*    */     
/* 34 */     if (this.active) {
/* 35 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.4F));
/* 36 */       ImageManager.getImage(Images.activeSort).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.activeSort).getWidth() / 2 + iTranslateX, getPosY() + getHeight() - ImageManager.getImage(Images.activeSort).getHeight() / 2 + iTranslateY, false, this.flipY);
/* 37 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*    */ 
/*    */   
/*    */   public int getSFX() {
/* 46 */     return Game.soundsManager.getTab();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_TitleBlueSort.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */