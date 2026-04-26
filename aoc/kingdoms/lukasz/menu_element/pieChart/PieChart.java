/*    */ package aoc.kingdoms.lukasz.menu_element.pieChart;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PieChart
/*    */   extends MenuElement
/*    */ {
/*    */   protected PieChart_Data pieChartData;
/*    */   protected int iPieChartWidth;
/*    */   protected int iPieChartHeight;
/* 21 */   protected long animationTimer = -1L;
/*    */ 
/*    */ 
/*    */   
/*    */   public PieChart(int iPosX, int iPosY, int iWidth, int iHeight, PieChart_Data nPieChartData, MenuElement_Hover menuElementHover) {
/* 26 */     setPosX(iPosX);
/* 27 */     setPosY(iPosY);
/* 28 */     setWidth(iWidth);
/* 29 */     setHeight(iHeight);
/*    */     
/* 31 */     this.fontID = CFG.FONT_REGULAR;
/*    */     
/* 33 */     this.iPieChartWidth = iWidth;
/* 34 */     this.iPieChartHeight = iHeight;
/*    */     
/* 36 */     this.typeOfElement = MenuElement_Type.PIECHART;
/* 37 */     this.menuElementHover = menuElementHover;
/*    */     
/* 39 */     this.pieChartData = nPieChartData;
/* 40 */     this.pieChartData.sortAndBuild_PieChartValues();
/*    */     
/* 42 */     this.animationTimer = CFG.currentTimeMillis;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 49 */     drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, getPosX(), getPosY(), getWidth(), getHeight(), Renderer.pieChartRenderer.getWidth());
/*    */   }
/*    */   
/*    */   protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/* 53 */     Renderer.pieChartRenderer.draw(oSB, getPieChartBackground(), nPosX + iTranslateX, nPosY + iTranslateY, this.iPieChartWidth, this.iPieChartHeight, this.pieChartData, (isActive || getIsHovered()), animationPerc());
/* 54 */     PieChart_Renderer.pieChart_Frame.draw(oSB, nPosX + iTranslateX, nPosY + iTranslateY, this.iPieChartWidth, this.iPieChartHeight);
/*    */   }
/*    */   
/*    */   public void draw2(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, float fPerc, Color nColor) {
/* 58 */     drawPieChart2(oSB, iTranslateX, iTranslateY, isActive, scrollableY, getPosX(), getPosY(), getWidth(), getHeight(), Renderer.pieChartRenderer.getWidth(), fPerc, nColor);
/*    */   }
/*    */   
/*    */   protected void drawPieChart2(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT, float fPerc, Color nColor) {
/* 62 */     Renderer.pieChartRenderer.draw2(oSB, PieChart_Renderer.pieChart_BG2, nPosX + iTranslateX, nPosY + iTranslateY, this.iPieChartWidth, this.iPieChartHeight, this.pieChartData, (isActive || getIsHovered()), animationPerc(), fPerc, nColor);
/* 63 */     PieChart_Renderer.pieChart_Frame.draw(oSB, nPosX + iTranslateX, nPosY + iTranslateY, this.iPieChartWidth, this.iPieChartHeight);
/*    */   }
/*    */   
/*    */   protected float animationPerc() {
/* 67 */     return Math.min(1.0F, (float)(CFG.currentTimeMillis - this.animationTimer) / 150.0F);
/*    */   }
/*    */   
/*    */   public TextureRegion getPieChartBackground() {
/* 71 */     return PieChart_Renderer.pieChart_BG;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\pieChart\PieChart.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */