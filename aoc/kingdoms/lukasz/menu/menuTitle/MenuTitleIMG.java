/*    */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuTitleIMG
/*    */   extends MenuTitle
/*    */ {
/*    */   public int imageID;
/*    */   
/*    */   public MenuTitleIMG(String sText, boolean moveable, boolean resizable, int imageID) {
/* 13 */     super(sText, ImageManager.getImage(imageID).getHeight(), moveable, resizable);
/* 14 */     this.imageID = imageID;
/*    */   }
/*    */   
/*    */   public MenuTitleIMG(String sText, int nHeight, boolean moveable, boolean resizable, int imageID) {
/* 18 */     super(sText, nHeight, moveable, resizable);
/* 19 */     this.imageID = imageID;
/*    */   }
/*    */   
/*    */   public MenuTitleIMG(String sText, int nHeight, int fontID, boolean moveable, boolean resizable, int imageID) {
/* 23 */     super(sText, nHeight, fontID, moveable, resizable);
/* 24 */     this.imageID = imageID;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 31 */     ImageManager.getImage(this.imageID).draw(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*    */     
/* 33 */     drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/* 34 */     drawText(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitleIMG.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */