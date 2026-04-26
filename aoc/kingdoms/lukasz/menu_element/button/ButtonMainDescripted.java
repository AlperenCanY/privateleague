/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ButtonMainDescripted
/*    */   extends ButtonMain
/*    */ {
/*    */   private String sDesc;
/*    */   
/*    */   public ButtonMainDescripted(String sText, String sDesc, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/* 16 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable);
/*    */     
/* 18 */     this.sDesc = sDesc;
/*    */   }
/*    */   
/*    */   public ButtonMainDescripted(String sText, String sDesc, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean checkBox) {
/* 22 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable, checkBox);
/*    */     
/* 24 */     this.sDesc = sDesc;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 31 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, getText(), getPosX() + getTextPos() + iTranslateX, getPosY() + getHeight() / 2 - CFG.TEXT_HEIGHT + iTranslateY, getColor(isActive));
/*    */     
/* 33 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sDesc, getPosX() + getTextPos() + iTranslateX, getPosY() + getHeight() / 2 + CFG.PADDING + iTranslateY, Colors.HOVER_RIGHT);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonMainDescripted.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */