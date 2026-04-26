/*    */ package aoc.kingdoms.lukasz.menu_element.graph;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Graph_Vertical_Data_Value
/*    */ {
/*    */   protected int iValue;
/*    */   protected int iHeight;
/*    */   protected static final float ALPHA = 0.35F;
/*    */   protected static final float ALPHA_GRADIENT = 0.7F;
/*    */   protected static final float ALPHA_GRADIENT2 = 0.35F;
/* 18 */   protected static final Color COLOR_VALUE_BORDER = new Color(0.9F, 0.9F, 0.9F, 0.1F);
/*    */   
/* 20 */   protected int iColorDataID = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   protected Graph_Vertical_Data_Value(int iValue, int iColorDataID) {
/* 25 */     this.iValue = iValue;
/* 26 */     this.iColorDataID = iColorDataID;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, Color nColor) {
/* 32 */     drawData(oSB, nPosX, nPosY, nWidth, nHeight, this.iHeight, nColor);
/*    */   }
/*    */   
/*    */   protected void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, int nAnimationHeight, Color nColor) {
/* 36 */     drawData(oSB, nPosX, nPosY, nWidth, nHeight, nAnimationHeight, nColor);
/*    */   }
/*    */   
/*    */   private void drawData(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, int nHeight2, Color nColor) {
/* 40 */     oSB.setColor(new Color(nColor.r, nColor.g, nColor.b, 0.35F));
/* 41 */     Images.pix.draw(oSB, nPosX, nPosY - nHeight - nHeight2, nWidth, nHeight2);
/*    */     
/* 43 */     oSB.setColor(new Color(nColor.r, nColor.g, nColor.b, 0.7F));
/* 44 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY - nHeight - nHeight2, nWidth, nHeight2, false, true);
/*    */     
/* 46 */     oSB.setColor(new Color(nColor.r, nColor.g, nColor.b, 0.35F));
/* 47 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY - nHeight - nHeight2, nWidth / 3, nHeight2, false, false);
/* 48 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + nWidth - nWidth / 3, nPosY - nHeight - nHeight2, nWidth / 3, nHeight2, true, false);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected final int getValue() {
/* 54 */     return this.iValue;
/*    */   }
/*    */   
/*    */   protected final int getHeight() {
/* 58 */     return this.iHeight;
/*    */   }
/*    */   
/*    */   protected final void setHeight(int iHeight) {
/* 62 */     this.iHeight = iHeight;
/*    */     
/* 64 */     if (this.iHeight < 1) {
/* 65 */       this.iHeight = 1;
/*    */     }
/*    */   }
/*    */   
/*    */   protected final int getDataTypeID() {
/* 70 */     return this.iColorDataID;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\graph\Graph_Vertical_Data_Value.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */