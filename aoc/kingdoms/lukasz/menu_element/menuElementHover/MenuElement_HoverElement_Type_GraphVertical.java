/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical;
/*    */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical_Data_Type;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_GraphVertical
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/* 15 */   public Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.NUM_OF_PROVINCES_BY_CONTINENT, Game.lang
/* 16 */       .get("Civilizations"), Game.lang
/* 17 */       .get("Provinces"), 0, 0, 500, 200, true);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 29 */     this.graphVertical.draw(oSB, nPosX, nPosY + CFG.PADDING, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 34 */     return this.graphVertical.getWidth();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 39 */     return this.graphVertical.getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_GraphVertical.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */