/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.menusInGame.InGame_Wonder;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonWonder
/*    */   extends Button
/*    */ {
/*    */   public ButtonWonder(int iPosX, int iPosY) {
/* 11 */     init("", CFG.FONT_REGULAR, 0, iPosX, iPosY, InGame_Wonder.wonderIMG.getWidth(), InGame_Wonder.wonderIMG.getHeight(), true, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*    */     try {
/* 17 */       InGame_Wonder.wonderIMG.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/* 18 */     } catch (Exception exception) {}
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonWonder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */