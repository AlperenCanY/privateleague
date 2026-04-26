/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class TextIcon2_Devastation
/*    */   extends TextIcon2 {
/*  8 */   public float lastValue = -997654.3F;
/*    */   public int iProvinceID;
/*    */   
/*    */   public TextIcon2_Devastation(String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, int iProvinceID) {
/* 12 */     super(sText, imageID, nPosX, nPosY, nWidth, nHeight);
/*    */     
/* 14 */     this.iProvinceID = iProvinceID;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 19 */     if (this.lastValue != Game.getProvince(this.iProvinceID).getDevastation()) {
/* 20 */       setText("" + CFG.getPrecision2(Game.getProvince(this.iProvinceID).getDevastation() * 100.0F, 10) + "%");
/* 21 */       this.lastValue = Game.getProvince(this.iProvinceID).getDevastation();
/*    */     } 
/*    */     
/* 24 */     return super.getTextToDraw();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 29 */     return this.iProvinceID;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_Devastation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */