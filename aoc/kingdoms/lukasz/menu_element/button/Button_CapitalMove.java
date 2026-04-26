/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Button_CapitalMove
/*    */   extends Button
/*    */ {
/*    */   public Button_CapitalMove(int iPosX, int iPosY) {
/* 13 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.buildingMoveCapital).getWidth(), getButtonHeight(), true, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 18 */     if (getIsHovered() || isActive) {
/* 19 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.buildingMoveCapital).getWidth(), ImageManager.getImage(Images.buildingMoveCapital).getHeight());
/*    */     }
/*    */     
/* 22 */     ImageManager.getImage(Images.buildingMoveCapital).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */ 
/*    */   
/*    */   public static int getButtonHeight() {
/* 31 */     return ImageManager.getImage(Images.buildingMoveCapital).getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_CapitalMove.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */