/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.LawsManager;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Button_Law
/*    */   extends Button {
/*    */   public int imageID;
/*    */   
/*    */   public Button_Law(int iPosX, int iPosY, int imageID) {
/* 14 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*    */     
/* 16 */     this.imageID = imageID;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 21 */     if (getIsHovered() || isActive) {
/* 22 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */     }
/*    */     
/* 25 */     ((Image)LawsManager.lawsImages.get(this.imageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */ 
/*    */   
/*    */   public static int getButtonWidth() {
/* 34 */     return ((Image)LawsManager.lawsImages.get(0)).getWidth();
/*    */   }
/*    */   
/*    */   public static int getButtonHeight() {
/* 38 */     return ((Image)LawsManager.lawsImages.get(0)).getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Law.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */