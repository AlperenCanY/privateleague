/*    */ package aoc.kingdoms.lukasz.map.province;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProvinceBorderLine
/*    */ {
/*    */   private int iPosX;
/*    */   private int iPosY;
/*    */   private int iWidth;
/*    */   private float fAngle;
/*    */   
/*    */   public ProvinceBorderLine(int nPosX, int nPosY, int nPosX2, int nPosY2) {
/* 14 */     this.iPosX = nPosX;
/* 15 */     this.iPosY = nPosY;
/*    */     
/* 17 */     this.iWidth = (int)Math.ceil(Math.sqrt(((nPosX2 - nPosX) * (nPosX2 - nPosX) + (nPosY - nPosY2) * (nPosY - nPosY2))));
/* 18 */     this.fAngle = (float)(Math.atan2((nPosY - nPosY2), (-nPosX + nPosX2)) * 180.0D / Math.PI);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getPosX() {
/* 24 */     return this.iPosX;
/*    */   }
/*    */   
/*    */   public int getPosY() {
/* 28 */     return this.iPosY;
/*    */   }
/*    */   
/*    */   public int getWidth() {
/* 32 */     return this.iWidth;
/*    */   }
/*    */   
/*    */   public float getAngle() {
/* 36 */     return this.fAngle;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceBorderLine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */