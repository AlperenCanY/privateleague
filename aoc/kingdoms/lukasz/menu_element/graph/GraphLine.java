/*    */ package aoc.kingdoms.lukasz.menu_element.graph;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GraphLine
/*    */ {
/*    */   private int iPosY;
/*    */   private int iWidth;
/*    */   private float fAngle;
/*    */   
/*    */   protected GraphLine(int fromPosX, int fromPosY, int toPosX, int toPosY) {
/* 19 */     this.iPosY = fromPosY;
/*    */     
/* 21 */     this.iWidth = (int)Math.ceil(Math.sqrt(((toPosX - fromPosX) * (toPosX - fromPosX) + (fromPosY - toPosY) * (fromPosY - toPosY))));
/* 22 */     this.fAngle = (float)(Math.atan2((fromPosY - toPosY), (-fromPosX + toPosX)) * 180.0D / Math.PI);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void draw(SpriteBatch oSB, int nPosX, int nPosY, int i) {
/* 28 */     Images.pix.draw(oSB, nPosX, nPosY + this.iPosY, this.iWidth, 1, this.fAngle);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected final int getPosY() {
/* 34 */     return this.iPosY;
/*    */   }
/*    */   
/*    */   protected final int getWidth() {
/* 38 */     return this.iWidth;
/*    */   }
/*    */   
/*    */   protected final void setWidth(int iWidth) {
/* 42 */     this.iWidth = iWidth;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\graph\GraphLine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */