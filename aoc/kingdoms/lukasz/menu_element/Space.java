/*    */ package aoc.kingdoms.lukasz.menu_element;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Space
/*    */   extends Button
/*    */ {
/*    */   public Space(int nPosX, int nPosY, int nHeight) {
/* 15 */     init("", CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, 1, nHeight, true, true, false, false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 32 */     oSB.setColor(Colors.COLOR_BOX_FRAME);
/* 33 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2, false, true);
/* 34 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/* 35 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\Space.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */