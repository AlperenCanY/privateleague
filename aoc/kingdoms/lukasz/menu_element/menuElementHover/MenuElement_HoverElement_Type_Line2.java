/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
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
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_Line2
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/* 19 */   private int iWidth = CFG.PADDING * 3;
/* 20 */   private int iHeight = CFG.PADDING * 3;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 27 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F * nAlpha));
/* 28 */     Images.gradientXY.draw(oSB, nPosX, nPosY + CFG.PADDING + CFG.PADDING + 2, iMaxWidth, CFG.PADDING + CFG.PADDING / 2, false, true);
/*    */     
/* 30 */     oSB.setColor(new Color(Colors.HOVER_LINE1.r, Colors.HOVER_LINE1.g, Colors.HOVER_LINE1.b, Colors.HOVER_LINE1.a * nAlpha));
/* 31 */     Images.pix.draw(oSB, nPosX + CFG.PADDING * 2, nPosY + CFG.PADDING + CFG.PADDING + 1, iMaxWidth - CFG.PADDING * 4, 1);
/*    */     
/* 33 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY + CFG.PADDING + CFG.PADDING + 1, CFG.PADDING * 2, 1, true, false);
/* 34 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + iMaxWidth - CFG.PADDING * 2, nPosY + CFG.PADDING + CFG.PADDING + 1, CFG.PADDING * 2, 1);
/*    */     
/* 36 */     oSB.setColor(new Color(Colors.HOVER_LINE2.r, Colors.HOVER_LINE2.g, Colors.HOVER_LINE2.b, Colors.HOVER_LINE2.a * nAlpha));
/* 37 */     Images.pix.draw(oSB, nPosX + CFG.PADDING * 2, nPosY + CFG.PADDING + CFG.PADDING + 2, iMaxWidth - CFG.PADDING * 4, 1);
/*    */     
/* 39 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY + CFG.PADDING + CFG.PADDING + 2, CFG.PADDING * 2, 1, true, false);
/* 40 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + iMaxWidth - CFG.PADDING * 2, nPosY + CFG.PADDING + CFG.PADDING + 2, CFG.PADDING * 2, 1);
/*    */     
/* 42 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 47 */     return this.iWidth;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 52 */     return this.iHeight;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Line2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */