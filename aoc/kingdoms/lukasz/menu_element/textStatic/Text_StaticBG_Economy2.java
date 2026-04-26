/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Text_StaticBG_Economy2
/*    */   extends Text_StaticBG_Economy
/*    */ {
/*    */   public Text_StaticBG_Economy2(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id) {
/* 14 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight, id);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 20 */     if (Game.canInvestInEconomy(this.id)) {
/* 21 */       oSB.setColor(new Color(Colors.HOVER_NEGATIVE.r, Colors.HOVER_NEGATIVE.g, Colors.HOVER_NEGATIVE.b, 0.4F));
/* 22 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 23 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */     
/* 26 */     super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 31 */     if (Game.canInvestInEconomy(this.id)) {
/* 32 */       return Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*    */     }
/*    */     
/* 35 */     return super.getColor(isActive);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_Economy2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */