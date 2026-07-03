/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Button32Padd_Text
/*    */   extends Button32Padd
/*    */ {
/* 16 */   public int value = 0;
/*    */   
/*    */   public Button32Padd_Text(int iconImageID, int nPosX, int nPosY) {
/* 19 */     super(iconImageID, nPosX, nPosY);
/*    */     
/* 21 */     this.fontID = CFG.FONT_REGULAR_SMALL;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 26 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\button\Button32Padd_Text.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */