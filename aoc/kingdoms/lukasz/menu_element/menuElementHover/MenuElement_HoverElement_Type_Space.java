/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_Space
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   private static final String SPACE_TEXT = "-----";
/*    */   private int iTextWidth;
/*    */   
/*    */   public MenuElement_HoverElement_Type_Space() {
/* 18 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD_SMALL), "-----");
/* 19 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 26 */     Renderer.drawText(oSB, CFG.FONT_BOLD_SMALL, "-----", nPosX, nPosY + CFG.PADDING + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.9F) / 2.0F), new Color(Colors.HOVER_RIGHT2.r, Colors.HOVER_RIGHT2.g, Colors.HOVER_RIGHT2.b, nAlpha));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 31 */     return this.iTextWidth;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 36 */     return CFG.TEXT_HEIGHT;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Space.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */