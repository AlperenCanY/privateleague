/*    */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class MenuTitleIMG_Message
/*    */   extends MenuTitleIMG
/*    */ {
/*    */   public MenuTitleIMG_Message(String sText, boolean moveable, boolean resizable, int imageID) {
/* 13 */     super(sText, moveable, resizable, imageID);
/*    */   }
/*    */   
/*    */   public MenuTitleIMG_Message(String sText, int nHeight, boolean moveable, boolean resizable, int imageID) {
/* 17 */     super(sText, nHeight, moveable, resizable, imageID);
/*    */   }
/*    */   
/*    */   public MenuTitleIMG_Message(String sText, int nHeight, int fontID, boolean moveable, boolean resizable, int imageID) {
/* 21 */     super(sText, nHeight, fontID, moveable, resizable, imageID);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 27 */     super.draw(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */     
/* 29 */     ImageManager.getImage(Images.message).draw(oSB, nPosX + (getHeight() - ImageManager.getImage(Images.message).getHeight()) / 2, nPosY - getHeight() / 2 - ImageManager.getImage(Images.message).getHeight() / 2);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitleIMG_Message.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */