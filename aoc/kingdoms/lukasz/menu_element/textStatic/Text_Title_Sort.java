/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Text_Title_Sort
/*    */   extends Text_Title
/*    */ {
/*    */   public boolean active;
/*    */   public boolean flipY;
/*    */   
/*    */   public Text_Title_Sort(boolean active, boolean flipY, String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int fontID) {
/* 15 */     super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, fontID);
/*    */     
/* 17 */     this.active = active;
/* 18 */     this.flipY = flipY;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 23 */     super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*    */     
/* 25 */     if (this.active) {
/* 26 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.4F));
/* 27 */       ImageManager.getImage(Images.activeSort).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.activeSort).getWidth() / 2 + iTranslateX, getPosY() + getHeight() - ImageManager.getImage(Images.activeSort).getHeight() / 2 + iTranslateY, false, this.flipY);
/* 28 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Title_Sort.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */