/*    */ package aoc.kingdoms.lukasz.units;
/*    */ 
/*    */ public class Hitbox
/*    */ {
/*    */   private int iPosX;
/*    */   private int iPosY;
/*    */   private int iWidth;
/*    */   private int iHeight;
/*    */   
/*    */   public Hitbox(int iPosX, int iPosY, int iWidth, int iHeight) {
/* 11 */     this.iPosX = iPosX;
/* 12 */     this.iPosY = iPosY;
/* 13 */     this.iWidth = iWidth;
/* 14 */     this.iHeight = iHeight;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getPosX() {
/* 20 */     return this.iPosX;
/*    */   }
/*    */   
/*    */   public void setPosX(int iPosX) {
/* 24 */     this.iPosX = iPosX;
/*    */   }
/*    */   
/*    */   public int getPosY() {
/* 28 */     return this.iPosY;
/*    */   }
/*    */   
/*    */   public void setPosY(int iPosY) {
/* 32 */     this.iPosY = iPosY;
/*    */   }
/*    */   
/*    */   public int getWidth() {
/* 36 */     return this.iWidth;
/*    */   }
/*    */   
/*    */   public void setWidth(int iWidth) {
/* 40 */     this.iWidth = iWidth;
/*    */   }
/*    */   
/*    */   public int getHeight() {
/* 44 */     return this.iHeight;
/*    */   }
/*    */   
/*    */   public void setHeight(int iHeight) {
/* 48 */     this.iHeight = iHeight;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukas\\units\Hitbox.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */