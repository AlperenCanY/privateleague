/*    */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuTitle2
/*    */   extends MenuTitle
/*    */ {
/*    */   public MenuTitle2(String sText, int iHeight, boolean moveable, boolean resizable) {
/* 12 */     super(sText, iHeight, moveable, resizable);
/*    */   }
/*    */   
/*    */   public MenuTitle2(String sText, float fontScale, int iHeight, boolean moveable, boolean resizable) {
/* 16 */     super(sText, fontScale, iHeight, moveable, resizable);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 23 */     ImageManager.getImage(Images.title2).draw(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*    */     
/* 25 */     drawText(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitle2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */