/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.graph.Graph;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_Graph
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   public Graph graph;
/* 20 */   public int iGraphWidth = 0;
/*    */   
/*    */   public MenuElement_HoverElement_Type_Graph(String sText, Graph.GraphType graphType, boolean split100) {
/* 23 */     this.iGraphWidth = CFG.BUTTON_WIDTH * 3;
/*    */     
/* 25 */     this.graph = new Graph("", sText, 0, 0, this.iGraphWidth, CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2, true, 1, graphType, split100);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 33 */     if (this.iGraphWidth != iMaxWidth) {
/* 34 */       this.iGraphWidth = iMaxWidth;
/*    */       
/* 36 */       this.graph = new Graph("", this.graph.sTextY, 0, 0, this.iGraphWidth, CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2, true, 1, this.graph.graphType, this.graph.split100);
/*    */     } 
/*    */     
/* 39 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F * nAlpha));
/* 40 */     Images.pix.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2() + CFG.PADDING * 2);
/* 41 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F * nAlpha));
/* 42 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2() + CFG.PADDING * 2);
/* 43 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F * nAlpha));
/* 44 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight2() + CFG.PADDING * 2);
/*    */     
/* 46 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F * nAlpha));
/* 47 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING * 2);
/*    */     
/* 49 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F * nAlpha));
/* 50 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/* 51 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() + CFG.PADDING * 2 - 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*    */     
/* 53 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F * nAlpha));
/* 54 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/* 55 */     Images.gradientFull.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() + CFG.PADDING * 2 - 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*    */     
/* 57 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.15F * nAlpha));
/* 58 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() + CFG.PADDING * 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING);
/* 59 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight2() + CFG.PADDING * 2, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING, false, true);
/*    */     
/* 61 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY - CFG.PADDING, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING, false, true);
/* 62 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY - CFG.PADDING, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, CFG.PADDING);
/* 63 */     oSB.setColor(Color.WHITE);
/*    */     
/* 65 */     this.graph.draw(oSB, nPosX, nPosY + CFG.PADDING * 2, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 70 */     return this.graph.getWidth();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 75 */     return this.graph.getHeight() + CFG.PADDING;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight2() {
/* 80 */     return this.graph.getHeight() + CFG.PADDING;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Graph.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */